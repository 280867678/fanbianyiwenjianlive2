package p477jc.glide.signature;

import android.support.annotation.AbstractC0208af;
import java.security.MessageDigest;
import p477jc.glide.load.Key;

/* renamed from: jc.glide.signature.EmptySignature */
/* loaded from: classes.dex */
public final class EmptySignature implements Key {
    private static final EmptySignature EMPTY_KEY = new EmptySignature();

    public String toString() {
        return "EmptySignature";
    }

    @Override // p477jc.glide.load.Key
    public void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest) {
    }

    @AbstractC0208af
    public static EmptySignature obtain() {
        return EMPTY_KEY;
    }

    private EmptySignature() {
    }
}
