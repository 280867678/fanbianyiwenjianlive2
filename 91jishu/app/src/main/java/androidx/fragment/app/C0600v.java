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
    public void m24001a(AbstractC0618e.EnumC0619a enumC0619a) {
        this.f3276a.m23954i(enumC0619a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24000b() {
        if (this.f3276a == null) {
            this.f3276a = new C0624i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m23999c() {
        return this.f3276a != null;
    }

    @Override // androidx.lifecycle.AbstractC0623h
    public AbstractC0618e getLifecycle() {
        m24000b();
        return this.f3276a;
    }
}
