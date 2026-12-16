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
import play.api.libs.json.*
import uk.gov.hmrc.domain.TaxIds

class TaxIdsFormatSpec extends AnyWordSpec with Matchers {

  "TaxIdsFormat" should {
    "accept a valid nino" in {
      val json = Json.obj(
        "nino" -> "AB123456C"
        )
      val result = Json.fromJson[TaxIds](
        json)(TaxIdsFormat.formattableTaxIds)

      result.isSuccess shouldBe true
    }

    "throws InvalidNinoException for an invalid Nino" in {
      val json = Json.obj(
        "nino" -> "Ival"
      )
      intercept[InvalidNinoException] {
        Json.fromJson[TaxIds](
          json
        )(TaxIdsFormat.formattableTaxIds)
      }
    }

    "deserialize a valid SAUTR" in {
      val json = Json.obj(
        "sautr" -> "1234567890"
      )

      val result = Json.fromJson[TaxIds](
        json
      )(TaxIdsFormat.formattableTaxIds)

      result.isSuccess shouldBe true
    }

    "deserialize a valid SAUTR and NINO" in {
      val json = Json.obj(
        "sautr" -> "1234567890",
        "nino"  -> "AB123456C"
      )
      val result = Json.fromJson[TaxIds](
        json
      )(TaxIdsFormat.formattableTaxIds)

      result.isSuccess shouldBe true
    }

  }

}
