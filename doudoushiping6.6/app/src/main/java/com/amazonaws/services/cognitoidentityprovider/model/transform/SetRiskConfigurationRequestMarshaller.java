package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverRiskConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsRiskConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.RiskExceptionConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.SetRiskConfigurationRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public class SetRiskConfigurationRequestMarshaller implements Marshaller<Request<SetRiskConfigurationRequest>, SetRiskConfigurationRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<SetRiskConfigurationRequest> mo62079a(SetRiskConfigurationRequest setRiskConfigurationRequest) {
        if (setRiskConfigurationRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(setRiskConfigurationRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.SetRiskConfiguration");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (setRiskConfigurationRequest.getUserPoolId() != null) {
                    String userPoolId = setRiskConfigurationRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (setRiskConfigurationRequest.getClientId() != null) {
                    String clientId = setRiskConfigurationRequest.getClientId();
                    a.mo61786a("ClientId");
                    a.mo61781b(clientId);
                }
                if (setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration() != null) {
                    CompromisedCredentialsRiskConfigurationType compromisedCredentialsRiskConfiguration = setRiskConfigurationRequest.getCompromisedCredentialsRiskConfiguration();
                    a.mo61786a("CompromisedCredentialsRiskConfiguration");
                    CompromisedCredentialsRiskConfigurationTypeJsonMarshaller.m64198a().m64197a(compromisedCredentialsRiskConfiguration, a);
                }
                if (setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration() != null) {
                    AccountTakeoverRiskConfigurationType accountTakeoverRiskConfiguration = setRiskConfigurationRequest.getAccountTakeoverRiskConfiguration();
                    a.mo61786a("AccountTakeoverRiskConfiguration");
                    AccountTakeoverRiskConfigurationTypeJsonMarshaller.m64317a().m64316a(accountTakeoverRiskConfiguration, a);
                }
                if (setRiskConfigurationRequest.getRiskExceptionConfiguration() != null) {
                    RiskExceptionConfigurationType riskExceptionConfiguration = setRiskConfigurationRequest.getRiskExceptionConfiguration();
                    a.mo61786a("RiskExceptionConfiguration");
                    RiskExceptionConfigurationTypeJsonMarshaller.m63950a().m63949a(riskExceptionConfiguration, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(SetRiskConfigurationRequest)");
        }
    }
}
