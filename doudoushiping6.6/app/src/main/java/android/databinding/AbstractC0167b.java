package android.databinding;

import android.databinding.AbstractC0189s;

/* renamed from: android.databinding.b */
/* loaded from: classes3.dex */
abstract class AbstractC0167b extends C0084a {
    public AbstractC0167b() {
    }

    public AbstractC0167b(AbstractC0189s... sVarArr) {
        if (!(sVarArr == null || sVarArr.length == 0)) {
            C0168a aVar = new C0168a();
            for (AbstractC0189s sVar : sVarArr) {
                sVar.addOnPropertyChangedCallback(aVar);
            }
        }
    }

    /* renamed from: android.databinding.b$a */
    /* loaded from: classes3.dex */
    class C0168a extends AbstractC0189s.AbstractC0190a {
        C0168a() {
        }

        @Override // android.databinding.AbstractC0189s.AbstractC0190a
        /* renamed from: a */
        public void mo72259a(AbstractC0189s sVar, int i) {
            AbstractC0167b.this.notifyChange();
        }
    }
}
