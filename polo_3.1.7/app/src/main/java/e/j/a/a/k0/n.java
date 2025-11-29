package e.j.a.a.k0;

import android.annotation.TargetApi;
import android.media.MediaCrypto;

/* compiled from: FrameworkMediaCrypto.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class n implements l {

    /* renamed from: a  reason: collision with root package name */
    public final MediaCrypto f9130a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f9131b;

    public MediaCrypto a() {
        return this.f9130a;
    }

    public boolean a(String str) {
        return !this.f9131b && this.f9130a.requiresSecureDecoderComponent(str);
    }
}
