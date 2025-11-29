package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.service.C17138ao;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.mipush.sdk.s */
/* loaded from: classes3.dex */
public class C16761s {

    /* renamed from: a */
    public static final String f52653a = "com.xiaomi.xmpushsdk.tinydataPending.appId";

    /* renamed from: b */
    public static final String f52654b = "com.xiaomi.xmpushsdk.tinydataPending.init";

    /* renamed from: c */
    public static final String f52655c = "com.xiaomi.xmpushsdk.tinydataPending.channel";

    /* renamed from: com.xiaomi.mipush.sdk.s$a */
    /* loaded from: classes3.dex */
    public static class C16762a {

        /* renamed from: a */
        private static volatile C16762a f52656a;

        /* renamed from: b */
        private Context f52657b;

        /* renamed from: c */
        private String f52658c;

        /* renamed from: d */
        private Boolean f52659d;

        /* renamed from: e */
        private C16763a f52660e = new C16763a();

        /* renamed from: f */
        private final ArrayList<C17026hj> f52661f = new ArrayList<>();

        /* renamed from: com.xiaomi.mipush.sdk.s$a$a */
        /* loaded from: classes3.dex */
        public class C16763a {

            /* renamed from: d */
            private ScheduledFuture<?> f52665d;

            /* renamed from: c */
            private ScheduledThreadPoolExecutor f52664c = new ScheduledThreadPoolExecutor(1);

            /* renamed from: a */
            public final ArrayList<C17026hj> f52662a = new ArrayList<>();

            /* renamed from: e */
            private final Runnable f52666e = new RunnableC16772y(this);

            public C16763a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m21519a() {
                if (this.f52665d == null) {
                    this.f52665d = this.f52664c.scheduleAtFixedRate(this.f52666e, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public void m21515b() {
                C17026hj remove = this.f52662a.remove(0);
                for (C17048ie ieVar : C17138ao.m19419a(Arrays.asList(remove), C16762a.this.f52657b.getPackageName(), C16712au.m21784a(C16762a.this.f52657b).m21774c(), 30720)) {
                    AbstractC16662c.m22015c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + remove.m20276d());
                    C16702al.m21843a(C16762a.this.f52657b).m21831a((C16702al) ieVar, EnumC17022hf.Notification, true, (C17035hs) null);
                }
            }

            /* renamed from: a */
            public void m21516a(C17026hj hjVar) {
                this.f52664c.execute(new RunnableC16736bp(this, hjVar));
            }
        }

        /* renamed from: a */
        public static C16762a m21530a() {
            if (f52656a == null) {
                synchronized (C16762a.class) {
                    if (f52656a == null) {
                        f52656a = new C16762a();
                    }
                }
            }
            return f52656a;
        }

        /* renamed from: b */
        private void m21523b(C17026hj hjVar) {
            synchronized (this.f52661f) {
                if (!this.f52661f.contains(hjVar)) {
                    this.f52661f.add(hjVar);
                    if (this.f52661f.size() > 100) {
                        this.f52661f.remove(0);
                    }
                }
            }
        }

        /* renamed from: b */
        private boolean m21524b(Context context) {
            if (!C16702al.m21843a(context).m21817c()) {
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
        private boolean m21521c(Context context) {
            return C16712au.m21784a(context).m21774c() == null && !m21524b(this.f52657b);
        }

        /* renamed from: c */
        private boolean m21520c(C17026hj hjVar) {
            if (C17138ao.m19422a(hjVar, false)) {
                return false;
            }
            if (this.f52659d.booleanValue()) {
                AbstractC16662c.m22015c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + hjVar.m20276d());
                C16702al.m21843a(this.f52657b).m21836a(hjVar);
                return true;
            }
            this.f52660e.m21516a(hjVar);
            return true;
        }

        /* renamed from: a */
        public void m21529a(Context context) {
            if (context == null) {
                AbstractC16662c.m22023a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f52657b = context;
            this.f52659d = Boolean.valueOf(m21524b(context));
            m21522b(C16761s.f52654b);
        }

        /* renamed from: a */
        public synchronized void m21526a(String str) {
            if (TextUtils.isEmpty(str)) {
                AbstractC16662c.m22023a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
                return;
            }
            this.f52658c = str;
            m21522b(C16761s.f52655c);
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
            r0 = "MiTinyDataClient Pending " + r6.m20285b() + " reason is " + com.xiaomi.mipush.sdk.C16761s.f52655c;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean m21527a(com.xiaomi.push.C17026hj r6) {
            /*
                Method dump skipped, instructions count: 278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.C16761s.C16762a.m21527a(com.xiaomi.push.hj):boolean");
        }

        /* renamed from: b */
        public void m21522b(String str) {
            AbstractC16662c.m22015c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f52661f) {
                arrayList.addAll(this.f52661f);
                this.f52661f.clear();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m21527a((C17026hj) it2.next());
            }
        }

        /* renamed from: b */
        public boolean m21525b() {
            return this.f52657b != null;
        }
    }

    /* renamed from: a */
    public static void m21533a(Context context, String str) {
        if (context == null) {
            AbstractC16662c.m22023a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        C16762a.m21530a().m21529a(context);
        if (TextUtils.isEmpty(str)) {
            AbstractC16662c.m22023a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            C16762a.m21530a().m21526a(str);
        }
    }

    /* renamed from: a */
    public static boolean m21534a(Context context, C17026hj hjVar) {
        AbstractC16662c.m22015c("MiTinyDataClient.upload " + hjVar.m20276d());
        if (!C16762a.m21530a().m21525b()) {
            C16762a.m21530a().m21529a(context);
        }
        return C16762a.m21530a().m21527a(hjVar);
    }

    /* renamed from: a */
    public static boolean m21532a(Context context, String str, String str2, long j, String str3) {
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d(str);
        hjVar.m20278c(str2);
        hjVar.m20293a(j);
        hjVar.m20282b(str3);
        hjVar.m20287a(true);
        hjVar.m20290a("push_sdk_channel");
        return m21534a(context, hjVar);
    }

    /* renamed from: a */
    public static boolean m21531a(String str, String str2, long j, String str3) {
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d(str);
        hjVar.m20278c(str2);
        hjVar.m20293a(j);
        hjVar.m20282b(str3);
        return C16762a.m21530a().m21527a(hjVar);
    }
}
