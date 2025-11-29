package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.EmailConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import org.eclipse.jetty.http.HttpHeaders;

class EmailConfigurationTypeJsonUnmarshaller implements Unmarshaller<EmailConfigurationType, JsonUnmarshallerContext> {
    private static EmailConfigurationTypeJsonUnmarshaller instance;

    EmailConfigurationTypeJsonUnmarshaller() {
    }

    public EmailConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            EmailConfigurationType emailConfigurationType = new EmailConfigurationType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("SourceArn")) {
                    emailConfigurationType.setSourceArn(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ReplyToEmailAddress")) {
                    emailConfigurationType.setReplyToEmailAddress(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EmailSendingAccount")) {
                    emailConfigurationType.setEmailSendingAccount(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals(HttpHeaders.FROM)) {
                    emailConfigurationType.setFrom(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ConfigurationSet")) {
                    emailConfigurationType.setConfigurationSet(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return emailConfigurationType;
        }
        reader.skipValue();
        return null;
    }

    public static EmailConfigurationTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new EmailConfigurationTypeJsonUnmarshaller();
        }
        return instance;
    }
}
