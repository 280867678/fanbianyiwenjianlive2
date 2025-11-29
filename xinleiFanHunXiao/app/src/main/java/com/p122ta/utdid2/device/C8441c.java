package com.p122ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.amazonaws.services.p025s3.internal.Constants;
import com.facebook.stetho.dumpapp.Framer;
import com.p122ta.utdid2.p123a.p124a.C8418b;
import com.p122ta.utdid2.p123a.p124a.C8423d;
import com.p122ta.utdid2.p123a.p124a.C8424e;
import com.p122ta.utdid2.p123a.p124a.C8425f;
import com.p122ta.utdid2.p123a.p124a.C8428g;
import com.p122ta.utdid2.p125b.p126a.C8434c;
import com.seven.movie.common.utils.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.signers.PSSSigner;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes12.dex */
public class C8441c {

    /* renamed from: a */
    private static C8441c f3315a;

    /* renamed from: e */
    private static final Object f3316e = new Object();

    /* renamed from: k */
    private static final String f3317k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: a */
    private C8434c f3318a;

    /* renamed from: a */
    private C8442d f3319a;

    /* renamed from: b */
    private C8434c f3320b;

    /* renamed from: i */
    private String f3323i;

    /* renamed from: j */
    private String f3324j;
    private Context mContext;

    /* renamed from: h */
    private String f3322h = null;

    /* renamed from: b */
    private Pattern f3321b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C8441c(Context context) {
        this.mContext = null;
        this.f3319a = null;
        this.f3323i = "xx_utdid_key";
        this.f3324j = "xx_utdid_domain";
        this.f3318a = null;
        this.f3320b = null;
        this.mContext = context;
        this.f3320b = new C8434c(context, f3317k, "Alvin2", false, true);
        this.f3318a = new C8434c(context, ".DataStorage", "ContextData", false, true);
        this.f3319a = new C8442d();
        this.f3323i = String.format("K_%d", Integer.valueOf(C8428g.m1284a(this.f3323i)));
        this.f3324j = String.format("D_%d", Integer.valueOf(C8428g.m1284a(this.f3324j)));
    }

    /* renamed from: c */
    private void m1217c() {
        C8434c cVar = this.f3320b;
        if (cVar != null) {
            if (C8428g.m1283a(cVar.getString("UTDID2"))) {
                String string = this.f3320b.getString("UTDID");
                if (!C8428g.m1283a(string)) {
                    m1214f(string);
                }
            }
            boolean z = false;
            if (!C8428g.m1283a(this.f3320b.getString("DID"))) {
                this.f3320b.remove("DID");
                z = true;
            }
            if (!C8428g.m1283a(this.f3320b.getString("EI"))) {
                this.f3320b.remove("EI");
                z = true;
            }
            if (!C8428g.m1283a(this.f3320b.getString("SI"))) {
                this.f3320b.remove("SI");
                z = true;
            }
            if (z) {
                this.f3320b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C8441c m1220a(Context context) {
        if (context != null && f3315a == null) {
            synchronized (f3316e) {
                if (f3315a == null) {
                    f3315a = new C8441c(context);
                    f3315a.m1217c();
                }
            }
        }
        return f3315a;
    }

    /* renamed from: f */
    private void m1214f(String str) {
        C8434c cVar;
        if (m1219b(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f3320b) != null) {
                cVar.putString("UTDID2", str);
                this.f3320b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m1212g(String str) {
        C8434c cVar;
        if (str != null && (cVar = this.f3318a) != null && !str.equals(cVar.getString(this.f3323i))) {
            this.f3318a.putString(this.f3323i, str);
            this.f3318a.commit();
        }
    }

    /* renamed from: h */
    private void m1210h(String str) {
        if (m1215f() && m1219b(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m1219b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m1208i(String str) {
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
    private void m1207j(String str) {
        if (m1215f() && str != null) {
            m1208i(str);
        }
    }

    /* renamed from: g */
    private String m1213g() {
        C8434c cVar = this.f3320b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C8428g.m1283a(string) || this.f3319a.m1206c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m1219b(String str) {
        if (str != null) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f3321b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f3322h != null) {
            return this.f3322h;
        }
        return m1211h();
    }

    /* renamed from: h */
    public synchronized String m1211h() {
        this.f3322h = m1209i();
        if (!TextUtils.isEmpty(this.f3322h)) {
            return this.f3322h;
        }
        try {
            byte[] c = m1216c();
            if (c != null) {
                this.f3322h = C8418b.encodeToString(c, 2);
                m1214f(this.f3322h);
                String c2 = this.f3319a.m1205c(c);
                if (c2 != null) {
                    m1207j(c2);
                    m1212g(c2);
                }
                return this.f3322h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String m1209i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m1219b(string)) {
            return string;
        }
        C8443e eVar = new C8443e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C8428g.m1283a(str)) {
            String e = eVar.m1202e(str);
            if (m1219b(e)) {
                m1210h(e);
                return e;
            }
            String d = eVar.m1203d(str);
            if (m1219b(d)) {
                String c = this.f3319a.m1206c(d);
                if (!C8428g.m1283a(c)) {
                    m1207j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f3319a.m1204d(str);
            if (m1219b(d2)) {
                this.f3322h = d2;
                m1214f(d2);
                m1212g(str);
                m1210h(this.f3322h);
                return this.f3322h;
            }
        } else {
            z = true;
        }
        String g = m1213g();
        if (m1219b(g)) {
            String c2 = this.f3319a.m1206c(g);
            if (z) {
                m1207j(c2);
            }
            m1210h(g);
            m1212g(c2);
            this.f3322h = g;
            return g;
        }
        String string2 = this.f3318a.getString(this.f3323i);
        if (!C8428g.m1283a(string2)) {
            String d3 = eVar.m1203d(string2);
            if (!m1219b(d3)) {
                d3 = this.f3319a.m1204d(string2);
            }
            if (m1219b(d3)) {
                String c3 = this.f3319a.m1206c(d3);
                if (!C8428g.m1283a(d3)) {
                    this.f3322h = d3;
                    if (z) {
                        m1207j(c3);
                    }
                    m1214f(this.f3322h);
                    return this.f3322h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m1216c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C8423d.getBytes(currentTimeMillis);
        byte[] bytes2 = C8423d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C8424e.m1292a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C8423d.getBytes(C8428g.m1284a(str)), 0, 4);
        byteArrayOutputStream.write(C8423d.getBytes(C8428g.m1284a(m1218b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m1218b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, Framer.ENTER_FRAME_PREFIX, -80, PSSSigner.TRAILER_IMPLICIT, -78, -117, TarConstants.LF_DIR, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance(Constants.HMAC_SHA1_ALGORITHM);
        mac.init(new SecretKeySpec(C8425f.m1286a(bArr2), mac.getAlgorithm()));
        return C8418b.encodeToString(mac.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m1215f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
