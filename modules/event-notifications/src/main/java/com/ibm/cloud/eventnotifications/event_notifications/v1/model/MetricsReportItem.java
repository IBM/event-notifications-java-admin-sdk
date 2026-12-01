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
 * Deliverability report record, one per notification and recipient.
 */
public class MetricsReportItem extends GenericModel {

  /**
   * Delivery status of an email metric.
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

  /**
   * Notification type.
   */
  public interface NotificationType {
    /** smtp_custom. */
    String SMTP_CUSTOM = "smtp_custom";
    /** smtp_interface. */
    String SMTP_INTERFACE = "smtp_interface";
  }

  protected Date timestamp;
  protected String status;
  @SerializedName("notification_type")
  protected String notificationType;
  @SerializedName("subscription_id")
  protected String subscriptionId;
  @SerializedName("notification_id")
  protected String notificationId;
  @SerializedName("destination_id")
  protected String destinationId;
  @SerializedName("topic_id")
  protected String topicId;
  @SerializedName("source_id")
  protected String sourceId;
  @SerializedName("template_id")
  protected String templateId;
  @SerializedName("email_address")
  protected String emailAddress;
  @SerializedName("email_from")
  protected String emailFrom;
  @SerializedName("sender_name")
  protected String senderName;
  protected String subject;
  @SerializedName("error_message")
  protected String errorMessage;
  @SerializedName("ip_address")
  protected String ipAddress;
  protected String domain;
  protected String username;
  @SerializedName("smtp_config_id")
  protected String smtpConfigId;
  protected Date sent;
  protected Date delivered;
  protected Date opened;
  protected Date bounced;
  protected Date deferred;
  protected List<MetricsReportClick> clicks;

  protected MetricsReportItem() { }

  /**
   * Gets the timestamp.
   *
   * Time of the latest event.
   *
   * @return the timestamp
   */
  public Date getTimestamp() {
    return timestamp;
  }

  /**
   * Gets the status.
   *
   * Delivery status of an email metric.
   *
   * @return the status
   */
  public String getStatus() {
    return status;
  }

  /**
   * Gets the notificationType.
   *
   * Notification type.
   *
   * @return the notificationType
   */
  public String getNotificationType() {
    return notificationType;
  }

  /**
   * Gets the subscriptionId.
   *
   * Subscription ID.
   *
   * @return the subscriptionId
   */
  public String getSubscriptionId() {
    return subscriptionId;
  }

  /**
   * Gets the notificationId.
   *
   * Notification ID.
   *
   * @return the notificationId
   */
  public String getNotificationId() {
    return notificationId;
  }

  /**
   * Gets the destinationId.
   *
   * Destination ID.
   *
   * @return the destinationId
   */
  public String getDestinationId() {
    return destinationId;
  }

  /**
   * Gets the topicId.
   *
   * Topic ID.
   *
   * @return the topicId
   */
  public String getTopicId() {
    return topicId;
  }

  /**
   * Gets the sourceId.
   *
   * Source ID.
   *
   * @return the sourceId
   */
  public String getSourceId() {
    return sourceId;
  }

  /**
   * Gets the templateId.
   *
   * Template ID.
   *
   * @return the templateId
   */
  public String getTemplateId() {
    return templateId;
  }

  /**
   * Gets the emailAddress.
   *
   * Recipient email.
   *
   * @return the emailAddress
   */
  public String getEmailAddress() {
    return emailAddress;
  }

  /**
   * Gets the emailFrom.
   *
   * Sender email address.
   *
   * @return the emailFrom
   */
  public String getEmailFrom() {
    return emailFrom;
  }

  /**
   * Gets the senderName.
   *
   * Sender display name.
   *
   * @return the senderName
   */
  public String getSenderName() {
    return senderName;
  }

  /**
   * Gets the subject.
   *
   * Email subject.
   *
   * @return the subject
   */
  public String getSubject() {
    return subject;
  }

  /**
   * Gets the errorMessage.
   *
   * Bounce or deferral reason, empty if none.
   *
   * @return the errorMessage
   */
  public String getErrorMessage() {
    return errorMessage;
  }

  /**
   * Gets the ipAddress.
   *
   * Sending IP.
   *
   * @return the ipAddress
   */
  public String getIpAddress() {
    return ipAddress;
  }

  /**
   * Gets the domain.
   *
   * Sending domain.
   *
   * @return the domain
   */
  public String getDomain() {
    return domain;
  }

  /**
   * Gets the username.
   *
   * SMTP username.
   *
   * @return the username
   */
  public String getUsername() {
    return username;
  }

  /**
   * Gets the smtpConfigId.
   *
   * SMTP configuration ID.
   *
   * @return the smtpConfigId
   */
  public String getSmtpConfigId() {
    return smtpConfigId;
  }

  /**
   * Gets the sent.
   *
   * Submitted timestamp.
   *
   * @return the sent
   */
  public Date getSent() {
    return sent;
  }

  /**
   * Gets the delivered.
   *
   * Delivered timestamp.
   *
   * @return the delivered
   */
  public Date getDelivered() {
    return delivered;
  }

  /**
   * Gets the opened.
   *
   * Opened timestamp.
   *
   * @return the opened
   */
  public Date getOpened() {
    return opened;
  }

  /**
   * Gets the bounced.
   *
   * Bounced timestamp.
   *
   * @return the bounced
   */
  public Date getBounced() {
    return bounced;
  }

  /**
   * Gets the deferred.
   *
   * Deferred timestamp.
   *
   * @return the deferred
   */
  public Date getDeferred() {
    return deferred;
  }

  /**
   * Gets the clicks.
   *
   * Link clicks.
   *
   * @return the clicks
   */
  public List<MetricsReportClick> getClicks() {
    return clicks;
  }
}

