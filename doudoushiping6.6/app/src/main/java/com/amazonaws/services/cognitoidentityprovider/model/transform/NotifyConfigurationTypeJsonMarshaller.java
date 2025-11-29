package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.NotifyConfigurationType;
import com.amazonaws.services.cognitoidentityprovider.model.NotifyEmailType;
import com.amazonaws.util.json.AwsJsonWriter;
import org.eclipse.jetty.http.C20552k;

/* loaded from: classes2.dex */
class NotifyConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static NotifyConfigurationTypeJsonMarshaller f8042a;

    NotifyConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63995a(NotifyConfigurationType notifyConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (notifyConfigurationType.getFrom() != null) {
            String from = notifyConfigurationType.getFrom();
            awsJsonWriter.mo61786a(C20552k.f63454C);
            awsJsonWriter.mo61781b(from);
        }
        if (notifyConfigurationType.getReplyTo() != null) {
            String replyTo = notifyConfigurationType.getReplyTo();
            awsJsonWriter.mo61786a("ReplyTo");
            awsJsonWriter.mo61781b(replyTo);
        }
        if (notifyConfigurationType.getSourceArn() != null) {
            String sourceArn = notifyConfigurationType.getSourceArn();
            awsJsonWriter.mo61786a("SourceArn");
            awsJsonWriter.mo61781b(sourceArn);
        }
        if (notifyConfigurationType.getBlockEmail() != null) {
            NotifyEmailType blockEmail = notifyConfigurationType.getBlockEmail();
            awsJsonWriter.mo61786a("BlockEmail");
            NotifyEmailTypeJsonMarshaller.m63992a().m63991a(blockEmail, awsJsonWriter);
        }
        if (notifyConfigurationType.getNoActionEmail() != null) {
            NotifyEmailType noActionEmail = notifyConfigurationType.getNoActionEmail();
            awsJsonWriter.mo61786a("NoActionEmail");
            NotifyEmailTypeJsonMarshaller.m63992a().m63991a(noActionEmail, awsJsonWriter);
        }
        if (notifyConfigurationType.getMfaEmail() != null) {
            NotifyEmailType mfaEmail = notifyConfigurationType.getMfaEmail();
            awsJsonWriter.mo61786a("MfaEmail");
            NotifyEmailTypeJsonMarshaller.m63992a().m63991a(mfaEmail, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static NotifyConfigurationTypeJsonMarshaller m63996a() {
        if (f8042a == null) {
            f8042a = new NotifyConfigurationTypeJsonMarshaller();
        }
        return f8042a;
    }
}
