package android.support.p014d;

import android.os.IBinder;

/* renamed from: android.support.d.aj */
/* loaded from: classes.dex */
class WindowIdApi14 implements WindowIdImpl {

    /* renamed from: a */
    private final IBinder f678a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowIdApi14(IBinder iBinder) {
        this.f678a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).f678a.equals(this.f678a);
    }

    public int hashCode() {
        return this.f678a.hashCode();
    }
}
