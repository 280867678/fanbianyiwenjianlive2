package cn.jpush.android.p147g;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import cn.jpush.android.p146f.C1362c;
import cn.jpush.android.p149i.C1386b;
import cn.p065a.p066a.AbstractBinderC0905e;
import cn.p065a.p066a.AbstractC0904d;
import cn.p065a.p066a.C0901a;

/* renamed from: cn.jpush.android.g.d */
/* loaded from: classes.dex */
public final class C1368d extends AbstractC1365a {

    /* renamed from: b */
    private AbstractC0904d f6775b = null;

    @Override // cn.jpush.android.p147g.AbstractC1365a
    /* renamed from: a */
    public final void mo18403a(String str, String str2) {
        if (this.f6775b != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("JPUSH_CONTENT", str2);
                this.f6775b.mo20890a(new C0901a(str, bundle), new BinderC1366b());
            } catch (Throwable th) {
                C1386b.m18309g("ServiceConnection", "send data fail:" + th);
            }
        } else {
            C1386b.m18309g("ServiceConnection", "send data fail, please init first.");
        }
    }

    @Override // cn.jpush.android.p147g.AbstractC1365a
    /* renamed from: a */
    public final boolean mo18405a() {
        if (f6774a.get()) {
            C1386b.m18314b("ServiceConnection", "already connecting.");
            return false;
        }
        f6774a.set(true);
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(C1362c.f6758e, "cn.jpush.android.service.PushManagerService"));
            ServiceConnectionC1369e eVar = new ServiceConnectionC1369e(this, (byte) 0);
            boolean bindService = C1362c.f6754a.bindService(intent, eVar, 1);
            C1386b.m18314b("ServiceConnection", "connect--" + bindService);
            if (!bindService) {
                f6774a.set(false);
            } else {
                this.f6775b = AbstractBinderC0905e.m20892a(eVar.f6776a.take());
            }
            return bindService;
        } catch (Throwable th) {
            C1386b.m18309g("ServiceConnection", "init fail:" + th);
            f6774a.set(false);
            return false;
        }
    }

    @Override // cn.jpush.android.p147g.AbstractC1365a
    /* renamed from: b */
    public final boolean mo18402b() {
        AbstractC0904d dVar = this.f6775b;
        if (dVar == null) {
            return false;
        }
        return dVar.asBinder().isBinderAlive();
    }
}
