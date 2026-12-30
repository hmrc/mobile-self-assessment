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
import play.api.libs.json.{JsString, Json}

class DescriptionCodeSpec extends AnyWordSpec with Matchers {

  "DescriptionCode.format.writes" should {

    "write all description codes to their JSON string values" in {
      val cases: Seq[(DescriptionCode, String)] = Seq(
        ACI          -> "ACI",
        ASST         -> "ASST",
        BCD          -> "BCD",
        DET          -> "DET",
        DP1          -> "DP1",
        DPP          -> "DPP",
        ETA          -> "ETA",
        IN1          -> "IN1",
        IN2          -> "IN2",
        JEP          -> "JEP",
        LFI1         -> "LFI1",
        LFI2         -> "LFI2",
        LFP1         -> "LFP1",
        LFP2         -> "LFP2",
        LPP1         -> "LPP1",
        LPP2         -> "LPP2",
        LPP3         -> "LPP3",
        MRMP         -> "MRMP",
        NUP          -> "NUP",
        OREP         -> "OREP",
        PF1          -> "PF1",
        PF2          -> "PF2",
        PP1          -> "PP1",
        PP2          -> "PP2",
        RAM          -> "RAM",
        REV          -> "REV",
        SUP          -> "SUP",
        SUR1         -> "SUR1",
        SUR2         -> "SUR2",
        ETMP4000     -> "ETMP400",
        ETMP4003     -> "ETMP4003",
        ETMP4027     -> "ETMP4027",
        ETMP4028     -> "ETMP4028",
        ETMP4029     -> "ETMP4029",
        ETMP4031     -> "ETMP4031",
        ETMP4032     -> "ETMP4032",
        ETMP4910     -> "ETMP4910",
        ETMP4911     -> "ETMP4911",
        ETMP4913     -> "ETMP4913",
        ETMP4915     -> "ETMP4915",
        ETMP4920     -> "ETMP4920",
        ETMP4930     -> "ETMP4930",
        ETMP5070     -> "ETMP5070",
        ETMP6010     -> "ETMP6010",
        LPI          -> "LPI",
        UNKNOWN_CODE -> "UNKNOWN_CODE"
      )

      cases.foreach { case (descriptionCode, expectedJsonString) =>
        Json.toJson(descriptionCode) shouldBe JsString(expectedJsonString)
      }
    }
  }

  "DescriptionCode.format.reads" should {

    "read all short code values" in {
      val cases: Seq[(String, DescriptionCode)] = Seq(
        "ACI"           -> ACI,
        "ASST"          -> ASST,
        "BCD"           -> BCD,
        "DET"           -> DET,
        "DP1"           -> DP1,
        "DPP"           -> DPP,
        "ETA"           -> ETA,
        "IN1"           -> IN1,
        "IN2"           -> IN2,
        "JEP"           -> JEP,
        "LFI1"          -> LFI1,
        "LFI2"          -> LFI2,
        "LFP1"          -> LFP1,
        "LFP2"          -> LFP2,
        "LPP1"          -> LPP1,
        "LPP2"          -> LPP2,
        "LPP3"          -> LPP3,
        "MRMP"          -> MRMP,
        "NUP"           -> NUP,
        "OREP"          -> OREP,
        "PF1"           -> PF1,
        "PF2"           -> PF2,
        "PP1"           -> PP1,
        "PP2"           -> PP2,
        "RAM"           -> RAM,
        "REV"           -> REV,
        "SUP"           -> SUP,
        "SUR1"          -> SUR1,
        "SUR2"          -> SUR2
      )

      cases.foreach { case (jsonString, expectedDescriptionCode) =>
        Json.fromJson[DescriptionCode](JsString(jsonString)).get shouldBe expectedDescriptionCode
      }
    }

    "read all long description values" in {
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

      cases.foreach { case (jsonString, expectedDescriptionCode) =>
        Json.fromJson[DescriptionCode](JsString(jsonString)).get shouldBe expectedDescriptionCode
      }
    }

    "trim input before reading" in {
      Json.fromJson[DescriptionCode](JsString(" ACI ")).get shouldBe ACI
    }

    "return UNKNOWN_CODE when the input is not recognised" in {
      Json.fromJson[DescriptionCode](JsString("not-a-real-code")).get shouldBe UNKNOWN_CODE
    }
  }

  "DescriptionCode.fromString" should {

    "return the matching DescriptionCode for a known code" in {
      DescriptionCode.fromString("ACI") shouldBe ACI
    }

    "return the matching DescriptionCode for a known description" in {
      DescriptionCode.fromString("Revenue assessment") shouldBe ASST
    }

    "return UNKNOWN_CODE for an unknown value" in {
      DescriptionCode.fromString("unknown") shouldBe UNKNOWN_CODE
    }

    "trim the input before matching" in {
      DescriptionCode.fromString(" PF1 ") shouldBe PF1
    }
  }
}