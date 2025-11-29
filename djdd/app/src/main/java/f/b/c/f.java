package f.b.c;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import f.b.c.e;

/* compiled from: AsyncServiceBinder.java */
/* loaded from: classes.dex */
final class f implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ a f11466a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(a aVar) {
        this.f11466a = aVar;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T extends android.os.IInterface, android.os.IInterface] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Class<?>[] declaredClasses;
        synchronized (this.f11466a.f11438e) {
            try {
                if (TextUtils.isEmpty(this.f11466a.f11437d)) {
                    this.f11466a.f11437d = this.f11466a.f11435b.getSimpleName();
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.AsyncServiceBinder", "[onServiceConnected] Service connected called. interfaceName =" + this.f11466a.f11437d);
                }
                for (Class<?> cls : this.f11466a.f11435b.getDeclaredClasses()) {
                    if (cls.getSimpleName().equals("Stub")) {
                        this.f11466a.f11434a = (IInterface) cls.getDeclaredMethod("asInterface", IBinder.class).invoke(cls, iBinder);
                    }
                }
            } catch (Exception unused) {
                this.f11466a.f11439f = true;
                if (e.a(e.a.WarnEnable)) {
                    e.e("mtopsdk.AsyncServiceBinder", "[onServiceConnected] Service bind failed. mBindFailed=" + this.f11466a.f11439f + ",interfaceName=" + this.f11466a.f11437d);
                }
            }
            if (this.f11466a.f11434a != 0) {
                this.f11466a.f11439f = false;
                this.f11466a.a();
            }
            this.f11466a.f11440g = false;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f11466a.f11438e) {
            try {
                if (e.a(e.a.WarnEnable)) {
                    if (TextUtils.isEmpty(this.f11466a.f11437d)) {
                        this.f11466a.f11437d = this.f11466a.f11435b.getSimpleName();
                    }
                    e.e("mtopsdk.AsyncServiceBinder", "[onServiceDisconnected] Service disconnected called,interfaceName=" + this.f11466a.f11437d);
                }
            } catch (Exception unused) {
            }
            this.f11466a.f11434a = null;
            this.f11466a.f11440g = false;
        }
    }
}
