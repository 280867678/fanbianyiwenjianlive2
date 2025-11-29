package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;
import org.eclipse.jetty.http.C20552k;

/* loaded from: classes2.dex */
class EmailConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static EmailConfigurationTypeJsonMarshaller f7998a;

    EmailConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64106a(EmailConfigurationType emailConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (emailConfigurationType.getSourceArn() != null) {
            String sourceArn = emailConfigurationType.getSourceArn();
            awsJsonWriter.mo61786a("SourceArn");
            awsJsonWriter.mo61781b(sourceArn);
        }
        if (emailConfigurationType.getReplyToEmailAddress() != null) {
            String replyToEmailAddress = emailConfigurationType.getReplyToEmailAddress();
            awsJsonWriter.mo61786a("ReplyToEmailAddress");
            awsJsonWriter.mo61781b(replyToEmailAddress);
        }
        if (emailConfigurationType.getEmailSendingAccount() != null) {
            String emailSendingAccount = emailConfigurationType.getEmailSendingAccount();
            awsJsonWriter.mo61786a("EmailSendingAccount");
            awsJsonWriter.mo61781b(emailSendingAccount);
        }
        if (emailConfigurationType.getFrom() != null) {
            String from = emailConfigurationType.getFrom();
            awsJsonWriter.mo61786a(C20552k.f63454C);
            awsJsonWriter.mo61781b(from);
        }
        if (emailConfigurationType.getConfigurationSet() != null) {
            String configurationSet = emailConfigurationType.getConfigurationSet();
            awsJsonWriter.mo61786a("ConfigurationSet");
            awsJsonWriter.mo61781b(configurationSet);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static EmailConfigurationTypeJsonMarshaller m64107a() {
        if (f7998a == null) {
            f7998a = new EmailConfigurationTypeJsonMarshaller();
        }
        return f7998a;
    }
}
