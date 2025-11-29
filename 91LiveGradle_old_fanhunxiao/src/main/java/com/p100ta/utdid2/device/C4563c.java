package com.p100ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.p100ta.utdid2.p101a.p102a.C4540b;
import com.p100ta.utdid2.p101a.p102a.C4545d;
import com.p100ta.utdid2.p101a.p102a.C4546e;
import com.p100ta.utdid2.p101a.p102a.C4547f;
import com.p100ta.utdid2.p101a.p102a.C4550g;
import com.p100ta.utdid2.p103b.p104a.C4556c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
public class C4563c {

    /* renamed from: a */
    private static C4563c f2064a;

    /* renamed from: e */
    private static final Object f2065e = new Object();

    /* renamed from: k */
    private static final String f2066k = (".UTSystemConfig" + File.separator + "Global");

    /* renamed from: a */
    private C4556c f2067a = null;

    /* renamed from: a */
    private C4564d f2068a = null;

    /* renamed from: b */
    private C4556c f2069b = null;

    /* renamed from: b */
    private Pattern f2070b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    /* renamed from: h */
    private String f2071h = null;

    /* renamed from: i */
    private String f2072i = "xx_utdid_key";

    /* renamed from: j */
    private String f2073j = "xx_utdid_domain";
    private Context mContext = null;

    private C4563c(Context context) {
        this.mContext = context;
        this.f2069b = new C4556c(context, f2066k, "Alvin2", false, true);
        this.f2067a = new C4556c(context, ".DataStorage", "ContextData", false, true);
        this.f2068a = new C4564d();
        this.f2072i = String.format("K_%d", Integer.valueOf(C4550g.m2204a(this.f2072i)));
        this.f2073j = String.format("D_%d", Integer.valueOf(C4550g.m2204a(this.f2073j)));
    }

    /* renamed from: c */
    private void m2280c() {
        C4556c cVar = this.f2069b;
        if (cVar != null) {
            if (C4550g.m2205a(cVar.getString("UTDID2"))) {
                String string = this.f2069b.getString("UTDID");
                if (!C4550g.m2205a(string)) {
                    m2282f(string);
                }
            }
            boolean z = false;
            if (!C4550g.m2205a(this.f2069b.getString("DID"))) {
                this.f2069b.remove("DID");
                z = true;
            }
            if (!C4550g.m2205a(this.f2069b.getString("EI"))) {
                this.f2069b.remove("EI");
                z = true;
            }
            if (!C4550g.m2205a(this.f2069b.getString("SI"))) {
                this.f2069b.remove("SI");
                z = true;
            }
            if (z) {
                this.f2069b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C4563c m2277a(Context context) {
        if (context != null && f2064a == null) {
            synchronized (f2065e) {
                if (f2064a == null) {
                    f2064a = new C4563c(context);
                    f2064a.m2280c();
                }
            }
        }
        return f2064a;
    }

    /* renamed from: f */
    private void m2282f(String str) {
        C4556c cVar;
        if (m2279b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f2069b) != null) {
                cVar.putString("UTDID2", str);
                this.f2069b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m2285g(String str) {
        C4556c cVar;
        if (str != null && (cVar = this.f2067a) != null && !str.equals(cVar.getString(this.f2072i))) {
            this.f2067a.putString(this.f2072i, str);
            this.f2067a.commit();
        }
    }

    /* renamed from: h */
    private void m2286h(String str) {
        if (m2283f() && m2279b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m2279b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m2287i(String str) {
        String str2;
        try {
            str2 = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused) {
            str2 = null;
        }
        if (!str.equals(str2)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp", str);
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: j */
    private void m2288j(String str) {
        if (m2283f() && str != null) {
            m2287i(str);
        }
    }

    /* renamed from: g */
    private String m2284g() {
        C4556c cVar = this.f2069b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C4550g.m2205a(string) || this.f2068a.mo50728c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m2279b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            return 24 == str.length() && !this.f2070b.matcher(str).find();
        }
    }

    public synchronized String getValue() {
        if (this.f2071h != null) {
            return this.f2071h;
        }
        return mo50726h();
    }

    /* renamed from: h */
    public synchronized String mo50726h() {
        this.f2071h = mo50727i();
        if (!TextUtils.isEmpty(this.f2071h)) {
            return this.f2071h;
        }
        try {
            byte[] c = m2281c();
            if (c != null) {
                this.f2071h = C4540b.encodeToString(c, 2);
                m2282f(this.f2071h);
                String c2 = this.f2068a.mo50729c(c);
                if (c2 != null) {
                    m2288j(c2);
                    m2285g(c2);
                }
                return this.f2071h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String mo50727i() {
        String str;
        String str2 = "";
        try {
            str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m2279b(str2)) {
            return str2;
        }
        C4565e eVar = new C4565e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C4550g.m2205a(str)) {
            String e = eVar.mo50732e(str);
            if (m2279b(e)) {
                m2286h(e);
                return e;
            }
            String d = eVar.mo50731d(str);
            if (m2279b(d)) {
                String c = this.f2068a.mo50728c(d);
                if (!C4550g.m2205a(c)) {
                    m2288j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f2068a.mo50730d(str);
            if (m2279b(d2)) {
                this.f2071h = d2;
                m2282f(d2);
                m2285g(str);
                m2286h(this.f2071h);
                return this.f2071h;
            }
        } else {
            z = true;
        }
        String g = m2284g();
        if (m2279b(g)) {
            String c2 = this.f2068a.mo50728c(g);
            if (z) {
                m2288j(c2);
            }
            m2286h(g);
            m2285g(c2);
            this.f2071h = g;
            return g;
        }
        String string = this.f2067a.getString(this.f2072i);
        if (!C4550g.m2205a(string)) {
            String d3 = eVar.mo50731d(string);
            if (!m2279b(d3)) {
                d3 = this.f2068a.mo50730d(string);
            }
            if (m2279b(d3)) {
                String c3 = this.f2068a.mo50728c(d3);
                if (!C4550g.m2205a(d3)) {
                    this.f2071h = d3;
                    if (z) {
                        m2288j(c3);
                    }
                    m2282f(this.f2071h);
                    return this.f2071h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m2281c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C4545d.getBytes(currentTimeMillis);
        byte[] bytes2 = C4545d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C4546e.m2196a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C4545d.getBytes(C4550g.m2204a(str)), 0, 4);
        byteArrayOutputStream.write(C4545d.getBytes(C4550g.m2204a(m2278b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m2278b(byte[] bArr) throws Exception {
        Mac instance = Mac.getInstance("HmacSHA1");
        instance.init(new SecretKeySpec(C4547f.m2202a(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), instance.getAlgorithm()));
        return C4540b.encodeToString(instance.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m2283f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
