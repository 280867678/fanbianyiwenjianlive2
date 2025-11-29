package tencent.p216g6;

import android.net.Uri;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import tencent.p216g6.RtspMessageUtil;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.p */
/* loaded from: classes.dex */
public final class RtspAuthenticationInfo {

    /* renamed from: a */
    public final int f9767a;

    /* renamed from: b */
    public final String f9768b;

    /* renamed from: c */
    public final String f9769c;

    /* renamed from: d */
    public final String f9770d;

    public RtspAuthenticationInfo(int i, String str, String str2, String str3) {
        this.f9767a = i;
        this.f9768b = str;
        this.f9769c = str2;
        this.f9770d = str3;
    }

    /* renamed from: a */
    public String m8468a(RtspMessageUtil.C2138a aVar, Uri uri, int i) {
        int i2 = this.f9767a;
        if (i2 == 1) {
            String str = aVar.f9848a;
            String str2 = aVar.f9849b;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str).length() + 1);
            sb.append(str);
            sb.append(":");
            sb.append(str2);
            return Base64.encodeToString(RtspMessageUtil.m8444a(sb.toString()), 0);
        } else if (i2 == 2) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                String f = RtspMessageUtil.m8439f(i);
                String str3 = aVar.f9848a;
                String str4 = this.f9768b;
                String str5 = aVar.f9849b;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 2 + String.valueOf(str4).length() + String.valueOf(str5).length());
                sb2.append(str3);
                sb2.append(":");
                sb2.append(str4);
                sb2.append(":");
                sb2.append(str5);
                String W = C6958m0.m630W(messageDigest.digest(RtspMessageUtil.m8444a(sb2.toString())));
                String valueOf = String.valueOf(uri);
                StringBuilder sb3 = new StringBuilder(f.length() + 1 + valueOf.length());
                sb3.append(f);
                sb3.append(":");
                sb3.append(valueOf);
                String W2 = C6958m0.m630W(messageDigest.digest(RtspMessageUtil.m8444a(sb3.toString())));
                String str6 = this.f9769c;
                StringBuilder sb4 = new StringBuilder(String.valueOf(W).length() + 2 + String.valueOf(str6).length() + String.valueOf(W2).length());
                sb4.append(W);
                sb4.append(":");
                sb4.append(str6);
                sb4.append(":");
                sb4.append(W2);
                String W3 = C6958m0.m630W(messageDigest.digest(RtspMessageUtil.m8444a(sb4.toString())));
                return this.f9770d.isEmpty() ? C6958m0.m615n("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", aVar.f9848a, this.f9768b, this.f9769c, uri, W3) : C6958m0.m615n("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", aVar.f9848a, this.f9768b, this.f9769c, uri, W3, this.f9770d);
            } catch (NoSuchAlgorithmException e) {
                throw new ParserException(e);
            }
        } else {
            throw new ParserException(new UnsupportedOperationException());
        }
    }
}
