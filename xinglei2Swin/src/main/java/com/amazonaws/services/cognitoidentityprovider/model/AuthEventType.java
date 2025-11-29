package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class AuthEventType implements Serializable {
    private List<ChallengeResponseType> challengeResponses;
    private Date creationDate;
    private EventContextDataType eventContextData;
    private EventFeedbackType eventFeedback;
    private String eventId;
    private String eventResponse;
    private EventRiskType eventRisk;
    private String eventType;

    public String getEventId() {
        return this.eventId;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public AuthEventType withEventId(String str) {
        this.eventId = str;
        return this;
    }

    public String getEventType() {
        return this.eventType;
    }

    public void setEventType(String str) {
        this.eventType = str;
    }

    public AuthEventType withEventType(String str) {
        this.eventType = str;
        return this;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType.toString();
    }

    public AuthEventType withEventType(EventType eventType) {
        this.eventType = eventType.toString();
        return this;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public AuthEventType withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public String getEventResponse() {
        return this.eventResponse;
    }

    public void setEventResponse(String str) {
        this.eventResponse = str;
    }

    public AuthEventType withEventResponse(String str) {
        this.eventResponse = str;
        return this;
    }

    public void setEventResponse(EventResponseType eventResponseType) {
        this.eventResponse = eventResponseType.toString();
    }

    public AuthEventType withEventResponse(EventResponseType eventResponseType) {
        this.eventResponse = eventResponseType.toString();
        return this;
    }

    public EventRiskType getEventRisk() {
        return this.eventRisk;
    }

    public void setEventRisk(EventRiskType eventRiskType) {
        this.eventRisk = eventRiskType;
    }

    public AuthEventType withEventRisk(EventRiskType eventRiskType) {
        this.eventRisk = eventRiskType;
        return this;
    }

    public List<ChallengeResponseType> getChallengeResponses() {
        return this.challengeResponses;
    }

    public void setChallengeResponses(Collection<ChallengeResponseType> collection) {
        if (collection == null) {
            this.challengeResponses = null;
        } else {
            this.challengeResponses = new ArrayList(collection);
        }
    }

    public AuthEventType withChallengeResponses(ChallengeResponseType... challengeResponseTypeArr) {
        if (getChallengeResponses() == null) {
            this.challengeResponses = new ArrayList(challengeResponseTypeArr.length);
        }
        for (Object add : challengeResponseTypeArr) {
            this.challengeResponses.add(add);
        }
        return this;
    }

    public AuthEventType withChallengeResponses(Collection<ChallengeResponseType> collection) {
        setChallengeResponses(collection);
        return this;
    }

    public EventContextDataType getEventContextData() {
        return this.eventContextData;
    }

    public void setEventContextData(EventContextDataType eventContextDataType) {
        this.eventContextData = eventContextDataType;
    }

    public AuthEventType withEventContextData(EventContextDataType eventContextDataType) {
        this.eventContextData = eventContextDataType;
        return this;
    }

    public EventFeedbackType getEventFeedback() {
        return this.eventFeedback;
    }

    public void setEventFeedback(EventFeedbackType eventFeedbackType) {
        this.eventFeedback = eventFeedbackType;
    }

    public AuthEventType withEventFeedback(EventFeedbackType eventFeedbackType) {
        this.eventFeedback = eventFeedbackType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getEventId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventId: ");
            stringBuilder2.append(getEventId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEventType() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventType: ");
            stringBuilder2.append(getEventType());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCreationDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreationDate: ");
            stringBuilder2.append(getCreationDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEventResponse() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventResponse: ");
            stringBuilder2.append(getEventResponse());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEventRisk() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventRisk: ");
            stringBuilder2.append(getEventRisk());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getChallengeResponses() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ChallengeResponses: ");
            stringBuilder2.append(getChallengeResponses());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEventContextData() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventContextData: ");
            stringBuilder2.append(getEventContextData());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getEventFeedback() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("EventFeedback: ");
            stringBuilder2.append(getEventFeedback());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((((getEventId() == null ? 0 : getEventId().hashCode()) + 31) * 31) + (getEventType() == null ? 0 : getEventType().hashCode())) * 31) + (getCreationDate() == null ? 0 : getCreationDate().hashCode())) * 31) + (getEventResponse() == null ? 0 : getEventResponse().hashCode())) * 31) + (getEventRisk() == null ? 0 : getEventRisk().hashCode())) * 31) + (getChallengeResponses() == null ? 0 : getChallengeResponses().hashCode())) * 31) + (getEventContextData() == null ? 0 : getEventContextData().hashCode())) * 31;
        if (getEventFeedback() != null) {
            i = getEventFeedback().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AuthEventType)) {
            return false;
        }
        AuthEventType authEventType = (AuthEventType) obj;
        if (((authEventType.getEventId() == null ? 1 : 0) ^ (getEventId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getEventId() != null && !authEventType.getEventId().equals(getEventId())) {
            return false;
        }
        if (((authEventType.getEventType() == null ? 1 : 0) ^ (getEventType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getEventType() != null && !authEventType.getEventType().equals(getEventType())) {
            return false;
        }
        if (((authEventType.getCreationDate() == null ? 1 : 0) ^ (getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getCreationDate() != null && !authEventType.getCreationDate().equals(getCreationDate())) {
            return false;
        }
        if (((authEventType.getEventResponse() == null ? 1 : 0) ^ (getEventResponse() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getEventResponse() != null && !authEventType.getEventResponse().equals(getEventResponse())) {
            return false;
        }
        if (((authEventType.getEventRisk() == null ? 1 : 0) ^ (getEventRisk() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getEventRisk() != null && !authEventType.getEventRisk().equals(getEventRisk())) {
            return false;
        }
        if (((authEventType.getChallengeResponses() == null ? 1 : 0) ^ (getChallengeResponses() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getChallengeResponses() != null && !authEventType.getChallengeResponses().equals(getChallengeResponses())) {
            return false;
        }
        if (((authEventType.getEventContextData() == null ? 1 : 0) ^ (getEventContextData() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authEventType.getEventContextData() != null && !authEventType.getEventContextData().equals(getEventContextData())) {
            return false;
        }
        if (((authEventType.getEventFeedback() == null ? 1 : 0) ^ (getEventFeedback() == null ? 1 : 0)) != 0) {
            return false;
        }
        return authEventType.getEventFeedback() == null || authEventType.getEventFeedback().equals(getEventFeedback()) != null;
    }
}
