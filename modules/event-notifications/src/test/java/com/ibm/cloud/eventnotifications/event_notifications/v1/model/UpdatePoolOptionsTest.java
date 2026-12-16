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

import com.ibm.cloud.eventnotifications.event_notifications.v1.model.UpdatePoolOptions;
import com.ibm.cloud.eventnotifications.event_notifications.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the UpdatePoolOptions model.
 */
public class UpdatePoolOptionsTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testUpdatePoolOptions() throws Throwable {
    UpdatePoolOptions updatePoolOptionsModel = new UpdatePoolOptions.Builder()
      .instanceId("testString")
      .poolId("testString")
      .name("testString")
      .description("testString")
      .tags(java.util.Arrays.asList("testString"))
      .ips(java.util.Arrays.asList("testString"))
      .build();
    assertEquals(updatePoolOptionsModel.instanceId(), "testString");
    assertEquals(updatePoolOptionsModel.poolId(), "testString");
    assertEquals(updatePoolOptionsModel.name(), "testString");
    assertEquals(updatePoolOptionsModel.description(), "testString");
    assertEquals(updatePoolOptionsModel.tags(), java.util.Arrays.asList("testString"));
    assertEquals(updatePoolOptionsModel.ips(), java.util.Arrays.asList("testString"));
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testUpdatePoolOptionsError() throws Throwable {
    new UpdatePoolOptions.Builder().build();
  }

}