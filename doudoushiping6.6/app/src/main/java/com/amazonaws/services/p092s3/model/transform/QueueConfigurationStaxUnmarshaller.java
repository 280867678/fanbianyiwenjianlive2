package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.QueueConfiguration;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;

/* renamed from: com.amazonaws.services.s3.model.transform.QueueConfigurationStaxUnmarshaller */
/* loaded from: classes2.dex */
class QueueConfigurationStaxUnmarshaller extends NotificationConfigurationStaxUnmarshaller<QueueConfiguration> {

    /* renamed from: a */
    private static QueueConfigurationStaxUnmarshaller f8894a = new QueueConfigurationStaxUnmarshaller();

    /* renamed from: b */
    public static QueueConfigurationStaxUnmarshaller m62289b() {
        return f8894a;
    }

    private QueueConfigurationStaxUnmarshaller() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo62280a(QueueConfiguration queueConfiguration, StaxUnmarshallerContext staxUnmarshallerContext, int i) throws Exception {
        if (!staxUnmarshallerContext.m62028a("Queue", i)) {
            return false;
        }
        queueConfiguration.setQueueARN(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public QueueConfiguration mo62281a() {
        return new QueueConfiguration();
    }
}
