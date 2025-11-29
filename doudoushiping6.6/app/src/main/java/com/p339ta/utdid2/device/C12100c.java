package com.p339ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.p165d.C4782a;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.p339ta.utdid2.p340a.p341a.C12077b;
import com.p339ta.utdid2.p340a.p341a.C12082d;
import com.p339ta.utdid2.p340a.p341a.C12083e;
import com.p339ta.utdid2.p340a.p341a.C12084f;
import com.p339ta.utdid2.p340a.p341a.C12087g;
import com.p339ta.utdid2.p342b.p343a.C12093c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ta.utdid2.device.c */
/* loaded from: classes5.dex */
public class C12100c {

    /* renamed from: a */
    private C12093c f41055a;

    /* renamed from: a */
    private C12101d f41056a;

    /* renamed from: b */
    private C12093c f41057b;

    /* renamed from: i */
    private String f41060i;

    /* renamed from: j */
    private String f41061j;
    private Context mContext;

    /* renamed from: e */
    private static final Object f41053e = new Object();

    /* renamed from: a */
    private static C12100c f41052a = null;

    /* renamed from: k */
    private static final String f41054k = ".UTSystemConfig" + File.separator + "Global";

    /* renamed from: h */
    private String f41059h = null;

    /* renamed from: b */
    private Pattern f41058b = Pattern.compile("[^0-9a-zA-Z=/+]+");

    private C12100c(Context context) {
        this.mContext = null;
        this.f41056a = null;
        this.f41060i = "xx_utdid_key";
        this.f41061j = "xx_utdid_domain";
        this.f41055a = null;
        this.f41057b = null;
        this.mContext = context;
        this.f41057b = new C12093c(context, f41054k, "Alvin2", false, true);
        this.f41055a = new C12093c(context, ".DataStorage", "ContextData", false, true);
        this.f41056a = new C12101d();
        this.f41060i = String.format("K_%d", Integer.valueOf(C12087g.m31454a(this.f41060i)));
        this.f41061j = String.format("D_%d", Integer.valueOf(C12087g.m31454a(this.f41061j)));
    }

    /* renamed from: c */
    private void m31387c() {
        C12093c cVar = this.f41057b;
        if (cVar != null) {
            if (C12087g.m31453a(cVar.getString("UTDID2"))) {
                String string = this.f41057b.getString("UTDID");
                if (!C12087g.m31453a(string)) {
                    m31384f(string);
                }
            }
            boolean z = false;
            if (!C12087g.m31453a(this.f41057b.getString("DID"))) {
                this.f41057b.remove("DID");
                z = true;
            }
            if (!C12087g.m31453a(this.f41057b.getString("EI"))) {
                this.f41057b.remove("EI");
                z = true;
            }
            if (!C12087g.m31453a(this.f41057b.getString("SI"))) {
                this.f41057b.remove("SI");
                z = true;
            }
            if (z) {
                this.f41057b.commit();
            }
        }
    }

    /* renamed from: a */
    public static C12100c m31390a(Context context) {
        if (context != null && f41052a == null) {
            synchronized (f41053e) {
                if (f41052a == null) {
                    f41052a = new C12100c(context);
                    f41052a.m31387c();
                }
            }
        }
        return f41052a;
    }

    /* renamed from: f */
    private void m31384f(String str) {
        C12093c cVar;
        if (m31389b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f41057b) != null) {
                cVar.putString("UTDID2", str);
                this.f41057b.commit();
            }
        }
    }

    /* renamed from: g */
    private void m31382g(String str) {
        C12093c cVar;
        if (str != null && (cVar = this.f41055a) != null && !str.equals(cVar.getString(this.f41060i))) {
            this.f41055a.putString(this.f41060i, str);
            this.f41055a.commit();
        }
    }

    /* renamed from: h */
    private void m31380h(String str) {
        if (m31385f() && m31389b(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
                } catch (Exception unused) {
                }
                if (!m31389b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk", str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m31378i(String str) {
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
    private void m31377j(String str) {
        if (m31385f() && str != null) {
            m31378i(str);
        }
    }

    /* renamed from: g */
    private String m31383g() {
        C12093c cVar = this.f41057b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString("UTDID2");
        if (C12087g.m31453a(string) || this.f41056a.m31376c(string) == null) {
            return null;
        }
        return string;
    }

    /* renamed from: b */
    private boolean m31389b(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f41058b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public synchronized String getValue() {
        if (this.f41059h != null) {
            return this.f41059h;
        }
        return m31381h();
    }

    /* renamed from: h */
    public synchronized String m31381h() {
        this.f41059h = m31379i();
        if (!TextUtils.isEmpty(this.f41059h)) {
            return this.f41059h;
        }
        try {
            byte[] c = m31386c();
            if (c != null) {
                this.f41059h = C12077b.encodeToString(c, 2);
                m31384f(this.f41059h);
                String c2 = this.f41056a.m31375c(c);
                if (c2 != null) {
                    m31377j(c2);
                    m31382g(c2);
                }
                return this.f41059h;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: i */
    public synchronized String m31379i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), "mqBRboGZkQPcAkyk");
        } catch (Exception unused) {
        }
        if (m31389b(string)) {
            return string;
        }
        C12102e eVar = new C12102e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
        } catch (Exception unused2) {
            str = null;
        }
        if (!C12087g.m31453a(str)) {
            String e = eVar.m31372e(str);
            if (m31389b(e)) {
                m31380h(e);
                return e;
            }
            String d = eVar.m31373d(str);
            if (m31389b(d)) {
                String c = this.f41056a.m31376c(d);
                if (!C12087g.m31453a(c)) {
                    m31377j(c);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), "dxCRMxhQkdGePGnp");
                    } catch (Exception unused3) {
                    }
                }
            }
            String d2 = this.f41056a.m31374d(str);
            if (m31389b(d2)) {
                this.f41059h = d2;
                m31384f(d2);
                m31382g(str);
                m31380h(this.f41059h);
                return this.f41059h;
            }
        } else {
            z = true;
        }
        String g = m31383g();
        if (m31389b(g)) {
            String c2 = this.f41056a.m31376c(g);
            if (z) {
                m31377j(c2);
            }
            m31380h(g);
            m31382g(c2);
            this.f41059h = g;
            return g;
        }
        String string2 = this.f41055a.getString(this.f41060i);
        if (!C12087g.m31453a(string2)) {
            String d3 = eVar.m31373d(string2);
            if (!m31389b(d3)) {
                d3 = this.f41056a.m31374d(string2);
            }
            if (m31389b(d3)) {
                String c3 = this.f41056a.m31376c(d3);
                if (!C12087g.m31453a(d3)) {
                    this.f41059h = d3;
                    if (z) {
                        m31377j(c3);
                    }
                    m31384f(this.f41059h);
                    return this.f41059h;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private byte[] m31386c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = C12082d.getBytes(currentTimeMillis);
        byte[] bytes2 = C12082d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = C12083e.m31462a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C12082d.getBytes(C12087g.m31454a(str)), 0, 4);
        byteArrayOutputStream.write(C12082d.getBytes(C12087g.m31454a(m31388b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static String m31388b(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, C4782a.f14067a, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, WatchPreEvent.CHIOCE, -122, 64, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance(Constants.f8359l);
        mac.init(new SecretKeySpec(C12084f.m31456a(bArr2), mac.getAlgorithm()));
        return C12077b.encodeToString(mac.doFinal(bArr), 2);
    }

    /* renamed from: f */
    private boolean m31385f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
