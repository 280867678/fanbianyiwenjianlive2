package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.Filter;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* renamed from: com.amazonaws.services.s3.model.transform.FilterStaxUnmarshaller */
/* loaded from: classes2.dex */
class FilterStaxUnmarshaller implements Unmarshaller<Filter, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static FilterStaxUnmarshaller f8892a = new FilterStaxUnmarshaller();

    /* renamed from: a */
    public static FilterStaxUnmarshaller m62301a() {
        return f8892a;
    }

    private FilterStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Filter mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i++;
        }
        Filter filter = new Filter();
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return filter;
            }
            if (d == 2) {
                if (staxUnmarshallerContext.m62028a("S3Key", i)) {
                    filter.withS3KeyFilter(S3KeyFilterStaxUnmarshaller.m62283a().mo62018a(staxUnmarshallerContext));
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return filter;
            }
        }
    }
}
