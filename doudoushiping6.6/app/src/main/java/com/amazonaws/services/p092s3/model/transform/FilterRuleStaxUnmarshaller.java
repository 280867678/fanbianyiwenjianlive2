package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.model.FilterRule;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* renamed from: com.amazonaws.services.s3.model.transform.FilterRuleStaxUnmarshaller */
/* loaded from: classes2.dex */
class FilterRuleStaxUnmarshaller implements Unmarshaller<FilterRule, StaxUnmarshallerContext> {

    /* renamed from: a */
    private static FilterRuleStaxUnmarshaller f8891a = new FilterRuleStaxUnmarshaller();

    /* renamed from: a */
    public static FilterRuleStaxUnmarshaller m62303a() {
        return f8891a;
    }

    private FilterRuleStaxUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public FilterRule mo62018a(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        int b = staxUnmarshallerContext.m62026b();
        int i = b + 1;
        if (staxUnmarshallerContext.m62024c()) {
            i += 2;
        }
        FilterRule filterRule = new FilterRule();
        while (true) {
            int d = staxUnmarshallerContext.m62023d();
            if (d == 1) {
                return filterRule;
            }
            if (d == 2) {
                if (staxUnmarshallerContext.m62028a("Name", i)) {
                    filterRule.setName(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                } else if (staxUnmarshallerContext.m62028a("Value", i)) {
                    filterRule.setValue(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.m62035a().mo62018a(staxUnmarshallerContext));
                }
            } else if (d == 3 && staxUnmarshallerContext.m62026b() < b) {
                return filterRule;
            }
        }
    }
}
