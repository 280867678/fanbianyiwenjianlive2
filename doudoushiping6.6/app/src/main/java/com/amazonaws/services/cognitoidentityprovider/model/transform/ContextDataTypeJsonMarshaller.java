package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ContextDataType;
import com.amazonaws.services.cognitoidentityprovider.model.HttpHeader;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* loaded from: classes2.dex */
class ContextDataTypeJsonMarshaller {

    /* renamed from: a */
    private static ContextDataTypeJsonMarshaller f7970a;

    ContextDataTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64184a(ContextDataType contextDataType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (contextDataType.getIpAddress() != null) {
            String ipAddress = contextDataType.getIpAddress();
            awsJsonWriter.mo61786a("IpAddress");
            awsJsonWriter.mo61781b(ipAddress);
        }
        if (contextDataType.getServerName() != null) {
            String serverName = contextDataType.getServerName();
            awsJsonWriter.mo61786a("ServerName");
            awsJsonWriter.mo61781b(serverName);
        }
        if (contextDataType.getServerPath() != null) {
            String serverPath = contextDataType.getServerPath();
            awsJsonWriter.mo61786a("ServerPath");
            awsJsonWriter.mo61781b(serverPath);
        }
        if (contextDataType.getHttpHeaders() != null) {
            List<HttpHeader> httpHeaders = contextDataType.getHttpHeaders();
            awsJsonWriter.mo61786a("HttpHeaders");
            awsJsonWriter.mo61790a();
            for (HttpHeader httpHeader : httpHeaders) {
                if (httpHeader != null) {
                    HttpHeaderJsonMarshaller.m64053a().m64052a(httpHeader, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (contextDataType.getEncodedData() != null) {
            String encodedData = contextDataType.getEncodedData();
            awsJsonWriter.mo61786a("EncodedData");
            awsJsonWriter.mo61781b(encodedData);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ContextDataTypeJsonMarshaller m64185a() {
        if (f7970a == null) {
            f7970a = new ContextDataTypeJsonMarshaller();
        }
        return f7970a;
    }
}
