package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import com.amazonaws.services.cognitoidentityprovider.model.CodeDeliveryDetailsType;
import com.amazonaws.services.cognitoidentityprovider.model.MFAOptionType;

/* loaded from: classes2.dex */
public class CognitoUserCodeDeliveryDetails {

    /* renamed from: a */
    private final String f7167a;

    /* renamed from: b */
    private final String f7168b;

    /* renamed from: c */
    private final String f7169c;

    /* JADX INFO: Access modifiers changed from: protected */
    public CognitoUserCodeDeliveryDetails(CodeDeliveryDetailsType codeDeliveryDetailsType) {
        if (codeDeliveryDetailsType != null) {
            this.f7167a = codeDeliveryDetailsType.getDestination();
            this.f7168b = codeDeliveryDetailsType.getDeliveryMedium();
            this.f7169c = codeDeliveryDetailsType.getAttributeName();
            return;
        }
        this.f7167a = null;
        this.f7168b = null;
        this.f7169c = null;
    }

    protected CognitoUserCodeDeliveryDetails(MFAOptionType mFAOptionType) {
        if (mFAOptionType != null) {
            this.f7167a = null;
            this.f7168b = mFAOptionType.getDeliveryMedium();
            this.f7169c = mFAOptionType.getAttributeName();
            return;
        }
        this.f7167a = null;
        this.f7168b = null;
        this.f7169c = null;
    }

    public CognitoUserCodeDeliveryDetails(String str, String str2, String str3) {
        this.f7167a = str;
        this.f7168b = str2;
        this.f7169c = str3;
    }

    /* renamed from: a */
    public String m65142a() {
        return this.f7167a;
    }

    /* renamed from: b */
    public String m65141b() {
        return this.f7168b;
    }

    /* renamed from: c */
    public String m65140c() {
        return this.f7169c;
    }
}
