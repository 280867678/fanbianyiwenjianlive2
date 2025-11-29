package com.jg.ids;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes.dex */
final class h implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ g f5466a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(g gVar) {
        this.f5466a = gVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f5466a.a(iBinder);
        } catch (Throwable th) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
