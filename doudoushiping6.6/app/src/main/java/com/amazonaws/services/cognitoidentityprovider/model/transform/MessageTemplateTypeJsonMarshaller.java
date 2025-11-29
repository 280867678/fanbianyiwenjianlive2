package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.MessageTemplateType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class MessageTemplateTypeJsonMarshaller {

    /* renamed from: a */
    private static MessageTemplateTypeJsonMarshaller f8038a;

    MessageTemplateTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64003a(MessageTemplateType messageTemplateType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (messageTemplateType.getSMSMessage() != null) {
            String sMSMessage = messageTemplateType.getSMSMessage();
            awsJsonWriter.mo61786a("SMSMessage");
            awsJsonWriter.mo61781b(sMSMessage);
        }
        if (messageTemplateType.getEmailMessage() != null) {
            String emailMessage = messageTemplateType.getEmailMessage();
            awsJsonWriter.mo61786a("EmailMessage");
            awsJsonWriter.mo61781b(emailMessage);
        }
        if (messageTemplateType.getEmailSubject() != null) {
            String emailSubject = messageTemplateType.getEmailSubject();
            awsJsonWriter.mo61786a("EmailSubject");
            awsJsonWriter.mo61781b(emailSubject);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static MessageTemplateTypeJsonMarshaller m64004a() {
        if (f8038a == null) {
            f8038a = new MessageTemplateTypeJsonMarshaller();
        }
        return f8038a;
    }
}
