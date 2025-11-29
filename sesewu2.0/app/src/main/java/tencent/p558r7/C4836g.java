package tencent.p558r7;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import tencent.p310j7.C2601b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.g */
/* loaded from: classes.dex */
public final class C4836g extends C4795c6 {

    /* renamed from: b */
    public Boolean f18849b;

    /* renamed from: c */
    public AbstractC4824f f18850c = C4812e.f18797a;

    /* renamed from: d */
    public Boolean f18851d;

    public C4836g(C4866i5 i5Var) {
        super(i5Var);
    }

    /* renamed from: B */
    public static final long m4255B() {
        return ((Long) C4924n3.f19164d.m4056a(null)).longValue();
    }

    /* renamed from: i */
    public static final long m4254i() {
        return ((Long) C4924n3.f19126D.m4056a(null)).longValue();
    }

    /* renamed from: A */
    public final boolean m4256A() {
        if (this.f18849b == null) {
            Boolean t = m4243t("app_measurement_lite");
            this.f18849b = t;
            if (t == null) {
                this.f18849b = Boolean.FALSE;
            }
        }
        return this.f18849b.booleanValue() || !this.f18755a.f18953e;
    }

    /* renamed from: j */
    public final String m4253j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Objects.requireNonNull(str3, "null reference");
            return str3;
        } catch (ClassNotFoundException e) {
            this.f18755a.mo4174d().f19578f.m3908b("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.f18755a.mo4174d().f19578f.m3908b("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.f18755a.mo4174d().f19578f.m3908b("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.f18755a.mo4174d().f19578f.m3908b("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    /* renamed from: k */
    public final double m4252k(String str, C4912m3 m3Var) {
        if (str == null) {
            return ((Double) m3Var.m4056a(null)).doubleValue();
        }
        String b = this.f18850c.mo4269b(str, m3Var.f19090a);
        if (TextUtils.isEmpty(b)) {
            return ((Double) m3Var.m4056a(null)).doubleValue();
        }
        try {
            return ((Double) m3Var.m4056a(Double.valueOf(Double.parseDouble(b)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) m3Var.m4056a(null)).doubleValue();
        }
    }

    /* renamed from: l */
    public final int m4251l(String str) {
        return Math.max(Math.min(m4248o(str, C4924n3.f19134H), 2000), 500);
    }

    /* renamed from: m */
    public final int m4250m() {
        C4943oa A = this.f18755a.m4178A();
        Boolean bool = A.f18755a.m4153y().f18671e;
        if (A.m3999m0() < 201500) {
            return (bool == null || bool.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    /* renamed from: n */
    public final int m4249n(String str) {
        return Math.max(Math.min(m4248o(str, C4924n3.f19136I), 100), 25);
    }

    /* renamed from: o */
    public final int m4248o(String str, C4912m3 m3Var) {
        if (str == null) {
            return ((Integer) m3Var.m4056a(null)).intValue();
        }
        String b = this.f18850c.mo4269b(str, m3Var.f19090a);
        if (TextUtils.isEmpty(b)) {
            return ((Integer) m3Var.m4056a(null)).intValue();
        }
        try {
            return ((Integer) m3Var.m4056a(Integer.valueOf(Integer.parseInt(b)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) m3Var.m4056a(null)).intValue();
        }
    }

    /* renamed from: p */
    public final int m4247p(String str, C4912m3 m3Var, int i, int i2) {
        return Math.max(Math.min(m4248o(str, m3Var), i2), i);
    }

    /* renamed from: q */
    public final long m4246q() {
        C4776b bVar = this.f18755a.f18954f;
        return 61000L;
    }

    /* renamed from: r */
    public final long m4245r(String str, C4912m3 m3Var) {
        if (str == null) {
            return ((Long) m3Var.m4056a(null)).longValue();
        }
        String b = this.f18850c.mo4269b(str, m3Var.f19090a);
        if (TextUtils.isEmpty(b)) {
            return ((Long) m3Var.m4056a(null)).longValue();
        }
        try {
            return ((Long) m3Var.m4056a(Long.valueOf(Long.parseLong(b)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) m3Var.m4056a(null)).longValue();
        }
    }

    /* renamed from: s */
    public final Bundle m4244s() {
        try {
            if (this.f18755a.f18949a.getPackageManager() == null) {
                this.f18755a.mo4174d().f19578f.m3909a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a = C2601b.m7801a(this.f18755a.f18949a).m7804a(this.f18755a.f18949a.getPackageName(), RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            if (a != null) {
                return a.metaData;
            }
            this.f18755a.mo4174d().f19578f.m3909a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.f18755a.mo4174d().f19578f.m3908b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* renamed from: t */
    public final Boolean m4243t(String str) {
        C5817h0.m2436n(str);
        Bundle s = m4244s();
        if (s == null) {
            this.f18755a.mo4174d().f19578f.m3909a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!s.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(s.getBoolean(str));
        }
    }

    /* renamed from: u */
    public final boolean m4242u() {
        Boolean t = m4243t("google_analytics_adid_collection_enabled");
        return t == null || t.booleanValue();
    }

    /* renamed from: v */
    public final boolean m4241v(String str, C4912m3 m3Var) {
        if (str == null) {
            return ((Boolean) m3Var.m4056a(null)).booleanValue();
        }
        String b = this.f18850c.mo4269b(str, m3Var.f19090a);
        if (TextUtils.isEmpty(b)) {
            return ((Boolean) m3Var.m4056a(null)).booleanValue();
        }
        return ((Boolean) m3Var.m4056a(Boolean.valueOf("1".equals(b)))).booleanValue();
    }

    /* renamed from: w */
    public final boolean m4240w(String str) {
        return "1".equals(this.f18850c.mo4269b(str, "gaia_collection_enabled"));
    }

    /* renamed from: x */
    public final boolean m4239x() {
        Boolean t = m4243t("google_analytics_automatic_screen_reporting_enabled");
        return t == null || t.booleanValue();
    }

    /* renamed from: y */
    public final boolean m4238y() {
        C4776b bVar = this.f18755a.f18954f;
        Boolean t = m4243t("firebase_analytics_collection_deactivated");
        return t != null && t.booleanValue();
    }

    /* renamed from: z */
    public final boolean m4237z(String str) {
        return "1".equals(this.f18850c.mo4269b(str, "measurement.event_sampling_enabled"));
    }
}
