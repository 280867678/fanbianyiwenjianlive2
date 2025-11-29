package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.CloudFunctionConfiguration;
import com.amazonaws.services.p092s3.model.Filter;
import com.amazonaws.services.p092s3.model.LambdaConfiguration;
import com.amazonaws.services.p092s3.model.NotificationConfiguration;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.model.transform.LambdaConfigurationStaxUnmarshaller */
/* loaded from: classes2.dex */
class LambdaConfigurationStaxUnmarshaller implements Unmarshaller<Map.Entry<String, NotificationConfiguration>, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static LambdaConfigurationStaxUnmarshaller f8893a = new LambdaConfigurationStaxUnmarshaller();

    /* renamed from: a */
    public static LambdaConfigurationStaxUnmarshaller m62297a() {
        return f8893a;
    }

    private LambdaConfigurationStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Map.Entry<String, NotificationConfiguration> mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i++;
        }
        ArrayList arrayList = new ArrayList();
        String str = null;
        String str2 = null;
        String str3 = null;
        Filter filter = null;
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return null;
            }
            if (d == 2) {
                if (staxUnmarshallerContext.m62028a("Id", i)) {
                    str = SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext);
                } else if (staxUnmarshallerContext.m62028a("Event", i)) {
                    arrayList.add(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Filter", i)) {
                    filter = FilterStaxUnmarshaller.m62301a().mo62018a(staxUnmarshallerContext);
                } else if (staxUnmarshallerContext.m62028a("CloudFunction", i)) {
                    str2 = SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext);
                } else if (staxUnmarshallerContext.m62028a("InvocationRole", i)) {
                    str3 = SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext);
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return m62295a(str, arrayList, str2, str3, filter);
            }
        }
    }

    /* renamed from: a */
    private Map.Entry<String, NotificationConfiguration> m62295a(String str, List<String> list, String str2, String str3, Filter filter) {
        NotificationConfiguration notificationConfiguration;
        if (str3 == null) {
            notificationConfiguration = new LambdaConfiguration(str2, (String[]) list.toArray(new String[0]));
        } else {
            notificationConfiguration = new CloudFunctionConfiguration(str3, str2, (String[]) list.toArray(new String[0]));
        }
        return new AbstractMap.SimpleEntry(str, notificationConfiguration.withFilter(filter));
    }
}
