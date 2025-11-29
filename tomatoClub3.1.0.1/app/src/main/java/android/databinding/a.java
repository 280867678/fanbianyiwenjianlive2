package android.databinding;

import android.databinding.f;
import android.support.annotation.NonNull;

/* compiled from: BaseObservable.java */
/* loaded from: classes.dex */
public class a implements f {
    private transient i a;

    @Override // android.databinding.f
    public void addOnPropertyChangedCallback(@NonNull f.a aVar) {
        synchronized (this) {
            if (this.a == null) {
                this.a = new i();
            }
        }
        this.a.a((i) aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            if (this.a != null) {
                this.a.a(this, 0, null);
            }
        }
    }

    public void notifyPropertyChanged(int i) {
        synchronized (this) {
            if (this.a != null) {
                this.a.a(this, i, null);
            }
        }
    }

    public void removeOnPropertyChangedCallback(@NonNull f.a aVar) {
        synchronized (this) {
            if (this.a != null) {
                this.a.b((i) aVar);
            }
        }
    }
}
