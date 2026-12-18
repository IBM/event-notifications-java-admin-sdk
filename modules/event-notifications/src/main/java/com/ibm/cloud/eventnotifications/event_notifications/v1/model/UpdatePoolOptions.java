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

import java.util.ArrayList;
import java.util.List;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updatePool options.
 */
public class UpdatePoolOptions extends GenericModel {

  protected String instanceId;
  protected String poolId;
  protected String name;
  protected String description;
  protected List<String> tags;
  protected List<String> ips;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private String poolId;
    private String name;
    private String description;
    private List<String> tags;
    private List<String> ips;

    /**
     * Instantiates a new Builder from an existing UpdatePoolOptions instance.
     *
     * @param updatePoolOptions the instance to initialize the Builder with
     */
    private Builder(UpdatePoolOptions updatePoolOptions) {
      this.instanceId = updatePoolOptions.instanceId;
      this.poolId = updatePoolOptions.poolId;
      this.name = updatePoolOptions.name;
      this.description = updatePoolOptions.description;
      this.tags = updatePoolOptions.tags;
      this.ips = updatePoolOptions.ips;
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
     * @param poolId the poolId
     */
    public Builder(String instanceId, String poolId) {
      this.instanceId = instanceId;
      this.poolId = poolId;
    }

    /**
     * Builds a UpdatePoolOptions.
     *
     * @return the new UpdatePoolOptions instance
     */
    public UpdatePoolOptions build() {
      return new UpdatePoolOptions(this);
    }

    /**
     * Adds an tags to tags.
     *
     * @param tags the new tags
     * @return the UpdatePoolOptions builder
     */
    public Builder addTags(String tags) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(tags,
        "tags cannot be null");
      if (this.tags == null) {
        this.tags = new ArrayList<String>();
      }
      this.tags.add(tags);
      return this;
    }

    /**
     * Adds an ips to ips.
     *
     * @param ips the new ips
     * @return the UpdatePoolOptions builder
     */
    public Builder addIps(String ips) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(ips,
        "ips cannot be null");
      if (this.ips == null) {
        this.ips = new ArrayList<String>();
      }
      this.ips.add(ips);
      return this;
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the UpdatePoolOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the poolId.
     *
     * @param poolId the poolId
     * @return the UpdatePoolOptions builder
     */
    public Builder poolId(String poolId) {
      this.poolId = poolId;
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the UpdatePoolOptions builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the UpdatePoolOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }

    /**
     * Set the tags.
     * Existing tags will be replaced.
     *
     * @param tags the tags
     * @return the UpdatePoolOptions builder
     */
    public Builder tags(List<String> tags) {
      this.tags = tags;
      return this;
    }

    /**
     * Set the ips.
     * Existing ips will be replaced.
     *
     * @param ips the ips
     * @return the UpdatePoolOptions builder
     */
    public Builder ips(List<String> ips) {
      this.ips = ips;
      return this;
    }
  }

  protected UpdatePoolOptions() { }

  protected UpdatePoolOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.poolId,
      "poolId cannot be empty");
    instanceId = builder.instanceId;
    poolId = builder.poolId;
    name = builder.name;
    description = builder.description;
    tags = builder.tags;
    ips = builder.ips;
  }

  /**
   * New builder.
   *
   * @return a UpdatePoolOptions builder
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
   * Gets the poolId.
   *
   * Unique identifier for IP pool.
   *
   * @return the poolId
   */
  public String poolId() {
    return poolId;
  }

  /**
   * Gets the name.
   *
   * Name of the IP pool.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Gets the description.
   *
   * Description of the IP pool.
   *
   * @return the description
   */
  public String description() {
    return description;
  }

  /**
   * Gets the tags.
   *
   * List of tags associated with the IP pool.
   *
   * @return the tags
   */
  public List<String> tags() {
    return tags;
  }

  /**
   * Gets the ips.
   *
   * List of IPs to assign to the IP pool.
   *
   * @return the ips
   */
  public List<String> ips() {
    return ips;
  }
}

