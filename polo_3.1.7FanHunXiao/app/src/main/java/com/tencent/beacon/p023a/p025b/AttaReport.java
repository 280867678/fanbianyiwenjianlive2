package com.tencent.beacon.p023a.p025b;

import android.os.Build;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.HttpMethod;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.beacon.a.b.d */
/* loaded from: classes2.dex */
public class AttaReport {

    /* renamed from: a */
    public static volatile AttaReport f9806a;

    /* renamed from: b */
    public static final Map<String, String> f9807b = new LinkedHashMap();

    /* renamed from: c */
    public boolean f9808c = false;

    /* renamed from: d */
    public boolean f9809d = false;

    /* compiled from: AttaReport.java */
    /* renamed from: com.tencent.beacon.a.b.d$a */
    /* loaded from: classes2.dex */
    public class C3264a implements Callback<BResponse> {
        public C3264a(AttaReport dVar) {
        }

        @Override // com.tencent.beacon.base.net.p031a.Callback
        /* renamed from: a */
        public void mo985a(NetFailure eVar) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo983a(BResponse aVar) {
            ELog.m12910a("AttaReport", "net ret: " + aVar.toString(), new Object[0]);
        }
    }

    /* compiled from: AttaReport.java */
    /* renamed from: com.tencent.beacon.a.b.d$b */
    /* loaded from: classes2.dex */
    public class RunnableC3265b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f9810b;

        /* renamed from: c */
        public final /* synthetic */ String f9811c;

        /* renamed from: d */
        public final /* synthetic */ Throwable f9812d;

        /* renamed from: e */
        public final /* synthetic */ Callback f9813e;

        public RunnableC3265b(String str, String str2, Throwable th, Callback bVar) {
            this.f9810b = str;
            this.f9811c = str2;
            this.f9812d = th;
            this.f9813e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (AttaReport.this) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(AttaReport.f9807b);
                linkedHashMap.put("error_code", this.f9810b);
                linkedHashMap.put("error_msg", this.f9811c);
                linkedHashMap.put("error_stack_full", CoreUtils.m12929a(this.f9812d));
                linkedHashMap.put("_dc", String.valueOf(Math.random()));
                BeaconNet.m12758c().m12766a(HttpRequestEntity.m12872b().m12859b("https://h.trace.qq.com/kv").m12861a("atta").m12860a(linkedHashMap).m12862a(HttpMethod.POST).m12864a()).m12875a(this.f9813e);
                ELog.m12899d("[atta] upload a new error, errorCode: %s, message: %s, stack: %s", this.f9810b, this.f9811c, CoreUtils.m12929a(this.f9812d));
            }
        }
    }

    /* renamed from: b */
    public static synchronized AttaReport m13056b() {
        AttaReport dVar;
        synchronized (AttaReport.class) {
            if (f9806a == null) {
                synchronized (AttaReport.class) {
                    if (f9806a == null) {
                        f9806a = new AttaReport();
                    }
                }
            }
            dVar = f9806a;
        }
        return dVar;
    }

    /* renamed from: d */
    private synchronized void m13054d() {
        if (!this.f9808c) {
            f9807b.put("attaid", "00400014144");
            f9807b.put("token", "6478159937");
            f9807b.put("error_code", "");
            f9807b.put("platform", "Android");
            f9807b.put("uin", DeviceInfo.m12984k().m12991d());
            Map<String, String> map = f9807b;
            map.put("model", Build.BOARD + ConstantUtils.PLACEHOLDER_STR_ONE + Build.MODEL);
            f9807b.put("os", DeviceInfo.m12984k().m12975t());
            f9807b.put("error_msg", "");
            f9807b.put("error_stack_full", "");
            f9807b.put("app_version", AppInfo.m13033a());
            f9807b.put("sdk_version", BeaconInfo.m13006d().m13001i());
            f9807b.put("product_id", BeaconInfo.m13006d().m13004f());
            f9807b.put("_dc", "");
            this.f9808c = true;
        }
    }

    /* renamed from: c */
    public boolean m13055c() {
        if (this.f9809d) {
            return true;
        }
        if (ELog.m12912a()) {
            return false;
        }
        String d = DeviceInfo.m12984k().m12991d();
        return !TextUtils.isEmpty(d) && ((double) Math.abs(d.hashCode() % 10000)) < 100.0d;
    }

    /* renamed from: a */
    public void m13057a(boolean z) {
        this.f9809d = z;
    }

    /* renamed from: a */
    public synchronized void m13060a(String str, String str2) {
        m13059a(str, str2, null);
    }

    /* renamed from: a */
    public synchronized void m13059a(String str, String str2, Throwable th) {
        m13058a(str, str2, th, new C3264a(this));
    }

    /* renamed from: a */
    public synchronized void m13058a(String str, String str2, Throwable th, Callback<BResponse> bVar) {
        if (m13055c()) {
            if (!this.f9808c) {
                m13054d();
            }
            if (TextUtils.isEmpty(str)) {
                ELog.m12904b("[atta] errorCode isn't valid value!", new Object[0]);
            } else {
                AbsAsyncTask.m13063a().mo13048a(new RunnableC3265b(str, str2, th, bVar));
            }
        }
    }
}
