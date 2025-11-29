package cn.jpush.android.p163v;

import android.text.TextUtils;
import cn.jpush.android.p144d.C1356d;
import com.p416ut.device.AidConstants;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.v.c */
/* loaded from: classes.dex */
public class C1508c {

    /* renamed from: A */
    private String f7214A;

    /* renamed from: B */
    private String f7215B;

    /* renamed from: C */
    private int f7216C;

    /* renamed from: D */
    private int f7217D;

    /* renamed from: E */
    private int f7218E;

    /* renamed from: F */
    private int f7219F;

    /* renamed from: G */
    private int f7220G;

    /* renamed from: H */
    private long f7221H;

    /* renamed from: I */
    private int f7222I;

    /* renamed from: J */
    private int f7223J;

    /* renamed from: K */
    private boolean f7224K;

    /* renamed from: L */
    private boolean f7225L;

    /* renamed from: M */
    private String f7226M;

    /* renamed from: N */
    private int f7227N;

    /* renamed from: O */
    private int f7228O;

    /* renamed from: P */
    private int f7229P;

    /* renamed from: Q */
    private String f7230Q;

    /* renamed from: R */
    private String f7231R;

    /* renamed from: S */
    private String f7232S;

    /* renamed from: T */
    private String f7233T;

    /* renamed from: U */
    private String f7234U;

    /* renamed from: V */
    private C1356d f7235V;

    /* renamed from: b */
    public String f7237b;

    /* renamed from: c */
    public int f7238c;

    /* renamed from: d */
    public String f7239d;

    /* renamed from: e */
    public String f7240e;

    /* renamed from: f */
    public int f7241f;

    /* renamed from: g */
    public boolean f7242g;

    /* renamed from: h */
    public String f7243h;

    /* renamed from: i */
    public String f7244i;

    /* renamed from: o */
    public String f7250o;

    /* renamed from: p */
    public String f7251p;

    /* renamed from: q */
    public int f7252q;

    /* renamed from: r */
    public String f7253r;

    /* renamed from: t */
    public int f7255t;

    /* renamed from: v */
    public long f7257v;

    /* renamed from: w */
    private String f7258w;

    /* renamed from: x */
    private String f7259x;

    /* renamed from: y */
    private String f7260y;

    /* renamed from: z */
    private String f7261z;

    /* renamed from: a */
    public int f7236a = 60;

    /* renamed from: j */
    public boolean f7245j = true;

    /* renamed from: k */
    public boolean f7246k = false;

    /* renamed from: l */
    public boolean f7247l = true;

    /* renamed from: m */
    public boolean f7248m = true;

    /* renamed from: n */
    public boolean f7249n = true;

    /* renamed from: s */
    public boolean f7254s = false;

    /* renamed from: u */
    public int f7256u = 0;

    public C1508c(C1356d dVar) {
        this.f7214A = "";
        this.f7215B = "";
        this.f7216C = 0;
        this.f7217D = 0;
        this.f7218E = 1;
        this.f7219F = 0;
        this.f7220G = 5;
        this.f7221H = 1800L;
        this.f7222I = 0;
        this.f7223J = 10;
        this.f7224K = false;
        this.f7225L = true;
        this.f7260y = dVar.f6711c;
        this.f7258w = dVar.f6643a;
        this.f7259x = dVar.f6696b;
        this.f7261z = dVar.f6714f;
        this.f7214A = dVar.f6693ax;
        this.f7215B = dVar.f6694ay;
        this.f7216C = dVar.f6695az;
        this.f7217D = dVar.f6648aE;
        this.f7218E = dVar.f6649aF;
        this.f7219F = dVar.f6650aG;
        this.f7220G = dVar.f6652aI;
        this.f7221H = dVar.f6653aJ;
        this.f7222I = dVar.f6654aK;
        this.f7223J = dVar.f6655aL;
        this.f7226M = dVar.f6667aX;
        this.f7227N = dVar.f6668aY;
        this.f7228O = dVar.f6705bi;
        this.f7229P = dVar.f6669aZ;
        this.f7230Q = dVar.f6697ba;
        this.f7231R = dVar.f6698bb;
        this.f7232S = dVar.f6699bc;
        this.f7233T = dVar.f6701be;
        this.f7234U = dVar.f6702bf;
        this.f7224K = dVar.f6656aM != 0;
        this.f7225L = dVar.f6657aN != 0;
        this.f7237b = dVar.f6626J;
        this.f7235V = dVar;
        C1356d dVar2 = this.f7235V;
        dVar2.f6725q = 0;
        dVar2.f6642Z = 0;
        dVar2.f6726r = true;
    }

    /* renamed from: a */
    public static C1508c m17701a(String str) {
        C1356d a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("entity");
            if (TextUtils.isEmpty(optString) || (a = C1356d.m18428a(optString)) == null) {
                return null;
            }
            C1508c cVar = new C1508c(a);
            cVar.f7236a = jSONObject.optInt("webWidth");
            cVar.f7237b = jSONObject.optString("deeplink");
            cVar.f7238c = jSONObject.optInt("failedAction");
            cVar.f7239d = jSONObject.optString("failedLink");
            cVar.f7240e = jSONObject.optString("targetPkgName");
            cVar.f7241f = jSONObject.optInt("urlOpenType");
            cVar.f7242g = jSONObject.optBoolean("isForNewUser");
            cVar.f7243h = jSONObject.optString("targetAppName");
            cVar.f7244i = jSONObject.optString("targetAppIcon");
            cVar.f7245j = jSONObject.optBoolean("isCanCancel");
            cVar.f7246k = jSONObject.optBoolean("useRange");
            cVar.f7247l = jSONObject.optBoolean("installBySys");
            cVar.f7248m = jSONObject.optBoolean("failInstallByWeb");
            cVar.f7249n = jSONObject.optBoolean("isPopGrantWin");
            cVar.f7250o = jSONObject.optString("sspWxAppId");
            cVar.f7251p = jSONObject.optString("sspWmOriginId");
            cVar.f7252q = jSONObject.optInt("sspWmType");
            cVar.f7253r = jSONObject.optString("sspWxPath");
            cVar.f7254s = jSONObject.optBoolean("isWmDeepLink");
            cVar.f7255t = jSONObject.optInt("actionType");
            return cVar;
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f1, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m17702a(android.content.Context r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p163v.C1508c.m17702a(android.content.Context, java.lang.String):int");
    }

    /* renamed from: i */
    public boolean m17700i() {
        return this.f7225L;
    }

    /* renamed from: j */
    public int m17699j() {
        return this.f7236a;
    }

    /* renamed from: k */
    public int m17698k() {
        return this.f7255t;
    }

    /* renamed from: l */
    public String m17697l() {
        return this.f7260y;
    }

    /* renamed from: m */
    public int m17696m() {
        return this.f7216C;
    }

    /* renamed from: n */
    public boolean m17695n() {
        return this.f7217D != 0;
    }

    /* renamed from: o */
    public int m17694o() {
        return this.f7223J * AidConstants.EVENT_REQUEST_STARTED;
    }

    /* renamed from: p */
    public String m17693p() {
        return this.f7226M;
    }

    /* renamed from: q */
    public String m17692q() {
        return this.f7233T;
    }

    /* renamed from: r */
    public boolean m17691r() {
        return this.f7224K;
    }

    /* renamed from: s */
    public C1356d m17690s() {
        return this.f7235V;
    }

    /* renamed from: t */
    public String m17689t() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", this.f7258w);
            jSONObject.put("senderId", this.f7259x);
            jSONObject.put("messageId", this.f7260y);
            jSONObject.put("inAppMsgTitle", this.f7214A);
            jSONObject.put("inAppMsgContentBody", this.f7215B);
            jSONObject.put("inAppMsgType", this.f7216C);
            jSONObject.put("inAppMsgShowBackground", this.f7217D);
            jSONObject.put("inAppMsgAllowIntercept", this.f7218E);
            jSONObject.put("inAppMsgFilterMsg", this.f7219F);
            jSONObject.put("inAppMsgCountLmt", this.f7220G);
            jSONObject.put("inAppMsgGap", this.f7221H);
            jSONObject.put("inAppMsgToUser", this.f7222I);
            jSONObject.put("inAppMsgDelayDisplayTime", this.f7223J);
            jSONObject.put("isReportPageName", this.f7224K);
            jSONObject.put("isUseSysAlert", this.f7225L);
            jSONObject.put("inAppWebPageUrl", this.f7226M);
            jSONObject.put("inAppProtocolVer", this.f7227N);
            jSONObject.put("inAppSSPGap", this.f7227N);
            jSONObject.put("inAppCheckIntent", this.f7229P);
            jSONObject.put("inAppTplContent", this.f7230Q);
            jSONObject.put("inAppTplId", this.f7231R);
            jSONObject.put("inAppTplUrl", this.f7232S);
            jSONObject.put("inAppTplData", this.f7233T);
            jSONObject.put("inAppIntentActions", this.f7234U);
            jSONObject.put("webWidth", this.f7236a);
            jSONObject.put("entity", this.f7235V.m18420c());
            jSONObject.put("deeplink", this.f7237b);
            jSONObject.put("failedAction", this.f7238c);
            jSONObject.put("failedLink", this.f7239d);
            jSONObject.put("targetPkgName", this.f7240e);
            jSONObject.put("urlOpenType", this.f7241f);
            jSONObject.put("isForNewUser", this.f7242g);
            jSONObject.put("targetAppName", this.f7243h);
            jSONObject.put("targetAppIcon", this.f7244i);
            jSONObject.put("isCanCancel", this.f7245j);
            jSONObject.put("useRange", this.f7246k);
            jSONObject.put("installBySys", this.f7247l);
            jSONObject.put("failInstallByWeb", this.f7248m);
            jSONObject.put("isPopGrantWin", this.f7249n);
            jSONObject.put("sspWxAppId", this.f7250o);
            jSONObject.put("sspWmOriginId", this.f7251p);
            jSONObject.put("sspWmType", this.f7252q);
            jSONObject.put("sspWxPath", this.f7253r);
            jSONObject.put("isWmDeepLink", this.f7254s);
            jSONObject.put("actionType", this.f7255t);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String toString() {
        return "InAppMessage{appId='" + this.f7258w + "', senderId='" + this.f7259x + "', messageId='" + this.f7260y + "', inAppMsgTitle= '" + this.f7214A + "', inAppMsgContentBody= '" + this.f7215B + "', inAppMsgType= " + this.f7216C + ", inAppMsgShowBackground= " + this.f7217D + ", inAppMsgAllowIntercept= " + this.f7218E + ", inAppMsgFilterMsg= " + this.f7219F + ", inAppMsgCountLmt= " + this.f7220G + ", inAppMsgGap= " + this.f7221H + ", inAppMsgToUser= " + this.f7222I + ", inAppMsgDelayDisplayTime= " + this.f7223J + ", inAppWebPageUrl= '" + this.f7226M + "', inAppProtocolVer= " + this.f7227N + ", inAppSSPGap= " + this.f7228O + ", inAppTplId= '" + this.f7231R + "', inAppTplUrl= '" + this.f7232S + "', inAppTplData= '" + this.f7233T + "', webWidth=" + this.f7236a + ", deeplink= '" + this.f7237b + "', failedAction=" + this.f7238c + ", failedLink= '" + this.f7239d + "', targetPkgName= '" + this.f7240e + "', urlOpenType=" + this.f7241f + ", sspWxAppId= '" + this.f7250o + "', sspWmOriginId= '" + this.f7251p + "', sspWmType=" + this.f7252q + ", sspWxPath= '" + this.f7253r + "', isWmDeepLink=" + this.f7254s + ", actionType=" + this.f7255t + ", isForNewUser=" + this.f7242g + ", targetAppName=" + this.f7242g + ", targetAppIcon=" + this.f7242g + ", isCanCancel=" + this.f7245j + ", useRange=" + this.f7246k + ", installBySys=" + this.f7247l + ", failInstallByWeb=" + this.f7248m + ", isPopGrantWin=" + this.f7249n + '}';
    }
}
