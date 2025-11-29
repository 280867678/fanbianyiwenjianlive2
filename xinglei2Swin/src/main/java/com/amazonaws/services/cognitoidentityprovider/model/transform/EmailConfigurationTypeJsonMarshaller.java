package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;
import org.eclipse.jetty.http.HttpHeaders;

class EmailConfigurationTypeJsonMarshaller {
    private static EmailConfigurationTypeJsonMarshaller instance;

    EmailConfigurationTypeJsonMarshaller() {
    }

    public void marshall(EmailConfigurationType emailConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (emailConfigurationType.getSourceArn() != null) {
            String sourceArn = emailConfigurationType.getSourceArn();
            awsJsonWriter.name("SourceArn");
            awsJsonWriter.value(sourceArn);
        }
        if (emailConfigurationType.getReplyToEmailAddress() != null) {
            sourceArn = emailConfigurationType.getReplyToEmailAddress();
            awsJsonWriter.name("ReplyToEmailAddress");
            awsJsonWriter.value(sourceArn);
        }
        if (emailConfigurationType.getEmailSendingAccount() != null) {
            sourceArn = emailConfigurationType.getEmailSendingAccount();
            awsJsonWriter.name("EmailSendingAccount");
            awsJsonWriter.value(sourceArn);
        }
        if (emailConfigurationType.getFrom() != null) {
            sourceArn = emailConfigurationType.getFrom();
            awsJsonWriter.name(HttpHeaders.FROM);
            awsJsonWriter.value(sourceArn);
        }
        if (emailConfigurationType.getConfigurationSet() != null) {
            emailConfigurationType = emailConfigurationType.getConfigurationSet();
            awsJsonWriter.name("ConfigurationSet");
            awsJsonWriter.value(emailConfigurationType);
        }
        awsJsonWriter.endObject();
    }

    public static EmailConfigurationTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new EmailConfigurationTypeJsonMarshaller();
        }
        return instance;
    }
}
