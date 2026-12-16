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

import org.scalatestplus.play.PlaySpec
import play.api.libs.json.Json

import java.time.LocalDate

class ChargeDetailsSpec extends PlaySpec{

  "ChargeDetails" should {

    "serialize BalanceDetails to Json" in {
      val chargeDetails = ChargeDetails(
        chargeType = "test1",
        outstandingAmount = BigDecimal(100),
        taxYear = "2027",
        dueDate = LocalDate.of(2026, 12, 15)
      )

      val json = Json.toJson(chargeDetails)
      (json \ "chargeType").as[String] mustBe "test1"
      (json \ "outstandingAmount").as[BigDecimal] mustBe BigDecimal(100)
      (json \ "taxYear").as[String] mustBe "2027"
      (json \ "dueDate").as[LocalDate] mustBe LocalDate.of(2026, 12, 15)
    }

    "deserialize JSON to ChargeDetails" in {
      val json = Json.parse(
        """
          |{
          |  "chargeType": "test1",
          |  "outstandingAmount": 100,
          |  "taxYear": "2027",
          |  "dueDate": "2026-12-15"
          |}""".stripMargin
      )
      val result = json.as[ChargeDetails]

      result mustBe ChargeDetails(
        chargeType = "test1",
        outstandingAmount = BigDecimal(100),
        taxYear = "2027",
        dueDate = LocalDate.of(2026, 12, 15)
      )
    }

  }

}

