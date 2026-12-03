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

import com.ibm.cloud.eventnotifications.event_notifications.v1.model.GetMetricsReportsOptions;
import com.ibm.cloud.eventnotifications.event_notifications.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the GetMetricsReportsOptions model.
 */
public class GetMetricsReportsOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testGetMetricsReportsOptions() throws Throwable {
    GetMetricsReportsOptions getMetricsReportsOptionsModel = new GetMetricsReportsOptions.Builder()
      .instanceId("testString")
      .gte("testString")
      .lte("testString")
      .destinationType("smtp_custom")
      .destinationId(java.util.Arrays.asList("testString"))
      .subscriptionId("testString")
      .notificationId("testString")
      .sourceId(java.util.Arrays.asList("testString"))
      .topicId(java.util.Arrays.asList("testString"))
      .templateId(java.util.Arrays.asList("testString"))
      .smtpConfigId(java.util.Arrays.asList("testString"))
      .domain(java.util.Arrays.asList("testString"))
      .username(java.util.Arrays.asList("testString"))
      .emailTo("testString")
      .emailFrom("testString")
      .subject("testString")
      .status("submitted")
      .limit(Long.valueOf("1"))
      .offset(Long.valueOf("0"))
      .build();
    assertEquals(getMetricsReportsOptionsModel.instanceId(), "testString");
    assertEquals(getMetricsReportsOptionsModel.gte(), "testString");
    assertEquals(getMetricsReportsOptionsModel.lte(), "testString");
    assertEquals(getMetricsReportsOptionsModel.destinationType(), "smtp_custom");
    assertEquals(getMetricsReportsOptionsModel.destinationId(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.subscriptionId(), "testString");
    assertEquals(getMetricsReportsOptionsModel.notificationId(), "testString");
    assertEquals(getMetricsReportsOptionsModel.sourceId(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.topicId(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.templateId(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.smtpConfigId(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.domain(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.username(), java.util.Arrays.asList("testString"));
    assertEquals(getMetricsReportsOptionsModel.emailTo(), "testString");
    assertEquals(getMetricsReportsOptionsModel.emailFrom(), "testString");
    assertEquals(getMetricsReportsOptionsModel.subject(), "testString");
    assertEquals(getMetricsReportsOptionsModel.status(), "submitted");
    assertEquals(getMetricsReportsOptionsModel.limit(), Long.valueOf("1"));
    assertEquals(getMetricsReportsOptionsModel.offset(), Long.valueOf("0"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testGetMetricsReportsOptionsError() throws Throwable {
    new GetMetricsReportsOptions.Builder().build();
  }

}