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
 * The getMetricsReports options.
 */
public class GetMetricsReportsOptions extends GenericModel {

  /**
   * Destination type for which metrics are requested. Supported values: smtp_custom, smtp_interface. Required when
   * querying metrics for custom email destinations.
   */
  public interface DestinationType {
    /** smtp_custom. */
    String SMTP_CUSTOM = "smtp_custom";
    /** smtp_interface. */
    String SMTP_INTERFACE = "smtp_interface";
  }

  /**
   * Filter by delivery status. If omitted, all statuses are returned.
   */
  public interface Status {
    /** submitted. */
    String SUBMITTED = "submitted";
    /** success. */
    String SUCCESS = "success";
    /** opened. */
    String OPENED = "opened";
    /** bounced. */
    String BOUNCED = "bounced";
    /** deferred. */
    String DEFERRED = "deferred";
    /** clicked. */
    String CLICKED = "clicked";
  }

  protected String instanceId;
  protected String gte;
  protected String lte;
  protected String destinationType;
  protected List<String> destinationId;
  protected String subscriptionId;
  protected String notificationId;
  protected List<String> sourceId;
  protected List<String> topicId;
  protected List<String> templateId;
  protected List<String> smtpConfigId;
  protected List<String> domain;
  protected List<String> username;
  protected String emailTo;
  protected String emailFrom;
  protected String subject;
  protected String status;
  protected Long limit;
  protected Long offset;

  /**
   * Builder.
   */
  public static class Builder {
    private String instanceId;
    private String gte;
    private String lte;
    private String destinationType;
    private List<String> destinationId;
    private String subscriptionId;
    private String notificationId;
    private List<String> sourceId;
    private List<String> topicId;
    private List<String> templateId;
    private List<String> smtpConfigId;
    private List<String> domain;
    private List<String> username;
    private String emailTo;
    private String emailFrom;
    private String subject;
    private String status;
    private Long limit;
    private Long offset;

    /**
     * Instantiates a new Builder from an existing GetMetricsReportsOptions instance.
     *
     * @param getMetricsReportsOptions the instance to initialize the Builder with
     */
    private Builder(GetMetricsReportsOptions getMetricsReportsOptions) {
      this.instanceId = getMetricsReportsOptions.instanceId;
      this.gte = getMetricsReportsOptions.gte;
      this.lte = getMetricsReportsOptions.lte;
      this.destinationType = getMetricsReportsOptions.destinationType;
      this.destinationId = getMetricsReportsOptions.destinationId;
      this.subscriptionId = getMetricsReportsOptions.subscriptionId;
      this.notificationId = getMetricsReportsOptions.notificationId;
      this.sourceId = getMetricsReportsOptions.sourceId;
      this.topicId = getMetricsReportsOptions.topicId;
      this.templateId = getMetricsReportsOptions.templateId;
      this.smtpConfigId = getMetricsReportsOptions.smtpConfigId;
      this.domain = getMetricsReportsOptions.domain;
      this.username = getMetricsReportsOptions.username;
      this.emailTo = getMetricsReportsOptions.emailTo;
      this.emailFrom = getMetricsReportsOptions.emailFrom;
      this.subject = getMetricsReportsOptions.subject;
      this.status = getMetricsReportsOptions.status;
      this.limit = getMetricsReportsOptions.limit;
      this.offset = getMetricsReportsOptions.offset;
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
     * @param gte the gte
     * @param lte the lte
     */
    public Builder(String instanceId, String gte, String lte) {
      this.instanceId = instanceId;
      this.gte = gte;
      this.lte = lte;
    }

    /**
     * Builds a GetMetricsReportsOptions.
     *
     * @return the new GetMetricsReportsOptions instance
     */
    public GetMetricsReportsOptions build() {
      return new GetMetricsReportsOptions(this);
    }

    /**
     * Adds an destinationId to destinationId.
     *
     * @param destinationId the new destinationId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addDestinationId(String destinationId) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(destinationId,
        "destinationId cannot be null");
      if (this.destinationId == null) {
        this.destinationId = new ArrayList<String>();
      }
      this.destinationId.add(destinationId);
      return this;
    }

    /**
     * Adds an sourceId to sourceId.
     *
     * @param sourceId the new sourceId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addSourceId(String sourceId) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(sourceId,
        "sourceId cannot be null");
      if (this.sourceId == null) {
        this.sourceId = new ArrayList<String>();
      }
      this.sourceId.add(sourceId);
      return this;
    }

    /**
     * Adds an topicId to topicId.
     *
     * @param topicId the new topicId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addTopicId(String topicId) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(topicId,
        "topicId cannot be null");
      if (this.topicId == null) {
        this.topicId = new ArrayList<String>();
      }
      this.topicId.add(topicId);
      return this;
    }

    /**
     * Adds an templateId to templateId.
     *
     * @param templateId the new templateId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addTemplateId(String templateId) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(templateId,
        "templateId cannot be null");
      if (this.templateId == null) {
        this.templateId = new ArrayList<String>();
      }
      this.templateId.add(templateId);
      return this;
    }

    /**
     * Adds an smtpConfigId to smtpConfigId.
     *
     * @param smtpConfigId the new smtpConfigId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addSmtpConfigId(String smtpConfigId) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(smtpConfigId,
        "smtpConfigId cannot be null");
      if (this.smtpConfigId == null) {
        this.smtpConfigId = new ArrayList<String>();
      }
      this.smtpConfigId.add(smtpConfigId);
      return this;
    }

    /**
     * Adds an domain to domain.
     *
     * @param domain the new domain
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addDomain(String domain) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(domain,
        "domain cannot be null");
      if (this.domain == null) {
        this.domain = new ArrayList<String>();
      }
      this.domain.add(domain);
      return this;
    }

    /**
     * Adds an username to username.
     *
     * @param username the new username
     * @return the GetMetricsReportsOptions builder
     */
    public Builder addUsername(String username) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(username,
        "username cannot be null");
      if (this.username == null) {
        this.username = new ArrayList<String>();
      }
      this.username.add(username);
      return this;
    }

    /**
     * Set the instanceId.
     *
     * @param instanceId the instanceId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder instanceId(String instanceId) {
      this.instanceId = instanceId;
      return this;
    }

    /**
     * Set the gte.
     *
     * @param gte the gte
     * @return the GetMetricsReportsOptions builder
     */
    public Builder gte(String gte) {
      this.gte = gte;
      return this;
    }

    /**
     * Set the lte.
     *
     * @param lte the lte
     * @return the GetMetricsReportsOptions builder
     */
    public Builder lte(String lte) {
      this.lte = lte;
      return this;
    }

    /**
     * Set the destinationType.
     *
     * @param destinationType the destinationType
     * @return the GetMetricsReportsOptions builder
     */
    public Builder destinationType(String destinationType) {
      this.destinationType = destinationType;
      return this;
    }

    /**
     * Set the destinationId.
     * Existing destinationId will be replaced.
     *
     * @param destinationId the destinationId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder destinationId(List<String> destinationId) {
      this.destinationId = destinationId;
      return this;
    }

    /**
     * Set the subscriptionId.
     *
     * @param subscriptionId the subscriptionId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder subscriptionId(String subscriptionId) {
      this.subscriptionId = subscriptionId;
      return this;
    }

    /**
     * Set the notificationId.
     *
     * @param notificationId the notificationId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder notificationId(String notificationId) {
      this.notificationId = notificationId;
      return this;
    }

    /**
     * Set the sourceId.
     * Existing sourceId will be replaced.
     *
     * @param sourceId the sourceId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder sourceId(List<String> sourceId) {
      this.sourceId = sourceId;
      return this;
    }

    /**
     * Set the topicId.
     * Existing topicId will be replaced.
     *
     * @param topicId the topicId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder topicId(List<String> topicId) {
      this.topicId = topicId;
      return this;
    }

    /**
     * Set the templateId.
     * Existing templateId will be replaced.
     *
     * @param templateId the templateId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder templateId(List<String> templateId) {
      this.templateId = templateId;
      return this;
    }

    /**
     * Set the smtpConfigId.
     * Existing smtpConfigId will be replaced.
     *
     * @param smtpConfigId the smtpConfigId
     * @return the GetMetricsReportsOptions builder
     */
    public Builder smtpConfigId(List<String> smtpConfigId) {
      this.smtpConfigId = smtpConfigId;
      return this;
    }

    /**
     * Set the domain.
     * Existing domain will be replaced.
     *
     * @param domain the domain
     * @return the GetMetricsReportsOptions builder
     */
    public Builder domain(List<String> domain) {
      this.domain = domain;
      return this;
    }

    /**
     * Set the username.
     * Existing username will be replaced.
     *
     * @param username the username
     * @return the GetMetricsReportsOptions builder
     */
    public Builder username(List<String> username) {
      this.username = username;
      return this;
    }

    /**
     * Set the emailTo.
     *
     * @param emailTo the emailTo
     * @return the GetMetricsReportsOptions builder
     */
    public Builder emailTo(String emailTo) {
      this.emailTo = emailTo;
      return this;
    }

    /**
     * Set the emailFrom.
     *
     * @param emailFrom the emailFrom
     * @return the GetMetricsReportsOptions builder
     */
    public Builder emailFrom(String emailFrom) {
      this.emailFrom = emailFrom;
      return this;
    }

    /**
     * Set the subject.
     *
     * @param subject the subject
     * @return the GetMetricsReportsOptions builder
     */
    public Builder subject(String subject) {
      this.subject = subject;
      return this;
    }

    /**
     * Set the status.
     *
     * @param status the status
     * @return the GetMetricsReportsOptions builder
     */
    public Builder status(String status) {
      this.status = status;
      return this;
    }

    /**
     * Set the limit.
     *
     * @param limit the limit
     * @return the GetMetricsReportsOptions builder
     */
    public Builder limit(long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set the offset.
     *
     * @param offset the offset
     * @return the GetMetricsReportsOptions builder
     */
    public Builder offset(long offset) {
      this.offset = offset;
      return this;
    }
  }

  protected GetMetricsReportsOptions() { }

  protected GetMetricsReportsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.instanceId,
      "instanceId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.gte,
      "gte cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.lte,
      "lte cannot be null");
    instanceId = builder.instanceId;
    gte = builder.gte;
    lte = builder.lte;
    destinationType = builder.destinationType;
    destinationId = builder.destinationId;
    subscriptionId = builder.subscriptionId;
    notificationId = builder.notificationId;
    sourceId = builder.sourceId;
    topicId = builder.topicId;
    templateId = builder.templateId;
    smtpConfigId = builder.smtpConfigId;
    domain = builder.domain;
    username = builder.username;
    emailTo = builder.emailTo;
    emailFrom = builder.emailFrom;
    subject = builder.subject;
    status = builder.status;
    limit = builder.limit;
    offset = builder.offset;
  }

  /**
   * New builder.
   *
   * @return a GetMetricsReportsOptions builder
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
   * Gets the gte.
   *
   * GTE (greater than equal), start timestamp in UTC.
   *
   * @return the gte
   */
  public String gte() {
    return gte;
  }

  /**
   * Gets the lte.
   *
   * LTE (less than equal), end timestamp in UTC.
   *
   * @return the lte
   */
  public String lte() {
    return lte;
  }

  /**
   * Gets the destinationType.
   *
   * Destination type for which metrics are requested. Supported values: smtp_custom, smtp_interface. Required when
   * querying metrics for custom email destinations.
   *
   * @return the destinationType
   */
  public String destinationType() {
    return destinationType;
  }

  /**
   * Gets the destinationId.
   *
   * Unique identifiers for Destinations (UUID v4 each). Multiple values allowed.
   *
   * @return the destinationId
   */
  public List<String> destinationId() {
    return destinationId;
  }

  /**
   * Gets the subscriptionId.
   *
   * Unique identifier for Subscription.
   *
   * @return the subscriptionId
   */
  public String subscriptionId() {
    return subscriptionId;
  }

  /**
   * Gets the notificationId.
   *
   * Notification Id.
   *
   * @return the notificationId
   */
  public String notificationId() {
    return notificationId;
  }

  /**
   * Gets the sourceId.
   *
   * Unique identifiers for Sources. Multiple values allowed.
   *
   * @return the sourceId
   */
  public List<String> sourceId() {
    return sourceId;
  }

  /**
   * Gets the topicId.
   *
   * Unique identifiers for Topics (UUID v4 each). Multiple values allowed.
   *
   * @return the topicId
   */
  public List<String> topicId() {
    return topicId;
  }

  /**
   * Gets the templateId.
   *
   * Unique identifiers for Templates (UUID v4 each). Multiple values allowed.
   *
   * @return the templateId
   */
  public List<String> templateId() {
    return templateId;
  }

  /**
   * Gets the smtpConfigId.
   *
   * SMTP configuration ID. Multiple values allowed. Not allowed together with destination_type=smtp_custom.
   *
   * @return the smtpConfigId
   */
  public List<String> smtpConfigId() {
    return smtpConfigId;
  }

  /**
   * Gets the domain.
   *
   * Sending domains. Multiple values allowed.
   *
   * @return the domain
   */
  public List<String> domain() {
    return domain;
  }

  /**
   * Gets the username.
   *
   * SMTP usernames. Multiple values allowed.
   *
   * @return the username
   */
  public List<String> username() {
    return username;
  }

  /**
   * Gets the emailTo.
   *
   * Receiver email id.
   *
   * @return the emailTo
   */
  public String emailTo() {
    return emailTo;
  }

  /**
   * Gets the emailFrom.
   *
   * Sender email address.
   *
   * @return the emailFrom
   */
  public String emailFrom() {
    return emailFrom;
  }

  /**
   * Gets the subject.
   *
   * Email subject.
   *
   * @return the subject
   */
  public String subject() {
    return subject;
  }

  /**
   * Gets the status.
   *
   * Filter by delivery status. If omitted, all statuses are returned.
   *
   * @return the status
   */
  public String status() {
    return status;
  }

  /**
   * Gets the limit.
   *
   * Page limit for paginated results.
   *
   * @return the limit
   */
  public Long limit() {
    return limit;
  }

  /**
   * Gets the offset.
   *
   * offset for paginated results.
   *
   * @return the offset
   */
  public Long offset() {
    return offset;
  }
}

