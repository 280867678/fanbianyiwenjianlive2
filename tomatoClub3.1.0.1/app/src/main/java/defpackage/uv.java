package defpackage;

import defpackage.wv;

/* compiled from: FinitePool.java */
/* renamed from: uv  reason: default package */
/* loaded from: classes2.dex */
class uv<T extends wv<T>> implements vv<T> {
    private final xv<T> a;
    private final int b;
    private final boolean c;
    private T d;
    private int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public uv(xv<T> xvVar, int i) {
        if (i > 0) {
            this.a = xvVar;
            this.b = i;
            this.c = false;
            return;
        }
        throw new IllegalArgumentException("The pool limit must be > 0");
    }

    @Override // defpackage.vv
    public void a(T t) {
        if (!t.a()) {
            if (this.c || this.e < this.b) {
                this.e++;
                t.a(this.d);
                t.a(true);
                this.d = t;
            }
            this.a.b(t);
            return;
        }
        System.out.print("[FinitePool] Element is already in pool: " + t);
    }

    @Override // defpackage.vv
    public T acquire() {
        T t = this.d;
        if (t != null) {
            this.d = (T) t.f();
            this.e--;
        } else {
            t = this.a.newInstance();
        }
        if (t != null) {
            t.a(null);
            t.a(false);
            this.a.a(t);
        }
        return t;
    }
}
