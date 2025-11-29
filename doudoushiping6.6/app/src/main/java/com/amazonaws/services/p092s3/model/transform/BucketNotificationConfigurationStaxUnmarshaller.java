package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.p092s3.model.NotificationConfiguration;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: com.amazonaws.services.s3.model.transform.BucketNotificationConfigurationStaxUnmarshaller */
/* loaded from: classes2.dex */
public class BucketNotificationConfigurationStaxUnmarshaller implements Unmarshaller<BucketNotificationConfiguration, InputStream> {

    /* renamed from: a */
    private static BucketNotificationConfigurationStaxUnmarshaller f8889a = new BucketNotificationConfigurationStaxUnmarshaller();

    /* renamed from: b */
    private static final XmlPullParserFactory f8890b;

    static {
        try {
            f8890b = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new AmazonClientException("Couldn't initialize XmlPullParserFactory", e);
        }
    }

    /* renamed from: a */
    public static BucketNotificationConfigurationStaxUnmarshaller m62305a() {
        return f8889a;
    }

    private BucketNotificationConfigurationStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public BucketNotificationConfiguration mo62018a(InputStream inputStream) throws Exception {
        XmlPullParser newPullParser = f8890b.newPullParser();
        newPullParser.setInput(inputStream, null);
        StaxUnmarshallerContext staxUnmarshallerContext = new StaxUnmarshallerContext(newPullParser, null);
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i++;
        }
        BucketNotificationConfiguration bucketNotificationConfiguration = new BucketNotificationConfiguration();
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return bucketNotificationConfiguration;
            }
            if (d == 2) {
                if (staxUnmarshallerContext.m62028a("TopicConfiguration", i)) {
                    Map.Entry<String, NotificationConfiguration> a = TopicConfigurationStaxUnmarshaller.m62278b().mo62018a(staxUnmarshallerContext);
                    bucketNotificationConfiguration.addConfiguration(a.getKey(), a.getValue());
                } else if (staxUnmarshallerContext.m62028a("QueueConfiguration", i)) {
                    Map.Entry<String, NotificationConfiguration> a2 = QueueConfigurationStaxUnmarshaller.m62289b().mo62018a(staxUnmarshallerContext);
                    bucketNotificationConfiguration.addConfiguration(a2.getKey(), a2.getValue());
                } else if (staxUnmarshallerContext.m62028a("CloudFunctionConfiguration", i)) {
                    Map.Entry<String, NotificationConfiguration> a3 = LambdaConfigurationStaxUnmarshaller.m62297a().mo62018a(staxUnmarshallerContext);
                    bucketNotificationConfiguration.addConfiguration(a3.getKey(), a3.getValue());
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return bucketNotificationConfiguration;
            }
        }
    }
}
