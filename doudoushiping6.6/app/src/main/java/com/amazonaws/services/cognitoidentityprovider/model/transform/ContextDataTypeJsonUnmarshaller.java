package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ContextDataType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
class ContextDataTypeJsonUnmarshaller implements Unmarshaller<ContextDataType, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ContextDataTypeJsonUnmarshaller f7971a;

    ContextDataTypeJsonUnmarshaller() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ContextDataType mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (!a.mo61799e()) {
            a.mo61794j();
            return null;
        }
        ContextDataType contextDataType = new ContextDataType();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("IpAddress")) {
                contextDataType.setIpAddress(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("ServerName")) {
                contextDataType.setServerName(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("ServerPath")) {
                contextDataType.setServerPath(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("HttpHeaders")) {
                contextDataType.setHttpHeaders(new ListUnmarshaller(HttpHeaderJsonUnmarshaller.m64051a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("EncodedData")) {
                contextDataType.setEncodedData(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return contextDataType;
    }

    /* renamed from: a */
    public static ContextDataTypeJsonUnmarshaller m64183a() {
        if (f7971a == null) {
            f7971a = new ContextDataTypeJsonUnmarshaller();
        }
        return f7971a;
    }
}
