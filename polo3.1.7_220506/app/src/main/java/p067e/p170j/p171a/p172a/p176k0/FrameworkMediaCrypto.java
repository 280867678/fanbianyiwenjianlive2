package p067e.p170j.p171a.p172a.p176k0;

import android.annotation.TargetApi;
import android.media.MediaCrypto;

@TargetApi(16)
/* renamed from: e.j.a.a.k0.n */
/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {

    /* renamed from: a */
    public final MediaCrypto f13717a;

    /* renamed from: b */
    public final boolean f13718b;

    /* renamed from: a */
    public MediaCrypto m8444a() {
        return this.f13717a;
    }

    /* renamed from: a */
    public boolean m8443a(String str) {
        return !this.f13718b && this.f13717a.requiresSecureDecoderComponent(str);
    }
}
