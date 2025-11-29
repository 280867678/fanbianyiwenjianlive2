package com;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import arm.xa;
import java.io.File;

/* compiled from: ۢۢۢۖۢۖۖۢۖۢۢۖۖۖۢۖۖۢۖۢۖۖۖۖۖۖۢۖۖۢ */
/* renamed from: com.jz */
/* loaded from: classes6.dex */
public final class C7976jz<DataT> implements xa<Uri, DataT> {

    /* renamed from: a */
    public final Context f26062a;

    /* renamed from: b */
    public final xa<File, DataT> f26063b;

    /* renamed from: c */
    public final xa<Uri, DataT> f26064c;

    /* renamed from: d */
    public final Class<DataT> f26065d;

    public C7976jz(Context context, xa<File, DataT> xaVar, xa<Uri, DataT> xaVar2, Class<DataT> cls) {
        this.f26062a = context.getApplicationContext();
        this.f26063b = xaVar;
        this.f26064c = xaVar2;
        this.f26065d = cls;
    }

    /* renamed from: a */
    public C11437rQ m43667a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        return new C11437rQ(new C8045lO(uri), new C7975jy(this.f26062a, this.f26063b, this.f26064c, uri, i, i2, iCVar, this.f26065d));
    }

    /* renamed from: a */
    public boolean m43668a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && C11458rl.m33509a((Uri) obj);
    }
}
