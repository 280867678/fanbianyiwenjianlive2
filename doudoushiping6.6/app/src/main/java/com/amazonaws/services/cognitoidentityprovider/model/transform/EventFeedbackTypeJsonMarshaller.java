package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EventFeedbackType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* loaded from: classes2.dex */
class EventFeedbackTypeJsonMarshaller {

    /* renamed from: a */
    private static EventFeedbackTypeJsonMarshaller f8002a;

    EventFeedbackTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64098a(EventFeedbackType eventFeedbackType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (eventFeedbackType.getFeedbackValue() != null) {
            String feedbackValue = eventFeedbackType.getFeedbackValue();
            awsJsonWriter.mo61786a("FeedbackValue");
            awsJsonWriter.mo61781b(feedbackValue);
        }
        if (eventFeedbackType.getProvider() != null) {
            String provider = eventFeedbackType.getProvider();
            awsJsonWriter.mo61786a("Provider");
            awsJsonWriter.mo61781b(provider);
        }
        if (eventFeedbackType.getFeedbackDate() != null) {
            Date feedbackDate = eventFeedbackType.getFeedbackDate();
            awsJsonWriter.mo61786a("FeedbackDate");
            awsJsonWriter.mo61784a(feedbackDate);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static EventFeedbackTypeJsonMarshaller m64099a() {
        if (f8002a == null) {
            f8002a = new EventFeedbackTypeJsonMarshaller();
        }
        return f8002a;
    }
}
