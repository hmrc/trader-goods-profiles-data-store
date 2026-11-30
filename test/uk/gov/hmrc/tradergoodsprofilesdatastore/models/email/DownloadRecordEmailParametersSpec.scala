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

class DownloadRecordEmailParametersSpec extends SpecBase {

  "DownloadRecordEmailParameters" - {

    "must serialize to JSON" in {
      val parameters = DownloadRecordEmailParameters(expiredDate = "2026-01-01")

      Json.toJson(parameters) mustBe Json.obj("expiredDate" -> "2026-01-01")
    }

    "must deserialize from JSON" in {
      val json = Json.obj("expiredDate" -> "2026-01-01")

      json.as[DownloadRecordEmailParameters] mustBe DownloadRecordEmailParameters(expiredDate = "2026-01-01")
    }

    "must round-trip through JSON" in {
      val parameters = DownloadRecordEmailParameters(expiredDate = "2026-01-01")

      Json.toJson(parameters).validate[DownloadRecordEmailParameters].asOpt.value mustBe parameters
    }
  }

  "DownloadRecordEmailRequest" - {

    "must serialize to JSON using the default template id" in {
      val request = DownloadRecordEmailRequest(
        to = Seq("test@example.com"),
        parameters = DownloadRecordEmailParameters(expiredDate = "2026-01-01")
      )

      Json.toJson(request) mustBe Json.obj(
        "to"         -> Seq("test@example.com"),
        "parameters" -> Json.obj("expiredDate" -> "2026-01-01"),
        "templateId" -> "tgp_download_record_notification_email"
      )

      request.templateId mustBe DownloadRecordEmailRequest.EmailTemplateId
    }

    "must deserialize from JSON" in {
      val json = Json.obj(
        "to"         -> Seq("test@example.com"),
        "parameters" -> Json.obj("expiredDate" -> "2026-01-01"),
        "templateId" -> "tgp_download_record_notification_email"
      )

      json.as[DownloadRecordEmailRequest] mustBe DownloadRecordEmailRequest(
        to = Seq("test@example.com"),
        parameters = DownloadRecordEmailParameters(expiredDate = "2026-01-01")
      )
    }

    "must round-trip through JSON for multiple recipients" in {
      val request = DownloadRecordEmailRequest(
        to = Seq("one@example.com", "two@example.com"),
        parameters = DownloadRecordEmailParameters(expiredDate = "2026-12-31")
      )

      Json.toJson(request).validate[DownloadRecordEmailRequest].asOpt.value mustBe request
    }
  }
}
