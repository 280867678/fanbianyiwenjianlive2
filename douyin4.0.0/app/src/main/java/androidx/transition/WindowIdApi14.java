package androidx.transition;

import android.os.IBinder;

/* renamed from: androidx.transition.ap */
/* loaded from: classes.dex */
class WindowIdApi14 implements WindowIdImpl {

    /* renamed from: a */
    private final IBinder f8774a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowIdApi14(IBinder iBinder) {
        this.f8774a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).f8774a.equals(this.f8774a);
    }

    public int hashCode() {
        return this.f8774a.hashCode();
    }
}
