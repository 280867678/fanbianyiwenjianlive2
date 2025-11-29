package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;

/* loaded from: classes2.dex */
public class SetUserSettingsRequestMarshaller implements Marshaller<Request<SetUserSettingsRequest>, SetUserSettingsRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<SetUserSettingsRequest> mo62079a(SetUserSettingsRequest setUserSettingsRequest) {
        if (setUserSettingsRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(setUserSettingsRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.SetUserSettings");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (setUserSettingsRequest.getAccessToken() != null) {
                    String accessToken = setUserSettingsRequest.getAccessToken();
                    a.mo61786a("AccessToken");
                    a.mo61781b(accessToken);
                }
                if (setUserSettingsRequest.getMFAOptions() != null) {
                    List<MFAOptionType> mFAOptions = setUserSettingsRequest.getMFAOptions();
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
            throw new AmazonClientException("Invalid argument passed to marshall(SetUserSettingsRequest)");
        }
    }
}
