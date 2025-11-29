package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.UpdateAuthEventFeedbackResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* loaded from: classes2.dex */
public class UpdateAuthEventFeedbackResultJsonUnmarshaller implements Unmarshaller<UpdateAuthEventFeedbackResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static UpdateAuthEventFeedbackResultJsonUnmarshaller f8092a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public UpdateAuthEventFeedbackResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdateAuthEventFeedbackResult();
    }

    /* renamed from: a */
    public static UpdateAuthEventFeedbackResultJsonUnmarshaller m63883a() {
        if (f8092a == null) {
            f8092a = new UpdateAuthEventFeedbackResultJsonUnmarshaller();
        }
        return f8092a;
    }
}
