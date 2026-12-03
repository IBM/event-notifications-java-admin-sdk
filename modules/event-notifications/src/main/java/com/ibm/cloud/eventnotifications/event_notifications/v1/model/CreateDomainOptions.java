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
 * The createDomain options.
 */
public class CreateDomainOptions extends GenericModel {

  protected String instanceId;
  protected String domain;
  protected String description;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private String domain;
    private String description;

    /**
     * Instantiates a new Builder from an existing CreateDomainOptions instance.
     *
     * @param createDomainOptions the instance to initialize the Builder with
     */
    private Builder(CreateDomainOptions createDomainOptions) {
      this.instanceId = createDomainOptions.instanceId;
      this.domain = createDomainOptions.domain;
      this.description = createDomainOptions.description;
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
     * @param domain the domain
     */
    public Builder(String instanceId, String domain) {
      this.instanceId = instanceId;
      this.domain = domain;
    }

    /**
     * Builds a CreateDomainOptions.
     *
     * @return the new CreateDomainOptions instance
     */
    public CreateDomainOptions build() {
      return new CreateDomainOptions(this);
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the CreateDomainOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the domain.
     *
     * @param domain the domain
     * @return the CreateDomainOptions builder
     */
    public Builder domain(String domain) {
      this.domain = domain;
      return this;
    }

    /**
     * Set the description.
     *
     * @param description the description
     * @return the CreateDomainOptions builder
     */
    public Builder description(String description) {
      this.description = description;
      return this;
    }
  }

  protected CreateDomainOptions() { }

  protected CreateDomainOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.domain,
      "domain cannot be null");
    instanceId = builder.instanceId;
    domain = builder.domain;
    description = builder.description;
  }

  /**
   * New builder.
   *
   * @return a CreateDomainOptions builder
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
   * Gets the domain.
   *
   * Name of the Domain.
   *
   * @return the domain
   */
  public String domain() {
    return domain;
  }

  /**
   * Gets the description.
   *
   * Description of the source.
   *
   * @return the description
   */
  public String description() {
    return description;
  }
}

