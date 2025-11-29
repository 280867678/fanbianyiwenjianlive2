package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NotifyEmailType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class NotifyEmailTypeJsonMarshaller {

    /* renamed from: a */
    private static NotifyEmailTypeJsonMarshaller f8044a;

    NotifyEmailTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63991a(NotifyEmailType notifyEmailType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (notifyEmailType.getSubject() != null) {
            String subject = notifyEmailType.getSubject();
            awsJsonWriter.mo61786a("Subject");
            awsJsonWriter.mo61781b(subject);
        }
        if (notifyEmailType.getHtmlBody() != null) {
            String htmlBody = notifyEmailType.getHtmlBody();
            awsJsonWriter.mo61786a("HtmlBody");
            awsJsonWriter.mo61781b(htmlBody);
        }
        if (notifyEmailType.getTextBody() != null) {
            String textBody = notifyEmailType.getTextBody();
            awsJsonWriter.mo61786a("TextBody");
            awsJsonWriter.mo61781b(textBody);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static NotifyEmailTypeJsonMarshaller m63992a() {
        if (f8044a == null) {
            f8044a = new NotifyEmailTypeJsonMarshaller();
        }
        return f8044a;
    }
}
