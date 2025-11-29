package defpackage;

import android.content.Context;
import com.one.tomato.mvp.base.view.a;

/* compiled from: MvpBasePresenter.kt */
/* renamed from: qi  reason: default package */
/* loaded from: classes.dex */
public abstract class qi<V extends a> {
    private V a;

    public final void a(V v) {
        this.a = v;
    }

    public final void b() {
        V v = this.a;
        if (v != null) {
            v.dismissDialog();
        }
    }

    public final Context c() {
        V v = this.a;
        if (v != null) {
            return v.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final V d() {
        return this.a;
    }

    public abstract void e();

    public final void f() {
        V v = this.a;
        if (v != null) {
            v.a();
        }
    }

    public final void a() {
        if (this.a != null) {
            this.a = null;
        }
    }
}
