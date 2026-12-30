/*
 * Copyright 2024 HM Revenue & Customs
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

import play.api.libs.json.{Format, JsResult, JsString, JsSuccess, JsValue}
import uk.gov.hmrc.time.TaxYear.current

sealed trait DescriptionCode

object DescriptionCode {

  val startYear: Int = current.currentYear
  val finishYear: Int = current.finishYear

  implicit val format: Format[DescriptionCode] = new Format[DescriptionCode] {

    override def writes(status: DescriptionCode): JsValue = status match {
      case ACI          => JsString("ACI")
      case ASST         => JsString("ASST")
      case BCD          => JsString("BCD")
      case DET          => JsString("DET")
      case DP1          => JsString("DP1")
      case DPP          => JsString("DPP")
      case ETA          => JsString("ETA")
      case IN1          => JsString("IN1")
      case IN2          => JsString("IN2")
      case JEP          => JsString("JEP")
      case LFI1         => JsString("LFI1")
      case LFI2         => JsString("LFI2")
      case LFP1         => JsString("LFP1")
      case LFP2         => JsString("LFP2")
      case LPP1         => JsString("LPP1")
      case LPP2         => JsString("LPP2")
      case LPP3         => JsString("LPP3")
      case MRMP         => JsString("MRMP")
      case NUP          => JsString("NUP")
      case OREP         => JsString("OREP")
      case PF1          => JsString("PF1")
      case PF2          => JsString("PF2")
      case PP1          => JsString("PP1")
      case PP2          => JsString("PP2")
      case RAM          => JsString("RAM")
      case REV          => JsString("REV")
      case SUP          => JsString("SUP")
      case SUR1         => JsString("SUR1")
      case SUR2         => JsString("SUR2")
      case ETMP4000     => JsString("ETMP400")
      case ETMP4003     => JsString("ETMP4003")
      case ETMP4027     => JsString("ETMP4027")
      case ETMP4028     => JsString("ETMP4028")
      case ETMP4029     => JsString("ETMP4029")
      case ETMP4031     => JsString("ETMP4031")
      case ETMP4032     => JsString("ETMP4032")
      case ETMP4910     => JsString("ETMP4910")
      case ETMP4911     => JsString("ETMP4911")
      case ETMP4913     => JsString("ETMP4913")
      case ETMP4915     => JsString("ETMP4915")
      case ETMP4920     => JsString("ETMP4920")
      case ETMP4930     => JsString("ETMP4930")
      case ETMP5070     => JsString("ETMP5070")
      case ETMP6010     => JsString("ETMP6010")
      case LPI          => JsString("LPI")
      case UNKNOWN_CODE => JsString("UNKNOWN_CODE")
    }

    override def reads(json: JsValue): JsResult[DescriptionCode] = json.as[String].trim match {
      case "ACI"                                   => JsSuccess(ACI)
      case "ASST"                                  => JsSuccess(ASST)
      case "BCD"                                   => JsSuccess(BCD)
      case "DET"                                   => JsSuccess(DET)
      case "DP1"                                   => JsSuccess(DP1)
      case "DPP"                                   => JsSuccess(DPP)
      case "ETA"                                   => JsSuccess(ETA)
      case "IN1"                                   => JsSuccess(IN1)
      case "IN2"                                   => JsSuccess(IN2)
      case "JEP"                                   => JsSuccess(JEP)
      case "LFI1"                                  => JsSuccess(LFI1)
      case "LFI2"                                  => JsSuccess(LFI2)
      case "LFP1"                                  => JsSuccess(LFP1)
      case "LFP2"                                  => JsSuccess(LFP2)
      case "LPP1"                                  => JsSuccess(LPP1)
      case "LPP2"                                  => JsSuccess(LPP2)
      case "LPP3"                                  => JsSuccess(LPP3)
      case "MRMP"                                  => JsSuccess(MRMP)
      case "NUP"                                   => JsSuccess(NUP)
      case "OREP"                                  => JsSuccess(OREP)
      case "PF1"                                   => JsSuccess(PF1)
      case "PF2"                                   => JsSuccess(PF2)
      case "PP1"                                   => JsSuccess(PP1)
      case "PP2"                                   => JsSuccess(PP2)
      case "RAM"                                   => JsSuccess(RAM)
      case "REV"                                   => JsSuccess(REV)
      case "SUP"                                   => JsSuccess(SUP)
      case "SUR1"                                  => JsSuccess(SUR1)
      case "SUR2"                                  => JsSuccess(SUR2)
      case "Revenue assessment"                    => JsSuccess(ASST)
      case "Balancing Payment due"                 => JsSuccess(BCD)
      case "Revenue determination"                 => JsSuccess(DET)
      case "Daily penalty"                         => JsSuccess(DP1)
      case "Enquiry amendment"                     => JsSuccess(ETA)
      case "1st Payment on Account due"            => JsSuccess(IN1)
      case "2nd Payment on Account due"            => JsSuccess(IN2)
      case "6 month late filing penalty"           => JsSuccess(LFI1)
      case "12 month late filing penalty"          => JsSuccess(LFI2)
      case "Late payment interest"                 => JsSuccess(LPI)
      case "30 days late payment penalty"          => JsSuccess(LPP1)
      case "6 months late payment penalty"         => JsSuccess(LPP2)
      case "12 months late payment penalty"        => JsSuccess(LPP3)
      case "Penalty"                               => JsSuccess(MRMP)
      case "Amount no longer included in tax code" => JsSuccess(NUP)
      case "Over repayment"                        => JsSuccess(OREP)
      case "First penalty for late tax return"     => JsSuccess(PF1)
      case "Second penalty for late tax return"    => JsSuccess(PF2)
      case "Tax return amendment"                  => JsSuccess(RAM)
      case "First surcharge for late payment"      => JsSuccess(SUR1)
      case "Second surcharge for late payment"     => JsSuccess(SUR2)
      case "ITSA PAYE Charge"                      => JsSuccess(ETMP4000)
      case "ITSA Misc Charge"                      => JsSuccess(ETMP4003)
      case "ITSA Late Submission Penalty"          => JsSuccess(ETMP4027)
      case "ITSA End of Year LPP1"                 => JsSuccess(ETMP4028)
      case "ITSA End of Year LPP2"                 => JsSuccess(ETMP4029)
      case "ITSA LPP1"                             => JsSuccess(ETMP4031)
      case "ITSA LPP2"                             => JsSuccess(ETMP4032)
      case "SA  Balancing Charge"                  => JsSuccess(ETMP4910)
      case "ITSA POA1 Reconciliation Debit"        => JsSuccess(ETMP4911)
      case "ITSA POA2 Reconciliation Debit"        => JsSuccess(ETMP4913)
      case "ITSA Return Amendment Debit"           => JsSuccess(ETMP4915)
      case "SA Payment on Account 1"               => JsSuccess(ETMP4920)
      case "SA Payment on Account 2"               => JsSuccess(ETMP4930)
      case "SA Over-Repayment Charge"              => JsSuccess(ETMP5070)
      case "SA Late Payment Interest"              => JsSuccess(ETMP6010)
      case _                                       => JsSuccess(UNKNOWN_CODE)
    }
  }

  def fromString(code: String): DescriptionCode = DescriptionCode.format.reads(JsString(code)).get
}

case object ACI          extends DescriptionCode
case object ASST         extends DescriptionCode
case object BCD          extends DescriptionCode
case object DET          extends DescriptionCode
case object DP1          extends DescriptionCode
case object DPP          extends DescriptionCode
case object ETA          extends DescriptionCode
case object IN1          extends DescriptionCode
case object IN2          extends DescriptionCode
case object JEP          extends DescriptionCode
case object LFI1         extends DescriptionCode
case object LFI2         extends DescriptionCode
case object LPI          extends DescriptionCode
case object LFP1         extends DescriptionCode
case object LFP2         extends DescriptionCode
case object LPP1         extends DescriptionCode
case object LPP2         extends DescriptionCode
case object LPP3         extends DescriptionCode
case object MRMP         extends DescriptionCode
case object NUP          extends DescriptionCode
case object OREP         extends DescriptionCode
case object PF1          extends DescriptionCode
case object PF2          extends DescriptionCode
case object PP1          extends DescriptionCode
case object PP2          extends DescriptionCode
case object RAM          extends DescriptionCode
case object REV          extends DescriptionCode
case object SUP          extends DescriptionCode
case object SUR1         extends DescriptionCode
case object SUR2         extends DescriptionCode
case object ETMP4000     extends DescriptionCode
case object ETMP4003     extends DescriptionCode
case object ETMP4027     extends DescriptionCode
case object ETMP4028     extends DescriptionCode
case object ETMP4029     extends DescriptionCode
case object ETMP4031     extends DescriptionCode
case object ETMP4032     extends DescriptionCode
case object ETMP4910     extends DescriptionCode
case object ETMP4911     extends DescriptionCode
case object ETMP4913     extends DescriptionCode
case object ETMP4915     extends DescriptionCode
case object ETMP4920     extends DescriptionCode
case object ETMP4930     extends DescriptionCode
case object ETMP5070     extends DescriptionCode
case object ETMP6010     extends DescriptionCode
case object UNKNOWN_CODE extends DescriptionCode
