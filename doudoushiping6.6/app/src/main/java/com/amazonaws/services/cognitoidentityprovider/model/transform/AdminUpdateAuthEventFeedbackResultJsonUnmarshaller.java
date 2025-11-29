package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateAuthEventFeedbackResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class AdminUpdateAuthEventFeedbackResultJsonUnmarshaller implements Unmarshaller<AdminUpdateAuthEventFeedbackResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminUpdateAuthEventFeedbackResultJsonUnmarshaller f7943a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminUpdateAuthEventFeedbackResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new AdminUpdateAuthEventFeedbackResult();
    }

    /* renamed from: a */
    public static AdminUpdateAuthEventFeedbackResultJsonUnmarshaller m64247a() {
        if (f7943a == null) {
            f7943a = new AdminUpdateAuthEventFeedbackResultJsonUnmarshaller();
        }
        return f7943a;
    }
}
