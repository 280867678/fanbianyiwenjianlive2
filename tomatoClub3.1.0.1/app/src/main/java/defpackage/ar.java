package defpackage;

import android.content.Context;

/* compiled from: MemoryValueCache.java */
/* renamed from: ar  reason: default package */
/* loaded from: classes2.dex */
public class ar<T> extends zq<T> {
    private T b;

    public ar() {
        this(null);
    }

    @Override // defpackage.zq
    protected T a(Context context) {
        return this.b;
    }

    public ar(br<T> brVar) {
        super(brVar);
    }

    @Override // defpackage.zq
    protected void a(Context context, T t) {
        this.b = t;
    }
}
