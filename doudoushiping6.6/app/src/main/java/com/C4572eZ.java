package com;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import arm.bb;
import arm.gb;
import arm.t7;
import arm.xa;
import arm.ya;

/* compiled from: ۢۢۖۢۖۖۖۢۖۖۢۖۖۖۢۖۢۢۖۢۢۢۢۢۖۢۖۖۢۖ */
/* renamed from: com.eZ */
/* loaded from: classes6.dex */
public final class C4572eZ implements ya<Uri, AssetFileDescriptor>, gb.c<AssetFileDescriptor> {

    /* renamed from: a */
    public final ContentResolver f13291a;

    public C4572eZ(ContentResolver contentResolver) {
        this.f13291a = contentResolver;
    }

    /* renamed from: a */
    public t7<AssetFileDescriptor> m55386a(Uri uri) {
        return new C8500mn(this.f13291a, uri);
    }

    /* renamed from: a */
    public xa<Uri, AssetFileDescriptor> m55385a(bb bbVar) {
        return new C5129fc(this);
    }
}
