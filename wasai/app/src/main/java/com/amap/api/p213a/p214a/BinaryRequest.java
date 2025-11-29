package com.amap.api.p213a.p214a;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amap.api.a.a.iw */
/* loaded from: classes.dex */
public abstract class BinaryRequest extends AbstractC2158ja {

    /* renamed from: d */
    protected Context f10286d;

    /* renamed from: e */
    protected SDKInfo f10287e;

    /* renamed from: d */
    public abstract byte[] mo14146d();

    /* renamed from: e */
    public abstract byte[] mo14145e();

    /* renamed from: f */
    protected String mo14421f() {
        return "2.1";
    }

    /* renamed from: g */
    public boolean mo14144g() {
        return true;
    }

    /* renamed from: j */
    protected boolean mo14142j() {
        return false;
    }

    public BinaryRequest(Context context, SDKInfo glVar) {
        if (context != null) {
            this.f10286d = context.getApplicationContext();
        }
        this.f10287e = glVar;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        String f = AppInfo.m15053f(this.f10286d);
        String a = ClientInfo.m15026a();
        Context context = this.f10286d;
        String a2 = ClientInfo.m15022a(context, a, "key=" + f);
        HashMap hashMap = new HashMap();
        hashMap.put("ts", a);
        hashMap.put("key", f);
        hashMap.put("scode", a2);
        return hashMap;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public final byte[] getEntityBytes() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(m14423a());
            byteArrayOutputStream.write(m14420h());
            byteArrayOutputStream.write(m14419k());
            byteArrayOutputStream.write(m14418l());
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                BasicLogHandler.m14831a(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    BasicLogHandler.m14831a(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    BasicLogHandler.m14831a(th3, "bre", "geb");
                }
            }
        }
    }

    /* renamed from: a */
    private byte[] m14423a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(C2109gm.m14882a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                BasicLogHandler.m14831a(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    BasicLogHandler.m14831a(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    BasicLogHandler.m14831a(th3, "bre", "gbh");
                }
            }
        }
    }

    /* renamed from: h */
    public byte[] m14420h() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (mo14144g()) {
                byte[] a = ClientInfo.m15021a(this.f10286d, mo14142j());
                byteArrayOutputStream.write(m14422a(a));
                byteArrayOutputStream.write(a);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] a2 = C2109gm.m14882a(mo14421f());
            if (a2 == null || a2.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(m14422a(a2));
                byteArrayOutputStream.write(a2);
            }
            byte[] a3 = C2109gm.m14882a(mo14143i());
            if (a3 == null || a3.length <= 0) {
                byteArrayOutputStream.write(new byte[]{0, 0});
            } else {
                byteArrayOutputStream.write(m14422a(a3));
                byteArrayOutputStream.write(a3);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                BasicLogHandler.m14831a(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    BasicLogHandler.m14831a(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    BasicLogHandler.m14831a(th3, "bre", "gred");
                }
            }
        }
    }

    /* renamed from: i */
    public String mo14143i() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f10287e.m14907c(), this.f10287e.m14913a());
    }

    /* renamed from: a */
    protected byte[] m14422a(byte[] bArr) {
        int length = bArr.length;
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    /* renamed from: k */
    private byte[] m14419k() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] d = mo14146d();
            if (!(d == null || d.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(m14422a(d));
                byteArrayOutputStream.write(d);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "bre", "grrd");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                BasicLogHandler.m14831a(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    BasicLogHandler.m14831a(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    BasicLogHandler.m14831a(th4, "bre", "grrd");
                }
            }
        }
    }

    /* renamed from: l */
    private byte[] m14418l() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] e = mo14145e();
            if (!(e == null || e.length == 0)) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] a = ClientInfo.m15020a(this.f10286d, e);
                byteArrayOutputStream.write(m14422a(a));
                byteArrayOutputStream.write(a);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                BasicLogHandler.m14831a(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    BasicLogHandler.m14831a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    BasicLogHandler.m14831a(th4, "bre", "gred");
                }
            }
        }
    }
}
