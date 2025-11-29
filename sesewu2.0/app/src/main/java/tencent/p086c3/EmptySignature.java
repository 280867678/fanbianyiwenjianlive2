package tencent.p086c3;

import java.security.MessageDigest;
import tencent.p212g2.Key;

/* renamed from: tencent.c3.a */
/* loaded from: classes.dex */
public final class EmptySignature implements Key {

    /* renamed from: b */
    public static final EmptySignature f6495b = new EmptySignature();

    @Override // tencent.p212g2.Key
    /* renamed from: b */
    public void mo3141b(MessageDigest messageDigest) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
