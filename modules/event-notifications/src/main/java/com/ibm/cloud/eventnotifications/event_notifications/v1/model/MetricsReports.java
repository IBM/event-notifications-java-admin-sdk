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

import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Payload describing a deliverability report, sorted by timestamp descending.
 */
public class MetricsReports extends GenericModel {

  protected List<MetricsReportItem> metrics;
  @SerializedName("total_count")
  protected Long totalCount;
  protected Long offset;
  protected Long limit;

  protected MetricsReports() { }

  /**
   * Gets the metrics.
   *
   * array of report records.
   *
   * @return the metrics
   */
  public List<MetricsReportItem> getMetrics() {
    return metrics;
  }

  /**
   * Gets the totalCount.
   *
   * total number of report records.
   *
   * @return the totalCount
   */
  public Long getTotalCount() {
    return totalCount;
  }

  /**
   * Gets the offset.
   *
   * Current offset.
   *
   * @return the offset
   */
  public Long getOffset() {
    return offset;
  }

  /**
   * Gets the limit.
   *
   * limit to show report records.
   *
   * @return the limit
   */
  public Long getLimit() {
    return limit;
  }
}

