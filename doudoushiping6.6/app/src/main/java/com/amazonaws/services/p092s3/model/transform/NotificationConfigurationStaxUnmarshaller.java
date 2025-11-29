package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.NotificationConfiguration;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import java.util.AbstractMap;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.model.transform.NotificationConfigurationStaxUnmarshaller */
/* loaded from: classes2.dex */
abstract class NotificationConfigurationStaxUnmarshaller<T extends NotificationConfiguration> implements Unmarshaller<Map.Entry<String, NotificationConfiguration>, StaxUnmarshallerContext> {
    /* renamed from: a */
    protected abstract T mo62281a();

    /* renamed from: a */
    protected abstract boolean mo62280a(T t, StaxUnmarshallerContext staxUnmarshallerContext, int i) throws Exception;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Map.Entry<String, NotificationConfiguration> mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i++;
        }
        T a = mo62281a();
        String str = null;
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return null;
            }
            if (d == 2) {
                if (!mo62280a(a, staxUnmarshallerContext, i)) {
                    if (staxUnmarshallerContext.m62028a("Id", i)) {
                        str = SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext);
                    } else if (staxUnmarshallerContext.m62028a("Event", i)) {
                        a.addEvent(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                    } else if (staxUnmarshallerContext.m62028a("Filter", i)) {
                        a.setFilter(FilterStaxUnmarshaller.m62301a().mo62018a(staxUnmarshallerContext));
                    }
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return new AbstractMap.SimpleEntry(str, a);
            }
        }
    }
}
