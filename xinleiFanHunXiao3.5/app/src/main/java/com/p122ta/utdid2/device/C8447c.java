package com.p122ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.amazonaws.services.p025s3.internal.Constants;
import com.facebook.stetho.dumpapp.Framer;
import com.p122ta.utdid2.p123a.p124a.C8424b;
import com.p122ta.utdid2.p123a.p124a.C8429d;
import com.p122ta.utdid2.p123a.p124a.C8430e;
import com.p122ta.utdid2.p123a.p124a.C8431f;
import com.p122ta.utdid2.p123a.p124a.C8434g;
import com.p122ta.utdid2.p125b.p126a.C8440c;
import com.seven.movie.common.utils.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes9.dex */
public class C8447c {

    /* renamed from: a */
    private static C8447c f3313a;

    /* renamed from: e */
    private static final Object f3314e = new Object();

    /* renamed from: k */
    private static final String f3315k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: a */
    private C8440c f3316a;

    /* renamed from: a */
    private C8448d f3317a;

    /* renamed from: b */
    private C8440c f3318b;

    /* renamed from: i */
    private String f3321i;

    /* renamed from: j */
    private String f3322j;
    private Context mContext;

    /* renamed from: h */
    private String f3320h = null;

    /* renamed from: b */
    private Pattern f3319b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C8447c(Context context) {
        this.mContext = null;
        this.f3317a = null;
        this.f3321i = "xx_utdid_key";
        this.f3322j = "xx_utdid_domain";
        this.f3316a = null;
        this.f3318b = null;
        this.mContext = context;
        this.f3318b = new C8440c(context, f3315k, "Alvin2", false, true);
        this.f3316a = new C8440c(context, ".DataStorage", "ContextData", false, true);
        this.f3317a = new C8448d();
        this.f3321i = String.format("K_%d", Integer.valueOf(C8434g.m1157a(this.f3321i)));
        this.f3322j = String.format("D_%d", Integer.valueOf(C8434g.m1157a(this.f3322j)));
    }

    /* renamed from: c */
    private void m1090c() {
        C8440c cVar = this.f3318b;
        if (cVar != null) {
            if (C8434g.m1156a(cVar.getString("UTDID2"))) {
                String string = this.f3318b.getString("UTDID");
                if (!C8434g.m1156a(string)) {
                    m1087f(string);
                }
            }
            boolean z = false;
            if (!C8434g.m1156a(this.f3318b.getString("DID"))) {
                this.f3318b.remove("DID");
                z = true;
            }
            if (!C8434g.m1156a(this.f3318b.getString("EI"))) {
                this.f3318b.remove("EI");
                z = true;
            }
            if (!C8434g.m1156a(this.f3318b.getString("SI"))) {
                this.f3318b.remove("SI");
                z = true;
            }
            if (z) {
                this.f3318b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C8447c m1093a(Context context) {
        if (context != null && f3313a == null) {
            synchronized (f3314e) {
                if (f3313a == null) {
                    f3313a = new C8447c(context);
                    f3313a.m1090c();
                }
            }
        }
        return f3313a;
    }

    /* renamed from: f */
    private void m1087f(String str) {
        C8440c cVar;
        if (m1092b(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f3318b) != null) {
                cVar.putString("UTDID2", str);
                this.f3318b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m1085g(String str) {
        C8440c cVar;
        if (str != null && (cVar = this.f3316a) != null && !str.equals(cVar.getString(this.f3321i))) {
            this.f3316a.putString(this.f3321i, str);
            this.f3316a.commit();
        }
    }

    /* renamed from: h */
    private void m1083h(String str) {
        if (m1088f() && m1092b(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m1092b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m1081i(String str) {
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
    private void m1080j(String str) {
        if (m1088f() && str != null) {
            m1081i(str);
        }
    }

    /* renamed from: g */
    private String m1086g() {
        C8440c cVar = this.f3318b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C8434g.m1156a(string) || this.f3317a.m1079c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m1092b(String str) {
        if (str != null) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f3319b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f3320h != null) {
            return this.f3320h;
        }
        return m1084h();
    }

    /* renamed from: h */
    public synchronized String m1084h() {
        this.f3320h = m1082i();
        if (!TextUtils.isEmpty(this.f3320h)) {
            return this.f3320h;
        }
        try {
            byte[] c = m1089c();
            if (c != null) {
                this.f3320h = C8424b.encodeToString(c, 2);
                m1087f(this.f3320h);
                String c2 = this.f3317a.m1078c(c);
                if (c2 != null) {
                    m1080j(c2);
                    m1085g(c2);
                }
                return this.f3320h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String m1082i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m1092b(string)) {
            return string;
        }
        C8449e eVar = new C8449e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C8434g.m1156a(str)) {
            String e = eVar.m1075e(str);
            if (m1092b(e)) {
                m1083h(e);
                return e;
            }
            String d = eVar.m1076d(str);
            if (m1092b(d)) {
                String c = this.f3317a.m1079c(d);
                if (!C8434g.m1156a(c)) {
                    m1080j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f3317a.m1077d(str);
            if (m1092b(d2)) {
                this.f3320h = d2;
                m1087f(d2);
                m1085g(str);
                m1083h(this.f3320h);
                return this.f3320h;
            }
        } else {
            z = true;
        }
        String g = m1086g();
        if (m1092b(g)) {
            String c2 = this.f3317a.m1079c(g);
            if (z) {
                m1080j(c2);
            }
            m1083h(g);
            m1085g(c2);
            this.f3320h = g;
            return g;
        }
        String string2 = this.f3316a.getString(this.f3321i);
        if (!C8434g.m1156a(string2)) {
            String d3 = eVar.m1076d(string2);
            if (!m1092b(d3)) {
                d3 = this.f3317a.m1077d(string2);
            }
            if (m1092b(d3)) {
                String c3 = this.f3317a.m1079c(d3);
                if (!C8434g.m1156a(d3)) {
                    this.f3320h = d3;
                    if (z) {
                        m1080j(c3);
                    }
                    m1087f(this.f3320h);
                    return this.f3320h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m1089c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C8429d.getBytes(currentTimeMillis);
        byte[] bytes2 = C8429d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C8430e.m1165a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C8429d.getBytes(C8434g.m1157a(str)), 0, 4);
        byteArrayOutputStream.write(C8429d.getBytes(C8434g.m1157a(m1091b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m1091b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, Framer.ENTER_FRAME_PREFIX, -80, -68, -78, -117, TarConstants.LF_DIR, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac instance = Mac.getInstance(Constants.HMAC_SHA1_ALGORITHM);
        instance.init(new SecretKeySpec(C8431f.m1159a(bArr2), instance.getAlgorithm()));
        return C8424b.encodeToString(instance.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m1088f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
