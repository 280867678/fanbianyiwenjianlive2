package androidx.fragment.app;

import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.C0611i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.v */
/* loaded from: classes.dex */
public class C0589v implements AbstractC0610h {

    /* renamed from: a */
    private C0611i f3275a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo3529a(AbstractC0605e.EnumC0606a enumC0606a) {
        this.f3275a.mo3582i(enumC0606a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo3530b() {
        if (this.f3275a == null) {
            this.f3275a = new C0611i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo3531c() {
        return this.f3275a != null;
    }

    @Override // androidx.lifecycle.AbstractC0610h
    public AbstractC0605e getLifecycle() {
        mo3530b();
        return this.f3275a;
    }
}
