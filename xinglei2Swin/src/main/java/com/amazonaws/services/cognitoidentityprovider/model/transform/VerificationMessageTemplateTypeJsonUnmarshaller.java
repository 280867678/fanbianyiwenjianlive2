package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.VerificationMessageTemplateType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class VerificationMessageTemplateTypeJsonUnmarshaller implements Unmarshaller<VerificationMessageTemplateType, JsonUnmarshallerContext> {
    private static VerificationMessageTemplateTypeJsonUnmarshaller instance;

    VerificationMessageTemplateTypeJsonUnmarshaller() {
    }

    public VerificationMessageTemplateType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            VerificationMessageTemplateType verificationMessageTemplateType = new VerificationMessageTemplateType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("SmsMessage")) {
                    verificationMessageTemplateType.setSmsMessage(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EmailMessage")) {
                    verificationMessageTemplateType.setEmailMessage(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EmailSubject")) {
                    verificationMessageTemplateType.setEmailSubject(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EmailMessageByLink")) {
                    verificationMessageTemplateType.setEmailMessageByLink(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("EmailSubjectByLink")) {
                    verificationMessageTemplateType.setEmailSubjectByLink(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("DefaultEmailOption")) {
                    verificationMessageTemplateType.setDefaultEmailOption(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return verificationMessageTemplateType;
        }
        reader.skipValue();
        return null;
    }

    public static VerificationMessageTemplateTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new VerificationMessageTemplateTypeJsonUnmarshaller();
        }
        return instance;
    }
}
