package com.umeng.commonsdk.statistics.p410d;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p408b.C16140a;
import com.umeng.commonsdk.statistics.p408b.C16141b;
import com.umeng.commonsdk.statistics.p409c.AbstractC16176g;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.umeng.commonsdk.statistics.d.a */
/* loaded from: classes3.dex */
public class C16178a implements AbstractC16176g {

    /* renamed from: i */
    private static C16178a f50321i;

    /* renamed from: a */
    private boolean f50322a = false;

    /* renamed from: b */
    private int f50323b = -1;

    /* renamed from: c */
    private int f50324c = -1;

    /* renamed from: d */
    private int f50325d = -1;

    /* renamed from: e */
    private float f50326e = 0.0f;

    /* renamed from: f */
    private float f50327f = 0.0f;

    /* renamed from: g */
    private String f50328g = null;

    /* renamed from: h */
    private Context f50329h;

    /* renamed from: a */
    public static synchronized C16178a m23764a(Context context) {
        C16178a aVar;
        synchronized (C16178a.class) {
            if (f50321i == null) {
                f50321i = new C16178a(context, C15970a.m24685a(context, "client_test", (String) null), Integer.valueOf(C15970a.m24685a(context, "test_report_interval", "0")).intValue());
            }
            aVar = f50321i;
        }
        return aVar;
    }

    private C16178a(Context context, String str, int i) {
        this.f50329h = null;
        this.f50329h = context;
        m23762a(str, i);
    }

    /* renamed from: b */
    private float m23759b(String str, int i) {
        int i2 = i * 2;
        if (str == null) {
            return 0.0f;
        }
        return Integer.valueOf(str.substring(i2, i2 + 5), 16).intValue() / 1048576.0f;
    }

    /* renamed from: a */
    public void m23762a(String str, int i) {
        this.f50324c = i;
        String a = C16140a.m23870a(this.f50329h);
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(str)) {
            this.f50322a = false;
            return;
        }
        try {
            this.f50326e = m23759b(a, 12);
            this.f50327f = m23759b(a, 6);
            if (str.startsWith("SIG7")) {
                m23760b(str);
            } else if (str.startsWith("FIXED")) {
                m23757c(str);
            }
        } catch (Exception e) {
            this.f50322a = false;
            C16115d.m23947e("v:" + str, e);
        }
    }

    /* renamed from: a */
    public static boolean m23763a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\|");
        if (split.length != 6) {
            return false;
        }
        if (split[0].startsWith("SIG7") && split[1].split(C16737c.f52602r).length == split[5].split(C16737c.f52602r).length) {
            return true;
        }
        if (split[0].startsWith("FIXED")) {
            int length = split[5].split(C16737c.f52602r).length;
            int parseInt = Integer.parseInt(split[1]);
            if (length >= parseInt && parseInt >= 1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m23760b(String str) {
        float[] fArr;
        if (str != null) {
            String[] split = str.split("\\|");
            float f = 0.0f;
            if (this.f50326e > (split[2].equals("SIG13") ? Float.valueOf(split[3]).floatValue() : 0.0f)) {
                this.f50322a = false;
                return;
            }
            int[] iArr = null;
            if (split[0].equals("SIG7")) {
                String[] split2 = split[1].split(C16737c.f52602r);
                fArr = new float[split2.length];
                for (int i = 0; i < split2.length; i++) {
                    fArr[i] = Float.valueOf(split2[i]).floatValue();
                }
            } else {
                fArr = null;
            }
            if (split[4].equals("RPT")) {
                this.f50328g = "RPT";
                String[] split3 = split[5].split(C16737c.f52602r);
                iArr = new int[split3.length];
                for (int i2 = 0; i2 < split3.length; i2++) {
                    iArr[i2] = Integer.valueOf(split3[i2]).intValue();
                }
            } else if (split[4].equals("DOM")) {
                this.f50322a = true;
                this.f50328g = "DOM";
                try {
                    String[] split4 = split[5].split(C16737c.f52602r);
                    iArr = new int[split4.length];
                    for (int i3 = 0; i3 < split4.length; i3++) {
                        iArr[i3] = Integer.valueOf(split4[i3]).intValue();
                    }
                } catch (Exception unused) {
                }
            }
            int i4 = 0;
            while (true) {
                if (i4 >= fArr.length) {
                    i4 = -1;
                    break;
                }
                f += fArr[i4];
                if (this.f50327f < f) {
                    break;
                }
                i4++;
            }
            if (i4 != -1) {
                this.f50322a = true;
                this.f50325d = i4 + 1;
                if (iArr != null) {
                    this.f50323b = iArr[i4];
                    return;
                }
                return;
            }
            this.f50322a = false;
        }
    }

    /* renamed from: c */
    private void m23757c(String str) {
        if (str != null) {
            String[] split = str.split("\\|");
            float f = 0.0f;
            if (split[2].equals("SIG13")) {
                f = Float.valueOf(split[3]).floatValue();
            }
            if (this.f50326e > f) {
                this.f50322a = false;
                return;
            }
            int intValue = split[0].equals("FIXED") ? Integer.valueOf(split[1]).intValue() : -1;
            int[] iArr = null;
            if (split[4].equals("RPT")) {
                this.f50328g = "RPT";
                String[] split2 = split[5].split(C16737c.f52602r);
                iArr = new int[split2.length];
                for (int i = 0; i < split2.length; i++) {
                    iArr[i] = Integer.valueOf(split2[i]).intValue();
                }
            } else if (split[4].equals("DOM")) {
                this.f50328g = "DOM";
                this.f50322a = true;
                try {
                    String[] split3 = split[5].split(C16737c.f52602r);
                    iArr = new int[split3.length];
                    for (int i2 = 0; i2 < split3.length; i2++) {
                        iArr[i2] = Integer.valueOf(split3[i2]).intValue();
                    }
                } catch (Exception unused) {
                }
            }
            if (intValue != -1) {
                this.f50322a = true;
                this.f50325d = intValue;
                if (iArr != null) {
                    this.f50323b = iArr[intValue - 1];
                    return;
                }
                return;
            }
            this.f50322a = false;
        }
    }

    /* renamed from: a */
    public boolean m23765a() {
        return this.f50322a;
    }

    /* renamed from: b */
    public int m23761b() {
        return this.f50323b;
    }

    /* renamed from: c */
    public int m23758c() {
        return this.f50324c;
    }

    /* renamed from: d */
    public int m23756d() {
        return this.f50325d;
    }

    /* renamed from: e */
    public String m23755e() {
        return !this.f50322a ? "error" : String.valueOf(this.f50325d);
    }

    /* renamed from: f */
    public String m23754f() {
        return this.f50328g;
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16176g
    /* renamed from: a */
    public void mo23725a(C16141b.C16142a aVar) {
        m23762a(aVar.m23839a("client_test", null), Integer.valueOf(aVar.m23839a("test_report_interval", "0")).intValue());
    }

    public String toString() {
        return " p13:" + this.f50326e + " p07:" + this.f50327f + " policy:" + this.f50323b + " interval:" + this.f50324c;
    }
}
