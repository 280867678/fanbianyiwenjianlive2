package androidx.transition;

import android.os.IBinder;

/* renamed from: androidx.transition.ap */
/* loaded from: classes.dex */
class WindowIdApi14 implements WindowIdImpl {

    /* renamed from: a */
    private final IBinder f7388a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowIdApi14(IBinder iBinder) {
        this.f7388a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).f7388a.equals(this.f7388a);
    }

    public int hashCode() {
        return this.f7388a.hashCode();
    }
}
