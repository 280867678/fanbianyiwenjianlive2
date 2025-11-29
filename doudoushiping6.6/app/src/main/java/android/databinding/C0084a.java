package android.databinding;

import android.databinding.AbstractC0189s;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.databinding.a */
/* loaded from: classes3.dex */
public class C0084a implements AbstractC0189s {
    private transient C0196w mCallbacks;

    @Override // android.databinding.AbstractC0189s
    public void addOnPropertyChangedCallback(@AbstractC0208af AbstractC0189s.AbstractC0190a aVar) {
        synchronized (this) {
            if (this.mCallbacks == null) {
                this.mCallbacks = new C0196w();
            }
        }
        this.mCallbacks.m72304a((C0196w) aVar);
    }

    @Override // android.databinding.AbstractC0189s
    public void removeOnPropertyChangedCallback(@AbstractC0208af AbstractC0189s.AbstractC0190a aVar) {
        synchronized (this) {
            if (this.mCallbacks != null) {
                this.mCallbacks.m72298b((C0196w) aVar);
            }
        }
    }

    public void notifyChange() {
        synchronized (this) {
            if (this.mCallbacks != null) {
                this.mCallbacks.mo72265a(this, 0, null);
            }
        }
    }

    public void notifyPropertyChanged(int i) {
        synchronized (this) {
            if (this.mCallbacks != null) {
                this.mCallbacks.mo72265a(this, i, null);
            }
        }
    }
}
