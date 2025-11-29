package com;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import arm.bb;
import arm.gb;
import arm.t7;
import arm.xa;
import arm.ya;

/* compiled from: ۖۢۖۖۢۢۖۢۢۖۖۖۢۖۖۢۖۢۖۖۖۖۖۢۖۢۖۖۖۖ */
/* renamed from: com.fa */
/* loaded from: classes6.dex */
public class C4685fa implements ya<Uri, ParcelFileDescriptor>, gb.c<ParcelFileDescriptor> {

    /* renamed from: a */
    public final ContentResolver f13644a;

    public C4685fa(ContentResolver contentResolver) {
        this.f13644a = contentResolver;
    }

    /* renamed from: a */
    public t7<ParcelFileDescriptor> m55116a(Uri uri) {
        return new C11489sP(this.f13644a, uri);
    }

    /* renamed from: a */
    public xa<Uri, ParcelFileDescriptor> m55115a(bb bbVar) {
        return new C5129fc(this);
    }
}
