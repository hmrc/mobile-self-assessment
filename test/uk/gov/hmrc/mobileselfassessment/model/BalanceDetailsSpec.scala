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
import play.api.libs.json.*

class BalanceDetailsSpec extends PlaySpec{

  "BalanceDetails" should {
    "Create an instance with valid values" in {
      val balanceDetails = BalanceDetails(
        totalBalance = BigDecimal(100),
        totalCreditAvailable = BigDecimal(50)
      )
      balanceDetails.totalBalance mustBe BigDecimal(100)
      balanceDetails.totalCreditAvailable mustBe BigDecimal(50)
    }

    "allow zero values" in {
      val balanceDetails = BalanceDetails(
        totalBalance = BigDecimal(0),
        totalCreditAvailable = BigDecimal(0)
      )
      balanceDetails.totalBalance mustBe BigDecimal(0)
      balanceDetails.totalCreditAvailable mustBe BigDecimal(0)
    }

    "throws IllegalArgumentException when totalCreditAvailable is negative" in{
      val exception = intercept[IllegalArgumentException] {
        BalanceDetails(
          totalBalance = BigDecimal(100),
          totalCreditAvailable = BigDecimal(-10)
        )
      }
      exception.getMessage must include ("totalCreditAvailable must be >= 0 but was")
    }

    "throws IllegalArgumentException when totalBalance is negative" in {
      val exception = intercept[IllegalArgumentException] {
        BalanceDetails(
          totalBalance = BigDecimal(-10),
          totalCreditAvailable = BigDecimal(0)
        )
      }
      exception.getMessage must include("totalBalance must be >= 0 but was")
    }

    "serialize BalanceDetails to Json" in {
      val balanceDetails = BalanceDetails(
        totalBalance = BigDecimal(10),
        totalCreditAvailable = BigDecimal(1)
      )

      val json = Json.toJson(balanceDetails)
      (json \ "totalBalance").as[BigDecimal] mustBe BigDecimal(10)
      (json \ "totalCreditAvailable").as[BigDecimal] mustBe BigDecimal(1)
    }

    "deserialize JSON to BalanceDetails" in {
      val json = Json.parse(
        """
          |{
          | "totalBalance": 100,
          | "totalCreditAvailable": 10
          |}""".stripMargin
      )
      val result = json.as[BalanceDetails]

      result mustBe BalanceDetails(
        totalBalance = BigDecimal(100),
        totalCreditAvailable = BigDecimal(10)
      )
    }
  }
}
