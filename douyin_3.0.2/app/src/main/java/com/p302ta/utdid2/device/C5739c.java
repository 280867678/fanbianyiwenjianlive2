package com.p302ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.p302ta.utdid2.p303a.p304a.C5716b;
import com.p302ta.utdid2.p303a.p304a.C5721d;
import com.p302ta.utdid2.p303a.p304a.C5722e;
import com.p302ta.utdid2.p303a.p304a.C5723f;
import com.p302ta.utdid2.p303a.p304a.C5726g;
import com.p302ta.utdid2.p305b.p306a.C5732c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes2.dex */
public class C5739c {

    /* renamed from: a */
    private C5732c f30762a;

    /* renamed from: a */
    private C5740d f30763a;

    /* renamed from: b */
    private C5732c f30764b;

    /* renamed from: i */
    private String f30767i;

    /* renamed from: j */
    private String f30768j;
    private Context mContext;

    /* renamed from: e */
    private static final Object f30760e = new Object();

    /* renamed from: a */
    private static C5739c f30759a = null;

    /* renamed from: k */
    private static final String f30761k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: h */
    private String f30766h = null;

    /* renamed from: b */
    private Pattern f30765b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C5739c(Context context) {
        this.mContext = null;
        this.f30763a = null;
        this.f30767i = "xx_utdid_key";
        this.f30768j = "xx_utdid_domain";
        this.f30762a = null;
        this.f30764b = null;
        this.mContext = context;
        this.f30764b = new C5732c(context, f30761k, "Alvin2", false, true);
        this.f30762a = new C5732c(context, ".DataStorage", "ContextData", false, true);
        this.f30763a = new C5740d();
        this.f30767i = String.format("K_%d", Integer.valueOf(C5726g.m4942a(this.f30767i)));
        this.f30768j = String.format("D_%d", Integer.valueOf(C5726g.m4942a(this.f30768j)));
    }

    /* renamed from: c */
    private void m4875c() {
        C5732c cVar = this.f30764b;
        if (cVar != null) {
            if (C5726g.m4941a(cVar.getString("UTDID2"))) {
                String string = this.f30764b.getString("UTDID");
                if (!C5726g.m4941a(string)) {
                    m4872f(string);
                }
            }
            boolean z = false;
            if (!C5726g.m4941a(this.f30764b.getString("DID"))) {
                this.f30764b.remove("DID");
                z = true;
            }
            if (!C5726g.m4941a(this.f30764b.getString("EI"))) {
                this.f30764b.remove("EI");
                z = true;
            }
            if (!C5726g.m4941a(this.f30764b.getString("SI"))) {
                this.f30764b.remove("SI");
                z = true;
            }
            if (z) {
                this.f30764b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C5739c m4878a(Context context) {
        if (context != null && f30759a == null) {
            synchronized (f30760e) {
                if (f30759a == null) {
                    f30759a = new C5739c(context);
                    f30759a.m4875c();
                }
            }
        }
        return f30759a;
    }

    /* renamed from: f */
    private void m4872f(String str) {
        C5732c cVar;
        if (m4877b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f30764b) != null) {
                cVar.putString("UTDID2", str);
                this.f30764b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m4870g(String str) {
        C5732c cVar;
        if (str != null && (cVar = this.f30762a) != null && !str.equals(cVar.getString(this.f30767i))) {
            this.f30762a.putString(this.f30767i, str);
            this.f30762a.commit();
        }
    }

    /* renamed from: h */
    private void m4868h(String str) {
        if (m4873f() && m4877b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m4877b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m4866i(String str) {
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
    private void m4865j(String str) {
        if (m4873f() && str != null) {
            m4866i(str);
        }
    }

    /* renamed from: g */
    private String m4871g() {
        C5732c cVar = this.f30764b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C5726g.m4941a(string) || this.f30763a.m4864c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m4877b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f30765b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f30766h != null) {
            return this.f30766h;
        }
        return m4869h();
    }

    /* renamed from: h */
    public synchronized String m4869h() {
        this.f30766h = m4867i();
        if (!TextUtils.isEmpty(this.f30766h)) {
            return this.f30766h;
        }
        try {
            byte[] c = m4874c();
            if (c != null) {
                this.f30766h = C5716b.encodeToString(c, 2);
                m4872f(this.f30766h);
                String c2 = this.f30763a.m4863c(c);
                if (c2 != null) {
                    m4865j(c2);
                    m4870g(c2);
                }
                return this.f30766h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String m4867i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m4877b(string)) {
            return string;
        }
        C5741e eVar = new C5741e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C5726g.m4941a(str)) {
            String e = eVar.m4860e(str);
            if (m4877b(e)) {
                m4868h(e);
                return e;
            }
            String d = eVar.m4861d(str);
            if (m4877b(d)) {
                String c = this.f30763a.m4864c(d);
                if (!C5726g.m4941a(c)) {
                    m4865j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f30763a.m4862d(str);
            if (m4877b(d2)) {
                this.f30766h = d2;
                m4872f(d2);
                m4870g(str);
                m4868h(this.f30766h);
                return this.f30766h;
            }
        } else {
            z = true;
        }
        String g = m4871g();
        if (m4877b(g)) {
            String c2 = this.f30763a.m4864c(g);
            if (z) {
                m4865j(c2);
            }
            m4868h(g);
            m4870g(c2);
            this.f30766h = g;
            return g;
        }
        String string2 = this.f30762a.getString(this.f30767i);
        if (!C5726g.m4941a(string2)) {
            String d3 = eVar.m4861d(string2);
            if (!m4877b(d3)) {
                d3 = this.f30763a.m4862d(string2);
            }
            if (m4877b(d3)) {
                String c3 = this.f30763a.m4864c(d3);
                if (!C5726g.m4941a(d3)) {
                    this.f30766h = d3;
                    if (z) {
                        m4865j(c3);
                    }
                    m4872f(this.f30766h);
                    return this.f30766h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m4874c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C5721d.getBytes(currentTimeMillis);
        byte[] bytes2 = C5721d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C5722e.m4950a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C5721d.getBytes(C5726g.m4942a(str)), 0, 4);
        byteArrayOutputStream.write(C5721d.getBytes(C5726g.m4942a(m4876b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m4876b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, FileDownloadStatus.f25395b, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac instance = Mac.getInstance("HmacSHA1");
        instance.init(new SecretKeySpec(C5723f.m4944a(bArr2), instance.getAlgorithm()));
        return C5716b.encodeToString(instance.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m4873f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
