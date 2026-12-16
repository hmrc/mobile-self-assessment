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

class CidPersonSpec extends AnyWordSpec with Matchers{

  "CidPerson" should {
    "successfully deserialize valid JSON" in {
      val json = Json.obj(
        "ids"-> Json.obj(
          "nino" -> "AB123456C",
          "sautr" -> "1234567890"
        )
      )
      val result = json.validate[CidPerson]
      result.isSuccess shouldBe true
    }

    "serialize CidPerson into JSON" in {
      val json = Json.obj(
        "ids"-> Json.obj(
          "nino" -> "AB123456C",
          "sautr" -> "1234567890"
        )
      )

      val person = json.as[CidPerson]
      val outputJson = Json.toJson(person)

      (outputJson \ "ids" \ "nino").as[String] shouldBe "AB123456C"
      (outputJson \ "ids" \ "sautr").as[String] shouldBe "1234567890"

    }

    "throw InvalidNinoException for invalid Nino" in {
      val json = Json.obj(
        "ids" -> Json.obj(
          "nino" -> "InVaLiD_",
          "sautr" -> "1234567890"
        )
      )

      intercept[InvalidNinoException] {
        json.as[CidPerson]
      }
    }
  }

}
