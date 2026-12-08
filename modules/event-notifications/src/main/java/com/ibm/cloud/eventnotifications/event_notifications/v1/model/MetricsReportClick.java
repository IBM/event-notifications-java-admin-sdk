/*
 * (C) Copyright IBM Corp. 2026.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */
package com.ibm.cloud.eventnotifications.event_notifications.v1.model;

import java.util.Date;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * A link click recorded for a notification.
 */
public class MetricsReportClick extends GenericModel {

  protected String url;
  @SerializedName("clicked_at")
  protected Date clickedAt;

  protected MetricsReportClick() { }

  /**
   * Gets the url.
   *
   * Clicked URL.
   *
   * @return the url
   */
  public String getUrl() {
    return url;
  }

  /**
   * Gets the clickedAt.
   *
   * Time of the click.
   *
   * @return the clickedAt
   */
  public Date getClickedAt() {
    return clickedAt;
  }
}

