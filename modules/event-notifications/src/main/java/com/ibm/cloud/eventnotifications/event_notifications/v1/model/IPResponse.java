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
import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * Dedicated IP object returned after an update.
 */
public class IPResponse extends GenericModel {

  protected String ip;
  protected String region;
  @SerializedName("pool_id")
  protected String poolId;
  @SerializedName("pool_name")
  protected String poolName;
  protected List<String> destinations;
  @SerializedName("updated_at")
  protected Date updatedAt;

  protected IPResponse() { }

  /**
   * Gets the ip.
   *
   * IP address.
   *
   * @return the ip
   */
  public String getIp() {
    return ip;
  }

  /**
   * Gets the region.
   *
   * Region of the IP.
   *
   * @return the region
   */
  public String getRegion() {
    return region;
  }

  /**
   * Gets the poolId.
   *
   * ID of the IP pool the IP belongs to.
   *
   * @return the poolId
   */
  public String getPoolId() {
    return poolId;
  }

  /**
   * Gets the poolName.
   *
   * Name of the IP pool the IP belongs to.
   *
   * @return the poolName
   */
  public String getPoolName() {
    return poolName;
  }

  /**
   * Gets the destinations.
   *
   * List of destinations the IP is associated with.
   *
   * @return the destinations
   */
  public List<String> getDestinations() {
    return destinations;
  }

  /**
   * Gets the updatedAt.
   *
   * Last updated time.
   *
   * @return the updatedAt
   */
  public Date getUpdatedAt() {
    return updatedAt;
  }
}

