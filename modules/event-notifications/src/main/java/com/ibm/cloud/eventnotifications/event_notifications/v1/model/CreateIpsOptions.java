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
 * The createIps options.
 */
public class CreateIpsOptions extends GenericModel {

  protected String instanceId;
  protected Long count;
  protected String poolId;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private Long count;
    private String poolId;

    /**
     * Instantiates a new Builder from an existing CreateIpsOptions instance.
     *
     * @param createIpsOptions the instance to initialize the Builder with
     */
    private Builder(CreateIpsOptions createIpsOptions) {
      this.instanceId = createIpsOptions.instanceId;
      this.count = createIpsOptions.count;
      this.poolId = createIpsOptions.poolId;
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
     * @param count the count
     */
    public Builder(String instanceId, Long count) {
      this.instanceId = instanceId;
      this.count = count;
    }

    /**
     * Builds a CreateIpsOptions.
     *
     * @return the new CreateIpsOptions instance
     */
    public CreateIpsOptions build() {
      return new CreateIpsOptions(this);
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the CreateIpsOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the count.
     *
     * @param count the count
     * @return the CreateIpsOptions builder
     */
    public Builder count(long count) {
      this.count = count;
      return this;
    }

    /**
     * Set the poolId.
     *
     * @param poolId the poolId
     * @return the CreateIpsOptions builder
     */
    public Builder poolId(String poolId) {
      this.poolId = poolId;
      return this;
    }
  }

  protected CreateIpsOptions() { }

  protected CreateIpsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.count,
      "count cannot be null");
    instanceId = builder.instanceId;
    count = builder.count;
    poolId = builder.poolId;
  }

  /**
   * New builder.
   *
   * @return a CreateIpsOptions builder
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
   * Gets the count.
   *
   * Number of IPs to create.
   *
   * @return the count
   */
  public Long count() {
    return count;
  }

  /**
   * Gets the poolId.
   *
   * ID of the IP pool to create the IPs in.
   *
   * @return the poolId
   */
  public String poolId() {
    return poolId;
  }
}

