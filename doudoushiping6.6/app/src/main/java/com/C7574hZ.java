package com;

import android.content.res.AssetManager;
import android.net.Uri;
import arm.bb;
import arm.ka;
import arm.t7;
import arm.xa;
import arm.ya;
import java.io.InputStream;

/* compiled from: ۢۢۖۖۖۖۖۖۖۖۢۢۢۢۢۖۢۢۢۢۖۖۢۢۢۢۖۢۢۖ */
/* renamed from: com.hZ */
/* loaded from: classes6.dex */
public class C7574hZ implements ya<Uri, InputStream>, ka.a<InputStream> {

    /* renamed from: a */
    public final AssetManager f25316a;

    public C7574hZ(AssetManager assetManager) {
        this.f25316a = assetManager;
    }

    /* renamed from: a */
    public t7<InputStream> m44548a(AssetManager assetManager, String str) {
        return new C3937cD(assetManager, str);
    }

    /* renamed from: a */
    public xa<Uri, InputStream> m44547a(bb bbVar) {
        return new C7661ia(this.f25316a, this);
    }
}
