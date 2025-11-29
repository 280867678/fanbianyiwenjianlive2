package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspMessageUtil;
import com.google.android.exoplayer2.util.Util;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public final class RtspAuthenticationInfo {

    /* renamed from: a */
    public final int f17715a;

    /* renamed from: b */
    public final String f17716b;

    /* renamed from: c */
    public final String f17717c;

    /* renamed from: d */
    public final String f17718d;

    public RtspAuthenticationInfo(int i, String str, String str2, String str3) {
        this.f17715a = i;
        this.f17716b = str;
        this.f17717c = str2;
        this.f17718d = str3;
    }

    /* renamed from: a */
    public String m27280a(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i) throws ParserException {
        int i2 = this.f17715a;
        if (i2 == 1) {
            return m27281a(rtspAuthUserInfo);
        }
        if (i2 == 2) {
            return m27279b(rtspAuthUserInfo, uri, i);
        }
        throw new ParserException(new UnsupportedOperationException());
    }

    /* renamed from: b */
    public final String m27279b(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i) throws ParserException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String a = RtspMessageUtil.m27123a(i);
            String str = rtspAuthUserInfo.f17810a;
            String str2 = this.f17716b;
            String str3 = rtspAuthUserInfo.f17811b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length() + String.valueOf(str3).length());
            sb.append(str);
            sb.append(":");
            sb.append(str2);
            sb.append(":");
            sb.append(str3);
            String b = Util.m25290b(messageDigest.digest(RtspMessageUtil.m27120a(sb.toString())));
            String valueOf = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(a).length() + 1 + String.valueOf(valueOf).length());
            sb2.append(a);
            sb2.append(":");
            sb2.append(valueOf);
            String b2 = Util.m25290b(messageDigest.digest(RtspMessageUtil.m27120a(sb2.toString())));
            String str4 = this.f17717c;
            StringBuilder sb3 = new StringBuilder(String.valueOf(b).length() + 2 + String.valueOf(str4).length() + String.valueOf(b2).length());
            sb3.append(b);
            sb3.append(":");
            sb3.append(str4);
            sb3.append(":");
            sb3.append(b2);
            String b3 = Util.m25290b(messageDigest.digest(RtspMessageUtil.m27120a(sb3.toString())));
            return this.f17718d.isEmpty() ? Util.m25329a("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", rtspAuthUserInfo.f17810a, this.f17716b, this.f17717c, uri, b3) : Util.m25329a("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", rtspAuthUserInfo.f17810a, this.f17716b, this.f17717c, uri, b3, this.f17718d);
        } catch (NoSuchAlgorithmException e) {
            throw new ParserException(e);
        }
    }

    /* renamed from: a */
    public final String m27281a(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo) {
        String str = rtspAuthUserInfo.f17810a;
        String str2 = rtspAuthUserInfo.f17811b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return Base64.encodeToString(RtspMessageUtil.m27120a(sb.toString()), 0);
    }
}
