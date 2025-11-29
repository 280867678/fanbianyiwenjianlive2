package com;

import android.content.Context;
import android.net.Uri;
import arm.bb;
import arm.xa;
import arm.ya;
import java.io.File;

/* compiled from: ۖۖۢۢۖۢۢۖۢۖۖۖۢۖۖۢۢۢۢۖۖۖۖۢۖۢۢۢۖۖ */
/* renamed from: com.jv */
/* loaded from: classes6.dex */
public abstract class AbstractC7972jv<DataT> implements ya<Uri, DataT> {

    /* renamed from: a */
    public final Context f26049a;

    /* renamed from: b */
    public final Class<DataT> f26050b;

    public AbstractC7972jv(Context context, Class<DataT> cls) {
        this.f26049a = context;
        this.f26050b = cls;
    }

    /* renamed from: a */
    public final xa<Uri, DataT> m43675a(bb bbVar) {
        return new C7976jz(this.f26049a, bbVar.m67808a(File.class, this.f26050b), bbVar.m67808a(Uri.class, this.f26050b), this.f26050b);
    }
}
