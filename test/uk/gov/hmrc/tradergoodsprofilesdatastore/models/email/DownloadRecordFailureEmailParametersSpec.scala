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

package uk.gov.hmrc.tradergoodsprofilesdatastore.models.email

import play.api.libs.json.Json
import uk.gov.hmrc.tradergoodsprofilesdatastore.base.SpecBase

class DownloadRecordFailureEmailParametersSpec extends SpecBase {

  "DownloadRecordFailureEmailParameters" - {

    "must serialize to JSON" in {
      Json.toJson(DownloadRecordFailureEmailParameters()) mustBe Json.obj()
    }

    "must deserialize from JSON" in {
      Json.obj().as[DownloadRecordFailureEmailParameters] mustBe DownloadRecordFailureEmailParameters()
    }

    "must round-trip through JSON" in {
      val parameters = DownloadRecordFailureEmailParameters()

      Json.toJson(parameters).validate[DownloadRecordFailureEmailParameters].asOpt.value mustBe parameters
    }
  }

  "DownloadRecordFailureEmailRequest" - {

    "must serialize to JSON using the default template id" in {
      val request = DownloadRecordFailureEmailRequest(
        to = Seq("test@example.com"),
        parameters = DownloadRecordFailureEmailParameters()
      )

      Json.toJson(request) mustBe Json.obj(
        "to"         -> Seq("test@example.com"),
        "parameters" -> Json.obj(),
        "templateId" -> "tgp_download_record_failure_notification_email"
      )

      request.templateId mustBe DownloadRecordFailureEmailRequest.EmailTemplateId
    }

    "must deserialize from JSON" in {
      val json = Json.obj(
        "to"         -> Seq("test@example.com"),
        "parameters" -> Json.obj(),
        "templateId" -> "tgp_download_record_failure_notification_email"
      )

      json.as[DownloadRecordFailureEmailRequest] mustBe DownloadRecordFailureEmailRequest(
        to = Seq("test@example.com"),
        parameters = DownloadRecordFailureEmailParameters()
      )
    }

    "must round-trip through JSON for multiple recipients" in {
      val request = DownloadRecordFailureEmailRequest(
        to = Seq("one@example.com", "two@example.com"),
        parameters = DownloadRecordFailureEmailParameters()
      )

      Json.toJson(request).validate[DownloadRecordFailureEmailRequest].asOpt.value mustBe request
    }
  }
}
