package com.p331ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.p331ta.utdid2.p332a.p333a.C6788b;
import com.p331ta.utdid2.p332a.p333a.C6793d;
import com.p331ta.utdid2.p332a.p333a.C6794e;
import com.p331ta.utdid2.p332a.p333a.C6795f;
import com.p331ta.utdid2.p332a.p333a.C6798g;
import com.p331ta.utdid2.p334b.p335a.C6804c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes2.dex */
public class C6811c {

    /* renamed from: a */
    private C6804c f34395a;

    /* renamed from: a */
    private C6812d f34396a;

    /* renamed from: b */
    private C6804c f34397b;

    /* renamed from: i */
    private String f34400i;

    /* renamed from: j */
    private String f34401j;
    private Context mContext;

    /* renamed from: e */
    private static final Object f34393e = new Object();

    /* renamed from: a */
    private static C6811c f34392a = null;

    /* renamed from: k */
    private static final String f34394k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: h */
    private String f34399h = null;

    /* renamed from: b */
    private Pattern f34398b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C6811c(Context context) {
        this.mContext = null;
        this.f34396a = null;
        this.f34400i = "xx_utdid_key";
        this.f34401j = "xx_utdid_domain";
        this.f34395a = null;
        this.f34397b = null;
        this.mContext = context;
        this.f34397b = new C6804c(context, f34394k, "Alvin2", false, true);
        this.f34395a = new C6804c(context, ".DataStorage", "ContextData", false, true);
        this.f34396a = new C6812d();
        this.f34400i = String.format("K_%d", Integer.valueOf(C6798g.m4858a(this.f34400i)));
        this.f34401j = String.format("D_%d", Integer.valueOf(C6798g.m4858a(this.f34401j)));
    }

    /* renamed from: c */
    private void m4791c() {
        C6804c cVar = this.f34397b;
        if (cVar != null) {
            if (C6798g.m4857a(cVar.getString("UTDID2"))) {
                String string = this.f34397b.getString("UTDID");
                if (!C6798g.m4857a(string)) {
                    m4788f(string);
                }
            }
            boolean z = false;
            if (!C6798g.m4857a(this.f34397b.getString("DID"))) {
                this.f34397b.remove("DID");
                z = true;
            }
            if (!C6798g.m4857a(this.f34397b.getString("EI"))) {
                this.f34397b.remove("EI");
                z = true;
            }
            if (!C6798g.m4857a(this.f34397b.getString("SI"))) {
                this.f34397b.remove("SI");
                z = true;
            }
            if (z) {
                this.f34397b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C6811c m4794a(Context context) {
        if (context != null && f34392a == null) {
            synchronized (f34393e) {
                if (f34392a == null) {
                    f34392a = new C6811c(context);
                    f34392a.m4791c();
                }
            }
        }
        return f34392a;
    }

    /* renamed from: f */
    private void m4788f(String str) {
        C6804c cVar;
        if (m4793b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f34397b) != null) {
                cVar.putString("UTDID2", str);
                this.f34397b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m4786g(String str) {
        C6804c cVar;
        if (str != null && (cVar = this.f34395a) != null && !str.equals(cVar.getString(this.f34400i))) {
            this.f34395a.putString(this.f34400i, str);
            this.f34395a.commit();
        }
    }

    /* renamed from: h */
    private void m4784h(String str) {
        if (m4789f() && m4793b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m4793b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m4782i(String str) {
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
    private void m4781j(String str) {
        if (m4789f() && str != null) {
            m4782i(str);
        }
    }

    /* renamed from: g */
    private String m4787g() {
        C6804c cVar = this.f34397b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C6798g.m4857a(string) || this.f34396a.m4780c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m4793b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f34398b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f34399h != null) {
            return this.f34399h;
        }
        return m4785h();
    }

    /* renamed from: h */
    public synchronized String m4785h() {
        this.f34399h = m4783i();
        if (!TextUtils.isEmpty(this.f34399h)) {
            return this.f34399h;
        }
        try {
            byte[] c = m4790c();
            if (c != null) {
                this.f34399h = C6788b.encodeToString(c, 2);
                m4788f(this.f34399h);
                String c2 = this.f34396a.m4779c(c);
                if (c2 != null) {
                    m4781j(c2);
                    m4786g(c2);
                }
                return this.f34399h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String m4783i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m4793b(string)) {
            return string;
        }
        C6813e eVar = new C6813e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C6798g.m4857a(str)) {
            String e = eVar.m4776e(str);
            if (m4793b(e)) {
                m4784h(e);
                return e;
            }
            String d = eVar.m4777d(str);
            if (m4793b(d)) {
                String c = this.f34396a.m4780c(d);
                if (!C6798g.m4857a(c)) {
                    m4781j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f34396a.m4778d(str);
            if (m4793b(d2)) {
                this.f34399h = d2;
                m4788f(d2);
                m4786g(str);
                m4784h(this.f34399h);
                return this.f34399h;
            }
        } else {
            z = true;
        }
        String g = m4787g();
        if (m4793b(g)) {
            String c2 = this.f34396a.m4780c(g);
            if (z) {
                m4781j(c2);
            }
            m4784h(g);
            m4786g(c2);
            this.f34399h = g;
            return g;
        }
        String string2 = this.f34395a.getString(this.f34400i);
        if (!C6798g.m4857a(string2)) {
            String d3 = eVar.m4777d(string2);
            if (!m4793b(d3)) {
                d3 = this.f34396a.m4778d(string2);
            }
            if (m4793b(d3)) {
                String c3 = this.f34396a.m4780c(d3);
                if (!C6798g.m4857a(d3)) {
                    this.f34399h = d3;
                    if (z) {
                        m4781j(c3);
                    }
                    m4788f(this.f34399h);
                    return this.f34399h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m4790c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C6793d.getBytes(currentTimeMillis);
        byte[] bytes2 = C6793d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C6794e.m4866a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C6793d.getBytes(C6798g.m4858a(str)), 0, 4);
        byteArrayOutputStream.write(C6793d.getBytes(C6798g.m4858a(m4792b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m4792b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, FileDownloadStatus.f27579b, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac instance = Mac.getInstance("HmacSHA1");
        instance.init(new SecretKeySpec(C6795f.m4860a(bArr2), instance.getAlgorithm()));
        return C6788b.encodeToString(instance.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m4789f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
