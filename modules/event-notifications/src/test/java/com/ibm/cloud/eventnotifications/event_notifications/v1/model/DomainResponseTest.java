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

import com.ibm.cloud.eventnotifications.event_notifications.v1.model.DomainConfig;
import com.ibm.cloud.eventnotifications.event_notifications.v1.model.DomainResponse;
import com.ibm.cloud.eventnotifications.event_notifications.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the DomainResponse model.
 */
public class DomainResponseTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testDomainResponse() throws Throwable {
    DomainResponse domainResponseModel = new DomainResponse();
    assertNull(domainResponseModel.getId());
    assertNull(domainResponseModel.getDomain());
    assertNull(domainResponseModel.getDescription());
    assertNull(domainResponseModel.getDkimConfig());
    assertNull(domainResponseModel.getDkimVerification());
    assertNull(domainResponseModel.getSpfConfig());
    assertNull(domainResponseModel.getSpfVerification());
    assertNull(domainResponseModel.getCnameDkimConfig());
    assertNull(domainResponseModel.getCnameDkimVerification());
    assertNull(domainResponseModel.getCnameSpfConfig());
    assertNull(domainResponseModel.getCnameSpfVerification());
    assertNull(domainResponseModel.getReturnPath());
    assertNull(domainResponseModel.getInstanceId());
    assertNull(domainResponseModel.getPoolId());
    assertNull(domainResponseModel.isEnAuthVerification());
    assertNull(domainResponseModel.getCreatedAt());
    assertNull(domainResponseModel.getUpdatedAt());
  }
}