package com.amazonaws.services.s3.model;

import com.google.gson.Gson;
import java.util.Set;

@Deprecated
public class BucketNotificationConfiguration$TopicConfiguration extends TopicConfiguration {
    public BucketNotificationConfiguration$TopicConfiguration(String str, String str2) {
        super(str, new String[]{str2});
    }

    public String getTopic() {
        return getTopicARN();
    }

    @Deprecated
    public String getEvent() {
        Set events = getEvents();
        return ((String[]) events.toArray(new String[events.size()]))[0];
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
