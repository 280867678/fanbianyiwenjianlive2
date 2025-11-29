package com;

import android.content.Context;
import android.net.Uri;
import arm.xa;
import java.io.File;

/* compiled from: ۖۖۖۢۢۖۢۖۢۢۢۖۢۖۢۢۖۢۢۢۖۢۢۖۢۢۢۢۢۖ */
/* renamed from: com.pE */
/* loaded from: classes6.dex */
public final class C11208pE implements xa<Uri, File> {

    /* renamed from: a */
    public final Context f38352a;

    public C11208pE(Context context) {
        this.f38352a = context;
    }

    /* renamed from: a */
    public C11437rQ m34237a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        return new C11437rQ(new C8045lO(uri), new C11207pD(this.f38352a, uri));
    }

    /* renamed from: a */
    public boolean m34238a(Object obj) {
        return C11458rl.m33509a((Uri) obj);
    }
}
