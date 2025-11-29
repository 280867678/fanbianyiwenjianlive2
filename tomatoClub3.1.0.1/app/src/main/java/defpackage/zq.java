package defpackage;

import android.content.Context;

/* compiled from: AbstractValueCache.java */
/* renamed from: zq  reason: default package */
/* loaded from: classes2.dex */
public abstract class zq<T> implements br<T> {
    private final br<T> a;

    public zq(br<T> brVar) {
        this.a = brVar;
    }

    private void b(Context context, T t) {
        if (t != null) {
            a(context, (Context) t);
            return;
        }
        throw new NullPointerException();
    }

    protected abstract T a(Context context);

    @Override // defpackage.br
    public final synchronized T a(Context context, cr<T> crVar) throws Exception {
        T a;
        a = a(context);
        if (a == null) {
            a = this.a != null ? this.a.a(context, crVar) : crVar.a(context);
            b(context, a);
        }
        return a;
    }

    protected abstract void a(Context context, T t);
}
