package com.success.wtsecret.wtsecret;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.success.wtsecret.wtsecret.g */
/* loaded from: classes3.dex */
public class C12034g {

    /* renamed from: A */
    public static final int f40858A = 1025;

    /* renamed from: C */
    public static final int f40860C = 0;

    /* renamed from: D */
    public static final int f40861D = 1;

    /* renamed from: E */
    public static final int f40862E = 2;

    /* renamed from: F */
    public static final int f40863F = 3;

    /* renamed from: G */
    public static final int f40864G = 1;

    /* renamed from: H */
    public static final int f40865H = 2;

    /* renamed from: I */
    public static final int f40866I = 3;

    /* renamed from: J */
    public static final int f40867J = 1;

    /* renamed from: K */
    public static final int f40868K = 2;

    /* renamed from: L */
    public static final int f40869L = 3;

    /* renamed from: M */
    public static final String f40870M = "utf-8";

    /* renamed from: a */
    public static final int f40872a = 1;

    /* renamed from: b */
    public static final int f40873b = 2;

    /* renamed from: c */
    public static final int f40874c = 1001;

    /* renamed from: d */
    public static final int f40875d = 1002;

    /* renamed from: e */
    public static final int f40876e = 1003;

    /* renamed from: f */
    public static final int f40877f = 1004;

    /* renamed from: g */
    public static final int f40878g = 1005;

    /* renamed from: h */
    public static final int f40879h = 1006;

    /* renamed from: i */
    public static final int f40880i = 1007;

    /* renamed from: j */
    public static final int f40881j = 1008;

    /* renamed from: k */
    public static final int f40882k = 1009;

    /* renamed from: l */
    public static final int f40883l = 1010;

    /* renamed from: m */
    public static final int f40884m = 1011;

    /* renamed from: n */
    public static final int f40885n = 1012;

    /* renamed from: o */
    public static final int f40886o = 1013;

    /* renamed from: p */
    public static final int f40887p = 1014;

    /* renamed from: q */
    public static final int f40888q = 1015;

    /* renamed from: r */
    public static final int f40889r = 1016;

    /* renamed from: s */
    public static final int f40890s = 1017;

    /* renamed from: t */
    public static final int f40891t = 1018;

    /* renamed from: u */
    public static final int f40892u = 1019;

    /* renamed from: v */
    public static final int f40893v = 1020;

    /* renamed from: w */
    public static final int f40894w = 1021;

    /* renamed from: x */
    public static final int f40895x = 1022;

    /* renamed from: y */
    public static final int f40896y = 1023;

    /* renamed from: z */
    public static final int f40897z = 1024;

    /* renamed from: N */
    private Context f40898N;

    /* renamed from: O */
    private String f40899O;

    /* renamed from: P */
    private String f40900P;

    /* renamed from: Q */
    private String f40901Q;

    /* renamed from: R */
    private String f40902R;

    /* renamed from: S */
    private int f40903S;

    /* renamed from: T */
    private String f40904T;

    /* renamed from: U */
    private String f40905U;

    /* renamed from: V */
    private String f40906V;

    /* renamed from: W */
    private boolean f40907W;

    /* renamed from: X */
    private boolean f40908X;

    /* renamed from: B */
    public static Map<Integer, String> f40859B = new HashMap();

    /* renamed from: Y */
    private static C12034g f40871Y = new C12034g();

    static {
        f40859B.put(1001, "server");
        f40859B.put(1017, "backUpDomain");
        f40859B.put(1018, "backUpIP");
        f40859B.put(1019, "backUpBlogDomain");
        f40859B.put(1002, "viewPicture");
        f40859B.put(1003, "pictureUpload");
        f40859B.put(1004, "viewVideoM3u8");
        f40859B.put(1005, "videoCover");
        f40859B.put(1006, "videoUpLoad");
        f40859B.put(1007, "shareDomain");
        f40859B.put(1008, "userUpVideoDomain");
        f40859B.put(1009, "userCoverDomain");
        f40859B.put(1010, "patApiDomain");
        f40859B.put(1011, "patImgUpUrl");
        f40859B.put(1012, "patImgDownUrl");
        f40859B.put(1013, "viewVideoWeight");
        f40859B.put(1014, "patchDownload");
        f40859B.put(1015, "pcUpload");
        f40859B.put(1016, "patTrackUrl");
        f40859B.put(1020, "movShare");
        f40859B.put(1021, "h5Online");
        f40859B.put(1022, "viewVideoM3u8");
        f40859B.put(1023, "videoCoverAddr2");
        f40859B.put(1024, "viewVideoAddr2Weight");
        f40859B.put(1025, "louFeng");
    }

    private C12034g() {
    }

    /* renamed from: a */
    public static C12034g m31585a() {
        return f40871Y;
    }

    /* renamed from: a */
    public void m31584a(Context context, int i, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z2) {
        this.f40898N = context;
        this.f40903S = i;
        this.f40904T = str;
        this.f40905U = str2;
        this.f40899O = str3;
        this.f40902R = str4;
        this.f40900P = str5;
        this.f40901Q = str6;
        this.f40906V = str7;
        this.f40907W = z;
        this.f40908X = z2;
    }

    /* renamed from: b */
    public String m31583b() {
        return this.f40899O;
    }

    /* renamed from: c */
    public String m31582c() {
        return this.f40900P;
    }

    /* renamed from: d */
    public String m31581d() {
        return this.f40901Q;
    }

    /* renamed from: e */
    public String m31580e() {
        return this.f40902R;
    }

    /* renamed from: f */
    public int m31579f() {
        return this.f40903S;
    }

    /* renamed from: g */
    public String m31578g() {
        return this.f40904T;
    }

    /* renamed from: h */
    public String m31577h() {
        return this.f40905U;
    }

    /* renamed from: i */
    public String m31576i() {
        return this.f40906V;
    }

    /* renamed from: j */
    public Context m31575j() {
        return this.f40898N;
    }

    /* renamed from: k */
    public boolean m31574k() {
        return this.f40907W;
    }

    /* renamed from: l */
    public boolean m31573l() {
        return this.f40908X;
    }
}
