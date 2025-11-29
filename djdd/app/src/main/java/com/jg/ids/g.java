package com.jg.ids;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class g extends f {

    /* renamed from: b  reason: collision with root package name */
    private ServiceConnection f5458b = new h(this);

    protected abstract Intent a();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(IBinder iBinder);

    public g(Context context) {
        super(context);
        if (c() && d(context)) {
            try {
                this.f5453a.bindService(a(), this.f5458b, 1);
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b() {
        try {
            this.f5453a.unbindService(this.f5458b);
        } catch (Throwable th) {
        }
    }
}
