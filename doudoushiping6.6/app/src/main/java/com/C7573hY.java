package com;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import arm.bb;
import arm.ka;
import arm.t7;
import arm.xa;
import arm.ya;

/* compiled from: ۢۢۢۢۢۖۢۖۖۢۖۖۢۢۢۢۖۢۢۖۢۢۖۖۖۢۢۢۢۢ */
/* renamed from: com.hY */
/* loaded from: classes6.dex */
public class C7573hY implements ya<Uri, ParcelFileDescriptor>, ka.a<ParcelFileDescriptor> {

    /* renamed from: a */
    public final AssetManager f25315a;

    public C7573hY(AssetManager assetManager) {
        this.f25315a = assetManager;
    }

    /* renamed from: a */
    public t7<ParcelFileDescriptor> m44550a(AssetManager assetManager, String str) {
        return new C11430rJ(assetManager, str);
    }

    /* renamed from: a */
    public xa<Uri, ParcelFileDescriptor> m44549a(bb bbVar) {
        return new C7661ia(this.f25315a, this);
    }
}
