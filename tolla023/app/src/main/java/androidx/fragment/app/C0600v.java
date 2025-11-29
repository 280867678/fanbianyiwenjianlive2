package androidx.fragment.app;

import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.C0624i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.v */
/* loaded from: classes.dex */
public class C0600v implements AbstractC0623h {

    /* renamed from: a */
    private C0624i f3276a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25036a(AbstractC0618e.EnumC0619a enumC0619a) {
        this.f3276a.m24989i(enumC0619a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25035b() {
        if (this.f3276a == null) {
            this.f3276a = new C0624i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m25034c() {
        return this.f3276a != null;
    }

    @Override // androidx.lifecycle.AbstractC0623h
    public AbstractC0618e getLifecycle() {
        m25035b();
        return this.f3276a;
    }
}
