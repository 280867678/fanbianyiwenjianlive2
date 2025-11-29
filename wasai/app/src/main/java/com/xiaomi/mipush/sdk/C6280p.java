package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.service.C6699bm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.mipush.sdk.p */
/* loaded from: classes2.dex */
public class C6280p {

    /* renamed from: com.xiaomi.mipush.sdk.p$a */
    /* loaded from: classes2.dex */
    public static class C6281a {

        /* renamed from: a */
        private static volatile C6281a f23943a;

        /* renamed from: b */
        private Context f23944b;

        /* renamed from: c */
        private String f23945c;

        /* renamed from: d */
        private Boolean f23946d;

        /* renamed from: e */
        private C6282a f23947e = new C6282a();

        /* renamed from: f */
        private final ArrayList<C6548hj> f23948f = new ArrayList<>();

        /* renamed from: com.xiaomi.mipush.sdk.p$a$a */
        /* loaded from: classes2.dex */
        public class C6282a {

            /* renamed from: d */
            private ScheduledFuture<?> f23952d;

            /* renamed from: c */
            private ScheduledThreadPoolExecutor f23951c = new ScheduledThreadPoolExecutor(1);

            /* renamed from: a */
            public final ArrayList<C6548hj> f23949a = new ArrayList<>();

            /* renamed from: e */
            private final Runnable f23953e = new RunnableC6286t(this);

            public C6282a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m2743a() {
                if (this.f23952d == null) {
                    this.f23952d = this.f23951c.scheduleAtFixedRate(this.f23953e, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public void m2739b() {
                C6548hj remove = this.f23949a.remove(0);
                for (C6570ie ieVar : C6699bm.m564a(Arrays.asList(remove), C6281a.this.f23944b.getPackageName(), C6232ao.m2965a(C6281a.this.f23944b).m2956c(), 30720)) {
                    AbstractC6188c.m3165c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + remove.m1610d());
                    C6222af.m3023a(C6281a.this.f23944b).m3011a((C6222af) ieVar, EnumC6544hf.Notification, true, (C6557hs) null);
                }
            }

            /* renamed from: a */
            public void m2740a(C6548hj hjVar) {
                this.f23951c.execute(new RunnableC6261bm(this, hjVar));
            }
        }

        /* renamed from: a */
        public static C6281a m2753a() {
            if (f23943a == null) {
                synchronized (C6281a.class) {
                    if (f23943a == null) {
                        f23943a = new C6281a();
                    }
                }
            }
            return f23943a;
        }

        /* renamed from: b */
        private void m2746b(C6548hj hjVar) {
            synchronized (this.f23948f) {
                if (!this.f23948f.contains(hjVar)) {
                    this.f23948f.add(hjVar);
                    if (this.f23948f.size() > 100) {
                        this.f23948f.remove(0);
                    }
                }
            }
        }

        /* renamed from: b */
        private boolean m2747b(Context context) {
            if (!C6222af.m3023a(context).m2997c()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                if (packageInfo == null) {
                    return false;
                }
                return packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: c */
        private boolean m2745c(Context context) {
            return C6232ao.m2965a(context).m2956c() == null && !m2747b(this.f23944b);
        }

        /* renamed from: c */
        private boolean m2744c(C6548hj hjVar) {
            if (C6699bm.m567a(hjVar, false)) {
                return false;
            }
            if (this.f23946d.booleanValue()) {
                AbstractC6188c.m3165c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + hjVar.m1610d());
                C6222af.m3023a(this.f23944b).m3016a(hjVar);
                return true;
            }
            this.f23947e.m2740a(hjVar);
            return true;
        }

        /* renamed from: a */
        public void m2752a(Context context) {
            if (context == null) {
                AbstractC6188c.m3173a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f23944b = context;
            this.f23946d = Boolean.valueOf(m2747b(context));
            m2749a("com.xiaomi.xmpushsdk.tinydataPending.init");
        }

        /* renamed from: a */
        public void m2749a(String str) {
            AbstractC6188c.m3165c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f23948f) {
                arrayList.addAll(this.f23948f);
                this.f23948f.clear();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m2750a((C6548hj) it2.next());
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
            r0 = "MiTinyDataClient Pending " + r6.m1619b() + " reason is com.xiaomi.xmpushsdk.tinydataPending.channel";
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean m2750a(com.xiaomi.push.C6548hj r6) {
            /*
                Method dump skipped, instructions count: 276
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.C6280p.C6281a.m2750a(com.xiaomi.push.hj):boolean");
        }

        /* renamed from: b */
        public boolean m2748b() {
            return this.f23944b != null;
        }
    }

    /* renamed from: a */
    public static boolean m2755a(Context context, C6548hj hjVar) {
        AbstractC6188c.m3165c("MiTinyDataClient.upload " + hjVar.m1610d());
        if (!C6281a.m2753a().m2748b()) {
            C6281a.m2753a().m2752a(context);
        }
        return C6281a.m2753a().m2750a(hjVar);
    }

    /* renamed from: a */
    public static boolean m2754a(String str, String str2, long j, String str3) {
        C6548hj hjVar = new C6548hj();
        hjVar.m1608d(str);
        hjVar.m1612c(str2);
        hjVar.m1627a(j);
        hjVar.m1616b(str3);
        return C6281a.m2753a().m2750a(hjVar);
    }
}
