package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentityprovider.model.AccountRecoverySettingType;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.LambdaConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.SmsConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolAddOnsType;
import com.amazonaws.services.cognitoidentityprovider.model.UserPoolPolicyType;
import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class UpdateUserPoolRequestMarshaller implements Marshaller<Request<UpdateUserPoolRequest>, UpdateUserPoolRequest> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Request<UpdateUserPoolRequest> mo62079a(UpdateUserPoolRequest updateUserPoolRequest) {
        if (updateUserPoolRequest != null) {
            DefaultRequest defaultRequest = new DefaultRequest(updateUserPoolRequest, "AmazonCognitoIdentityProvider");
            defaultRequest.mo66330a("X-Amz-Target", "AWSCognitoIdentityProviderService.UpdateUserPool");
            defaultRequest.mo66334a(HttpMethodName.POST);
            defaultRequest.mo66331a("/");
            try {
                StringWriter stringWriter = new StringWriter();
                AwsJsonWriter a = JsonUtils.m61772a(stringWriter);
                a.mo61780c();
                if (updateUserPoolRequest.getUserPoolId() != null) {
                    String userPoolId = updateUserPoolRequest.getUserPoolId();
                    a.mo61786a("UserPoolId");
                    a.mo61781b(userPoolId);
                }
                if (updateUserPoolRequest.getPolicies() != null) {
                    UserPoolPolicyType policies = updateUserPoolRequest.getPolicies();
                    a.mo61786a("Policies");
                    UserPoolPolicyTypeJsonMarshaller.m63833a().m63832a(policies, a);
                }
                if (updateUserPoolRequest.getLambdaConfig() != null) {
                    LambdaConfigType lambdaConfig = updateUserPoolRequest.getLambdaConfig();
                    a.mo61786a("LambdaConfig");
                    LambdaConfigTypeJsonMarshaller.m64042a().m64041a(lambdaConfig, a);
                }
                if (updateUserPoolRequest.getAutoVerifiedAttributes() != null) {
                    List<String> autoVerifiedAttributes = updateUserPoolRequest.getAutoVerifiedAttributes();
                    a.mo61786a("AutoVerifiedAttributes");
                    a.mo61790a();
                    for (String str : autoVerifiedAttributes) {
                        if (str != null) {
                            a.mo61781b(str);
                        }
                    }
                    a.mo61782b();
                }
                if (updateUserPoolRequest.getSmsVerificationMessage() != null) {
                    String smsVerificationMessage = updateUserPoolRequest.getSmsVerificationMessage();
                    a.mo61786a("SmsVerificationMessage");
                    a.mo61781b(smsVerificationMessage);
                }
                if (updateUserPoolRequest.getEmailVerificationMessage() != null) {
                    String emailVerificationMessage = updateUserPoolRequest.getEmailVerificationMessage();
                    a.mo61786a("EmailVerificationMessage");
                    a.mo61781b(emailVerificationMessage);
                }
                if (updateUserPoolRequest.getEmailVerificationSubject() != null) {
                    String emailVerificationSubject = updateUserPoolRequest.getEmailVerificationSubject();
                    a.mo61786a("EmailVerificationSubject");
                    a.mo61781b(emailVerificationSubject);
                }
                if (updateUserPoolRequest.getVerificationMessageTemplate() != null) {
                    VerificationMessageTemplateType verificationMessageTemplate = updateUserPoolRequest.getVerificationMessageTemplate();
                    a.mo61786a("VerificationMessageTemplate");
                    VerificationMessageTemplateTypeJsonMarshaller.m63817a().m63816a(verificationMessageTemplate, a);
                }
                if (updateUserPoolRequest.getSmsAuthenticationMessage() != null) {
                    String smsAuthenticationMessage = updateUserPoolRequest.getSmsAuthenticationMessage();
                    a.mo61786a("SmsAuthenticationMessage");
                    a.mo61781b(smsAuthenticationMessage);
                }
                if (updateUserPoolRequest.getMfaConfiguration() != null) {
                    String mfaConfiguration = updateUserPoolRequest.getMfaConfiguration();
                    a.mo61786a("MfaConfiguration");
                    a.mo61781b(mfaConfiguration);
                }
                if (updateUserPoolRequest.getDeviceConfiguration() != null) {
                    DeviceConfigurationType deviceConfiguration = updateUserPoolRequest.getDeviceConfiguration();
                    a.mo61786a("DeviceConfiguration");
                    DeviceConfigurationTypeJsonMarshaller.m64123a().m64122a(deviceConfiguration, a);
                }
                if (updateUserPoolRequest.getEmailConfiguration() != null) {
                    EmailConfigurationType emailConfiguration = updateUserPoolRequest.getEmailConfiguration();
                    a.mo61786a("EmailConfiguration");
                    EmailConfigurationTypeJsonMarshaller.m64107a().m64106a(emailConfiguration, a);
                }
                if (updateUserPoolRequest.getSmsConfiguration() != null) {
                    SmsConfigurationType smsConfiguration = updateUserPoolRequest.getSmsConfiguration();
                    a.mo61786a("SmsConfiguration");
                    SmsConfigurationTypeJsonMarshaller.m63920a().m63919a(smsConfiguration, a);
                }
                if (updateUserPoolRequest.getUserPoolTags() != null) {
                    Map<String, String> userPoolTags = updateUserPoolRequest.getUserPoolTags();
                    a.mo61786a("UserPoolTags");
                    a.mo61780c();
                    for (Map.Entry<String, String> entry : userPoolTags.entrySet()) {
                        String value = entry.getValue();
                        if (value != null) {
                            a.mo61786a(entry.getKey());
                            a.mo61781b(value);
                        }
                    }
                    a.mo61779d();
                }
                if (updateUserPoolRequest.getAdminCreateUserConfig() != null) {
                    AdminCreateUserConfigType adminCreateUserConfig = updateUserPoolRequest.getAdminCreateUserConfig();
                    a.mo61786a("AdminCreateUserConfig");
                    AdminCreateUserConfigTypeJsonMarshaller.m64306a().m64305a(adminCreateUserConfig, a);
                }
                if (updateUserPoolRequest.getUserPoolAddOns() != null) {
                    UserPoolAddOnsType userPoolAddOns = updateUserPoolRequest.getUserPoolAddOns();
                    a.mo61786a("UserPoolAddOns");
                    UserPoolAddOnsTypeJsonMarshaller.m63849a().m63848a(userPoolAddOns, a);
                }
                if (updateUserPoolRequest.getAccountRecoverySetting() != null) {
                    AccountRecoverySettingType accountRecoverySetting = updateUserPoolRequest.getAccountRecoverySetting();
                    a.mo61786a("AccountRecoverySetting");
                    AccountRecoverySettingTypeJsonMarshaller.m64329a().m64328a(accountRecoverySetting, a);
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
            throw new AmazonClientException("Invalid argument passed to marshall(UpdateUserPoolRequest)");
        }
    }
}
