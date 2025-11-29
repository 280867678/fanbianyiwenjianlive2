package com;

import android.content.ContentResolver;
import android.net.Uri;
import arm.bb;
import arm.gb;
import arm.t7;
import arm.xa;
import arm.ya;
import java.io.InputStream;

/* compiled from: ۢۖۢۖۢۖۖۢۢۖۢۢۖۖۢۢۢۢۢۖۖۢۖۖۢۢۖۖۢۖ */
/* renamed from: com.fb */
/* loaded from: classes6.dex */
public class C5128fb implements ya<Uri, InputStream>, gb.c<InputStream> {

    /* renamed from: a */
    public final ContentResolver f15144a;

    public C5128fb(ContentResolver contentResolver) {
        this.f15144a = contentResolver;
    }

    /* renamed from: a */
    public t7<InputStream> m52505a(Uri uri) {
        return new C4535dp(this.f15144a, uri);
    }

    /* renamed from: a */
    public xa<Uri, InputStream> m52504a(bb bbVar) {
        return new C5129fc(this);
    }
}
