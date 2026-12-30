/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.mobileselfassessment.model

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import play.api.libs.json.Json
import uk.gov.hmrc.mobileselfassessment.cesa.CesaFutureLiability
import uk.gov.hmrc.mobileselfassessment.model.*

class CesaFutureLiabilitySpec extends AnyWordSpec with Matchers {

  "CesaFutureLiability JSON reads" should {

    "pick the correct DescriptionCode when descriptionCode is a short code" in {
      val cases: Seq[(String, DescriptionCode)] = Seq(
        "ACI"  -> ACI,
        "ASST" -> ASST,
        "BCD"  -> BCD,
        "DET"  -> DET,
        "DP1"  -> DP1,
        "DPP"  -> DPP,
        "ETA"  -> ETA,
        "IN1"  -> IN1,
        "IN2"  -> IN2,
        "JEP"  -> JEP,
        "LFI1" -> LFI1,
        "LFI2" -> LFI2,
        "LFP1" -> LFP1,
        "LFP2" -> LFP2,
        "LPP1" -> LPP1,
        "LPP2" -> LPP2,
        "LPP3" -> LPP3,
        "MRMP" -> MRMP,
        "NUP"  -> NUP,
        "OREP" -> OREP,
        "PF1"  -> PF1,
        "PF2"  -> PF2,
        "PP1"  -> PP1,
        "PP2"  -> PP2,
        "RAM"  -> RAM,
        "REV"  -> REV,
        "SUP"  -> SUP,
        "SUR1" -> SUR1,
        "SUR2" -> SUR2
      )

      cases.foreach { case (jsonCode, expectedDescriptionCode) =>
        val json = Json.obj(
          "statutoryDueDate"     -> "2026-01-31",
          "taxYearEndDate"       -> "2026-04-05",
          "partnershipReference" -> 1234567890L,
          "amount" -> Json.obj(
            "amount"   -> 100.00,
            "currency" -> "GBP"
          ),
          "descriptionCode" -> jsonCode
        )

        val result = json.as[CesaFutureLiability]

        result.descriptionCode shouldBe expectedDescriptionCode
      }
    }

    "pick the correct DescriptionCode when response from hip api is a long string description" in {
      val cases: Seq[(String, DescriptionCode)] = Seq(
        "Revenue assessment"                    -> ASST,
        "Balancing Payment due"                 -> BCD,
        "Revenue determination"                 -> DET,
        "Daily penalty"                         -> DP1,
        "Enquiry amendment"                     -> ETA,
        "1st Payment on Account due"            -> IN1,
        "2nd Payment on Account due"            -> IN2,
        "6 month late filing penalty"           -> LFI1,
        "12 month late filing penalty"          -> LFI2,
        "Late payment interest"                 -> LPI,
        "30 days late payment penalty"          -> LPP1,
        "6 months late payment penalty"         -> LPP2,
        "12 months late payment penalty"        -> LPP3,
        "Penalty"                               -> MRMP,
        "Amount no longer included in tax code" -> NUP,
        "Over repayment"                        -> OREP,
        "First penalty for late tax return"     -> PF1,
        "Second penalty for late tax return"    -> PF2,
        "Tax return amendment"                  -> RAM,
        "First surcharge for late payment"      -> SUR1,
        "Second surcharge for late payment"     -> SUR2,
        "ITSA PAYE Charge"                      -> ETMP4000,
        "ITSA Misc Charge"                      -> ETMP4003,
        "ITSA Late Submission Penalty"          -> ETMP4027,
        "ITSA End of Year LPP1"                 -> ETMP4028,
        "ITSA End of Year LPP2"                 -> ETMP4029,
        "ITSA LPP1"                             -> ETMP4031,
        "ITSA LPP2"                             -> ETMP4032,
        "SA  Balancing Charge"                  -> ETMP4910,
        "ITSA POA1 Reconciliation Debit"        -> ETMP4911,
        "ITSA POA2 Reconciliation Debit"        -> ETMP4913,
        "ITSA Return Amendment Debit"           -> ETMP4915,
        "SA Payment on Account 1"               -> ETMP4920,
        "SA Payment on Account 2"               -> ETMP4930,
        "SA Over-Repayment Charge"              -> ETMP5070,
        "SA Late Payment Interest"              -> ETMP6010
      )

      cases.foreach { case (jsonDescription, expectedDescriptionCode) =>
        val json = Json.obj(
          "statutoryDueDate"     -> "2026-01-31",
          "taxYearEndDate"       -> "2026-04-05",
          "partnershipReference" -> 1234567890L,
          "amount" -> Json.obj(
            "amount"   -> 100.00,
            "currency" -> "GBP"
          ),
          "descriptionCode" -> jsonDescription
        )

        val result = json.as[CesaFutureLiability]

        result.descriptionCode shouldBe expectedDescriptionCode
      }
    }

    "pick UNKNOWN_CODE when descriptionCode is not recognised" in {
      val json = Json.obj(
        "statutoryDueDate"     -> "2026-01-31",
        "taxYearEndDate"       -> "2026-04-05",
        "partnershipReference" -> 1234567890L,
        "amount" -> Json.obj(
          "amount"   -> 100.00,
          "currency" -> "GBP"
        ),
        "descriptionCode" -> "not-a-real-code"
      )

      val result = json.as[CesaFutureLiability]

      result.descriptionCode shouldBe UNKNOWN_CODE
    }
  }
}
