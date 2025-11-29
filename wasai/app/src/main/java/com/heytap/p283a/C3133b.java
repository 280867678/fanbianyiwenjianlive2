package com.heytap.p283a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.heytap.msp.push.p288a.AbstractC3150a;
import com.heytap.msp.push.p289b.C3153b;
import com.heytap.p283a.p285b.AbstractC3139d;
import com.heytap.p283a.p285b.C3136a;
import com.heytap.p283a.p285b.C3137b;
import com.heytap.p283a.p286c.AbstractC3144c;
import com.heytap.p283a.p286c.C3140a;
import com.heytap.p283a.p286c.C3142b;
import com.heytap.p283a.p287d.C3147c;
import com.heytap.p283a.p287d.C3149e;
import com.p259c.p260a.AbstractC2909a;
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.heytap.a.b */
/* loaded from: classes.dex */
public class C3133b {

    /* renamed from: a */
    private static final int[] f15163a = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};

    /* renamed from: b */
    private static final int[] f15164b = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};

    /* renamed from: c */
    private static int f15165c = 0;

    /* renamed from: d */
    private static String f15166d;

    /* renamed from: e */
    private static boolean f15167e;

    /* renamed from: f */
    private final Object f15168f;

    /* renamed from: g */
    private Context f15169g;

    /* renamed from: h */
    private List<AbstractC3144c> f15170h;

    /* renamed from: i */
    private List<AbstractC3139d> f15171i;

    /* renamed from: j */
    private String f15172j;

    /* renamed from: k */
    private AbstractC3150a f15173k;

    /* renamed from: com.heytap.a.b$1 */
    /* loaded from: classes.dex */
    class ServiceConnectionC31341 implements ServiceConnection {

        /* renamed from: a */
        final /* synthetic */ Intent f15174a;

        /* renamed from: b */
        final /* synthetic */ C3133b f15175b;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Bundle bundle = new Bundle();
            bundle.putAll(this.f15174a.getExtras());
            try {
                AbstractC2909a.AbstractBinderC2910a.m10405a(iBinder).mo10404a(bundle);
            } catch (Exception e) {
                C3147c.m9592a("bindMcsService exception:" + e);
            }
            this.f15175b.f15169g.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.heytap.a.b$a */
    /* loaded from: classes.dex */
    private static class C3135a {

        /* renamed from: a */
        private static final C3133b f15176a = new C3133b(null);
    }

    private C3133b() {
        this.f15168f = new Object();
        this.f15170h = new ArrayList();
        this.f15171i = new ArrayList();
        this.f15172j = null;
        synchronized (C3133b.class) {
            if (f15165c <= 0) {
                f15165c++;
            } else {
                throw new RuntimeException("PushService can't create again!");
            }
        }
        m9615a(new C3137b());
        m9615a(new C3136a());
        m9613a(new C3142b());
        m9613a(new C3140a());
    }

    /* synthetic */ C3133b(ServiceConnectionC31341 r1) {
        this();
    }

    /* renamed from: a */
    public static C3133b m9617a() {
        return C3135a.f15176a;
    }

    /* renamed from: a */
    private String m9616a(Context context) {
        boolean z;
        boolean z2;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.mcs.action.RECEIVE_SDK_MESSAGE"), 8192);
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        for (ResolveInfo resolveInfo : queryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            try {
                z = false;
                z2 = (context.getPackageManager().getApplicationInfo(str, 0).flags & 1) == 1;
                if (context.getPackageManager().getPackageUid(str, 0) == context.getPackageManager().getPackageUid("android", 0)) {
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z2 || z) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: a */
    private synchronized void m9615a(AbstractC3139d dVar) {
        if (dVar != null) {
            this.f15171i.add(dVar);
        }
    }

    /* renamed from: a */
    private synchronized void m9613a(AbstractC3144c cVar) {
        if (cVar != null) {
            this.f15170h.add(cVar);
        }
    }

    /* renamed from: a */
    public void m9612a(C3153b bVar, String str, int i) {
        try {
            Intent intent = new Intent();
            intent.setAction(m9609c());
            intent.setPackage(m9610b());
            intent.putExtra("type", NTLMConstants.DEFAULT_FLAGS);
            intent.putExtra("taskID", bVar.m9581a());
            intent.putExtra("appPackage", bVar.m9578b());
            intent.putExtra("messageID", bVar.m9576c());
            intent.putExtra("messageType", i);
            intent.putExtra("eventID", str);
            this.f15169g.startService(intent);
        } catch (Exception e) {
            C3147c.m9591b("statisticMessage--Exception" + e.getMessage());
        }
    }

    /* renamed from: a */
    public void m9611a(String str) {
        this.f15172j = str;
    }

    /* renamed from: b */
    public String m9610b() {
        boolean z;
        if (f15166d == null) {
            String a = m9616a(this.f15169g);
            if (a == null) {
                f15166d = C3149e.m9587a(f15163a);
                z = false;
            } else {
                f15166d = a;
                z = true;
            }
            f15167e = z;
        }
        return f15166d;
    }

    /* renamed from: c */
    public String m9609c() {
        if (f15166d == null) {
            m9616a(this.f15169g);
        }
        return f15167e ? "com.mcs.action.RECEIVE_SDK_MESSAGE" : C3149e.m9587a(f15164b);
    }

    /* renamed from: d */
    public List<AbstractC3139d> m9608d() {
        return this.f15171i;
    }

    /* renamed from: e */
    public List<AbstractC3144c> m9607e() {
        return this.f15170h;
    }

    /* renamed from: f */
    public AbstractC3150a m9606f() {
        return this.f15173k;
    }
}
