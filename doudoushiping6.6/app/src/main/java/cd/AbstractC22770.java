package cd;

import android.arch.lifecycle.LiveData;

/* renamed from: cd.̗̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22770 {

    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    public boolean f68904;

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ LiveData f68905;

    /* renamed from: ̗̖̗̗  reason: not valid java name and contains not printable characters */
    public int f68906 = -1;

    /* renamed from: ̗̗̙̙  reason: not valid java name and contains not printable characters */
    public final AbstractC22810<T> f68907;

    /* renamed from: ̖̗ */
    public boolean m69102(AbstractC23050 r1) {
        return false;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public void m73176() {
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public abstract boolean m73177();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC22770(LiveData liveData, AbstractC22810<T> r2) {
        this.f68905 = liveData;
        this.f68907 = r2;
    }

    /* renamed from: ̗ */
    public void m69101(boolean z) {
        if (z != this.f68904) {
            this.f68904 = z;
            int i = 1;
            boolean z2 = this.f68905.mActiveCount == 0;
            LiveData liveData = this.f68905;
            int i2 = liveData.mActiveCount;
            if (!this.f68904) {
                i = -1;
            }
            liveData.mActiveCount = i2 + i;
            if (z2 && this.f68904) {
                this.f68905.onActive();
            }
            if (this.f68905.mActiveCount == 0 && !this.f68904) {
                this.f68905.onInactive();
            }
            if (this.f68904) {
                LiveData.access$400(this.f68905, this);
            }
        }
    }
}
