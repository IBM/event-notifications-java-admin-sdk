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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateIp options.
 */
public class UpdateIpOptions extends GenericModel {

  protected String instanceId;
  protected String ip;
  protected String poolId;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private String ip;
    private String poolId;

    /**
     * Instantiates a new Builder from an existing UpdateIpOptions instance.
     *
     * @param updateIpOptions the instance to initialize the Builder with
     */
    private Builder(UpdateIpOptions updateIpOptions) {
      this.instanceId = updateIpOptions.instanceId;
      this.ip = updateIpOptions.ip;
      this.poolId = updateIpOptions.poolId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param instanceId the instanceId
     * @param ip the ip
     * @param poolId the poolId
     */
    public Builder(String instanceId, String ip, String poolId) {
      this.instanceId = instanceId;
      this.ip = ip;
      this.poolId = poolId;
    }

    /**
     * Builds a UpdateIpOptions.
     *
     * @return the new UpdateIpOptions instance
     */
    public UpdateIpOptions build() {
      return new UpdateIpOptions(this);
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the UpdateIpOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the ip.
     *
     * @param ip the ip
     * @return the UpdateIpOptions builder
     */
    public Builder ip(String ip) {
      this.ip = ip;
      return this;
    }

    /**
     * Set the poolId.
     *
     * @param poolId the poolId
     * @return the UpdateIpOptions builder
     */
    public Builder poolId(String poolId) {
      this.poolId = poolId;
      return this;
    }
  }

  protected UpdateIpOptions() { }

  protected UpdateIpOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.ip,
      "ip cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.poolId,
      "poolId cannot be null");
    instanceId = builder.instanceId;
    ip = builder.ip;
    poolId = builder.poolId;
  }

  /**
   * New builder.
   *
   * @return a UpdateIpOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the instanceId.
   *
   * Unique identifier for IBM Cloud Event Notifications instance.
   *
   * @return the instanceId
   */
  public String instanceId() {
    return instanceId;
  }

  /**
   * Gets the ip.
   *
   * Dedicated IP address.
   *
   * @return the ip
   */
  public String ip() {
    return ip;
  }

  /**
   * Gets the poolId.
   *
   * ID of the IP pool to assign the IP to.
   *
   * @return the poolId
   */
  public String poolId() {
    return poolId;
  }
}

