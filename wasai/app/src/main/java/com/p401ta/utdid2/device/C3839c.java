package com.p401ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.p401ta.utdid2.p402a.p403a.C3817b;
import com.p401ta.utdid2.p402a.p403a.C3821c;
import com.p401ta.utdid2.p402a.p403a.C3822d;
import com.p401ta.utdid2.p402a.p403a.C3823e;
import com.p401ta.utdid2.p402a.p403a.C3826f;
import com.p401ta.utdid2.p404b.p405a.C3832c;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes.dex */
public class C3839c {

    /* renamed from: a */
    private C3832c f17954a;

    /* renamed from: a */
    private C3840d f17955a;

    /* renamed from: b */
    private C3832c f17956b;

    /* renamed from: h */
    private String f17959h;

    /* renamed from: i */
    private String f17960i;
    private Context mContext;

    /* renamed from: e */
    private static final Object f17952e = new Object();

    /* renamed from: a */
    private static C3839c f17951a = null;

    /* renamed from: j */
    private static final String f17953j = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: g */
    private String f17958g = null;

    /* renamed from: b */
    private Pattern f17957b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C3839c(Context context) {
        this.mContext = null;
        this.f17955a = null;
        this.f17959h = "xx_utdid_key";
        this.f17960i = "xx_utdid_domain";
        this.f17954a = null;
        this.f17956b = null;
        this.mContext = context;
        this.f17956b = new C3832c(context, f17953j, "Alvin2", false, true);
        this.f17954a = new C3832c(context, ".DataStorage", "ContextData", false, true);
        this.f17955a = new C3840d();
        this.f17959h = String.format("K_%d", Integer.valueOf(C3826f.hashCode(this.f17959h)));
        this.f17960i = String.format("D_%d", Integer.valueOf(C3826f.hashCode(this.f17960i)));
    }

    /* renamed from: c */
    private void m6336c() {
        C3832c cVar = this.f17956b;
        if (cVar != null) {
            if (C3826f.isEmpty(cVar.getString("UTDID2"))) {
                String string = this.f17956b.getString("UTDID");
                if (!C3826f.isEmpty(string)) {
                    m6334d(string);
                }
            }
            boolean z = false;
            if (!C3826f.isEmpty(this.f17956b.getString("DID"))) {
                this.f17956b.remove("DID");
                z = true;
            }
            if (!C3826f.isEmpty(this.f17956b.getString("EI"))) {
                this.f17956b.remove("EI");
                z = true;
            }
            if (!C3826f.isEmpty(this.f17956b.getString("SI"))) {
                this.f17956b.remove("SI");
                z = true;
            }
            if (z) {
                this.f17956b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C3839c m6341a(Context context) {
        if (context != null && f17951a == null) {
            synchronized (f17952e) {
                if (f17951a == null) {
                    C3839c cVar = new C3839c(context);
                    f17951a = cVar;
                    cVar.m6336c();
                }
            }
        }
        return f17951a;
    }

    /* renamed from: d */
    private void m6334d(String str) {
        C3832c cVar;
        if (m6340a(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f17956b) != null) {
                cVar.putString("UTDID2", str);
                this.f17956b.commit();
            }
        }
    }

    /* renamed from: e */
    private void m6331e(String str) {
        C3832c cVar;
        if (str != null && (cVar = this.f17954a) != null && !str.equals(cVar.getString(this.f17959h))) {
            this.f17954a.putString(this.f17959h, str);
            this.f17954a.commit();
        }
    }

    /* renamed from: f */
    private void m6330f(String str) {
        if (m6332e() && m6340a(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m6340a(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: g */
    private void m6329g(String str) {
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

    /* renamed from: h */
    private void m6328h(String str) {
        if (m6332e() && str != null) {
            m6329g(str);
        }
    }

    /* renamed from: c */
    private String m6337c() {
        C3832c cVar = this.f17956b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C3826f.isEmpty(string) || this.f17955a.m6327c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: a */
    private boolean m6340a(String str) {
        if (str != null) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f17957b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f17958g != null) {
            return this.f17958g;
        }
        return m6335d();
    }

    /* renamed from: d */
    public synchronized String m6335d() {
        this.f17958g = m6333e();
        if (!TextUtils.isEmpty(this.f17958g)) {
            return this.f17958g;
        }
        try {
            byte[] b = m6339b();
            if (b != null) {
                this.f17958g = C3817b.encodeToString(b, 2);
                m6334d(this.f17958g);
                String c = this.f17955a.m6326c(b);
                if (c != null) {
                    m6328h(c);
                    m6331e(c);
                }
                return this.f17958g;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: e */
    public synchronized String m6333e() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m6340a(string)) {
            return string;
        }
        C3841e eVar = new C3841e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C3826f.isEmpty(str)) {
            String e = eVar.m6323e(str);
            if (m6340a(e)) {
                m6330f(e);
                return e;
            }
            String d = eVar.m6324d(str);
            if (m6340a(d)) {
                String c = this.f17955a.m6327c(d);
                if (!C3826f.isEmpty(c)) {
                    m6328h(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f17955a.m6325d(str);
            if (m6340a(d2)) {
                this.f17958g = d2;
                m6334d(d2);
                m6331e(str);
                m6330f(this.f17958g);
                return this.f17958g;
            }
        } else {
            z = true;
        }
        String c2 = m6337c();
        if (m6340a(c2)) {
            String c3 = this.f17955a.m6327c(c2);
            if (z) {
                m6328h(c3);
            }
            m6330f(c2);
            m6331e(c3);
            this.f17958g = c2;
            return c2;
        }
        String string2 = this.f17954a.getString(this.f17959h);
        if (!C3826f.isEmpty(string2)) {
            String d3 = eVar.m6324d(string2);
            if (!m6340a(d3)) {
                d3 = this.f17955a.m6325d(string2);
            }
            if (m6340a(d3)) {
                String c4 = this.f17955a.m6327c(d3);
                if (!C3826f.isEmpty(d3)) {
                    this.f17958g = d3;
                    if (z) {
                        m6328h(c4);
                    }
                    m6334d(this.f17958g);
                    return this.f17958g;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private byte[] m6339b() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C3821c.getBytes(currentTimeMillis);
        byte[] bytes2 = C3821c.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C3822d.getImei(this.mContext);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(new Random().nextInt());
            str = sb.toString();
        }
        byteArrayOutputStream.write(C3821c.getBytes(C3826f.hashCode(str)), 0, 4);
        byteArrayOutputStream.write(C3821c.getBytes(C3826f.hashCode(m6338b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m6338b(byte[] bArr) throws Exception {
        Mac instance = Mac.getInstance("HmacSHA1");
        instance.init(new SecretKeySpec(C3823e.m6400a(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), instance.getAlgorithm()));
        return C3817b.encodeToString(instance.doFinal(bArr), 2);
    }

    /* renamed from: e */
    private boolean m6332e() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
