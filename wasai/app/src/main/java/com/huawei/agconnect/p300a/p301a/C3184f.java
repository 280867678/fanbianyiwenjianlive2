package com.huawei.agconnect.p300a.p301a;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.huawei.agconnect.a.a.f */
/* loaded from: classes.dex */
class C3184f implements AbstractC3180b {

    /* renamed from: a */
    private final Context f15253a;

    /* renamed from: b */
    private final String f15254b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3184f(Context context, String str) {
        this.f15253a = context;
        this.f15254b = str;
    }

    /* renamed from: a */
    private static String m9467a(String str) {
        try {
            return "agc_" + C3181c.m9474a(m9466a(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            return "";
        } catch (NoSuchAlgorithmException unused2) {
            return "";
        }
    }

    /* renamed from: a */
    private static byte[] m9466a(byte[] bArr) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("SHA-256").digest(bArr);
    }

    @Override // com.huawei.agconnect.p300a.p301a.AbstractC3180b
    /* renamed from: a */
    public String mo9464a(String str, String str2) {
        int identifier;
        String a = m9467a(str);
        if (TextUtils.isEmpty(a) || (identifier = this.f15253a.getResources().getIdentifier(a, "string", this.f15254b)) == 0) {
            return str2;
        }
        try {
            return this.f15253a.getResources().getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return str2;
        }
    }
}
