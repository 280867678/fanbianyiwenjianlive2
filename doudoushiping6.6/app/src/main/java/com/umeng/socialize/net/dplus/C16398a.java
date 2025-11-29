package com.umeng.socialize.net.dplus;

import android.content.Context;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import com.umeng.socialize.net.dplus.p431a.C16400b;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.a */
/* loaded from: classes5.dex */
public class C16398a implements UMLogDataProtocol {

    /* renamed from: A */
    public static final String f51267A = "ct";

    /* renamed from: B */
    public static final String f51268B = "stype";

    /* renamed from: C */
    public static final String f51269C = "url";

    /* renamed from: D */
    public static final String f51270D = "m_p";

    /* renamed from: E */
    public static final String f51271E = "m_u";

    /* renamed from: F */
    public static final String f51272F = "durl";

    /* renamed from: G */
    public static final String f51273G = "un";

    /* renamed from: H */
    public static final String f51274H = "up";

    /* renamed from: I */
    public static final String f51275I = "sex";

    /* renamed from: J */
    public static final String f51276J = "regn";

    /* renamed from: K */
    public static final String f51277K = "name";

    /* renamed from: L */
    public static final String f51278L = "s_dau";

    /* renamed from: M */
    public static final String f51279M = "a_b";

    /* renamed from: N */
    public static final String f51280N = "s_i";

    /* renamed from: O */
    public static final String f51281O = "position";

    /* renamed from: P */
    public static final String f51282P = "menubg";

    /* renamed from: Q */
    public static final String f51283Q = "s_s_s";

    /* renamed from: R */
    public static final String f51284R = "u_c";

    /* renamed from: S */
    public static final String f51285S = "tag";

    /* renamed from: T */
    public static final String f51286T = "result";

    /* renamed from: U */
    public static final String f51287U = "s_s_e";

    /* renamed from: V */
    public static final String f51288V = "fail";

    /* renamed from: W */
    public static final String f51289W = "cancel";

    /* renamed from: X */
    public static final String f51290X = "success";

    /* renamed from: Y */
    public static final String f51291Y = "e_m";

    /* renamed from: Z */
    public static final String f51292Z = "s_a_s";

    /* renamed from: a */
    public static final String f51293a = "s_sdk_v";

    /* renamed from: aa */
    public static final String f51294aa = "s_a_e";

    /* renamed from: ab */
    public static final String f51295ab = "s_i_s";

    /* renamed from: ac */
    public static final String f51296ac = "s_i_e";

    /* renamed from: ad */
    public static final int f51297ad = 268435456;

    /* renamed from: ae */
    public static final int f51298ae = 536870912;

    /* renamed from: af */
    public static final int f51299af = 16777216;

    /* renamed from: ag */
    public static final int f51300ag = 33554432;

    /* renamed from: ah */
    public static final int f51301ah = 65536;

    /* renamed from: ai */
    public static final int f51302ai = 5242880;

    /* renamed from: aj */
    public static final int f51303aj = 524288;

    /* renamed from: ak */
    public static final String f51304ak = "stats";

    /* renamed from: aq */
    private static boolean f51305aq = false;

    /* renamed from: ar */
    private static C16398a f51306ar = null;

    /* renamed from: b */
    public static final String f51307b = "s_pcv";

    /* renamed from: c */
    public static final String f51308c = "share";

    /* renamed from: d */
    public static final String f51309d = "header";

    /* renamed from: e */
    public static final String f51310e = "content";

    /* renamed from: f */
    public static final String f51311f = "umid";

    /* renamed from: g */
    public static final String f51312g = "imei";

    /* renamed from: h */
    public static final String f51313h = "auth";

    /* renamed from: i */
    public static final String f51314i = "dau";

    /* renamed from: j */
    public static final String f51315j = "s_e";

    /* renamed from: k */
    public static final String f51316k = "userinfo";

    /* renamed from: l */
    public static final String f51317l = "stats";

    /* renamed from: m */
    public static final String f51318m = "ts";

    /* renamed from: n */
    public static final String f51319n = "s_t";

    /* renamed from: o */
    public static final String f51320o = "pf";

    /* renamed from: p */
    public static final String f51321p = "sdkt";

    /* renamed from: q */
    public static final String f51322q = "am";

    /* renamed from: r */
    public static final String f51323r = "uid";

    /* renamed from: s */
    public static final String f51324s = "unionid";

    /* renamed from: t */
    public static final String f51325t = "aid";

    /* renamed from: u */
    public static final String f51326u = "as";

    /* renamed from: v */
    public static final String f51327v = "at";

    /* renamed from: w */
    public static final String f51328w = "sm";

    /* renamed from: x */
    public static final String f51329x = "pic";

    /* renamed from: y */
    public static final String f51330y = "picurl";

    /* renamed from: z */
    public static final String f51331z = "title";

    /* renamed from: al */
    private ArrayList<Integer> f51332al = new ArrayList<>();

    /* renamed from: am */
    private ArrayList<Integer> f51333am = new ArrayList<>();

    /* renamed from: an */
    private ArrayList<Integer> f51334an = new ArrayList<>();

    /* renamed from: ao */
    private ArrayList<Integer> f51335ao = new ArrayList<>();

    /* renamed from: ap */
    private ArrayList<Integer> f51336ap = new ArrayList<>();

    /* renamed from: as */
    private Context f51337as;

    private C16398a(Context context) {
        this.f51337as = context;
    }

    /* renamed from: a */
    public static C16398a m22953a(Context context) {
        if (f51306ar == null) {
            f51306ar = new C16398a(context);
        }
        return f51306ar;
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo22951a(Object obj, int i) {
        JSONObject a;
        if (i == 24584 && (a = m22955a()) != null) {
            JSONObject optJSONObject = a.optJSONObject("header");
            JSONObject optJSONObject2 = a.optJSONObject(f51310e);
            if (optJSONObject != null && optJSONObject2 != null) {
                C15970a.m24684a(this.f51337as, optJSONObject, optJSONObject2);
            }
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    public void mo22952a(Object obj) {
        if (this.f51332al.size() > 0) {
            C16400b.m22945a(this.f51337as).m22942a(this.f51332al, "s_e");
            this.f51332al.clear();
        }
        if (this.f51333am.size() > 0) {
            C16400b.m22945a(this.f51337as).m22942a(this.f51333am, "auth");
            this.f51333am.clear();
        }
        if (this.f51335ao.size() > 0) {
            C16400b.m22945a(this.f51337as).m22942a(this.f51335ao, "dau");
            this.f51335ao.clear();
        }
        if (this.f51334an.size() > 0) {
            C16400b.m22945a(this.f51337as).m22942a(this.f51334an, "userinfo");
            this.f51334an.clear();
        }
        if (this.f51336ap.size() > 0) {
            f51305aq = false;
            C16400b.m22945a(this.f51337as).m22942a(this.f51336ap, "stats");
            this.f51336ap.clear();
        }
    }

    /* renamed from: a */
    private JSONObject m22955a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", m22949b());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("share", new JSONObject());
            jSONObject.put(f51310e, jSONObject2);
        } catch (JSONException e) {
            C16504c.m22575c("setupReportData e=" + e.getMessage());
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x015d A[Catch: JSONException -> 0x0177, TryCatch #0 {JSONException -> 0x0177, blocks: (B:7:0x002c, B:9:0x0051, B:11:0x0064, B:13:0x0076, B:15:0x0089, B:17:0x009b, B:19:0x00ae, B:21:0x00c0, B:23:0x00d3, B:25:0x00dd, B:26:0x00e2, B:28:0x00e8, B:30:0x00f2, B:32:0x00f8, B:34:0x0102, B:36:0x0108, B:38:0x0112, B:40:0x011d, B:44:0x0128, B:46:0x013e, B:48:0x0148, B:49:0x014d, B:51:0x015d, B:53:0x0163, B:55:0x0169, B:57:0x016f), top: B:67:0x002c }] */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject mo22954a(long r23) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.net.dplus.C16398a.mo22954a(long):org.json.JSONObject");
    }

    /* renamed from: b */
    private static JSONObject m22949b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("s_sdk_v", "6.7.1");
        jSONObject.put(f51307b, C16310c.f50895i);
        return jSONObject;
    }

    /* renamed from: c */
    private double m22948c() {
        File file = new File(C16399a.f51338a + C16502a.m22597b() + "/databases/", C16399a.f51342e);
        if (file.exists()) {
            return file.length();
        }
        return 0.0d;
    }

    /* renamed from: a */
    private void m22950a(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            switch (i) {
                case C16310c.f50879A /* 24577 */:
                    C16400b.m22945a(this.f51337as).m22938d(jSONObject);
                    return;
                case C16310c.f50880B /* 24578 */:
                    C16400b.m22945a(this.f51337as).m22941a(jSONObject);
                    return;
                case C16310c.f50881C /* 24579 */:
                    C16400b.m22945a(this.f51337as).m22940b(jSONObject);
                    return;
                case C16310c.f50882D /* 24580 */:
                    C16400b.m22945a(this.f51337as).m22939c(jSONObject);
                    return;
                case C16310c.f50883E /* 24581 */:
                case C16310c.f50885G /* 24583 */:
                    C16400b.m22945a(this.f51337as).m22937e(jSONObject);
                    return;
                case C16310c.f50884F /* 24582 */:
                default:
                    C16400b.m22945a(this.f51337as).m22937e(jSONObject);
                    return;
            }
        }
    }
}
