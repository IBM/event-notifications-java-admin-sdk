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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Payload describing the domain verification status.
 */
public class DomainVerificationResponse extends GenericModel {

  @SerializedName("dkim_verification")
  protected String dkimVerification;
  @SerializedName("spf_verification")
  protected String spfVerification;
  @SerializedName("en_auth_verification")
  protected Boolean enAuthVerification;

  protected DomainVerificationResponse() { }

  /**
   * Gets the dkimVerification.
   *
   * DKIM verification status.
   *
   * @return the dkimVerification
   */
  public String getDkimVerification() {
    return dkimVerification;
  }

  /**
   * Gets the spfVerification.
   *
   * SPF verification status.
   *
   * @return the spfVerification
   */
  public String getSpfVerification() {
    return spfVerification;
  }

  /**
   * Gets the enAuthVerification.
   *
   * Whether the Event Notifications authentication verification is complete.
   *
   * @return the enAuthVerification
   */
  public Boolean isEnAuthVerification() {
    return enAuthVerification;
  }
}

