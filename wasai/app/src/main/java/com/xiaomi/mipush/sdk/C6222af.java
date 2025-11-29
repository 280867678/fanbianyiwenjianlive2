package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.C6346bl;
import com.xiaomi.push.C6395cy;
import com.xiaomi.push.C6452el;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6571if;
import com.xiaomi.push.C6577il;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6545hg;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.AbstractC6681az;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6669at;
import com.xiaomi.push.service.C6687bc;
import com.xiaomi.push.service.C6717d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.af */
/* loaded from: classes2.dex */
public class C6222af {

    /* renamed from: b */
    private static C6222af f23817b = null;

    /* renamed from: f */
    private static boolean f23818f = false;

    /* renamed from: g */
    private static final ArrayList<C6223a> f23819g = new ArrayList<>();

    /* renamed from: a */
    private boolean f23820a;

    /* renamed from: c */
    private Context f23821c;

    /* renamed from: e */
    private Messenger f23823e;

    /* renamed from: h */
    private Handler f23824h;

    /* renamed from: i */
    private List<Message> f23825i = new ArrayList();

    /* renamed from: j */
    private boolean f23826j = false;

    /* renamed from: k */
    private Intent f23827k = null;

    /* renamed from: l */
    private Integer f23828l = null;

    /* renamed from: d */
    private String f23822d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.af$a */
    /* loaded from: classes2.dex */
    public static class C6223a<T extends AbstractC6582iq<T, ?>> {

        /* renamed from: a */
        T f23829a;

        /* renamed from: b */
        EnumC6544hf f23830b;

        /* renamed from: c */
        boolean f23831c;

        C6223a() {
        }
    }

    private C6222af(Context context) {
        this.f23820a = false;
        this.f23824h = null;
        this.f23821c = context.getApplicationContext();
        this.f23820a = m2985i();
        f23818f = m2976r();
        this.f23824h = new HandlerC6224ag(this, Looper.getMainLooper());
        if (C6613l.m933a(context)) {
            C6717d.m551a(new C6225ah(this));
        }
        Intent k = m2983k();
        if (k != null) {
            m2999b(k);
        }
    }

    /* renamed from: a */
    public static synchronized C6222af m3023a(Context context) {
        C6222af afVar;
        synchronized (C6222af.class) {
            if (f23817b == null) {
                f23817b = new C6222af(context);
            }
            afVar = f23817b;
        }
        return afVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3005a(String str, EnumC6229al alVar, boolean z, HashMap<String, String> hashMap) {
        C6570ie ieVar;
        String str2;
        if (C6232ao.m2965a(this.f23821c).m2959b() && C6337bg.m2563b(this.f23821c)) {
            C6570ie ieVar2 = new C6570ie();
            ieVar2.m1263a(true);
            Intent j = m2984j();
            if (TextUtils.isEmpty(str)) {
                str = C6669at.m663a();
                ieVar2.m1267a(str);
                ieVar = z ? new C6570ie(str, true) : null;
                synchronized (C6290x.class) {
                    C6290x.m2723a(this.f23821c).m2720a(str);
                }
            } else {
                ieVar2.m1267a(str);
                ieVar = z ? new C6570ie(str, true) : null;
            }
            switch (C6228ak.f23836a[alVar.ordinal()]) {
                case 1:
                    ieVar2.m1254c(EnumC6554hp.DisablePushMessage.f25135a);
                    ieVar.m1254c(EnumC6554hp.DisablePushMessage.f25135a);
                    if (hashMap != null) {
                        ieVar2.m1264a(hashMap);
                        ieVar.m1264a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    j.setAction(str2);
                    break;
                case 2:
                    ieVar2.m1254c(EnumC6554hp.EnablePushMessage.f25135a);
                    ieVar.m1254c(EnumC6554hp.EnablePushMessage.f25135a);
                    if (hashMap != null) {
                        ieVar2.m1264a(hashMap);
                        ieVar.m1264a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    j.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    ieVar2.m1254c(EnumC6554hp.ThirdPartyRegUpdate.f25135a);
                    if (hashMap != null) {
                        ieVar2.m1264a(hashMap);
                        break;
                    }
                    break;
            }
            AbstractC6188c.m3161f("type:" + alVar + ", " + str);
            ieVar2.m1258b(C6232ao.m2965a(this.f23821c).m2956c());
            ieVar2.m1251d(this.f23821c.getPackageName());
            m3011a((C6222af) ieVar2, EnumC6544hf.Notification, false, (C6557hs) null);
            if (z) {
                ieVar.m1258b(C6232ao.m2965a(this.f23821c).m2956c());
                ieVar.m1251d(this.f23821c.getPackageName());
                byte[] a = C6581ip.m1017a(C6292z.m2713a(this.f23821c, ieVar, EnumC6544hf.Notification, false, this.f23821c.getPackageName(), C6232ao.m2965a(this.f23821c).m2956c()));
                if (a != null) {
                    C6395cy.m2311a(this.f23821c.getPackageName(), this.f23821c, ieVar, EnumC6544hf.Notification, a.length);
                    j.putExtra("mipush_payload", a);
                    j.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    j.putExtra("mipush_app_id", C6232ao.m2965a(this.f23821c).m2956c());
                    j.putExtra("mipush_app_token", C6232ao.m2965a(this.f23821c).m2955d());
                    m2995c(j);
                }
            }
            Message obtain = Message.obtain();
            obtain.what = 19;
            int ordinal = alVar.ordinal();
            obtain.obj = str;
            obtain.arg1 = ordinal;
            this.f23824h.sendMessageDelayed(obtain, 5000L);
        }
    }

    /* renamed from: b */
    private void m2999b(Intent intent) {
        try {
            if (C6613l.m935a() || Build.VERSION.SDK_INT < 26) {
                this.f23821c.startService(intent);
            } else {
                m2992d(intent);
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }

    /* renamed from: c */
    private synchronized void m2996c(int i) {
        this.f23821c.getSharedPreferences("mipush_extra", 0).edit().putInt("service_boot_mode", i).commit();
    }

    /* renamed from: c */
    private void m2995c(Intent intent) {
        int a = C6665aq.m676a(this.f23821c).m679a(EnumC6549hk.ServiceBootMode.m1596a(), EnumC6545hg.START.m1641a());
        int h = m2986h();
        boolean z = a == EnumC6545hg.BIND.m1641a() && f23818f;
        int a2 = (z ? EnumC6545hg.BIND : EnumC6545hg.START).m1641a();
        if (a2 != h) {
            m3000b(a2);
        }
        if (z) {
            m2992d(intent);
        } else {
            m2999b(intent);
        }
    }

    /* renamed from: d */
    private synchronized void m2992d(Intent intent) {
        if (this.f23826j) {
            Message e = m2989e(intent);
            if (this.f23825i.size() >= 50) {
                this.f23825i.remove(0);
            }
            this.f23825i.add(e);
            return;
        }
        if (this.f23823e == null) {
            Context context = this.f23821c;
            ServiceConnectionC6227aj ajVar = new ServiceConnectionC6227aj(this);
            Context context2 = this.f23821c;
            context.bindService(intent, ajVar, 1);
            this.f23826j = true;
            this.f23825i.clear();
            this.f23825i.add(m2989e(intent));
        } else {
            try {
                this.f23823e.send(m2989e(intent));
            } catch (RemoteException unused) {
                this.f23823e = null;
                this.f23826j = false;
            }
        }
    }

    /* renamed from: e */
    private Message m2989e(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }

    /* renamed from: h */
    private synchronized int m2986h() {
        return this.f23821c.getSharedPreferences("mipush_extra", 0).getInt("service_boot_mode", -1);
    }

    /* renamed from: i */
    private boolean m2985i() {
        try {
            PackageInfo packageInfo = this.f23821c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: j */
    private Intent m2984j() {
        return (!m2997c() || "com.xiaomi.xmsf".equals(this.f23821c.getPackageName())) ? m2980n() : m2981m();
    }

    /* renamed from: k */
    private Intent m2983k() {
        if (!"com.xiaomi.xmsf".equals(this.f23821c.getPackageName())) {
            return m2982l();
        }
        AbstractC6188c.m3165c("pushChannel xmsf create own channel");
        return m2980n();
    }

    /* renamed from: l */
    private Intent m2982l() {
        if (m2997c()) {
            AbstractC6188c.m3165c("pushChannel app start miui china channel");
            return m2981m();
        }
        AbstractC6188c.m3165c("pushChannel app start  own channel");
        return m2980n();
    }

    /* renamed from: m */
    private Intent m2981m() {
        Intent intent = new Intent();
        String packageName = this.f23821c.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m2979o());
        intent.putExtra("mipush_app_package", packageName);
        m2978p();
        return intent;
    }

    /* renamed from: n */
    private Intent m2980n() {
        Intent intent = new Intent();
        String packageName = this.f23821c.getPackageName();
        m2977q();
        intent.setComponent(new ComponentName(this.f23821c, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* renamed from: o */
    private String m2979o() {
        try {
            return this.f23821c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* renamed from: p */
    private void m2978p() {
        try {
            PackageManager packageManager = this.f23821c.getPackageManager();
            ComponentName componentName = new ComponentName(this.f23821c, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    private void m2977q() {
        try {
            PackageManager packageManager = this.f23821c.getPackageManager();
            ComponentName componentName = new ComponentName(this.f23821c, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) != 1) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: r */
    private boolean m2976r() {
        if (m2997c()) {
            try {
                return this.f23821c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: s */
    private boolean m2975s() {
        String packageName = this.f23821c.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f23821c.getApplicationInfo().flags & 1) != 0;
    }

    /* renamed from: a */
    public void m3026a() {
        m2999b(m2984j());
    }

    /* renamed from: a */
    public void m3025a(int i) {
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        j.putExtra(AbstractC6681az.f25926A, this.f23821c.getPackageName());
        j.putExtra(AbstractC6681az.f25927B, i);
        m2995c(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3024a(int i, String str) {
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.thirdparty");
        j.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        j.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        m2999b(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3022a(Intent intent) {
        intent.fillIn(m2984j(), 24);
        m2995c(intent);
    }

    /* renamed from: a */
    public final void m3016a(C6548hj hjVar) {
        Intent j = m2984j();
        byte[] a = C6581ip.m1017a(hjVar);
        if (a == null) {
            AbstractC6188c.m3173a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        j.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        j.putExtra("mipush_payload", a);
        m2999b(j);
    }

    /* renamed from: a */
    public final void m3015a(C6571if ifVar, boolean z) {
        C6452el.m2038a(this.f23821c.getApplicationContext()).m2032a(this.f23821c.getPackageName(), "E100003", ifVar.m1236a(), BaseConstants.ERR_PARSE_RESPONSE_FAILED, null);
        this.f23827k = null;
        C6232ao.m2965a(this.f23821c).f23847a = ifVar.m1236a();
        Intent j = m2984j();
        byte[] a = C6581ip.m1017a(C6292z.m2714a(this.f23821c, ifVar, EnumC6544hf.Registration));
        if (a == null) {
            AbstractC6188c.m3173a("register fail, because msgBytes is null.");
            return;
        }
        j.setAction("com.xiaomi.mipush.REGISTER_APP");
        j.putExtra("mipush_app_id", C6232ao.m2965a(this.f23821c).m2956c());
        j.putExtra("mipush_payload", a);
        j.putExtra("mipush_session", this.f23822d);
        j.putExtra("mipush_env_chanage", z);
        j.putExtra("mipush_env_type", C6232ao.m2965a(this.f23821c).m2946m());
        if (!C6337bg.m2563b(this.f23821c) || !m2987g()) {
            this.f23827k = j;
        } else {
            m2995c(j);
        }
    }

    /* renamed from: a */
    public final void m3014a(C6577il ilVar) {
        byte[] a = C6581ip.m1017a(C6292z.m2714a(this.f23821c, ilVar, EnumC6544hf.UnRegistration));
        if (a == null) {
            AbstractC6188c.m3173a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        j.putExtra("mipush_app_id", C6232ao.m2965a(this.f23821c).m2956c());
        j.putExtra("mipush_payload", a);
        m2995c(j);
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3013a(T t, EnumC6544hf hfVar, C6557hs hsVar) {
        m3011a((C6222af) t, hfVar, !hfVar.equals(EnumC6544hf.Registration), hsVar);
    }

    /* renamed from: a */
    public <T extends AbstractC6582iq<T, ?>> void m3012a(T t, EnumC6544hf hfVar, boolean z) {
        C6223a aVar = new C6223a();
        aVar.f23829a = t;
        aVar.f23830b = hfVar;
        aVar.f23831c = z;
        synchronized (f23819g) {
            f23819g.add(aVar);
            if (f23819g.size() > 10) {
                f23819g.remove(0);
            }
        }
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3011a(T t, EnumC6544hf hfVar, boolean z, C6557hs hsVar) {
        m3009a(t, hfVar, z, true, hsVar, true);
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3010a(T t, EnumC6544hf hfVar, boolean z, C6557hs hsVar, boolean z2) {
        m3009a(t, hfVar, z, true, hsVar, z2);
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3009a(T t, EnumC6544hf hfVar, boolean z, boolean z2, C6557hs hsVar, boolean z3) {
        m3008a(t, hfVar, z, z2, hsVar, z3, this.f23821c.getPackageName(), C6232ao.m2965a(this.f23821c).m2956c());
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3008a(T t, EnumC6544hf hfVar, boolean z, boolean z2, C6557hs hsVar, boolean z3, String str, String str2) {
        m3007a(t, hfVar, z, z2, hsVar, z3, str, str2, true);
    }

    /* renamed from: a */
    public final <T extends AbstractC6582iq<T, ?>> void m3007a(T t, EnumC6544hf hfVar, boolean z, boolean z2, C6557hs hsVar, boolean z3, String str, String str2, boolean z4) {
        if (C6232ao.m2965a(this.f23821c).m2950i()) {
            C6567ib a = z4 ? C6292z.m2713a(this.f23821c, t, hfVar, z, str, str2) : C6292z.m2710b(this.f23821c, t, hfVar, z, str, str2);
            if (hsVar != null) {
                a.m1305a(hsVar);
            }
            byte[] a2 = C6581ip.m1017a(a);
            if (a2 == null) {
                AbstractC6188c.m3173a("send message fail, because msgBytes is null.");
                return;
            }
            C6395cy.m2311a(this.f23821c.getPackageName(), this.f23821c, t, hfVar, a2.length);
            Intent j = m2984j();
            j.setAction("com.xiaomi.mipush.SEND_MESSAGE");
            j.putExtra("mipush_payload", a2);
            j.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
            m2995c(j);
        } else if (z2) {
            m3012a((C6222af) t, hfVar, z);
        } else {
            AbstractC6188c.m3173a("drop the message before initialization.");
        }
    }

    /* renamed from: a */
    public final void m3006a(String str, EnumC6229al alVar, EnumC6236ar arVar) {
        C6290x.m2723a(this.f23821c).m2721a(alVar, "syncing");
        m3005a(str, alVar, false, C6240av.m2912b(this.f23821c, arVar));
    }

    /* renamed from: a */
    public void m3004a(String str, String str2) {
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        j.putExtra(AbstractC6681az.f25926A, this.f23821c.getPackageName());
        j.putExtra(AbstractC6681az.f25931F, str);
        j.putExtra(AbstractC6681az.f25932G, str2);
        m2995c(j);
    }

    /* renamed from: a */
    public final void m3003a(boolean z) {
        m3002a(z, (String) null);
    }

    /* renamed from: a */
    public final void m3002a(boolean z, String str) {
        EnumC6229al alVar;
        if (z) {
            C6290x.m2723a(this.f23821c).m2721a(EnumC6229al.DISABLE_PUSH, "syncing");
            C6290x.m2723a(this.f23821c).m2721a(EnumC6229al.ENABLE_PUSH, "");
            alVar = EnumC6229al.DISABLE_PUSH;
        } else {
            C6290x.m2723a(this.f23821c).m2721a(EnumC6229al.ENABLE_PUSH, "syncing");
            C6290x.m2723a(this.f23821c).m2721a(EnumC6229al.DISABLE_PUSH, "");
            alVar = EnumC6229al.ENABLE_PUSH;
        }
        m3005a(str, alVar, true, (HashMap<String, String>) null);
    }

    /* renamed from: b */
    public final void m3001b() {
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        m2995c(j);
    }

    /* renamed from: b */
    public boolean m3000b(int i) {
        if (!C6232ao.m2965a(this.f23821c).m2959b()) {
            return false;
        }
        m2996c(i);
        C6570ie ieVar = new C6570ie();
        ieVar.m1267a(C6669at.m663a());
        ieVar.m1258b(C6232ao.m2965a(this.f23821c).m2956c());
        ieVar.m1251d(this.f23821c.getPackageName());
        ieVar.m1254c(EnumC6554hp.ClientABTest.f25135a);
        ieVar.f25408a = new HashMap();
        Map<String, String> map = ieVar.f25408a;
        map.put("boot_mode", i + "");
        m3023a(this.f23821c).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, (C6557hs) null);
        return true;
    }

    /* renamed from: c */
    public boolean m2997c() {
        return this.f23820a && 1 == C6232ao.m2965a(this.f23821c).m2946m();
    }

    /* renamed from: d */
    public void m2993d() {
        Intent intent = this.f23827k;
        if (intent != null) {
            m2995c(intent);
            this.f23827k = null;
        }
    }

    /* renamed from: e */
    public void m2990e() {
        synchronized (f23819g) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<C6223a> it2 = f23819g.iterator();
            while (it2.hasNext()) {
                C6223a next = it2.next();
                m3009a(next.f23829a, next.f23830b, next.f23831c, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f23819g.clear();
        }
    }

    /* renamed from: f */
    public void m2988f() {
        Intent j = m2984j();
        j.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        j.putExtra(AbstractC6681az.f25926A, this.f23821c.getPackageName());
        j.putExtra(AbstractC6681az.f25930E, C6346bl.m2523b(this.f23821c.getPackageName()));
        m2995c(j);
    }

    /* renamed from: g */
    public boolean m2987g() {
        if (!m2997c() || !m2975s()) {
            return true;
        }
        if (this.f23828l == null) {
            this.f23828l = Integer.valueOf(C6687bc.m612a(this.f23821c).m615a());
            if (this.f23828l.intValue() == 0) {
                this.f23821c.getContentResolver().registerContentObserver(C6687bc.m612a(this.f23821c).m614a(), false, new C6226ai(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f23828l.intValue() != 0;
    }
}
