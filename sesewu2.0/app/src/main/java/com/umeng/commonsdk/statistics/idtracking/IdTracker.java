package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.TDeserializer;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.proto.IdJournal;
import com.umeng.commonsdk.statistics.proto.IdTracking;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.e */
/* loaded from: classes.dex */
public class IdTracker {

    /* renamed from: a */
    public static final long f4645a = 86400000;

    /* renamed from: b */
    public static IdTracker f4646b;

    /* renamed from: j */
    private static Object f4647j = new Object();

    /* renamed from: d */
    private File f4649d;

    /* renamed from: f */
    private long f4651f;

    /* renamed from: i */
    private C0731a f4654i;

    /* renamed from: c */
    private final String f4648c = "umeng_it.cache";

    /* renamed from: e */
    private IdTracking f4650e = null;

    /* renamed from: h */
    private Set<AbstractIdTracker> f4653h = new HashSet();

    /* renamed from: g */
    private long f4652g = 86400000;

    /* compiled from: IdTracker.java */
    /* renamed from: com.umeng.commonsdk.statistics.idtracking.e$a */
    /* loaded from: classes.dex */
    public static class C0731a {

        /* renamed from: a */
        private Context f4655a;

        /* renamed from: b */
        private Set<String> f4656b = new HashSet();

        public C0731a(Context context) {
            this.f4655a = context;
        }

        /* renamed from: a */
        public synchronized boolean m10234a(String str) {
            return !this.f4656b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m10232b(String str) {
            this.f4656b.add(str);
        }

        /* renamed from: c */
        public void m10231c(String str) {
            this.f4656b.remove(str);
        }

        /* renamed from: a */
        public synchronized void m10235a() {
            if (!this.f4656b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f4656b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.getDefault(this.f4655a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: b */
        public synchronized void m10233b() {
            String[] split;
            String string = PreferenceWrapper.getDefault(this.f4655a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f4656b.add(str);
                    }
                }
            }
        }
    }

    public IdTracker(Context context) {
        this.f4654i = null;
        this.f4649d = new File(context.getFilesDir(), "umeng_it.cache");
        C0731a aVar = new C0731a(context);
        this.f4654i = aVar;
        aVar.m10233b();
    }

    /* renamed from: a */
    public static synchronized IdTracker m10245a(Context context) {
        IdTracker eVar;
        synchronized (IdTracker.class) {
            if (f4646b == null) {
                IdTracker eVar2 = new IdTracker(context);
                f4646b = eVar2;
                eVar2.m10244a(new ImeiTracker(context));
                f4646b.m10244a(new AndroidIdTracker(context));
                f4646b.m10244a(new UTDIdTracker(context));
                f4646b.m10244a(new IDMD5Tracker(context));
                f4646b.m10244a(new IDFATracker(context));
                f4646b.m10244a(new MacTracker(context));
                f4646b.m10244a(new SerialTracker());
                f4646b.m10244a(new UUIDTracker(context));
                UOPTracker qVar = new UOPTracker(context);
                if (!TextUtils.isEmpty(qVar.mo10218f())) {
                    f4646b.m10244a(qVar);
                }
                OldUMIDTracker iVar = new OldUMIDTracker(context);
                if (iVar.m10229g()) {
                    f4646b.m10244a(iVar);
                    f4646b.m10244a(new NewUMIDTracker(context));
                    iVar.m10227i();
                }
                if (SdkVersion.SDK_TYPE != 1) {
                    f4646b.m10244a(new UMTTZeroTracker(context));
                    f4646b.m10244a(new UMTTOneTracker(context));
                    f4646b.m10244a(new UMTTTwoTracker(context));
                    f4646b.m10244a(new UMTTThreeTracker(context));
                    f4646b.m10244a(new UMTTFourTracker(context));
                    f4646b.m10244a(new UMTTFiveTracker(context));
                }
                f4646b.m10239e();
            }
            eVar = f4646b;
        }
        return eVar;
    }

    /* renamed from: g */
    private synchronized void m10237g() {
        IdTracking cVar = new IdTracking();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractIdTracker aVar : this.f4653h) {
            if (aVar.m10251c()) {
                if (aVar.m10250d() != null) {
                    hashMap.put(aVar.m10252b(), aVar.m10250d());
                }
                if (aVar.m10249e() != null && !aVar.m10249e().isEmpty()) {
                    arrayList.addAll(aVar.m10249e());
                }
            }
        }
        cVar.m10113a(arrayList);
        cVar.m10112a(hashMap);
        synchronized (this) {
            this.f4650e = cVar;
        }
    }

    /* renamed from: h */
    private IdTracking m10236h() {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        synchronized (f4647j) {
            if (!this.f4649d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f4649d);
                try {
                    try {
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        IdTracking cVar = new IdTracking();
                        new TDeserializer().m10545a(cVar, readStreamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return cVar;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th;
            }
        }
    }

    /* renamed from: b */
    public synchronized IdTracking m10242b() {
        return this.f4650e;
    }

    /* renamed from: c */
    public String m10241c() {
        return null;
    }

    /* renamed from: d */
    public synchronized void m10240d() {
        boolean z = false;
        for (AbstractIdTracker aVar : this.f4653h) {
            if (aVar.m10251c() && aVar.m10249e() != null && !aVar.m10249e().isEmpty()) {
                aVar.m10253a((List<IdJournal>) null);
                z = true;
            }
        }
        if (z) {
            this.f4650e.m10109b(false);
            m10238f();
        }
    }

    /* renamed from: e */
    public synchronized void m10239e() {
        IdTracking h = m10236h();
        if (h != null) {
            ArrayList arrayList = new ArrayList(this.f4653h.size());
            synchronized (this) {
                this.f4650e = h;
                for (AbstractIdTracker aVar : this.f4653h) {
                    aVar.m10255a(this.f4650e);
                    if (!aVar.m10251c()) {
                        arrayList.add(aVar);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f4653h.remove((AbstractIdTracker) it.next());
                }
                m10237g();
            }
        }
    }

    /* renamed from: f */
    public synchronized void m10238f() {
        IdTracking cVar = this.f4650e;
        if (cVar != null) {
            m10243a(cVar);
        }
    }

    /* renamed from: a */
    private boolean m10244a(AbstractIdTracker aVar) {
        if (this.f4654i.m10234a(aVar.m10252b())) {
            return this.f4653h.add(aVar);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        StringBuilder T = outline.m3646T("invalid domain: ");
        T.append(aVar.m10252b());
        MLog.m10346w(T.toString());
        return false;
    }

    /* renamed from: a */
    public void m10246a(long j) {
        this.f4652g = j;
    }

    /* renamed from: a */
    public synchronized void m10247a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f4651f >= this.f4652g) {
            boolean z = false;
            for (AbstractIdTracker aVar : this.f4653h) {
                if (aVar.m10251c() && aVar.m10257a()) {
                    z = true;
                    if (!aVar.m10251c()) {
                        this.f4654i.m10232b(aVar.m10252b());
                    }
                }
            }
            if (z) {
                m10237g();
                this.f4654i.m10235a();
                m10238f();
            }
            this.f4651f = currentTimeMillis;
        }
    }

    /* renamed from: a */
    private void m10243a(IdTracking cVar) {
        byte[] a;
        synchronized (f4647j) {
            if (cVar != null) {
                try {
                    synchronized (this) {
                        a = new TSerializer().m10532a(cVar);
                    }
                    if (a != null) {
                        HelperUtils.writeFile(this.f4649d, a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
