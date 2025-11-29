package com.tencent.p352a.p353a.p354a.p355a;

import android.content.Context;
import android.util.Log;
import com.tencent.wxop.stat.common.C13399g;

/* renamed from: com.tencent.a.a.a.a.e */
/* loaded from: classes5.dex */
public final class C12163e extends AbstractC12164f {
    public C12163e(Context context) {
        super(context);
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final void mo31146a(String str) {
        synchronized (this) {
            Log.i("MID", "write mid to Settings.System");
            C13399g.m26267a(this.f41248a).m26265a(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw=="), str);
        }
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final boolean mo31148a() {
        return C12166h.m31138a(this.f41248a, "android.permission.WRITE_SETTINGS");
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: b */
    protected final String mo31145b() {
        String a;
        synchronized (this) {
            Log.i("MID", "read mid from Settings.System");
            a = C13399g.m26267a(this.f41248a).m26266a(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw=="));
        }
        return a;
    }
}
