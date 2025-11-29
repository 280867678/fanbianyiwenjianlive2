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
import java.util.List;
import java.util.Set;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.e */
/* loaded from: classes2.dex */
public class IdTracker {

    /* renamed from: a */
    public static IdTracker f34825a;

    /* renamed from: b */
    public static Object f34826b = new Object();

    /* renamed from: d */
    public File f34828d;

    /* renamed from: f */
    public long f34830f;

    /* renamed from: i */
    public C5066a f34833i;

    /* renamed from: c */
    public final String f34827c = "umeng_it.cache";

    /* renamed from: e */
    public IdTracking f34829e = null;

    /* renamed from: h */
    public Set<AbstractIdTracker> f34832h = new HashSet();

    /* renamed from: g */
    public long f34831g = 86400000;

    /* compiled from: IdTracker.java */
    /* renamed from: com.umeng.commonsdk.statistics.idtracking.e$a */
    /* loaded from: classes2.dex */
    public static class C5066a {

        /* renamed from: a */
        public Context f34834a;

        /* renamed from: b */
        public Set<String> f34835b = new HashSet();

        public C5066a(Context context) {
            this.f34834a = context;
        }

        /* renamed from: a */
        public synchronized boolean m6535a(String str) {
            return !this.f34835b.contains(str);
        }

        /* renamed from: b */
        public synchronized void m6533b(String str) {
            this.f34835b.add(str);
        }

        /* renamed from: a */
        public synchronized void m6536a() {
            if (!this.f34835b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str : this.f34835b) {
                    sb.append(str);
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.m6519a(this.f34834a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* renamed from: b */
        public synchronized void m6534b() {
            String[] split;
            String string = PreferenceWrapper.m6519a(this.f34834a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f34835b.add(str);
                    }
                }
            }
        }
    }

    public IdTracker(Context context) {
        this.f34833i = null;
        this.f34828d = new File(context.getFilesDir(), "umeng_it.cache");
        this.f34833i = new C5066a(context);
        this.f34833i.m6534b();
    }

    /* renamed from: a */
    public static synchronized IdTracker m6545a(Context context) {
        IdTracker eVar;
        synchronized (IdTracker.class) {
            if (f34825a == null) {
                f34825a = new IdTracker(context);
                f34825a.m6544a(new ImeiTracker(context));
                f34825a.m6544a(new AndroidIdTracker(context));
                f34825a.m6544a(new UTDIdTracker(context));
                f34825a.m6544a(new IDMD5Tracker(context));
                f34825a.m6544a(new IDFATracker(context));
                f34825a.m6544a(new MacTracker(context));
                f34825a.m6544a(new SerialTracker());
                f34825a.m6544a(new UUIDTracker(context));
                UOPTracker qVar = new UOPTracker(context);
                if (!TextUtils.isEmpty(qVar.mo6520f())) {
                    f34825a.m6544a(qVar);
                }
                OldUMIDTracker iVar = new OldUMIDTracker(context);
                if (iVar.m6531g()) {
                    f34825a.m6544a(iVar);
                    f34825a.m6544a(new NewUMIDTracker(context));
                    iVar.m6529i();
                }
                if (SdkVersion.f34727a != 1) {
                    f34825a.m6544a(new UMTTZeroTracker(context));
                    f34825a.m6544a(new UMTTOneTracker(context));
                    f34825a.m6544a(new UMTTTwoTracker(context));
                    f34825a.m6544a(new UMTTThreeTracker(context));
                    f34825a.m6544a(new UMTTFourTracker(context));
                    f34825a.m6544a(new UMTTFiveTracker(context));
                }
                f34825a.m6540d();
            }
            eVar = f34825a;
        }
        return eVar;
    }

    /* renamed from: b */
    public synchronized IdTracking m6542b() {
        return this.f34829e;
    }

    /* renamed from: c */
    public synchronized void m6541c() {
        boolean z = false;
        for (AbstractIdTracker aVar : this.f34832h) {
            if (aVar.m6550c() && aVar.m6548e() != null && !aVar.m6548e().isEmpty()) {
                aVar.m6552a((List<IdJournal>) null);
                z = true;
            }
        }
        if (z) {
            this.f34829e.m6407b(false);
            m6539e();
        }
    }

    /* renamed from: d */
    public synchronized void m6540d() {
        IdTracking g = m6537g();
        if (g != null) {
            ArrayList<AbstractIdTracker> arrayList = new ArrayList(this.f34832h.size());
            synchronized (this) {
                this.f34829e = g;
                for (AbstractIdTracker aVar : this.f34832h) {
                    aVar.m6554a(this.f34829e);
                    if (!aVar.m6550c()) {
                        arrayList.add(aVar);
                    }
                }
                for (AbstractIdTracker aVar2 : arrayList) {
                    this.f34832h.remove(aVar2);
                }
                m6538f();
            }
        }
    }

    /* renamed from: e */
    public synchronized void m6539e() {
        if (this.f34829e != null) {
            m6543a(this.f34829e);
        }
    }

    /* renamed from: f */
    public final synchronized void m6538f() {
        IdTracking cVar = new IdTracking();
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractIdTracker aVar : this.f34832h) {
            if (aVar.m6550c()) {
                if (aVar.m6549d() != null) {
                    hashMap.put(aVar.m6551b(), aVar.m6549d());
                }
                if (aVar.m6548e() != null && !aVar.m6548e().isEmpty()) {
                    arrayList.addAll(aVar.m6548e());
                }
            }
        }
        cVar.m6410a(arrayList);
        cVar.m6409a(hashMap);
        synchronized (this) {
            this.f34829e = cVar;
        }
    }

    /* renamed from: g */
    public final IdTracking m6537g() {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        synchronized (f34826b) {
            if (!this.f34828d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f34828d);
                try {
                    try {
                        byte[] a = HelperUtils.m6641a(fileInputStream);
                        IdTracking cVar = new IdTracking();
                        new TDeserializer().m6815a(cVar, a);
                        HelperUtils.m6635c(fileInputStream);
                        return cVar;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        HelperUtils.m6635c(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.m6635c(fileInputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                HelperUtils.m6635c(fileInputStream);
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final boolean m6544a(AbstractIdTracker aVar) {
        if (this.f34833i.m6535a(aVar.m6551b())) {
            return this.f34832h.add(aVar);
        }
        if (!AnalyticsConstants.f34725d) {
            return false;
        }
        MLog.m6618d("invalid domain: " + aVar.m6551b());
        return false;
    }

    /* renamed from: a */
    public synchronized void m6546a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f34830f >= this.f34831g) {
            boolean z = false;
            for (AbstractIdTracker aVar : this.f34832h) {
                if (aVar.m6550c() && aVar.m6555a()) {
                    z = true;
                    if (!aVar.m6550c()) {
                        this.f34833i.m6533b(aVar.m6551b());
                    }
                }
            }
            if (z) {
                m6538f();
                this.f34833i.m6536a();
                m6539e();
            }
            this.f34830f = currentTimeMillis;
        }
    }

    /* renamed from: a */
    public final void m6543a(IdTracking cVar) {
        byte[] a;
        synchronized (f34826b) {
            if (cVar != null) {
                try {
                    synchronized (this) {
                        a = new TSerializer().m6814a(cVar);
                    }
                    if (a != null) {
                        HelperUtils.m6642a(this.f34828d, a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
