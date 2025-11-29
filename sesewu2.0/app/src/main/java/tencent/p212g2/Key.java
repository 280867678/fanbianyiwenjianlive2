package tencent.p212g2;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* renamed from: tencent.g2.m */
/* loaded from: classes.dex */
public interface Key {

    /* renamed from: a */
    public static final Charset f9601a = Charset.forName("UTF-8");

    /* renamed from: b */
    void mo3141b(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
