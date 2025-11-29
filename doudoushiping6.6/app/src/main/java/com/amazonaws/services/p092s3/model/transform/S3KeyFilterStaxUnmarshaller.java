package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.S3KeyFilter;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* renamed from: com.amazonaws.services.s3.model.transform.S3KeyFilterStaxUnmarshaller */
/* loaded from: classes2.dex */
class S3KeyFilterStaxUnmarshaller implements Unmarshaller<S3KeyFilter, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static S3KeyFilterStaxUnmarshaller f8895a = new S3KeyFilterStaxUnmarshaller();

    /* renamed from: a */
    public static S3KeyFilterStaxUnmarshaller m62283a() {
        return f8895a;
    }

    private S3KeyFilterStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public S3KeyFilter mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i++;
        }
        S3KeyFilter s3KeyFilter = new S3KeyFilter();
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return s3KeyFilter;
            }
            if (d == 2) {
                if (staxUnmarshallerContext.m62028a("FilterRule", i)) {
                    s3KeyFilter.addFilterRule(FilterRuleStaxUnmarshaller.m62303a().mo62018a(staxUnmarshallerContext));
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return s3KeyFilter;
            }
        }
    }
}
