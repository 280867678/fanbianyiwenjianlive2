package com.huawei.hms.push;

import android.text.TextUtils;
import com.huawei.hms.support.p344d.HMSLog;
import com.tencent.open.SocialConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.push.n */
/* loaded from: classes.dex */
public class PushSelfShowMessage {

    /* renamed from: B */
    private int f16182B;

    /* renamed from: D */
    private String f16184D;

    /* renamed from: b */
    private int f16187b;

    /* renamed from: c */
    private String f16188c;

    /* renamed from: d */
    private String f16189d;

    /* renamed from: l */
    private String f16197l;

    /* renamed from: m */
    private String f16198m;

    /* renamed from: n */
    private String f16199n;

    /* renamed from: o */
    private String f16200o;

    /* renamed from: p */
    private String f16201p;

    /* renamed from: r */
    private String f16203r;

    /* renamed from: s */
    private String f16204s;

    /* renamed from: z */
    private String f16211z;

    /* renamed from: a */
    private String f16186a = "";

    /* renamed from: e */
    private String f16190e = "";

    /* renamed from: f */
    private String f16191f = "";

    /* renamed from: g */
    private String f16192g = "";

    /* renamed from: h */
    private String f16193h = "";

    /* renamed from: i */
    private String f16194i = "";

    /* renamed from: j */
    private String f16195j = "";

    /* renamed from: k */
    private String f16196k = "";

    /* renamed from: q */
    private String f16202q = "";

    /* renamed from: t */
    private int f16205t = NotifyStyle.STYLE_DEFAULT.ordinal();

    /* renamed from: u */
    private String f16206u = "";

    /* renamed from: v */
    private String f16207v = "";

    /* renamed from: w */
    private String f16208w = "";

    /* renamed from: x */
    private int f16209x = 0;

    /* renamed from: y */
    private int f16210y = 0;

    /* renamed from: A */
    private String f16181A = "";

    /* renamed from: C */
    private String f16183C = "";

    /* renamed from: E */
    private String f16185E = "";

    public PushSelfShowMessage(byte[] bArr, byte[] bArr2) {
        this.f16203r = new String(bArr, PushConst.f16171a);
        this.f16204s = new String(bArr2, PushConst.f16171a);
    }

    /* renamed from: a */
    public String m8151a() {
        HMSLog.m7979a("PushSelfShowLog", "msgId =" + this.f16190e);
        return this.f16190e;
    }

    /* renamed from: b */
    public boolean m8147b() {
        try {
            if (TextUtils.isEmpty(this.f16203r)) {
                HMSLog.m7979a("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.f16203r);
            m8149a(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("msgContent");
            if (jSONObject2 == null) {
                HMSLog.m7977b("PushSelfShowLog", "msgObj == null");
                return false;
            } else if (!m8146b(jSONObject2)) {
                return false;
            } else {
                this.f16191f = jSONObject2.optString("dispPkgName");
                m8144c(jSONObject2);
                this.f16182B = jSONObject2.optInt("notifyId", -1);
                this.f16183C = jSONObject2.optString("data");
                return m8142d(jSONObject2);
            }
        } catch (JSONException unused) {
            HMSLog.m7979a("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e) {
            HMSLog.m7979a("PushSelfShowLog", e.toString());
            return false;
        }
    }

    /* renamed from: a */
    private void m8149a(JSONObject jSONObject) {
        this.f16186a = jSONObject.optString("group");
        HMSLog.m7979a("PushSelfShowLog", "NOTIFY_GROUP:" + this.f16186a);
        this.f16209x = jSONObject.optInt("autoCancel", 1);
        HMSLog.m7979a("PushSelfShowLog", "autoCancel: " + this.f16209x);
        this.f16210y = jSONObject.optInt("visibility", 0);
        this.f16211z = jSONObject.optString("when");
        this.f16181A = jSONObject.optString("tag");
    }

    /* renamed from: b */
    private boolean m8146b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("msgId")) {
            Object obj = jSONObject.get("msgId");
            if (obj instanceof String) {
                this.f16190e = (String) obj;
                return true;
            } else if (!(obj instanceof Integer)) {
                return true;
            } else {
                this.f16190e = String.valueOf(((Integer) obj).intValue());
                return true;
            }
        } else {
            HMSLog.m7977b("PushSelfShowLog", "msgId == null");
            return false;
        }
    }

    /* renamed from: c */
    private void m8144c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ap")) {
            String string = jSONObject.getString("ap");
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f16189d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i = 0; i < length; i++) {
                sb.append("0");
            }
            sb.append(string);
            this.f16189d = sb.toString();
        }
    }

    /* renamed from: d */
    private boolean m8142d(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        if (!jSONObject.has("psContent") || (jSONObject2 = jSONObject.getJSONObject("psContent")) == null) {
            return false;
        }
        this.f16192g = jSONObject2.getString("cmd");
        this.f16193h = jSONObject2.optString("content");
        this.f16194i = jSONObject2.optString("notifyIcon");
        this.f16195j = jSONObject2.optString("notifyTitle");
        this.f16196k = jSONObject2.optString("notifySummary");
        this.f16184D = jSONObject2.optString("ticker");
        if ((!jSONObject2.has("notifyDetail") || m8128k(jSONObject2)) && jSONObject2.has("param")) {
            return m8140e(jSONObject2);
        }
        return false;
    }

    /* renamed from: e */
    private boolean m8140e(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("param");
            if (jSONObject2.has("autoClear")) {
                this.f16187b = jSONObject2.getInt("autoClear");
            } else {
                this.f16187b = 0;
            }
            if (!"app".equals(this.f16192g) && !"cosa".equals(this.f16192g)) {
                if (SocialConstants.PARAM_URL.equals(this.f16192g)) {
                    m8136g(jSONObject2);
                    return true;
                } else if (!"rp".equals(this.f16192g)) {
                    return true;
                } else {
                    m8134h(jSONObject2);
                    return true;
                }
            }
            m8138f(jSONObject2);
            return true;
        } catch (Exception e) {
            HMSLog.m7978a("PushSelfShowLog", "ParseParam error ", e);
            return false;
        }
    }

    /* renamed from: f */
    private boolean m8138f(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("acn")) {
            this.f16198m = jSONObject.getString("acn");
        }
        if (jSONObject.has("intentUri")) {
            this.f16188c = jSONObject.getString("intentUri");
        }
        if (jSONObject.has("appPackageName")) {
            this.f16197l = jSONObject.getString("appPackageName");
            return true;
        }
        HMSLog.m7979a("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    /* renamed from: g */
    private boolean m8136g(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(SocialConstants.PARAM_URL)) {
            this.f16199n = jSONObject.getString(SocialConstants.PARAM_URL);
            if (jSONObject.has("appPackageName")) {
                this.f16197l = jSONObject.getString("appPackageName");
            }
            if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
                return true;
            }
            this.f16200o = jSONObject.getString("rpl");
            this.f16201p = jSONObject.getString("rpt");
            if (!jSONObject.has("rpct")) {
                return true;
            }
            this.f16202q = jSONObject.getString("rpct");
            return true;
        }
        HMSLog.m7979a("PushSelfShowLog", "url is null");
        return false;
    }

    /* renamed from: h */
    private boolean m8134h(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has("appPackageName")) {
            this.f16197l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.m7979a("PushSelfShowLog", "rpl or rpt is null");
            return false;
        }
        this.f16200o = jSONObject.getString("rpl");
        this.f16201p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f16202q = jSONObject.getString("rpct");
        return true;
    }

    /* renamed from: c */
    public byte[] m8145c() {
        try {
            return m8132i(m8148a(m8130j(m8113z()), m8114y())).toString().getBytes(PushConst.f16171a);
        } catch (JSONException e) {
            HMSLog.m7978a("PushSelfShowLog", "getMsgData failed JSONException:", e);
            return new byte[0];
        }
    }

    /* renamed from: i */
    private JSONObject m8132i(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msgContent", jSONObject);
        jSONObject2.put("group", this.f16186a);
        jSONObject2.put("tag", this.f16181A);
        jSONObject2.put("autoCancel", this.f16209x);
        jSONObject2.put("visibility", this.f16210y);
        jSONObject2.put("when", this.f16211z);
        return jSONObject2;
    }

    /* renamed from: a */
    private JSONObject m8148a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f16191f);
        jSONObject3.put("msgId", this.f16190e);
        jSONObject3.put("ap", this.f16189d);
        jSONObject3.put("notifyId", this.f16182B);
        jSONObject3.put("psContent", jSONObject);
        jSONObject3.put("notifyDetail", jSONObject2);
        jSONObject3.put("ticker", this.f16184D);
        jSONObject3.put("data", this.f16183C);
        return jSONObject3;
    }

    /* renamed from: j */
    private JSONObject m8130j(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.f16192g);
        jSONObject2.put("content", this.f16193h);
        jSONObject2.put("notifyIcon", this.f16194i);
        jSONObject2.put("notifyTitle", this.f16195j);
        jSONObject2.put("notifySummary", this.f16196k);
        jSONObject2.put("param", jSONObject);
        return jSONObject2;
    }

    /* renamed from: y */
    private JSONObject m8114y() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f16205t);
        jSONObject.put("bigTitle", this.f16206u);
        jSONObject.put("bigContent", this.f16207v);
        jSONObject.put("bigPic", this.f16208w);
        return jSONObject;
    }

    /* renamed from: z */
    private JSONObject m8113z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f16187b);
        jSONObject.put(SocialConstants.PARAM_URL, this.f16199n);
        jSONObject.put("rpl", this.f16200o);
        jSONObject.put("rpt", this.f16201p);
        jSONObject.put("rpct", this.f16202q);
        jSONObject.put("appPackageName", this.f16197l);
        jSONObject.put("acn", this.f16198m);
        jSONObject.put("intentUri", this.f16188c);
        return jSONObject;
    }

    /* renamed from: k */
    private boolean m8128k(JSONObject jSONObject) {
        HMSLog.m7979a("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("notifyDetail");
            if (jSONObject2 == null) {
                return false;
            }
            if (jSONObject2.has("style")) {
                this.f16205t = jSONObject2.getInt("style");
            }
            this.f16206u = jSONObject2.optString("bigTitle");
            this.f16207v = jSONObject2.optString("bigContent");
            this.f16185E = jSONObject2.optString("icon");
            return true;
        } catch (JSONException e) {
            HMSLog.m7977b("PushSelfShowLog", e.toString());
            return false;
        }
    }

    /* renamed from: d */
    public byte[] m8143d() {
        return this.f16204s.getBytes(PushConst.f16171a);
    }

    /* renamed from: e */
    public String m8141e() {
        return this.f16186a;
    }

    /* renamed from: f */
    public int m8139f() {
        return this.f16187b;
    }

    /* renamed from: g */
    public String m8137g() {
        return this.f16188c;
    }

    /* renamed from: h */
    public String m8135h() {
        return this.f16189d;
    }

    /* renamed from: i */
    public String m8133i() {
        return this.f16191f;
    }

    /* renamed from: j */
    public String m8131j() {
        return this.f16192g;
    }

    /* renamed from: k */
    public String m8129k() {
        return this.f16193h;
    }

    /* renamed from: l */
    public String m8127l() {
        return this.f16195j;
    }

    /* renamed from: m */
    public String m8126m() {
        return this.f16197l;
    }

    /* renamed from: n */
    public String m8125n() {
        return this.f16198m;
    }

    /* renamed from: o */
    public int m8124o() {
        return this.f16205t;
    }

    /* renamed from: p */
    public String m8123p() {
        return this.f16196k;
    }

    /* renamed from: q */
    public String m8122q() {
        return this.f16206u;
    }

    /* renamed from: r */
    public String m8121r() {
        return this.f16207v;
    }

    /* renamed from: s */
    public int m8120s() {
        return this.f16209x;
    }

    /* renamed from: t */
    public String m8119t() {
        return this.f16181A;
    }

    /* renamed from: u */
    public int m8118u() {
        return this.f16182B;
    }

    /* renamed from: a */
    public void m8150a(int i) {
        this.f16182B = i;
    }

    /* renamed from: v */
    public String m8117v() {
        return this.f16184D;
    }

    /* renamed from: w */
    public String m8116w() {
        return this.f16209x == 1 ? m8151a() : String.valueOf(System.currentTimeMillis());
    }

    /* renamed from: x */
    public String m8115x() {
        return this.f16185E;
    }
}
