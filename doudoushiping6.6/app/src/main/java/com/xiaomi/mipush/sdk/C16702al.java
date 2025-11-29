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
import com.google.android.exoplayer2.C6240h;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C16799ar;
import com.xiaomi.push.C16849ce;
import com.xiaomi.push.C16905dr;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17049if;
import com.xiaomi.push.C17055il;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17023hg;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.AbstractC17120aa;
import com.xiaomi.push.service.C17126ae;
import com.xiaomi.push.service.C17164bh;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.C17223v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.al */
/* loaded from: classes3.dex */
public class C16702al {

    /* renamed from: b */
    private static C16702al f52494b;

    /* renamed from: f */
    private static boolean f52495f;

    /* renamed from: g */
    private static final ArrayList<C16703a> f52496g = new ArrayList<>();

    /* renamed from: a */
    private boolean f52497a;

    /* renamed from: c */
    private Context f52498c;

    /* renamed from: e */
    private Messenger f52500e;

    /* renamed from: h */
    private Handler f52501h;

    /* renamed from: i */
    private List<Message> f52502i = new ArrayList();

    /* renamed from: j */
    private boolean f52503j = false;

    /* renamed from: k */
    private Intent f52504k = null;

    /* renamed from: l */
    private Integer f52505l = null;

    /* renamed from: d */
    private String f52499d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.mipush.sdk.al$a */
    /* loaded from: classes3.dex */
    public static class C16703a<T extends AbstractC17060iq<T, ?>> {

        /* renamed from: a */
        T f52506a;

        /* renamed from: b */
        EnumC17022hf f52507b;

        /* renamed from: c */
        boolean f52508c;

        C16703a() {
        }
    }

    private C16702al(Context context) {
        this.f52497a = false;
        this.f52501h = null;
        this.f52498c = context.getApplicationContext();
        this.f52497a = m21804i();
        f52495f = m21795r();
        this.f52501h = new HandlerC16704am(this, Looper.getMainLooper());
        if (C17063it.m19710a(context)) {
            C17164bh.m19367a(new C16705an(this));
        }
        Intent k = m21802k();
        if (k != null) {
            m21819b(k);
        }
    }

    /* renamed from: a */
    public static synchronized C16702al m21843a(Context context) {
        C16702al alVar;
        synchronized (C16702al.class) {
            if (f52494b == null) {
                f52494b = new C16702al(context);
            }
            alVar = f52494b;
        }
        return alVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21825a(String str, EnumC16711at atVar, boolean z, HashMap<String, String> hashMap) {
        C17048ie ieVar;
        String str2;
        if (C16712au.m21784a(this.f52498c).m21778b() && C16790am.m21398c(this.f52498c)) {
            C17048ie ieVar2 = new C17048ie();
            ieVar2.m19967a(true);
            Intent j = m21803j();
            if (TextUtils.isEmpty(str)) {
                str = C17223v.m19084a();
                ieVar2.m19971a(str);
                ieVar = z ? new C17048ie(str, true) : null;
                synchronized (C16693ac.class) {
                    C16693ac.m21879a(this.f52498c).m21876a(str);
                }
            } else {
                ieVar2.m19971a(str);
                ieVar = z ? new C17048ie(str, true) : null;
            }
            switch (C16708aq.f52513a[atVar.ordinal()]) {
                case 1:
                    ieVar2.m19958c(EnumC17032hp.DisablePushMessage.f53842a);
                    ieVar.m19958c(EnumC17032hp.DisablePushMessage.f53842a);
                    if (hashMap != null) {
                        ieVar2.m19968a(hashMap);
                        ieVar.m19968a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    j.setAction(str2);
                    break;
                case 2:
                    ieVar2.m19958c(EnumC17032hp.EnablePushMessage.f53842a);
                    ieVar.m19958c(EnumC17032hp.EnablePushMessage.f53842a);
                    if (hashMap != null) {
                        ieVar2.m19968a(hashMap);
                        ieVar.m19968a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    j.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    ieVar2.m19958c(EnumC17032hp.ThirdPartyRegUpdate.f53842a);
                    if (hashMap != null) {
                        ieVar2.m19968a(hashMap);
                        break;
                    }
                    break;
            }
            AbstractC16662c.m22011f("type:" + atVar + ", " + str);
            ieVar2.m19962b(C16712au.m21784a(this.f52498c).m21774c());
            ieVar2.m19955d(this.f52498c.getPackageName());
            m21831a((C16702al) ieVar2, EnumC17022hf.Notification, false, (C17035hs) null);
            if (z) {
                ieVar.m19962b(C16712au.m21784a(this.f52498c).m21774c());
                ieVar.m19955d(this.f52498c.getPackageName());
                byte[] a = C17001gp.m20341a(C16695ae.m21869a(this.f52498c, ieVar, EnumC17022hf.Notification, false, this.f52498c.getPackageName(), C16712au.m21784a(this.f52498c).m21774c()));
                if (a != null) {
                    C16849ce.m21138a(this.f52498c.getPackageName(), this.f52498c, ieVar, EnumC17022hf.Notification, a.length);
                    j.putExtra("mipush_payload", a);
                    j.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    j.putExtra("mipush_app_id", C16712au.m21784a(this.f52498c).m21774c());
                    j.putExtra("mipush_app_token", C16712au.m21784a(this.f52498c).m21771d());
                    m21815c(j);
                }
            }
            Message obtain = Message.obtain();
            obtain.what = 19;
            int ordinal = atVar.ordinal();
            obtain.obj = str;
            obtain.arg1 = ordinal;
            this.f52501h.sendMessageDelayed(obtain, C6240h.f19327a);
        }
    }

    /* renamed from: b */
    private void m21819b(Intent intent) {
        try {
            if (C17063it.m19711a() || Build.VERSION.SDK_INT < 26) {
                this.f52498c.startService(intent);
            } else {
                m21811d(intent);
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }

    /* renamed from: c */
    private void m21815c(Intent intent) {
        int a = C17219s.m19098a(this.f52498c).m19101a(EnumC17027hk.ServiceBootMode.m20262a(), EnumC17023hg.START.m20307a());
        int h = m21805h();
        boolean z = a == EnumC17023hg.BIND.m20307a() && f52495f;
        int a2 = (z ? EnumC17023hg.BIND : EnumC17023hg.START).m20307a();
        if (a2 != h) {
            m21816c(a2);
        }
        if (z) {
            m21811d(intent);
        } else {
            m21819b(intent);
        }
    }

    /* renamed from: d */
    private synchronized void m21812d(int i) {
        this.f52498c.getSharedPreferences("mipush_extra", 0).edit().putInt(C16737c.f52600p, i).commit();
    }

    /* renamed from: d */
    private synchronized void m21811d(Intent intent) {
        if (this.f52503j) {
            Message e = m21808e(intent);
            if (this.f52502i.size() >= 50) {
                this.f52502i.remove(0);
            }
            this.f52502i.add(e);
            return;
        }
        if (this.f52500e == null) {
            Context context = this.f52498c;
            ServiceConnectionC16707ap apVar = new ServiceConnectionC16707ap(this);
            Context context2 = this.f52498c;
            context.bindService(intent, apVar, 1);
            this.f52503j = true;
            this.f52502i.clear();
            this.f52502i.add(m21808e(intent));
        } else {
            try {
                this.f52500e.send(m21808e(intent));
            } catch (RemoteException unused) {
                this.f52500e = null;
                this.f52503j = false;
            }
        }
    }

    /* renamed from: e */
    private Message m21808e(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }

    /* renamed from: h */
    private synchronized int m21805h() {
        return this.f52498c.getSharedPreferences("mipush_extra", 0).getInt(C16737c.f52600p, -1);
    }

    /* renamed from: i */
    private boolean m21804i() {
        try {
            PackageInfo packageInfo = this.f52498c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: j */
    private Intent m21803j() {
        return (!m21817c() || "com.xiaomi.xmsf".equals(this.f52498c.getPackageName())) ? m21799n() : m21800m();
    }

    /* renamed from: k */
    private Intent m21802k() {
        if (!"com.xiaomi.xmsf".equals(this.f52498c.getPackageName())) {
            return m21801l();
        }
        AbstractC16662c.m22015c("pushChannel xmsf create own channel");
        return m21799n();
    }

    /* renamed from: l */
    private Intent m21801l() {
        if (m21817c()) {
            AbstractC16662c.m22015c("pushChannel app start miui china channel");
            return m21800m();
        }
        AbstractC16662c.m22015c("pushChannel app start  own channel");
        return m21799n();
    }

    /* renamed from: m */
    private Intent m21800m() {
        Intent intent = new Intent();
        String packageName = this.f52498c.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m21798o());
        intent.putExtra("mipush_app_package", packageName);
        m21797p();
        return intent;
    }

    /* renamed from: n */
    private Intent m21799n() {
        Intent intent = new Intent();
        String packageName = this.f52498c.getPackageName();
        m21796q();
        intent.setComponent(new ComponentName(this.f52498c, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* renamed from: o */
    private String m21798o() {
        try {
            return this.f52498c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* renamed from: p */
    private void m21797p() {
        try {
            PackageManager packageManager = this.f52498c.getPackageManager();
            ComponentName componentName = new ComponentName(this.f52498c, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    private void m21796q() {
        try {
            PackageManager packageManager = this.f52498c.getPackageManager();
            ComponentName componentName = new ComponentName(this.f52498c, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) != 1) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: r */
    private boolean m21795r() {
        if (m21817c()) {
            try {
                return this.f52498c.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: s */
    private boolean m21794s() {
        String packageName = this.f52498c.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f52498c.getApplicationInfo().flags & 1) != 0;
    }

    /* renamed from: a */
    public void m21846a() {
        m21819b(m21803j());
    }

    /* renamed from: a */
    public void m21845a(int i) {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        j.putExtra(AbstractC17120aa.f54525A, this.f52498c.getPackageName());
        j.putExtra(AbstractC17120aa.f54526B, i);
        m21815c(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21844a(int i, String str) {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.thirdparty");
        j.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        j.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        m21819b(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21842a(Intent intent) {
        intent.fillIn(m21803j(), 24);
        m21815c(intent);
    }

    /* renamed from: a */
    public final void m21836a(C17026hj hjVar) {
        Intent j = m21803j();
        byte[] a = C17001gp.m20341a(hjVar);
        if (a == null) {
            AbstractC16662c.m22023a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        j.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        j.putExtra("mipush_payload", a);
        m21819b(j);
    }

    /* renamed from: a */
    public final void m21835a(C17049if ifVar, boolean z) {
        C16905dr.m20798a(this.f52498c.getApplicationContext()).m20792a(this.f52498c.getPackageName(), "E100003", ifVar.m19940a(), 6001, null);
        this.f52504k = null;
        C16712au.m21784a(this.f52498c).f52524a = ifVar.m19940a();
        Intent j = m21803j();
        byte[] a = C17001gp.m20341a(C16695ae.m21870a(this.f52498c, ifVar, EnumC17022hf.Registration));
        if (a == null) {
            AbstractC16662c.m22023a("register fail, because msgBytes is null.");
            return;
        }
        j.setAction("com.xiaomi.mipush.REGISTER_APP");
        j.putExtra("mipush_app_id", C16712au.m21784a(this.f52498c).m21774c());
        j.putExtra("mipush_payload", a);
        j.putExtra("mipush_session", this.f52499d);
        j.putExtra("mipush_env_chanage", z);
        j.putExtra("mipush_env_type", C16712au.m21784a(this.f52498c).m21761n());
        if (!C16790am.m21398c(this.f52498c) || !m21806g()) {
            this.f52504k = j;
        } else {
            m21815c(j);
        }
    }

    /* renamed from: a */
    public final void m21834a(C17055il ilVar) {
        byte[] a = C17001gp.m20341a(C16695ae.m21870a(this.f52498c, ilVar, EnumC17022hf.UnRegistration));
        if (a == null) {
            AbstractC16662c.m22023a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        j.putExtra("mipush_app_id", C16712au.m21784a(this.f52498c).m21774c());
        j.putExtra("mipush_payload", a);
        m21815c(j);
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21833a(T t, EnumC17022hf hfVar, C17035hs hsVar) {
        m21831a((C16702al) t, hfVar, !hfVar.equals(EnumC17022hf.Registration), hsVar);
    }

    /* renamed from: a */
    public <T extends AbstractC17060iq<T, ?>> void m21832a(T t, EnumC17022hf hfVar, boolean z) {
        C16703a aVar = new C16703a();
        aVar.f52506a = t;
        aVar.f52507b = hfVar;
        aVar.f52508c = z;
        synchronized (f52496g) {
            f52496g.add(aVar);
            if (f52496g.size() > 10) {
                f52496g.remove(0);
            }
        }
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21831a(T t, EnumC17022hf hfVar, boolean z, C17035hs hsVar) {
        m21829a(t, hfVar, z, true, hsVar, true);
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21830a(T t, EnumC17022hf hfVar, boolean z, C17035hs hsVar, boolean z2) {
        m21829a(t, hfVar, z, true, hsVar, z2);
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21829a(T t, EnumC17022hf hfVar, boolean z, boolean z2, C17035hs hsVar, boolean z3) {
        m21828a(t, hfVar, z, z2, hsVar, z3, this.f52498c.getPackageName(), C16712au.m21784a(this.f52498c).m21774c());
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21828a(T t, EnumC17022hf hfVar, boolean z, boolean z2, C17035hs hsVar, boolean z3, String str, String str2) {
        m21827a(t, hfVar, z, z2, hsVar, z3, str, str2, true);
    }

    /* renamed from: a */
    public final <T extends AbstractC17060iq<T, ?>> void m21827a(T t, EnumC17022hf hfVar, boolean z, boolean z2, C17035hs hsVar, boolean z3, String str, String str2, boolean z4) {
        if (C16712au.m21784a(this.f52498c).m21765j()) {
            C17045ib a = z4 ? C16695ae.m21869a(this.f52498c, t, hfVar, z, str, str2) : C16695ae.m21866b(this.f52498c, t, hfVar, z, str, str2);
            if (hsVar != null) {
                a.m20009a(hsVar);
            }
            byte[] a2 = C17001gp.m20341a(a);
            if (a2 == null) {
                AbstractC16662c.m22023a("send message fail, because msgBytes is null.");
                return;
            }
            C16849ce.m21138a(this.f52498c.getPackageName(), this.f52498c, t, hfVar, a2.length);
            Intent j = m21803j();
            j.setAction("com.xiaomi.mipush.SEND_MESSAGE");
            j.putExtra("mipush_payload", a2);
            j.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
            m21815c(j);
        } else if (z2) {
            m21832a((C16702al) t, hfVar, z);
        } else {
            AbstractC16662c.m22023a("drop the message before initialization.");
        }
    }

    /* renamed from: a */
    public final void m21826a(String str, EnumC16711at atVar, EnumC16739e eVar) {
        C16693ac.m21879a(this.f52498c).m21877a(atVar, "syncing");
        m21825a(str, atVar, false, C16720ba.m21708c(this.f52498c, eVar));
    }

    /* renamed from: a */
    public void m21824a(String str, String str2) {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        j.putExtra(AbstractC17120aa.f54525A, this.f52498c.getPackageName());
        j.putExtra(AbstractC17120aa.f54530F, str);
        j.putExtra(AbstractC17120aa.f54531G, str2);
        m21815c(j);
    }

    /* renamed from: a */
    public final void m21823a(boolean z) {
        m21822a(z, (String) null);
    }

    /* renamed from: a */
    public final void m21822a(boolean z, String str) {
        EnumC16711at atVar;
        if (z) {
            C16693ac.m21879a(this.f52498c).m21877a(EnumC16711at.DISABLE_PUSH, "syncing");
            C16693ac.m21879a(this.f52498c).m21877a(EnumC16711at.ENABLE_PUSH, "");
            atVar = EnumC16711at.DISABLE_PUSH;
        } else {
            C16693ac.m21879a(this.f52498c).m21877a(EnumC16711at.ENABLE_PUSH, "syncing");
            C16693ac.m21879a(this.f52498c).m21877a(EnumC16711at.DISABLE_PUSH, "");
            atVar = EnumC16711at.ENABLE_PUSH;
        }
        m21825a(str, atVar, true, (HashMap<String, String>) null);
    }

    /* renamed from: b */
    public final void m21821b() {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        m21815c(j);
    }

    /* renamed from: b */
    public void m21820b(int i) {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        j.putExtra(AbstractC17120aa.f54525A, this.f52498c.getPackageName());
        j.putExtra(AbstractC17120aa.f54527C, i);
        String str = AbstractC17120aa.f54529E;
        j.putExtra(str, C16799ar.m21356b(this.f52498c.getPackageName() + i));
        m21815c(j);
    }

    /* renamed from: c */
    public boolean m21817c() {
        return this.f52497a && 1 == C16712au.m21784a(this.f52498c).m21761n();
    }

    /* renamed from: c */
    public boolean m21816c(int i) {
        if (!C16712au.m21784a(this.f52498c).m21778b()) {
            return false;
        }
        m21812d(i);
        C17048ie ieVar = new C17048ie();
        ieVar.m19971a(C17223v.m19084a());
        ieVar.m19962b(C16712au.m21784a(this.f52498c).m21774c());
        ieVar.m19955d(this.f52498c.getPackageName());
        ieVar.m19958c(EnumC17032hp.ClientABTest.f53842a);
        ieVar.f54108a = new HashMap();
        Map<String, String> map = ieVar.f54108a;
        map.put("boot_mode", i + "");
        m21843a(this.f52498c).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null);
        return true;
    }

    /* renamed from: d */
    public void m21813d() {
        Intent intent = this.f52504k;
        if (intent != null) {
            m21815c(intent);
            this.f52504k = null;
        }
    }

    /* renamed from: e */
    public void m21809e() {
        synchronized (f52496g) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<C16703a> it2 = f52496g.iterator();
            while (it2.hasNext()) {
                C16703a next = it2.next();
                m21829a(next.f52506a, next.f52507b, next.f52508c, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f52496g.clear();
        }
    }

    /* renamed from: f */
    public void m21807f() {
        Intent j = m21803j();
        j.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        j.putExtra(AbstractC17120aa.f54525A, this.f52498c.getPackageName());
        j.putExtra(AbstractC17120aa.f54529E, C16799ar.m21356b(this.f52498c.getPackageName()));
        m21815c(j);
    }

    /* renamed from: g */
    public boolean m21806g() {
        if (!m21817c() || !m21794s()) {
            return true;
        }
        if (this.f52505l == null) {
            this.f52505l = Integer.valueOf(C17126ae.m19468a(this.f52498c).m19467b());
            if (this.f52505l.intValue() == 0) {
                this.f52498c.getContentResolver().registerContentObserver(C17126ae.m19468a(this.f52498c).m19466c(), false, new C16706ao(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f52505l.intValue() != 0;
    }
}
