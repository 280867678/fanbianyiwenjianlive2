package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class VerificationMessageTemplateTypeJsonMarshaller {

    /* renamed from: a */
    private static VerificationMessageTemplateTypeJsonMarshaller f8121a;

    VerificationMessageTemplateTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63816a(VerificationMessageTemplateType verificationMessageTemplateType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (verificationMessageTemplateType.getSmsMessage() != null) {
            String smsMessage = verificationMessageTemplateType.getSmsMessage();
            awsJsonWriter.mo61786a("SmsMessage");
            awsJsonWriter.mo61781b(smsMessage);
        }
        if (verificationMessageTemplateType.getEmailMessage() != null) {
            String emailMessage = verificationMessageTemplateType.getEmailMessage();
            awsJsonWriter.mo61786a("EmailMessage");
            awsJsonWriter.mo61781b(emailMessage);
        }
        if (verificationMessageTemplateType.getEmailSubject() != null) {
            String emailSubject = verificationMessageTemplateType.getEmailSubject();
            awsJsonWriter.mo61786a("EmailSubject");
            awsJsonWriter.mo61781b(emailSubject);
        }
        if (verificationMessageTemplateType.getEmailMessageByLink() != null) {
            String emailMessageByLink = verificationMessageTemplateType.getEmailMessageByLink();
            awsJsonWriter.mo61786a("EmailMessageByLink");
            awsJsonWriter.mo61781b(emailMessageByLink);
        }
        if (verificationMessageTemplateType.getEmailSubjectByLink() != null) {
            String emailSubjectByLink = verificationMessageTemplateType.getEmailSubjectByLink();
            awsJsonWriter.mo61786a("EmailSubjectByLink");
            awsJsonWriter.mo61781b(emailSubjectByLink);
        }
        if (verificationMessageTemplateType.getDefaultEmailOption() != null) {
            String defaultEmailOption = verificationMessageTemplateType.getDefaultEmailOption();
            awsJsonWriter.mo61786a("DefaultEmailOption");
            awsJsonWriter.mo61781b(defaultEmailOption);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static VerificationMessageTemplateTypeJsonMarshaller m63817a() {
        if (f8121a == null) {
            f8121a = new VerificationMessageTemplateTypeJsonMarshaller();
        }
        return f8121a;
    }
}
