package androidx.transition;

import android.os.IBinder;

/* compiled from: WindowIdApi14.java */
/* loaded from: classes.dex */
class o0 implements q0 {

    /* renamed from: a  reason: collision with root package name */
    private final IBinder f2026a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0(IBinder iBinder) {
        this.f2026a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof o0) && ((o0) obj).f2026a.equals(this.f2026a);
    }

    public int hashCode() {
        return this.f2026a.hashCode();
    }
}
