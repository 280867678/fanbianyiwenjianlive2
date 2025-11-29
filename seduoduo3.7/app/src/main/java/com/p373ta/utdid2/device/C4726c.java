package com.p373ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.p373ta.utdid2.p374a.p375a.C4703b;
import com.p373ta.utdid2.p374a.p375a.C4708d;
import com.p373ta.utdid2.p374a.p375a.C4709e;
import com.p373ta.utdid2.p374a.p375a.C4710f;
import com.p373ta.utdid2.p374a.p375a.C4713g;
import com.p373ta.utdid2.p376b.p377a.C4719c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes2.dex */
public class C4726c {

    /* renamed from: a */
    public C4719c f33139a;

    /* renamed from: a */
    public C4727d f33140a;

    /* renamed from: b */
    public C4719c f33141b;

    /* renamed from: i */
    public String f33144i;

    /* renamed from: j */
    public String f33145j;
    public Context mContext;

    /* renamed from: e */
    public static final Object f33137e = new Object();

    /* renamed from: a */
    public static C4726c f33136a = null;

    /* renamed from: k */
    public static final String f33138k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: h */
    public String f33143h = null;

    /* renamed from: b */
    public Pattern f33142b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    public C4726c(Context context) {
        this.mContext = null;
        this.f33140a = null;
        this.f33144i = "xx_utdid_key";
        this.f33145j = "xx_utdid_domain";
        this.f33139a = null;
        this.f33141b = null;
        this.mContext = context;
        this.f33141b = new C4719c(context, f33138k, "Alvin2", false, true);
        this.f33139a = new C4719c(context, ".DataStorage", "ContextData", false, true);
        this.f33140a = new C4727d();
        this.f33144i = String.format("K_%d", Integer.valueOf(C4713g.m8302a(this.f33144i)));
        this.f33145j = String.format("D_%d", Integer.valueOf(C4713g.m8302a(this.f33145j)));
    }

    /* renamed from: a */
    public static C4726c m8238a(Context context) {
        if (context != null && f33136a == null) {
            synchronized (f33137e) {
                if (f33136a == null) {
                    f33136a = new C4726c(context);
                    f33136a.m8235c();
                }
            }
        }
        return f33136a;
    }

    /* renamed from: b */
    private boolean m8237b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f33142b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private void m8235c() {
        C4719c cVar = this.f33141b;
        if (cVar != null) {
            if (C4713g.m8301a(cVar.getString("UTDID2"))) {
                String string = this.f33141b.getString("UTDID");
                if (!C4713g.m8301a(string)) {
                    m8232f(string);
                }
            }
            boolean z = false;
            if (!C4713g.m8301a(this.f33141b.getString("DID"))) {
                this.f33141b.remove("DID");
                z = true;
            }
            if (!C4713g.m8301a(this.f33141b.getString("EI"))) {
                this.f33141b.remove("EI");
                z = true;
            }
            if (!C4713g.m8301a(this.f33141b.getString("SI"))) {
                this.f33141b.remove("SI");
                z = true;
            }
            if (z) {
                this.f33141b.commit();
            }
        }
    }

    /* renamed from: f */
    private void m8232f(String str) {
        C4719c cVar;
        if (m8237b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f33141b) != null) {
                cVar.putString("UTDID2", str);
                this.f33141b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m8230g(String str) {
        C4719c cVar;
        if (str != null && (cVar = this.f33139a) != null && !str.equals(cVar.getString(this.f33144i))) {
            this.f33139a.putString(this.f33144i, str);
            this.f33139a.commit();
        }
    }

    /* renamed from: h */
    private void m8228h(String str) {
        if (m8233f() && m8237b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m8237b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m8226i(String str) {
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
    private void m8225j(String str) {
        if (m8233f() && str != null) {
            m8226i(str);
        }
    }

    public synchronized String getValue() {
        if (this.f33143h != null) {
            return this.f33143h;
        }
        return m8229h();
    }

    /* renamed from: i */
    public synchronized String m8227i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m8237b(string)) {
            return string;
        }
        C4728e eVar = new C4728e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C4713g.m8301a(str)) {
            String e = eVar.m8220e(str);
            if (m8237b(e)) {
                m8228h(e);
                return e;
            }
            String d = eVar.m8221d(str);
            if (m8237b(d)) {
                String c = this.f33140a.m8224c(d);
                if (!C4713g.m8301a(c)) {
                    m8225j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f33140a.m8222d(str);
            if (m8237b(d2)) {
                this.f33143h = d2;
                m8232f(d2);
                m8230g(str);
                m8228h(this.f33143h);
                return this.f33143h;
            }
        } else {
            z = true;
        }
        String g = m8231g();
        if (m8237b(g)) {
            String c2 = this.f33140a.m8224c(g);
            if (z) {
                m8225j(c2);
            }
            m8228h(g);
            m8230g(c2);
            this.f33143h = g;
            return g;
        }
        String string2 = this.f33139a.getString(this.f33144i);
        if (!C4713g.m8301a(string2)) {
            String d3 = eVar.m8221d(string2);
            if (!m8237b(d3)) {
                d3 = this.f33140a.m8222d(string2);
            }
            if (m8237b(d3)) {
                String c3 = this.f33140a.m8224c(d3);
                if (!C4713g.m8301a(d3)) {
                    this.f33143h = d3;
                    if (z) {
                        m8225j(c3);
                    }
                    m8232f(this.f33143h);
                    return this.f33143h;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m8236b(byte[] bArr) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(C4710f.m8304a(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return C4703b.encodeToString(mac.doFinal(bArr), 2);
    }

    /* renamed from: g */
    private String m8231g() {
        C4719c cVar = this.f33141b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C4713g.m8301a(string) || this.f33140a.m8224c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: f */
    private boolean m8233f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }

    /* renamed from: h */
    public synchronized String m8229h() {
        this.f33143h = m8227i();
        if (!TextUtils.isEmpty(this.f33143h)) {
            return this.f33143h;
        }
        try {
            byte[] c = m8234c();
            if (c != null) {
                this.f33143h = C4703b.encodeToString(c, 2);
                m8232f(this.f33143h);
                String c2 = this.f33140a.m8223c(c);
                if (c2 != null) {
                    m8225j(c2);
                    m8230g(c2);
                }
                return this.f33143h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m8234c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C4708d.getBytes(currentTimeMillis);
        byte[] bytes2 = C4708d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C4709e.m8310a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C4708d.getBytes(C4713g.m8302a(str)), 0, 4);
        byteArrayOutputStream.write(C4708d.getBytes(C4713g.m8302a(m8236b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }
}
