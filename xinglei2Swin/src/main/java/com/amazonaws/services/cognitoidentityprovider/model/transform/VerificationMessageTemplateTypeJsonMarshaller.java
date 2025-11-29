package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.util.json.AwsJsonWriter;

class VerificationMessageTemplateTypeJsonMarshaller {
    private static VerificationMessageTemplateTypeJsonMarshaller instance;

    VerificationMessageTemplateTypeJsonMarshaller() {
    }

    public void marshall(VerificationMessageTemplateType verificationMessageTemplateType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (verificationMessageTemplateType.getSmsMessage() != null) {
            String smsMessage = verificationMessageTemplateType.getSmsMessage();
            awsJsonWriter.name("SmsMessage");
            awsJsonWriter.value(smsMessage);
        }
        if (verificationMessageTemplateType.getEmailMessage() != null) {
            smsMessage = verificationMessageTemplateType.getEmailMessage();
            awsJsonWriter.name("EmailMessage");
            awsJsonWriter.value(smsMessage);
        }
        if (verificationMessageTemplateType.getEmailSubject() != null) {
            smsMessage = verificationMessageTemplateType.getEmailSubject();
            awsJsonWriter.name("EmailSubject");
            awsJsonWriter.value(smsMessage);
        }
        if (verificationMessageTemplateType.getEmailMessageByLink() != null) {
            smsMessage = verificationMessageTemplateType.getEmailMessageByLink();
            awsJsonWriter.name("EmailMessageByLink");
            awsJsonWriter.value(smsMessage);
        }
        if (verificationMessageTemplateType.getEmailSubjectByLink() != null) {
            smsMessage = verificationMessageTemplateType.getEmailSubjectByLink();
            awsJsonWriter.name("EmailSubjectByLink");
            awsJsonWriter.value(smsMessage);
        }
        if (verificationMessageTemplateType.getDefaultEmailOption() != null) {
            verificationMessageTemplateType = verificationMessageTemplateType.getDefaultEmailOption();
            awsJsonWriter.name("DefaultEmailOption");
            awsJsonWriter.value(verificationMessageTemplateType);
        }
        awsJsonWriter.endObject();
    }

    public static VerificationMessageTemplateTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new VerificationMessageTemplateTypeJsonMarshaller();
        }
        return instance;
    }
}
