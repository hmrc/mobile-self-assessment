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

package uk.gov.hmrc.mobileselfassessment.services

import org.mockito.Mockito.{verify, when}
import org.scalatest.concurrent.ScalaFutures.convertScalaFuture
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import uk.gov.hmrc.http.HeaderCarrier
import uk.gov.hmrc.mobileselfassessment.connectors.ShutteringConnector
import uk.gov.hmrc.mobileselfassessment.model.Shuttering
import uk.gov.hmrc.mobileselfassessment.model.types.JourneyId

import scala.concurrent.{ExecutionContext, Future}

class ShutteringServiceSpec extends AnyWordSpec with Matchers with MockitoSugar {

  val mockConnector: ShutteringConnector = mock[ShutteringConnector]
  val service = new ShutteringService(mockConnector)

  implicit val hc: HeaderCarrier = HeaderCarrier()
  implicit val ec: ExecutionContext = ExecutionContext.global

  "ShutteringService" should {
    "return shuttering status from the connector" in {
      val journeyId = JourneyId.from("27085217-69a4-4027-8f72-b04b10ec16b0").toOption.get
      val shuttering = Shuttering(
        shuttered = true
        )
      when(mockConnector.getShutteringStatus(journeyId))
        .thenReturn(Future.successful(shuttering))

      val result = service.getShutteringStatus(journeyId)
      result.futureValue shouldBe shuttering

      verify(mockConnector).getShutteringStatus(journeyId)
    }
  }
}
