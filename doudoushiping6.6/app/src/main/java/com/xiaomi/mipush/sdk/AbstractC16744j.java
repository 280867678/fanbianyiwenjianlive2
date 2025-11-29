package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.text.TextUtils;
import com.gen.p172mh.webapp_extensions.activities.WebAppActivity;
import com.google.android.exoplayer2.C6240h;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16761s;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16664a;
import com.xiaomi.p445b.p447b.C16670a;
import com.xiaomi.p445b.p447b.C16671b;
import com.xiaomi.push.AbstractC17066iw;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16863cp;
import com.xiaomi.push.C16901do;
import com.xiaomi.push.C16902dp;
import com.xiaomi.push.C16903dq;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17042hz;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17049if;
import com.xiaomi.push.C17053ij;
import com.xiaomi.push.C17055il;
import com.xiaomi.push.C17057in;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17072ja;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC16943ev;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.EnumC17036ht;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.C17223v;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* renamed from: com.xiaomi.mipush.sdk.j */
/* loaded from: classes3.dex */
public abstract class AbstractC16744j {

    /* renamed from: a */
    public static final String f52627a = "register";

    /* renamed from: b */
    public static final String f52628b = "unregister";

    /* renamed from: c */
    public static final String f52629c = "set-alias";

    /* renamed from: d */
    public static final String f52630d = "unset-alias";

    /* renamed from: e */
    public static final String f52631e = "set-account";

    /* renamed from: f */
    public static final String f52632f = "unset-account";

    /* renamed from: g */
    public static final String f52633g = "subscribe-topic";

    /* renamed from: h */
    public static final String f52634h = "unsubscibe-topic";

    /* renamed from: i */
    public static final String f52635i = "accept-time";

    /* renamed from: j */
    public static final String f52636j = "mipush_extra";

    /* renamed from: k */
    private static Context f52637k;

    /* renamed from: l */
    private static long f52638l = System.currentTimeMillis();

    /* renamed from: com.xiaomi.mipush.sdk.j$a */
    /* loaded from: classes3.dex */
    public static class C16745a {

        /* renamed from: a */
        private long f52639a = -1;

        /* renamed from: a */
        public long m21566a() {
            return this.f52639a;
        }

        /* renamed from: a */
        protected void m21565a(long j) {
            this.f52639a = j;
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.j$b */
    /* loaded from: classes3.dex */
    public interface AbstractC16746b<R> {
        /* renamed from: a */
        void m21564a(R r);
    }

    @Deprecated
    /* renamed from: com.xiaomi.mipush.sdk.j$c */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC16747c {

        /* renamed from: a */
        private String f52640a;

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String m21563a() {
            return this.f52640a;
        }

        /* renamed from: a */
        public void m21562a(long j, String str, String str2) {
        }

        /* renamed from: a */
        public void m21561a(MiPushMessage miPushMessage) {
        }

        /* renamed from: a */
        protected void m21560a(String str) {
            this.f52640a = str;
        }

        /* renamed from: a */
        public void m21559a(String str, long j, String str2, List<String> list) {
        }

        /* renamed from: a */
        public void m21558a(String str, String str2, String str3, boolean z) {
        }

        /* renamed from: b */
        public void m21557b(long j, String str, String str2) {
        }

        /* renamed from: c */
        public void m21556c(long j, String str, String str2) {
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.j$d */
    /* loaded from: classes3.dex */
    public static class C16748d {

        /* renamed from: a */
        private String f52641a = null;

        /* renamed from: b */
        private long f52642b = -1;

        /* renamed from: a */
        public String m21555a() {
            return this.f52641a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m21554a(long j) {
            this.f52642b = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m21553a(String str) {
            this.f52641a = str;
        }

        /* renamed from: b */
        public long m21552b() {
            return this.f52642b;
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.j$e */
    /* loaded from: classes3.dex */
    public interface AbstractC16749e extends AbstractC16746b<C16748d> {
    }

    /* renamed from: com.xiaomi.mipush.sdk.j$f */
    /* loaded from: classes3.dex */
    public interface AbstractC16750f extends AbstractC16746b<C16745a> {
    }

    /* renamed from: com.xiaomi.mipush.sdk.j$g */
    /* loaded from: classes3.dex */
    public interface AbstractC16751g extends AbstractC16746b<C16748d> {
    }

    /* renamed from: A */
    private static void m21650A(Context context) {
        if (C17219s.m19098a(f52637k).m19099a(EnumC17027hk.DataCollectionSwitch.m20262a(), m21610c())) {
            C16863cp.m21105a().m21104a(new C16730bj(context));
            C17088m.m19613a(f52637k).m19606a(new RunnableC16753l(), 10);
        }
    }

    /* renamed from: B */
    private static void m21649B(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_pull_notification", System.currentTimeMillis());
        C17072ja.m19651a(edit);
    }

    /* renamed from: C */
    private static boolean m21648C(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > C16737c.f52584N;
    }

    /* renamed from: D */
    private static void m21647D(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_reg_request", System.currentTimeMillis());
        C17072ja.m19651a(edit);
    }

    /* renamed from: E */
    private static boolean m21646E(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > C6240h.f19327a;
    }

    /* renamed from: F */
    private static void m21645F(Context context) {
        C16903dq.m20806a(new C16756o());
        C16664a c = C16903dq.m20800c(context);
        C16671b.m21971a(context).m21963a("3_8_5");
        C16670a.m21977a(context, c, new C16901do(context), new C16902dp(context));
        C16771x.m21469a(context);
        C16731bk.m21689a(context, c);
        C17219s.m19098a(context).m19096a(new C16757p(100, "perf event job update", context));
    }

    /* renamed from: G */
    private static void m21644G(Context context) {
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.DISABLE_PUSH))) {
            m21593h(f52637k);
        }
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.ENABLE_PUSH))) {
            m21590i(f52637k);
        }
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.UPLOAD_HUAWEI_TOKEN))) {
            m21587j(f52637k);
        }
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.UPLOAD_FCM_TOKEN))) {
            m21584k(f52637k);
        }
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.UPLOAD_COS_TOKEN))) {
            m21582l(context);
        }
        if ("syncing".equals(C16693ac.m21879a(f52637k).m21878a(EnumC16711at.UPLOAD_FTOS_TOKEN))) {
            m21580m(context);
        }
    }

    /* renamed from: a */
    public static void m21641a(Context context, int i) {
        C16702al.m21843a(context).m21820b(i & (-1));
    }

    /* renamed from: a */
    public static void m21640a(Context context, int i, int i2, int i3, int i4, String str) {
        if (i < 0 || i >= 24 || i3 < 0 || i3 >= 24 || i2 < 0 || i2 >= 60 || i4 < 0 || i4 >= 60) {
            throw new IllegalArgumentException("the input parameter is not valid.");
        }
        long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
        long j = ((((i * 60) + i2) + rawOffset) + 1440) % 1440;
        long j2 = ((((i3 * 60) + i4) + rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i), Integer.valueOf(i2)));
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i3), Integer.valueOf(i4)));
        if (!m21585j(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
            m21624a(context, EnumC16943ev.COMMAND_SET_ACCEPT_TIME.f53232a, arrayList, str);
        } else if (1 == C16770w.m21478a(context)) {
            PushMessageHandler.m21897a(context, str, EnumC16943ev.COMMAND_SET_ACCEPT_TIME.f53232a, 0L, null, arrayList2);
        } else {
            C16770w.m21476a(context, C16770w.m21473a(EnumC16943ev.COMMAND_SET_ACCEPT_TIME.f53232a, arrayList2, 0L, null, null));
        }
    }

    /* renamed from: a */
    public static void m21638a(Context context, MiPushMessage miPushMessage) {
        C17035hs hsVar = new C17035hs();
        hsVar.m20177a(miPushMessage.getMessageId());
        hsVar.m20168b(miPushMessage.getTopic());
        hsVar.m20157d(miPushMessage.getDescription());
        hsVar.m20161c(miPushMessage.getTitle());
        hsVar.m20162c(miPushMessage.getNotifyId());
        hsVar.m20180a(miPushMessage.getNotifyType());
        hsVar.m20169b(miPushMessage.getPassThrough());
        hsVar.m20175a(miPushMessage.getExtra());
        m21633a(context, miPushMessage.getMessageId(), hsVar, (String) null);
    }

    /* renamed from: a */
    public static void m21637a(Context context, AbstractC16750f fVar) {
        m21590i(context);
        if (fVar != null) {
            C16745a aVar = new C16745a();
            aVar.m21565a(0L);
            aVar.m21566a();
            fVar.m21564a(aVar);
        }
    }

    /* renamed from: a */
    public static void m21636a(Context context, AbstractC16751g gVar) {
        m21596g(context);
        if (gVar != null) {
            C16748d dVar = new C16748d();
            dVar.m21553a((String) null);
            dVar.m21555a();
            dVar.m21554a(0L);
            dVar.m21552b();
            gVar.m21564a(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21635a(Context context, EnumC17036ht htVar) {
        AbstractC16662c.m22011f("re-register reason: " + htVar);
        String a = C16800as.m21355a(6);
        String c = C16712au.m21784a(context).m21774c();
        String d = C16712au.m21784a(context).m21771d();
        C16712au.m21784a(context).m21766i();
        m21579n(context);
        C16712au.m21784a(context).m21785a(C16737c.m21688a());
        C16712au.m21784a(context).m21780a(c, d, a);
        C17049if ifVar = new C17049if();
        ifVar.m19933a(C17223v.m19084a());
        ifVar.m19928b(c);
        ifVar.m19917e(d);
        ifVar.m19914f(a);
        ifVar.m19920d(context.getPackageName());
        ifVar.m19923c(C16978g.m20456a(context, context.getPackageName()));
        ifVar.m19929b(C16978g.m20453b(context, context.getPackageName()));
        ifVar.m19908h("3_8_5");
        ifVar.m19937a(30805);
        ifVar.m19936a(htVar);
        int a2 = C17000go.m20380a();
        if (a2 >= 0) {
            ifVar.m19924c(a2);
        }
        C16702al.m21843a(context).m21835a(ifVar, false);
    }

    @Deprecated
    /* renamed from: a */
    public static void m21634a(Context context, String str) {
        m21633a(context, str, (C17035hs) null, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21633a(Context context, String str, C17035hs hsVar, String str2) {
        C17048ie ieVar = new C17048ie();
        if (TextUtils.isEmpty(str2)) {
            if (C16712au.m21784a(context).m21778b()) {
                str2 = C16712au.m21784a(context).m21774c();
            } else {
                AbstractC16662c.m22013d("do not report clicked message");
                return;
            }
        }
        ieVar.m19962b(str2);
        ieVar.m19958c("bar:click");
        ieVar.m19971a(str);
        ieVar.m19967a(false);
        C16702al.m21843a(context).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, hsVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21632a(Context context, String str, C17035hs hsVar, String str2, String str3) {
        C17048ie ieVar = new C17048ie();
        if (TextUtils.isEmpty(str3)) {
            AbstractC16662c.m22013d("do not report clicked message");
            return;
        }
        ieVar.m19962b(str3);
        ieVar.m19958c("bar:click");
        ieVar.m19971a(str);
        ieVar.m19967a(false);
        C16702al.m21843a(context).m21828a(ieVar, EnumC17022hf.Notification, false, true, hsVar, true, str2, str3);
    }

    /* renamed from: a */
    public static void m21631a(Context context, String str, String str2) {
        m21628a(context, str, str2, new C16768v());
    }

    @Deprecated
    /* renamed from: a */
    public static void m21630a(Context context, String str, String str2, AbstractC16747c cVar) {
        m21612b(context, str, str2, cVar, null, null);
    }

    /* renamed from: a */
    public static void m21628a(Context context, String str, String str2, C16768v vVar) {
        m21627a(context, str, str2, vVar, (String) null, (AbstractC16746b) null);
    }

    /* renamed from: a */
    private static void m21627a(Context context, String str, String str2, C16768v vVar, String str3, AbstractC16746b bVar) {
        m21621a((Object) context, "context");
        m21621a(str, WebAppActivity.APP_ID_KEY);
        m21621a(str2, "appToken");
        f52637k = context.getApplicationContext();
        if (f52637k == null) {
            f52637k = context;
        }
        Context context2 = f52637k;
        C17076je.m19648a(context2);
        if (!NetworkStatusReceiver.m19106a()) {
            m21567z(f52637k);
        }
        C16716ax.m21743a(f52637k).m21738a(vVar);
        C17088m.m19613a(context2).m19607a(new RunnableC16752k(str, str2, str3, bVar));
    }

    /* renamed from: a */
    public static void m21626a(Context context, String str, String str2, String str3) {
        m21627a(context, str, str2, new C16768v(), str3, (AbstractC16746b) null);
    }

    /* renamed from: a */
    public static void m21625a(Context context, String str, String str2, String str3, AbstractC16749e eVar) {
        m21627a(context, str, str2, new C16768v(), (String) null, eVar);
    }

    /* renamed from: a */
    protected static void m21624a(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (!TextUtils.isEmpty(C16712au.m21784a(context).m21774c())) {
            C17042hz hzVar = new C17042hz();
            String a = C17223v.m19084a();
            hzVar.m20054a(a);
            hzVar.m20049b(C16712au.m21784a(context).m21774c());
            hzVar.m20046c(str);
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                hzVar.m20053a(it2.next());
            }
            hzVar.m20041e(str2);
            hzVar.m20043d(context.getPackageName());
            AbstractC16662c.m22011f("cmd:" + str + ", " + a);
            C16702al.m21843a(context).m21833a((C16702al) hzVar, EnumC17022hf.Command, (C17035hs) null);
        }
    }

    /* renamed from: a */
    public static void m21623a(Context context, boolean z) {
        if (C16712au.m21784a(context).m21778b()) {
            EnumC17032hp hpVar = z ? EnumC17032hp.APP_SLEEP : EnumC17032hp.APP_WAKEUP;
            C17048ie ieVar = new C17048ie();
            ieVar.m19962b(C16712au.m21784a(context).m21774c());
            ieVar.m19958c(hpVar.f53842a);
            ieVar.m19955d(context.getPackageName());
            ieVar.m19971a(C17223v.m19084a());
            ieVar.m19967a(false);
            C16702al.m21843a(context).m21830a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null, false);
        }
    }

    /* renamed from: a */
    public static void m21622a(Context context, String[] strArr) {
        C17088m.m19613a(context).m19607a(new RunnableC16755n(strArr, context));
    }

    /* renamed from: a */
    private static void m21621a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException("param " + str + " is not nullable");
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m21620a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    /* renamed from: a */
    public static boolean m21642a(Context context) {
        return C16702al.m21843a(context).m21817c();
    }

    /* renamed from: b */
    public static List<String> m21618b(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private static void m21619b() {
        C17088m.m19613a(f52637k).m19610a(new C16692ab(f52637k), C17219s.m19098a(f52637k).m19101a(EnumC17027hk.OcVersionCheckFrequency.m20262a(), 86400), 5);
    }

    /* renamed from: b */
    public static void m21617b(Context context, int i) {
        C16702al.m21843a(context).m21845a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m21616b(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                        intent.putExtra("waker_pkgname", context.getPackageName());
                        PushMessageHandler.m21903a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static void m21615b(Context context, AbstractC16750f fVar) {
        m21593h(context);
        if (fVar != null) {
            C16745a aVar = new C16745a();
            aVar.m21565a(0L);
            aVar.m21566a();
            fVar.m21564a(aVar);
        }
    }

    /* renamed from: b */
    public static void m21614b(Context context, String str) {
        m21640a(context, 0, 0, 0, 0, str);
    }

    /* renamed from: b */
    public static void m21613b(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m21611b(context, EnumC16943ev.COMMAND_SET_ALIAS.f53232a, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m21612b(Context context, String str, String str2, AbstractC16747c cVar, String str3, AbstractC16746b bVar) {
        try {
            AbstractC16662c.m22026a(context.getApplicationContext());
            AbstractC16662c.m22011f("sdk_version = 3_8_5");
            if (cVar != null) {
                PushMessageHandler.m21895a(cVar);
            }
            if (bVar != null) {
                PushMessageHandler.m21896a(bVar);
            }
            if (C17076je.m19645b(f52637k)) {
                C16765u.m21512a(f52637k);
            }
            boolean z = C16712au.m21784a(f52637k).m21761n() != C16737c.m21688a();
            if (z || m21646E(f52637k)) {
                if (z || !C16712au.m21784a(f52637k).m21781a(str, str2) || C16712au.m21784a(f52637k).m21760o()) {
                    String a = C16800as.m21355a(6);
                    C16712au.m21784a(f52637k).m21766i();
                    C16712au.m21784a(f52637k).m21785a(C16737c.m21688a());
                    C16712au.m21784a(f52637k).m21780a(str, str2, a);
                    C16761s.C16762a.m21530a().m21522b(C16761s.f52653a);
                    m21602e(f52637k);
                    m21579n(context);
                    C17049if ifVar = new C17049if();
                    ifVar.m19933a(C17223v.m19084a());
                    ifVar.m19928b(str);
                    ifVar.m19917e(str2);
                    ifVar.m19920d(f52637k.getPackageName());
                    ifVar.m19914f(a);
                    ifVar.m19923c(C16978g.m20456a(f52637k, f52637k.getPackageName()));
                    ifVar.m19929b(C16978g.m20453b(f52637k, f52637k.getPackageName()));
                    ifVar.m19908h("3_8_5");
                    ifVar.m19937a(30805);
                    ifVar.m19936a(EnumC17036ht.Init);
                    if (!TextUtils.isEmpty(str3)) {
                        ifVar.m19911g(str3);
                    }
                    if (!C17063it.m19699g()) {
                        String g = C17000go.m20355g(f52637k);
                        if (!TextUtils.isEmpty(g)) {
                            ifVar.m19905i(C16800as.m21354a(g) + C16737c.f52602r + C17000go.m20352j(f52637k));
                        }
                    }
                    int a2 = C17000go.m20380a();
                    if (a2 >= 0) {
                        ifVar.m19924c(a2);
                    }
                    C16702al.m21843a(f52637k).m21835a(ifVar, z);
                    f52637k.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
                } else {
                    if (1 == C16770w.m21478a(f52637k)) {
                        m21621a(cVar, "callback");
                        cVar.m21562a(0L, null, C16712au.m21784a(f52637k).m21770e());
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(C16712au.m21784a(f52637k).m21770e());
                        C16770w.m21476a(f52637k, C16770w.m21473a(EnumC16943ev.COMMAND_REGISTER.f53232a, arrayList, 0L, null, null));
                    }
                    C16702al.m21843a(f52637k).m21846a();
                    if (C16712au.m21784a(f52637k).m21786a()) {
                        C17048ie ieVar = new C17048ie();
                        ieVar.m19962b(C16712au.m21784a(f52637k).m21774c());
                        ieVar.m19958c(EnumC17032hp.ClientInfoUpdate.f53842a);
                        ieVar.m19971a(C17223v.m19084a());
                        ieVar.f54108a = new HashMap();
                        ieVar.f54108a.put("app_version", C16978g.m20456a(f52637k, f52637k.getPackageName()));
                        ieVar.f54108a.put(C16737c.f52587c, Integer.toString(C16978g.m20453b(f52637k, f52637k.getPackageName())));
                        ieVar.f54108a.put("push_sdk_vn", "3_8_5");
                        ieVar.f54108a.put("push_sdk_vc", Integer.toString(30805));
                        C17000go.m20375a(f52637k, ieVar.f54108a);
                        String g2 = C16712au.m21784a(f52637k).m21768g();
                        if (!TextUtils.isEmpty(g2)) {
                            ieVar.f54108a.put("deviceid", g2);
                        }
                        C16702al.m21843a(f52637k).m21831a((C16702al) ieVar, EnumC17022hf.Notification, false, (C17035hs) null);
                    }
                    if (!AbstractC17066iw.m19695a(f52637k, "update_devId", false)) {
                        m21606d();
                        AbstractC17066iw.m19693b(f52637k, "update_devId", true);
                    }
                    String c = C17000go.m20365c(f52637k);
                    if (!TextUtils.isEmpty(c)) {
                        C17042hz hzVar = new C17042hz();
                        hzVar.m20054a(C17223v.m19084a());
                        hzVar.m20049b(str);
                        hzVar.m20046c(EnumC16943ev.COMMAND_CHK_VDEVID.f53232a);
                        ArrayList arrayList2 = new ArrayList();
                        String b = C17000go.m20369b(f52637k);
                        if (!TextUtils.isEmpty(b)) {
                            arrayList2.add(b);
                        }
                        String str4 = "";
                        if (c == null) {
                            c = str4;
                        }
                        arrayList2.add(c);
                        arrayList2.add(Build.MODEL != null ? Build.MODEL : str4);
                        if (Build.BOARD != null) {
                            str4 = Build.BOARD;
                        }
                        arrayList2.add(str4);
                        hzVar.m20052a(arrayList2);
                        C16702al.m21843a(f52637k).m21831a((C16702al) hzVar, EnumC17022hf.Command, false, (C17035hs) null);
                    }
                    if (m21642a(f52637k) && m21648C(f52637k)) {
                        C17048ie ieVar2 = new C17048ie();
                        ieVar2.m19962b(C16712au.m21784a(f52637k).m21774c());
                        ieVar2.m19958c(EnumC17032hp.PullOfflineMessage.f53842a);
                        ieVar2.m19971a(C17223v.m19084a());
                        ieVar2.m19967a(false);
                        C16702al.m21843a(f52637k).m21830a((C16702al) ieVar2, EnumC17022hf.Notification, false, (C17035hs) null, false);
                        m21649B(f52637k);
                    }
                }
                m21647D(f52637k);
                m21619b();
                m21650A(f52637k);
                m21645F(f52637k);
                C16709ar.m21793a(f52637k);
                if (!f52637k.getPackageName().equals("com.xiaomi.xmsf")) {
                    if (C16743i.m21658a() != null) {
                        C16743i.m21656a(f52637k, C16743i.m21658a());
                    }
                    AbstractC16662c.m22030a(2);
                }
                m21644G(context);
                return;
            }
            C16702al.m21843a(f52637k).m21846a();
            AbstractC16662c.m22023a("Could not send  register message within 5s repeatly .");
        } catch (Throwable th) {
            AbstractC16662c.m22020a(th);
        }
    }

    /* renamed from: b */
    protected static void m21611b(Context context, String str, String str2, String str3) {
        StringBuilder sb;
        String str4;
        EnumC16943ev evVar;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (!EnumC16943ev.COMMAND_SET_ALIAS.f53232a.equalsIgnoreCase(str) || Math.abs(System.currentTimeMillis() - m21581l(context, str2)) >= 86400000) {
            if (EnumC16943ev.COMMAND_UNSET_ALIAS.f53232a.equalsIgnoreCase(str) && m21581l(context, str2) < 0) {
                sb = new StringBuilder();
                str4 = "Don't cancel alias for ";
            } else if (EnumC16943ev.COMMAND_SET_ACCOUNT.f53232a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - m21583k(context, str2)) < DateUtils.ONE_HOUR_MILLIONS) {
                if (1 != C16770w.m21478a(context)) {
                    evVar = EnumC16943ev.COMMAND_SET_ACCOUNT;
                    C16770w.m21476a(context, C16770w.m21473a(evVar.f53232a, arrayList, 0L, null, str3));
                    return;
                }
                PushMessageHandler.m21897a(context, str3, str, 0L, null, arrayList);
            } else if (!EnumC16943ev.COMMAND_UNSET_ACCOUNT.f53232a.equalsIgnoreCase(str) || m21583k(context, str2) >= 0) {
                m21624a(context, str, arrayList, str3);
                return;
            } else {
                sb = new StringBuilder();
                str4 = "Don't cancel account for ";
            }
            sb.append(str4);
            sb.append(C16800as.m21353a(arrayList.toString(), 3));
            sb.append(" is unseted");
            AbstractC16662c.m22023a(sb.toString());
            return;
        }
        if (1 != C16770w.m21478a(context)) {
            evVar = EnumC16943ev.COMMAND_SET_ALIAS;
            C16770w.m21476a(context, C16770w.m21473a(evVar.f53232a, arrayList, 0L, null, str3));
            return;
        }
        PushMessageHandler.m21897a(context, str3, str, 0L, null, arrayList);
    }

    /* renamed from: c */
    public static List<String> m21609c(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static void m21608c(Context context, String str) {
        m21640a(context, 0, 0, 23, 59, str);
    }

    /* renamed from: c */
    public static void m21607c(Context context, String str, String str2) {
        m21611b(context, EnumC16943ev.COMMAND_UNSET_ALIAS.f53232a, str, str2);
    }

    /* renamed from: c */
    private static boolean m21610c() {
        return C17063it.m19708b();
    }

    /* renamed from: d */
    public static List<String> m21605d(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    private static void m21606d() {
        new Thread(new RunnableC16754m()).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static synchronized void m21604d(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("alias_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: d */
    public static void m21603d(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m21611b(context, EnumC16943ev.COMMAND_SET_ACCOUNT.f53232a, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public static void m21602e(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.clear();
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static synchronized void m21601e(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("alias_" + str).commit();
        }
    }

    /* renamed from: e */
    public static void m21600e(Context context, String str, String str2) {
        m21611b(context, EnumC16943ev.COMMAND_UNSET_ACCOUNT.f53232a, str, str2);
    }

    /* renamed from: f */
    public static void m21599f(Context context) {
        C16702al.m21843a(context).m21807f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static synchronized void m21598f(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("account_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: f */
    public static void m21597f(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(C16712au.m21784a(context).m21774c()) && !TextUtils.isEmpty(str)) {
            if (Math.abs(System.currentTimeMillis() - m21586j(context, str)) > 86400000) {
                C17053ij ijVar = new C17053ij();
                String a = C17223v.m19084a();
                ijVar.m19820a(a);
                ijVar.m19818b(C16712au.m21784a(context).m21774c());
                ijVar.m19816c(str);
                ijVar.m19814d(context.getPackageName());
                ijVar.m19812e(str2);
                AbstractC16662c.m22011f("cmd:" + EnumC16943ev.COMMAND_SUBSCRIBE_TOPIC + ", " + a);
                C16702al.m21843a(context).m21833a((C16702al) ijVar, EnumC17022hf.Subscription, (C17035hs) null);
            } else if (1 == C16770w.m21478a(context)) {
                PushMessageHandler.m21898a(context, str2, 0L, null, str);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                C16770w.m21476a(context, C16770w.m21473a(EnumC16943ev.COMMAND_SUBSCRIBE_TOPIC.f53232a, arrayList, 0L, null, null));
            }
        }
    }

    /* renamed from: g */
    public static void m21596g(Context context) {
        C16720ba.m21704e(context);
        C17219s.m19098a(context).m19103a();
        if (C16712au.m21784a(context).m21778b()) {
            C17055il ilVar = new C17055il();
            ilVar.m19788a(C17223v.m19084a());
            ilVar.m19785b(C16712au.m21784a(context).m21774c());
            ilVar.m19782c(C16712au.m21784a(context).m21770e());
            ilVar.m19778e(C16712au.m21784a(context).m21771d());
            ilVar.m19780d(context.getPackageName());
            C16702al.m21843a(context).m21834a(ilVar);
            PushMessageHandler.m21893b();
            PushMessageHandler.m21889c();
            C16712au.m21784a(context).m21763l();
            m21599f(context);
            m21579n(context);
            m21602e(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static synchronized void m21595g(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("account_" + str).commit();
        }
    }

    /* renamed from: g */
    public static void m21594g(Context context, String str, String str2) {
        if (C16712au.m21784a(context).m21778b()) {
            if (m21586j(context, str) < 0) {
                AbstractC16662c.m22023a("Don't cancel subscribe for " + str + " is unsubscribed");
                return;
            }
            C17057in inVar = new C17057in();
            String a = C17223v.m19084a();
            inVar.m19750a(a);
            inVar.m19748b(C16712au.m21784a(context).m21774c());
            inVar.m19746c(str);
            inVar.m19744d(context.getPackageName());
            inVar.m19742e(str2);
            AbstractC16662c.m22011f("cmd:" + EnumC16943ev.COMMAND_UNSUBSCRIBE_TOPIC + ", " + a);
            C16702al.m21843a(context).m21833a((C16702al) inVar, EnumC17022hf.UnSubscription, (C17035hs) null);
        }
    }

    /* renamed from: h */
    public static void m21593h(Context context) {
        C16702al.m21843a(context).m21823a(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static synchronized void m21592h(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("topic_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: h */
    public static void m21591h(Context context, String str, String str2) {
        C16702al.m21843a(context).m21824a(str, str2);
    }

    /* renamed from: i */
    public static void m21590i(Context context) {
        C16702al.m21843a(context).m21823a(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static synchronized void m21589i(Context context, String str) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("topic_" + str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static synchronized void m21588i(Context context, String str, String str2) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putString(C16737c.f52592h, str + C16737c.f52602r + str2);
            C17072ja.m19651a(edit);
        }
    }

    /* renamed from: j */
    public static long m21586j(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("topic_" + str, -1L);
    }

    /* renamed from: j */
    public static void m21587j(Context context) {
        C16702al.m21843a(context).m21826a((String) null, EnumC16711at.UPLOAD_HUAWEI_TOKEN, EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
    }

    /* renamed from: j */
    private static boolean m21585j(Context context, String str, String str2) {
        String y = m21568y(context);
        return TextUtils.equals(y, str + C16737c.f52602r + str2);
    }

    /* renamed from: k */
    public static long m21583k(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("account_" + str, -1L);
    }

    /* renamed from: k */
    public static void m21584k(Context context) {
        C16702al.m21843a(context).m21826a((String) null, EnumC16711at.UPLOAD_FCM_TOKEN, EnumC16739e.ASSEMBLE_PUSH_FCM);
    }

    /* renamed from: l */
    public static long m21581l(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("alias_" + str, -1L);
    }

    /* renamed from: l */
    public static void m21582l(Context context) {
        C16702al.m21843a(context).m21826a((String) null, EnumC16711at.UPLOAD_COS_TOKEN, EnumC16739e.ASSEMBLE_PUSH_COS);
    }

    /* renamed from: m */
    public static void m21580m(Context context) {
        C16702al.m21843a(context).m21826a((String) null, EnumC16711at.UPLOAD_FTOS_TOKEN, EnumC16739e.ASSEMBLE_PUSH_FTOS);
    }

    /* renamed from: n */
    public static void m21579n(Context context) {
        C16702al.m21843a(context).m21845a(-1);
    }

    /* renamed from: o */
    public static String m21578o(Context context) {
        if (C16712au.m21784a(context).m21765j()) {
            return C16712au.m21784a(context).m21770e();
        }
        return null;
    }

    /* renamed from: p */
    public static String m21577p(Context context) {
        if (C16712au.m21784a(context).m21765j()) {
            return C16712au.m21784a(context).m21767h();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public static boolean m21576q(Context context) {
        m21621a((Object) context, "context");
        return C16716ax.m21743a(context).m21732d(EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public static boolean m21575r(Context context) {
        m21621a((Object) context, "context");
        return C16716ax.m21743a(context).m21732d(EnumC16739e.ASSEMBLE_PUSH_FCM);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public static boolean m21574s(Context context) {
        m21621a((Object) context, "context");
        return C16716ax.m21743a(context).m21732d(EnumC16739e.ASSEMBLE_PUSH_COS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public static boolean m21573t(Context context) {
        return C16716ax.m21743a(context).m21732d(EnumC16739e.ASSEMBLE_PUSH_FTOS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static synchronized void m21572u(Context context) {
        synchronized (AbstractC16744j.class) {
            for (String str : m21618b(context)) {
                m21601e(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public static synchronized void m21571v(Context context) {
        synchronized (AbstractC16744j.class) {
            for (String str : m21605d(context)) {
                m21595g(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public static synchronized void m21570w(Context context) {
        synchronized (AbstractC16744j.class) {
            for (String str : m21609c(context)) {
                m21589i(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static synchronized void m21569x(Context context) {
        synchronized (AbstractC16744j.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove(C16737c.f52592h);
            C17072ja.m19651a(edit);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public static String m21568y(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString(C16737c.f52592h, "00:00-23:59");
    }

    /* renamed from: z */
    private static void m21567z(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            context.getApplicationContext().registerReceiver(new NetworkStatusReceiver(null), intentFilter);
        } catch (Throwable th) {
            AbstractC16662c.m22020a(th);
        }
    }
}
