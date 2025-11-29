package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class AdminSetUserSettingsRequestMarshaller implements Marshaller<Request<AdminSetUserSettingsRequest>, AdminSetUserSettingsRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<AdminSetUserSettingsRequest> mo62079a(AdminSetUserSettingsRequest adminSetUserSettingsRequest) {
        if (adminSetUserSettingsRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(adminSetUserSettingsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.AdminSetUserSettings");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (adminSetUserSettingsRequest.getUserPoolId() != null) {
                    String userPoolId = adminSetUserSettingsRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (adminSetUserSettingsRequest.getUsername() != null) {
                    String username = adminSetUserSettingsRequest.getUsername();
                    a.mo61786a("Username");
                    a.mo61781b(username);
                }
                if (adminSetUserSettingsRequest.getMFAOptions() != null) {
                    List<MFAOptionType> mFAOptions = adminSetUserSettingsRequest.getMFAOptions();
                    a.mo61786a("MFAOptions");
                    a.mo61790a();
                    for (MFAOptionType mFAOptionType : mFAOptions) {
                        if (mFAOptionType != null) {
                            MFAOptionTypeJsonMarshaller.m64008a().m64007a(mFAOptionType, a);
                        }
                    }
                    a.mo61782b();
                }
                a.mo61779d();
                a.mo61776g();
                String stringWriter2 = stringWriter.toString();
                byte[] bytes = stringWriter2.getBytes(StringUtils.f9201a);
                defaultRequest.mo66332a(new StringInputStream(stringWriter2));
                defaultRequest.mo66330a("Content-Length", Integer.toString(bytes.length));
                if (!defaultRequest.mo66326b().containsKey("Content-Type")) {
                    defaultRequest.mo66330a("Content-Type", "application/x-amz-json-1.1");
                }
                return defaultRequest;
            } catch (Throwable th) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + th.getMessage(), th);
            }
        } else {
            throw new AmazonClientException("Invalid argument passed to marshall(AdminSetUserSettingsRequest)");
        }
    }
}
