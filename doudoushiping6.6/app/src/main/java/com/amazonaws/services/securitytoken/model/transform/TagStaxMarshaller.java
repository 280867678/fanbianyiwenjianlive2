package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.Tag;
import com.amazonaws.util.StringUtils;

/* loaded from: classes2.dex */
class TagStaxMarshaller {

    /* renamed from: a */
    private static TagStaxMarshaller f9058a;

    TagStaxMarshaller() {
    }

    /* renamed from: a */
    public void m62094a(Tag tag, Request<?> request, String str) {
        if (tag.getKey() != null) {
            request.mo66324b(str + "Key", StringUtils.m61900a(tag.getKey()));
        }
        if (tag.getValue() != null) {
            request.mo66324b(str + "Value", StringUtils.m61900a(tag.getValue()));
        }
    }

    /* renamed from: a */
    public static TagStaxMarshaller m62095a() {
        if (f9058a == null) {
            f9058a = new TagStaxMarshaller();
        }
        return f9058a;
    }
}
