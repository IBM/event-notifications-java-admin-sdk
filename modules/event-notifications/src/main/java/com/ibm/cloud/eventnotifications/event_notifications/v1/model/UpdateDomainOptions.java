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
 * The updateDomain options.
 */
public class UpdateDomainOptions extends GenericModel {

  protected String instanceId;
  protected String id;
  protected String description;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private String id;
    private String description;

    /**
     * Instantiates a new Builder from an existing UpdateDomainOptions instance.
     *
     * @param updateDomainOptions the instance to initialize the Builder with
     */
    private Builder(UpdateDomainOptions updateDomainOptions) {
      this.instanceId = updateDomainOptions.instanceId;
      this.id = updateDomainOptions.id;
      this.description = updateDomainOptions.description;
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
     * @param id the id
     * @param description the description
     */
    public Builder(String instanceId, String id, String description) {
      this.instanceId = instanceId;
      this.id = id;
      this.description = description;
    }

    /**
     * Builds a UpdateDomainOptions.
     *
     * @return the new UpdateDomainOptions instance
     */
    public UpdateDomainOptions build() {
      return new UpdateDomainOptions(this);
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the UpdateDomainOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the UpdateDomainOptions builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the UpdateDomainOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }
  }

  protected UpdateDomainOptions() { }

  protected UpdateDomainOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.id,
      "id cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.description,
      "description cannot be null");
    instanceId = builder.instanceId;
    id = builder.id;
    description = builder.description;
  }

  /**
   * New builder.
   *
   * @return a UpdateDomainOptions builder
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
   * Gets the id.
   *
   * Unique identifier for Domain.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the description.
   *
   * Description of the Domain.
   *
   * @return the description
   */
  public String description() {
    return description;
  }
}

