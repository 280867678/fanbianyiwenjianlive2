package com.amap.api.p215b.p216a;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p219d.ServiceSettings;
import com.p416ut.device.AidConstants;
import java.util.Map;

/* renamed from: com.amap.api.b.a.a */
/* loaded from: classes.dex */
public abstract class BasicHandler<T, V> extends AbstractC2290bm {

    /* renamed from: a */
    protected T f10946a;

    /* renamed from: d */
    protected Context f10949d;

    /* renamed from: b */
    protected int f10947b = 1;

    /* renamed from: c */
    protected String f10948c = "";

    /* renamed from: i */
    private int f10951i = 1;

    /* renamed from: e */
    protected String f10950e = "";

    /* renamed from: a */
    protected abstract V mo13272a(String str) throws C2384a;

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d */
    public Map<String, String> mo13249d() {
        return null;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: e */
    public Map<String, String> mo13212e() {
        return null;
    }

    /* renamed from: f */
    protected V mo13247f() {
        return null;
    }

    public BasicHandler(Context context, T t) {
        m13712a(context, t);
    }

    /* renamed from: a */
    private void m13712a(Context context, T t) {
        this.f10949d = context;
        this.f10946a = t;
        this.f10947b = 1;
        m13385b(ServiceSettings.m13005c().m13006b());
        m13387a(ServiceSettings.m13005c().m13007a());
    }

    /* renamed from: a */
    public String m13714a() {
        return this.f10950e;
    }

    /* renamed from: b */
    public String m13710b() {
        String d_ = mo13213d_();
        if (d_ == null) {
            return null;
        }
        try {
            int indexOf = d_.indexOf(".com/");
            int indexOf2 = d_.indexOf("?");
            if (indexOf2 == -1) {
                return d_.substring(indexOf + 5);
            }
            return d_.substring(indexOf + 5, indexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    protected V m13711a(byte[] bArr) throws C2384a {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            C2325co.m13318a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        C2325co.m13314b(str);
        return mo13272a(str);
    }

    /* renamed from: c */
    public V m13708c() throws C2384a {
        if (this.f10946a == null) {
            return null;
        }
        try {
            return m13707g();
        } catch (C2384a e) {
            C2308c.m13344a(m13710b(), m13714a(), e);
            throw e;
        }
    }

    /* renamed from: g */
    private V m13707g() throws C2384a {
        V v = null;
        int i = 0;
        while (i < this.f10947b) {
            try {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        int e = ServiceSettings.m13005c().m13003e();
                        C2360o.m13147a().m13146a(this.f10949d);
                        C2287bl a = C2287bl.m13391a(false);
                        m13386a(C2365q.m13123a(this.f10949d));
                        byte[] a2 = m13713a(e, a, this);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        v = m13709b(a2);
                        C2308c.m13347a(this.f10949d, m13710b(), currentTimeMillis2 - currentTimeMillis, true);
                        i = this.f10947b;
                    } catch (C2343i e2) {
                        C2308c.m13347a(this.f10949d, m13710b(), System.currentTimeMillis() - currentTimeMillis, false);
                        i++;
                        if (i < this.f10947b) {
                            try {
                                Thread.sleep(this.f10951i * AidConstants.EVENT_REQUEST_STARTED);
                            } catch (InterruptedException unused) {
                                if (!AMapException.ERROR_CONNECTION.equals(e2.getMessage()) && !AMapException.ERROR_SOCKET.equals(e2.getMessage()) && !AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                                    throw new C2384a(e2.m13242a(), 1, e2.m13238c());
                                }
                                throw new C2384a("http或socket连接失败 - ConnectionException", 1, e2.m13238c());
                            }
                        } else {
                            mo13247f();
                            if (!AMapException.ERROR_CONNECTION.equals(e2.getMessage()) && !AMapException.ERROR_SOCKET.equals(e2.getMessage()) && !AMapException.ERROR_UNKNOWN.equals(e2.m13242a()) && !AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                                throw new C2384a(e2.m13242a(), 1, e2.m13238c());
                            }
                            throw new C2384a("http或socket连接失败 - ConnectionException", 1, e2.m13238c());
                        }
                    } catch (C2384a e3) {
                        C2308c.m13347a(this.f10949d, m13710b(), System.currentTimeMillis() - currentTimeMillis, false);
                        i++;
                        if (i >= this.f10947b) {
                            throw e3;
                        }
                    }
                } catch (C2384a e4) {
                    throw e4;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                throw new C2384a("未知错误");
            }
        }
        return v;
    }

    /* renamed from: a */
    protected byte[] m13713a(int i, C2287bl blVar, AbstractC2290bm bmVar) throws C2343i {
        C2292bo boVar;
        if (i == 1) {
            boVar = blVar.m13428a(bmVar, false);
        } else {
            boVar = i == 2 ? blVar.m13428a(bmVar, true) : null;
        }
        if (boVar == null) {
            return null;
        }
        byte[] bArr = boVar.f11169a;
        this.f10950e = boVar.f11172d;
        return bArr;
    }

    /* renamed from: b */
    private V m13709b(byte[] bArr) throws C2384a {
        return m13711a(bArr);
    }
}
