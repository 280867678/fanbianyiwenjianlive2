package cn.jiguang.p088au;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0982a;
import cn.jiguang.p090aw.C0986a;
import cn.jiguang.p090aw.C0987b;
import cn.jiguang.p090aw.C0989c;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1298f;
import com.tencent.open.SocialConstants;
import java.util.List;
import org.json.JSONObject;

/* renamed from: cn.jiguang.au.a */
/* loaded from: classes.dex */
public class C0975a extends AbstractRunnableC1233e {

    /* renamed from: a */
    private Context f5384a;

    /* renamed from: c */
    private C0982a f5385c;

    /* renamed from: d */
    private String f5386d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.au.a$a */
    /* loaded from: classes.dex */
    public static class C0976a extends AbstractRunnableC1233e {

        /* renamed from: a */
        private Context f5387a;

        public C0976a(Context context) {
            this.f5387a = context;
            this.f6278b = "JWake#RequestConfigAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            C0975a.m20651d(this.f5387a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.au.a$b */
    /* loaded from: classes.dex */
    public static class ServiceConnectionC0977b implements ServiceConnection {

        /* renamed from: a */
        private Context f5388a;

        public ServiceConnectionC0977b(Context context) {
            this.f5388a = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C0972a.m20678b("JWake", "unbind wake ServiceConnection");
                this.f5388a.getApplicationContext().unbindService(this);
            } catch (Throwable th) {
                C0972a.m20675e("JWake", "onServiceConnected throwable" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public C0975a(Context context, String str) {
        this.f5384a = context;
        this.f5386d = str;
        this.f6278b = "JWake";
    }

    /* renamed from: a */
    public static Object m20662a(Context context, Object obj) {
        if (!(obj instanceof List)) {
            return obj;
        }
        return C0989c.m20620a(C0987b.m20629b(context), (List) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0172  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<cn.jiguang.p089av.C0983b> m20660a(android.content.Context r18, java.util.List<cn.jiguang.p089av.C0984c> r19) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p088au.C0975a.m20660a(android.content.Context, java.util.List):java.util.List");
    }

    /* renamed from: a */
    public static void m20665a(Context context) {
        try {
            C1232d.m19117a(new C0976a(context));
        } catch (Throwable th) {
            C0972a.m20675e("JWake", "[requestConfig failed] " + th.getMessage());
        }
    }

    /* renamed from: a */
    private static void m20663a(Context context, C0982a aVar) {
        boolean z = aVar.f5395b && aVar.f5397d;
        if (!aVar.f5398e) {
            z = z && C1229b.m19191b(context);
        }
        C0986a.m20641a(context, z);
    }

    /* renamed from: a */
    public static void m20661a(Context context, String str) {
        try {
            C1232d.m19117a(new C0975a(context, str));
        } catch (Throwable th) {
            C0972a.m20675e("JWake", "[doAction failed] " + str + " :" + th.getMessage());
        }
    }

    /* renamed from: a */
    private static boolean m20664a(Context context, Bundle bundle, Intent intent) {
        String str;
        try {
            if (intent != null) {
                intent.addFlags(276824064);
                intent.putExtras(bundle);
                context.startActivity(intent);
                if (intent.getComponent() == null) {
                    return true;
                }
                String className = intent.getComponent().getClassName();
                if (!"cn.jpush.android.service.DActivity".equals(className) && !"cn.jpush.android.service.BActivity".equals(className)) {
                    str = "JWake_activity";
                    C1229b.m19175e(context, str);
                    return true;
                }
                str = "JWake_dactivity";
                C1229b.m19175e(context, str);
                return true;
            }
            C0972a.m20675e("JWake", "Fail to start activity ,activityIntent is null !!");
            return false;
        } catch (Throwable th) {
            C0972a.m20678b("JWake", "Fail to start activity caused by:" + th);
            return false;
        }
    }

    /* renamed from: a */
    private boolean m20659a(Intent intent, String str, boolean z) {
        return C0986a.m20642a(this.f5384a, str, intent, z);
    }

    /* renamed from: a */
    private boolean m20658a(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        if (this.f5385c.f5409p != null && this.f5385c.f5409p.contains(str)) {
            str2 = "JWake";
            sb = new StringBuilder();
            sb.append(str);
            str3 = " is in black list";
        } else if (TextUtils.isEmpty(this.f5385c.f5407n)) {
            return false;
        } else {
            if (this.f5385c.f5407n.equals(SocialConstants.PARAM_EXCLUDE)) {
                if (!this.f5385c.f5408o.contains(str)) {
                    return false;
                }
                str2 = "JWake";
                sb = new StringBuilder();
                sb.append(str);
                str3 = " is in excloude list";
            } else if (!this.f5385c.f5407n.equals("include") || this.f5385c.f5408o.contains(str)) {
                return false;
            } else {
                str2 = "JWake";
                sb = new StringBuilder();
                sb.append(str);
                str3 = " is not in include list";
            }
        }
        sb.append(str3);
        C0972a.m20678b(str2, sb.toString());
        return true;
    }

    /* renamed from: a */
    private boolean m20657a(List<String> list) {
        if (list == null) {
            return true;
        }
        try {
            if (list.size() <= 0) {
                return true;
            }
            for (String str : list) {
                if (C1180a.m19477h(this.f5384a, str)) {
                    C0972a.m20678b("JWake", "checkSafeStatus blackPkgName = " + str);
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C0972a.m20675e("JWake", "checkSafeStatus error:" + th);
            return true;
        }
    }

    /* renamed from: b */
    public static Object m20655b(Context context) {
        boolean z = C0987b.m20629b(context).f5398e || C1229b.m19191b(context);
        C0972a.m20678b("JWake", "isActionUserEnable :" + z);
        return Boolean.valueOf(z);
    }

    /* renamed from: b */
    private boolean m20656b() {
        boolean z = this.f5385c.f5398e || C1229b.m19191b(this.f5384a);
        C0972a.m20678b("JWake", "isActionUserEnable :" + z);
        return z;
    }

    /* renamed from: c */
    private void m20654c() {
        long j = this.f5385c.f5405l;
        long f = C1229b.m19173f(this.f5384a, "JWakeConfigHelper");
        long currentTimeMillis = System.currentTimeMillis();
        C0972a.m20678b("JWake", "[refeshWakeConfig] currentTimeMillis:" + currentTimeMillis + ",lastBusinessTime:" + f + ",wakeConfigInterval:" + j);
        if (currentTimeMillis - f >= j) {
            C0982a d = m20651d(this.f5384a);
            if (d != null) {
                this.f5385c = d;
            }
            C0980c.m20647a(this.f5384a);
            return;
        }
        C0972a.m20678b("JWake", "need not get wake config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static C0982a m20651d(Context context) {
        try {
            JSONObject a = C0987b.m20634a(context);
            if (a == null) {
                return null;
            }
            C0987b.m20633a(context, C1298f.m18795c(a.toString()));
            return C0987b.m20632a(context, a);
        } catch (Throwable th) {
            C0972a.m20675e("JWake", "[requestConfigNow] failed:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4 A[ADDED_TO_REGION] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<cn.jiguang.p089av.C0984c> m20652d() {
        /*
            Method dump skipped, instructions count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p088au.C0975a.m20652d():java.util.List");
    }

    @Override // cn.jiguang.p125o.AbstractRunnableC1233e
    /* renamed from: a */
    public void mo18816a() {
        try {
            C0972a.m20678b("JWake", "wake with:" + this.f5386d);
            if (!C1232d.m19098e(this.f5384a)) {
                C0972a.m20675e("JWake", "can't wake because not registered yet");
                return;
            }
            this.f5385c = C0987b.m20629b(this.f5384a);
            m20654c();
            C0972a.m20678b("JWake", "use config:" + this.f5385c);
            m20663a(this.f5384a, this.f5385c);
            if (!m20656b()) {
                C0972a.m20678b("JWake", "wake is disabled by user");
                return;
            }
            if (this.f5385c.f5394a && this.f5385c.f5396c) {
                if (!m20657a(this.f5385c.f5416w)) {
                    C0972a.m20678b("JWake", "wake is disabled by unsafe package");
                    return;
                } else if (this.f5385c.f5415v == 7) {
                    C0972a.m20678b("JWake", "all wakeup type is unsupported of app, not wakeup any package");
                    return;
                } else if (this.f5385c.f5402i && this.f5386d.equals("start")) {
                    C0989c.m20626a(this.f5384a, this.f5385c, m20660a(this.f5384a, m20652d()));
                    return;
                } else if (!this.f5385c.f5401h) {
                    C0972a.m20678b("JWake", "time disabled");
                    return;
                } else {
                    long f = C1229b.m19173f(this.f5384a, "JWake");
                    long j = this.f5385c.f5400g;
                    long currentTimeMillis = System.currentTimeMillis();
                    C0972a.m20678b("JWake", "[wakeUp]currentTimeMillis:" + currentTimeMillis + ",lastBusinessTime:" + f + ",wakeInterval:" + j);
                    if (currentTimeMillis - f >= j) {
                        C0989c.m20626a(this.f5384a, this.f5385c, m20660a(this.f5384a, m20652d()));
                        return;
                    }
                    C0972a.m20678b("JWake", "need not wake up");
                    return;
                }
            }
            C0972a.m20678b("JWake", "wake is disabled by server");
        } catch (Throwable th) {
            C0972a.m20675e("JWake", "wake failed:" + th.getMessage());
        }
    }
}
