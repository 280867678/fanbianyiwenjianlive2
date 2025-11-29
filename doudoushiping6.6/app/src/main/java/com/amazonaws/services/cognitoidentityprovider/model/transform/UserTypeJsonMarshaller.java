package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;
import com.amazonaws.services.cognitoidentityprovider.model.UserType;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
class UserTypeJsonMarshaller {

    /* renamed from: a */
    private static UserTypeJsonMarshaller f8117a;

    UserTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m63824a(UserType userType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (userType.getUsername() != null) {
            String username = userType.getUsername();
            awsJsonWriter.mo61786a("Username");
            awsJsonWriter.mo61781b(username);
        }
        if (userType.getAttributes() != null) {
            List<AttributeType> attributes = userType.getAttributes();
            awsJsonWriter.mo61786a("Attributes");
            awsJsonWriter.mo61790a();
            for (AttributeType attributeType : attributes) {
                if (attributeType != null) {
                    AttributeTypeJsonMarshaller.m64225a().m64224a(attributeType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        if (userType.getUserCreateDate() != null) {
            Date userCreateDate = userType.getUserCreateDate();
            awsJsonWriter.mo61786a("UserCreateDate");
            awsJsonWriter.mo61784a(userCreateDate);
        }
        if (userType.getUserLastModifiedDate() != null) {
            Date userLastModifiedDate = userType.getUserLastModifiedDate();
            awsJsonWriter.mo61786a("UserLastModifiedDate");
            awsJsonWriter.mo61784a(userLastModifiedDate);
        }
        if (userType.getEnabled() != null) {
            Boolean enabled = userType.getEnabled();
            awsJsonWriter.mo61786a("Enabled");
            awsJsonWriter.mo61783a(enabled.booleanValue());
        }
        if (userType.getUserStatus() != null) {
            String userStatus = userType.getUserStatus();
            awsJsonWriter.mo61786a("UserStatus");
            awsJsonWriter.mo61781b(userStatus);
        }
        if (userType.getMFAOptions() != null) {
            List<MFAOptionType> mFAOptions = userType.getMFAOptions();
            awsJsonWriter.mo61786a("MFAOptions");
            awsJsonWriter.mo61790a();
            for (MFAOptionType mFAOptionType : mFAOptions) {
                if (mFAOptionType != null) {
                    MFAOptionTypeJsonMarshaller.m64008a().m64007a(mFAOptionType, awsJsonWriter);
                }
            }
            awsJsonWriter.mo61782b();
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static UserTypeJsonMarshaller m63825a() {
        if (f8117a == null) {
            f8117a = new UserTypeJsonMarshaller();
        }
        return f8117a;
    }
}
