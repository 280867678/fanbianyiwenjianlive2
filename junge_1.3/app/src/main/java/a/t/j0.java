package a.t;

import android.os.IBinder;

/* loaded from: classes.dex */
public class j0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f1436a;

    public j0(IBinder iBinder) {
        this.f1436a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof j0) && ((j0) obj).f1436a.equals(this.f1436a);
    }

    public int hashCode() {
        return this.f1436a.hashCode();
    }
}
