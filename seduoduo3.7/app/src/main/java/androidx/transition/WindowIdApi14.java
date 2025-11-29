package androidx.transition;

import android.os.IBinder;

/* loaded from: classes.dex */
public class WindowIdApi14 implements WindowIdImpl {

    /* renamed from: a */
    public final IBinder f6200a;

    public WindowIdApi14(IBinder iBinder) {
        this.f6200a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).f6200a.equals(this.f6200a);
    }

    public int hashCode() {
        return this.f6200a.hashCode();
    }
}
