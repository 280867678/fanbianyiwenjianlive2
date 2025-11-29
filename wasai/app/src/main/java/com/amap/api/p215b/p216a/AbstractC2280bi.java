package com.amap.api.p215b.p216a;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BinaryRequest.java */
/* renamed from: com.amap.api.b.a.bi */
/* loaded from: classes.dex */
public abstract class AbstractC2280bi extends AbstractC2290bm {

    /* renamed from: a */
    protected Context f11141a;

    /* renamed from: b */
    protected C2366r f11142b;

    /* renamed from: c */
    public abstract byte[] mo13214c();

    /* renamed from: f */
    public abstract byte[] mo13211f();

    /* renamed from: g */
    protected String mo13210g() {
        return "2.1";
    }

    /* renamed from: i */
    public boolean m13423i() {
        return true;
    }

    /* renamed from: l */
    protected boolean m13420l() {
        return false;
    }

    public AbstractC2280bi(Context context, C2366r rVar) {
        if (context != null) {
            this.f11141a = context.getApplicationContext();
        }
        this.f11142b = rVar;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d */
    public Map<String, String> mo13249d() {
        String f = C2344j.m13229f(this.f11141a);
        String a = C2354l.m13208a();
        Context context = this.f11141a;
        String a2 = C2354l.m13204a(context, a, "key=" + f);
        HashMap hashMap = new HashMap();
        hashMap.put("ts", a);
        hashMap.put("key", f);
        hashMap.put("scode", a2);
        return hashMap;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: h */
    public final byte[] mo13245h() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(m13425a());
            byteArrayOutputStream.write(m13422j());
            byteArrayOutputStream.write(m13419r());
            byteArrayOutputStream.write(m13418s());
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2222ab.m13687a(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C2222ab.m13687a(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2222ab.m13687a(th3, "bre", "geb");
                }
            }
        }
    }

    /* renamed from: a */
    private byte[] m13425a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(C2369s.m13085a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2222ab.m13687a(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C2222ab.m13687a(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2222ab.m13687a(th3, "bre", "gbh");
                }
            }
        }
    }

    /* renamed from: j */
    public byte[] m13422j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (m13423i()) {
                byte[] a = C2354l.m13203a(this.f11141a, m13420l());
                byteArrayOutputStream.write(m13424a(a));
                byteArrayOutputStream.write(a);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] a2 = C2369s.m13085a(mo13210g());
            if (a2 == null || a2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(m13424a(a2));
                byteArrayOutputStream.write(a2);
            }
            byte[] a3 = C2369s.m13085a(m13421k());
            if (a3 == null || a3.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(m13424a(a3));
                byteArrayOutputStream.write(a3);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2222ab.m13687a(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    C2222ab.m13687a(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2222ab.m13687a(th3, "bre", "gred");
                }
            }
        }
    }

    /* renamed from: k */
    public String m13421k() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f11142b.m13110c(), this.f11142b.m13116a());
    }

    /* renamed from: a */
    protected byte[] m13424a(byte[] bArr) {
        int length = bArr.length;
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    /* renamed from: r */
    private byte[] m13419r() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] c = mo13214c();
            if (!(c == null || c.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(m13424a(c));
                byteArrayOutputStream.write(c);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C2222ab.m13687a(th, "bre", "grrd");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C2222ab.m13687a(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2222ab.m13687a(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C2222ab.m13687a(th4, "bre", "grrd");
                }
            }
        }
    }

    /* renamed from: s */
    private byte[] m13418s() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] f = mo13211f();
            if (!(f == null || f.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] a = C2354l.m13202a(this.f11141a, f);
                byteArrayOutputStream.write(m13424a(a));
                byteArrayOutputStream.write(a);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C2222ab.m13687a(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C2222ab.m13687a(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2222ab.m13687a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C2222ab.m13687a(th4, "bre", "gred");
                }
            }
        }
    }
}
