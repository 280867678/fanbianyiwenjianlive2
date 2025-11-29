package com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations;

import android.content.Context;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.exceptions.CognitoParameterInvalidException;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.RegisterMfaHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.util.StringUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public class VerifyMfaContinuation implements CognitoIdentityProviderContinuation<Map<String, String>> {

    /* renamed from: a */
    public static final boolean f7262a = true;

    /* renamed from: b */
    public static final boolean f7263b = false;

    /* renamed from: c */
    private final Context f7264c;

    /* renamed from: d */
    private final String f7265d;

    /* renamed from: e */
    private final CognitoUser f7266e;

    /* renamed from: f */
    private final RegisterMfaHandler f7267f;

    /* renamed from: g */
    private final Map<String, String> f7268g;

    /* renamed from: h */
    private final boolean f7269h;

    /* renamed from: i */
    private final String f7270i;

    /* renamed from: j */
    private final boolean f7271j;

    /* renamed from: k */
    private String f7272k;

    /* renamed from: l */
    private String f7273l = CognitoServiceConstants.f7329V;

    public VerifyMfaContinuation(Context context, String str, CognitoUser cognitoUser, RegisterMfaHandler registerMfaHandler, Map<String, String> map, boolean z, String str2, boolean z2) {
        this.f7264c = context;
        this.f7265d = str;
        this.f7266e = cognitoUser;
        this.f7267f = registerMfaHandler;
        this.f7268g = map;
        this.f7269h = z;
        this.f7270i = str2;
        this.f7271j = z2;
    }

    /* renamed from: a */
    public void m65063a(String str, String str2) {
        if (!StringUtils.m61905a((CharSequence) str)) {
            this.f7272k = str;
            if (!StringUtils.m61905a((CharSequence) str2)) {
                this.f7273l = str2;
                return;
            }
            return;
        }
        throw new CognitoParameterInvalidException("verification code is invalid");
    }

    /* renamed from: a */
    public Map<String, String> mo65061c() {
        return this.f7268g;
    }

    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation
    /* renamed from: b */
    public void mo65062b() {
        if (!this.f7271j) {
            this.f7266e.m65214a((String) null, this.f7272k, this.f7273l, this.f7267f);
        } else if (this.f7269h) {
            this.f7266e.m65214a(this.f7270i, this.f7272k, this.f7273l, this.f7267f);
        } else {
            this.f7266e.m65214a((String) null, this.f7272k, this.f7273l, this.f7267f);
        }
    }
}
