package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.MessageTemplateType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class AdminCreateUserConfigTypeJsonMarshaller {

    /* renamed from: a */
    private static AdminCreateUserConfigTypeJsonMarshaller f7924a;

    AdminCreateUserConfigTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64305a(AdminCreateUserConfigType adminCreateUserConfigType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (adminCreateUserConfigType.getAllowAdminCreateUserOnly() != null) {
            Boolean allowAdminCreateUserOnly = adminCreateUserConfigType.getAllowAdminCreateUserOnly();
            awsJsonWriter.mo61786a("AllowAdminCreateUserOnly");
            awsJsonWriter.mo61783a(allowAdminCreateUserOnly.booleanValue());
        }
        if (adminCreateUserConfigType.getUnusedAccountValidityDays() != null) {
            Integer unusedAccountValidityDays = adminCreateUserConfigType.getUnusedAccountValidityDays();
            awsJsonWriter.mo61786a("UnusedAccountValidityDays");
            awsJsonWriter.mo61787a(unusedAccountValidityDays);
        }
        if (adminCreateUserConfigType.getInviteMessageTemplate() != null) {
            MessageTemplateType inviteMessageTemplate = adminCreateUserConfigType.getInviteMessageTemplate();
            awsJsonWriter.mo61786a("InviteMessageTemplate");
            MessageTemplateTypeJsonMarshaller.m64004a().m64003a(inviteMessageTemplate, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static AdminCreateUserConfigTypeJsonMarshaller m64306a() {
        if (f7924a == null) {
            f7924a = new AdminCreateUserConfigTypeJsonMarshaller();
        }
        return f7924a;
    }
}
