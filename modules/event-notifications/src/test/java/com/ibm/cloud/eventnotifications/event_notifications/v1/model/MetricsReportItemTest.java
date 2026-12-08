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

import com.ibm.cloud.eventnotifications.event_notifications.v1.model.MetricsReportClick;
import com.ibm.cloud.eventnotifications.event_notifications.v1.model.MetricsReportItem;
import com.ibm.cloud.eventnotifications.event_notifications.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import com.ibm.cloud.sdk.core.util.DateUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the MetricsReportItem model.
 */
public class MetricsReportItemTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testMetricsReportItem() throws Throwable {
    MetricsReportItem metricsReportItemModel = new MetricsReportItem();
    assertNull(metricsReportItemModel.getTimestamp());
    assertNull(metricsReportItemModel.getStatus());
    assertNull(metricsReportItemModel.getNotificationType());
    assertNull(metricsReportItemModel.getSubscriptionId());
    assertNull(metricsReportItemModel.getNotificationId());
    assertNull(metricsReportItemModel.getDestinationId());
    assertNull(metricsReportItemModel.getTopicId());
    assertNull(metricsReportItemModel.getSourceId());
    assertNull(metricsReportItemModel.getTemplateId());
    assertNull(metricsReportItemModel.getEmailAddress());
    assertNull(metricsReportItemModel.getEmailFrom());
    assertNull(metricsReportItemModel.getSenderName());
    assertNull(metricsReportItemModel.getSubject());
    assertNull(metricsReportItemModel.getErrorMessage());
    assertNull(metricsReportItemModel.getIpAddress());
    assertNull(metricsReportItemModel.getDomain());
    assertNull(metricsReportItemModel.getUsername());
    assertNull(metricsReportItemModel.getSmtpConfigId());
    assertNull(metricsReportItemModel.getSent());
    assertNull(metricsReportItemModel.getDelivered());
    assertNull(metricsReportItemModel.getOpened());
    assertNull(metricsReportItemModel.getBounced());
    assertNull(metricsReportItemModel.getDeferred());
    assertNull(metricsReportItemModel.getClicks());
  }
}