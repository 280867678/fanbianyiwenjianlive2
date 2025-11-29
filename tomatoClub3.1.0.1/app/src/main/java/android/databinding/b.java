package android.databinding;

import android.databinding.f;

/* compiled from: BaseObservableField.java */
/* loaded from: classes.dex */
abstract class b extends android.databinding.a {

    /* compiled from: BaseObservableField.java */
    /* loaded from: classes.dex */
    class a extends f.a {
        a() {
        }

        @Override // android.databinding.f.a
        public void a(f fVar, int i) {
            b.this.notifyChange();
        }
    }

    public b() {
    }

    public b(f... fVarArr) {
        if (!(fVarArr == null || fVarArr.length == 0)) {
            a aVar = new a();
            for (f fVar : fVarArr) {
                fVar.addOnPropertyChangedCallback(aVar);
            }
        }
    }
}
