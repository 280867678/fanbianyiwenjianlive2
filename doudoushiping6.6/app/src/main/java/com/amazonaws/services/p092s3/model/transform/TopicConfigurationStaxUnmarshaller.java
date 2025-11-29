package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.TopicConfiguration;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;

/* renamed from: com.amazonaws.services.s3.model.transform.TopicConfigurationStaxUnmarshaller */
/* loaded from: classes2.dex */
class TopicConfigurationStaxUnmarshaller extends NotificationConfigurationStaxUnmarshaller<TopicConfiguration> {

    /* renamed from: a */
    private static TopicConfigurationStaxUnmarshaller f8896a = new TopicConfigurationStaxUnmarshaller();

    /* renamed from: b */
    public static TopicConfigurationStaxUnmarshaller m62278b() {
        return f8896a;
    }

    private TopicConfigurationStaxUnmarshaller() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo62280a(TopicConfiguration topicConfiguration, StaxUnmarshallerContext staxUnmarshallerContext, int i) throws Exception {
        if (!staxUnmarshallerContext.m62028a("Topic", i)) {
            return false;
        }
        topicConfiguration.setTopicARN(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public TopicConfiguration mo62281a() {
        return new TopicConfiguration();
    }
}
