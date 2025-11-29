package com.p232b;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BinaryRequest.java */
/* renamed from: com.b.ap */
/* loaded from: classes.dex */
public abstract class AbstractC2541ap extends AbstractC2547as {

    /* renamed from: a */
    protected Context f12492a;

    /* renamed from: b */
    protected C2651dn f12493b;

    public AbstractC2541ap(Context context, C2651dn dnVar) {
        if (context != null) {
            this.f12492a = context.getApplicationContext();
        }
        this.f12493b = dnVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static byte[] m12465a(byte[] bArr) {
        int length = bArr.length;
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    /* renamed from: m */
    private static byte[] m12464m() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(C2653do.m11724a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2660h.m11693a(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C2660h.m11693a(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2660h.m11693a(th3, "bre", "gbh");
                }
            }
        }
    }

    /* renamed from: n */
    private byte[] m12463n() {
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (mo12169e()) {
                bArr = C2638df.m11836a(this.f12492a, mo12167j());
                byteArrayOutputStream.write(m12465a(bArr));
            } else {
                bArr = new byte[]{0, 0};
            }
            byteArrayOutputStream.write(bArr);
            byte[] a = C2653do.m11724a(mo11842g());
            if (a == null || a.length <= 0) {
                a = new byte[]{0, 0};
            } else {
                byteArrayOutputStream.write(m12465a(a));
            }
            byteArrayOutputStream.write(a);
            byte[] a2 = C2653do.m11724a(mo12168f());
            if (a2 == null || a2.length <= 0) {
                a2 = new byte[]{0, 0};
            } else {
                byteArrayOutputStream.write(m12465a(a2));
            }
            byteArrayOutputStream.write(a2);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2660h.m11693a(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    C2660h.m11693a(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2660h.m11693a(th3, "bre", "gred");
                }
            }
        }
    }

    /* renamed from: o */
    private byte[] m12462o() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] h = mo11841h();
            if (!(h == null || h.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(m12465a(h));
                byteArrayOutputStream.write(h);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C2660h.m11693a(th, "bre", "grrd");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C2660h.m11693a(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2660h.m11693a(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C2660h.m11693a(th4, "bre", "grrd");
                }
            }
        }
    }

    /* renamed from: p */
    private byte[] m12461p() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] i = mo11840i();
            if (!(i == null || i.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                Context context = this.f12492a;
                byte[] a = C2643di.m11793a(i);
                byteArrayOutputStream.write(m12465a(a));
                byteArrayOutputStream.write(a);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C2660h.m11693a(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C2660h.m11693a(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2660h.m11693a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C2660h.m11693a(th4, "bre", "gred");
                }
            }
        }
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: b */
    public Map<String, String> mo11580b() {
        String f = C2627dd.m11852f(this.f12492a);
        String a = C2638df.m11838a();
        Context context = this.f12492a;
        String a2 = C2638df.m11837a(context, a, "key=" + f);
        HashMap hashMap = new HashMap();
        hashMap.put("ts", a);
        hashMap.put("key", f);
        hashMap.put("scode", a2);
        return hashMap;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: d */
    public final byte[] mo11683d() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(m12464m());
            byteArrayOutputStream.write(m12463n());
            byteArrayOutputStream.write(m12462o());
            byteArrayOutputStream.write(m12461p());
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C2660h.m11693a(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C2660h.m11693a(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C2660h.m11693a(th3, "bre", "geb");
                }
            }
        }
    }

    /* renamed from: e */
    public boolean mo12169e() {
        return true;
    }

    /* renamed from: f */
    public String mo12168f() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f12493b.m11748c(), this.f12493b.m11754a());
    }

    /* renamed from: g */
    protected String mo11842g() {
        return "2.1";
    }

    /* renamed from: h */
    public abstract byte[] mo11841h();

    /* renamed from: i */
    public abstract byte[] mo11840i();

    /* renamed from: j */
    protected boolean mo12167j() {
        return false;
    }
}
