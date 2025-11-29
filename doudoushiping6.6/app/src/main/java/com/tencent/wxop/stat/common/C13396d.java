package com.tencent.wxop.stat.common;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.wxop.stat.C13360a;
import com.tencent.wxop.stat.C13381au;
import com.tencent.wxop.stat.StatConfig;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.commonsdk.proguard.C16041ao;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.common.d */
/* loaded from: classes5.dex */
public class C13396d {

    /* renamed from: a */
    String f46859a;

    /* renamed from: b */
    String f46860b;

    /* renamed from: c */
    DisplayMetrics f46861c;

    /* renamed from: d */
    int f46862d;

    /* renamed from: e */
    String f46863e;

    /* renamed from: f */
    String f46864f;

    /* renamed from: g */
    String f46865g;

    /* renamed from: h */
    String f46866h;

    /* renamed from: i */
    String f46867i;

    /* renamed from: j */
    String f46868j;

    /* renamed from: k */
    String f46869k;

    /* renamed from: l */
    int f46870l;

    /* renamed from: m */
    String f46871m;

    /* renamed from: n */
    String f46872n;

    /* renamed from: o */
    Context f46873o;

    /* renamed from: p */
    private String f46874p;

    /* renamed from: q */
    private String f46875q;

    /* renamed from: r */
    private String f46876r;

    /* renamed from: s */
    private String f46877s;

    private C13396d(Context context) {
        this.f46860b = StatConstants.VERSION;
        this.f46862d = Build.VERSION.SDK_INT;
        this.f46863e = Build.MODEL;
        this.f46864f = Build.MANUFACTURER;
        this.f46865g = Locale.getDefault().getLanguage();
        this.f46870l = 0;
        this.f46871m = null;
        this.f46872n = null;
        this.f46873o = null;
        this.f46874p = null;
        this.f46875q = null;
        this.f46876r = null;
        this.f46877s = null;
        this.f46873o = context.getApplicationContext();
        this.f46861c = C13404l.m26238d(this.f46873o);
        this.f46859a = C13404l.m26230h(this.f46873o);
        this.f46866h = StatConfig.getInstallChannel(this.f46873o);
        this.f46867i = C13404l.m26232g(this.f46873o);
        this.f46868j = TimeZone.getDefault().getID();
        this.f46870l = C13404l.m26225m(this.f46873o);
        this.f46869k = C13404l.m26224n(this.f46873o);
        this.f46871m = this.f46873o.getPackageName();
        if (this.f46862d >= 14) {
            this.f46874p = C13404l.m26218t(this.f46873o);
        }
        this.f46875q = C13404l.m26219s(this.f46873o).toString();
        this.f46876r = C13404l.m26220r(this.f46873o);
        this.f46877s = C13404l.m26239d();
        this.f46872n = C13404l.m26258A(this.f46873o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26274a(JSONObject jSONObject, Thread thread) {
        String str;
        String str2;
        if (thread == null) {
            if (this.f46861c != null) {
                jSONObject.put("sr", this.f46861c.widthPixels + "*" + this.f46861c.heightPixels);
                jSONObject.put("dpi", this.f46861c.xdpi + "*" + this.f46861c.ydpi);
            }
            if (C13360a.m26352a(this.f46873o).m26345e()) {
                JSONObject jSONObject2 = new JSONObject();
                C13410r.m26195a(jSONObject2, "bs", C13410r.m26191d(this.f46873o));
                C13410r.m26195a(jSONObject2, "ss", C13410r.m26190e(this.f46873o));
                if (jSONObject2.length() > 0) {
                    C13410r.m26195a(jSONObject, "wf", jSONObject2.toString());
                }
            }
            JSONArray a = C13410r.m26198a(this.f46873o, 10);
            if (a != null && a.length() > 0) {
                C13410r.m26195a(jSONObject, "wflist", a.toString());
            }
            str = this.f46874p;
            str2 = "sen";
        } else {
            C13410r.m26195a(jSONObject, "thn", thread.getName());
            C13410r.m26195a(jSONObject, "qq", StatConfig.getQQ(this.f46873o));
            C13410r.m26195a(jSONObject, "cui", StatConfig.getCustomUserId(this.f46873o));
            if (C13404l.m26240c(this.f46876r) && this.f46876r.split("/").length == 2) {
                C13410r.m26195a(jSONObject, "fram", this.f46876r.split("/")[0]);
            }
            if (C13404l.m26240c(this.f46877s) && this.f46877s.split("/").length == 2) {
                C13410r.m26195a(jSONObject, "from", this.f46877s.split("/")[0]);
            }
            if (C13381au.m26324a(this.f46873o).m26306b(this.f46873o) != null) {
                jSONObject.put("ui", C13381au.m26324a(this.f46873o).m26306b(this.f46873o).m26280b());
            }
            str = StatConfig.getLocalMidOnly(this.f46873o);
            str2 = "mid";
        }
        C13410r.m26195a(jSONObject, str2, str);
        C13410r.m26195a(jSONObject, "pcn", C13404l.m26223o(this.f46873o));
        C13410r.m26195a(jSONObject, "osn", Build.VERSION.RELEASE);
        C13410r.m26195a(jSONObject, C2773a.f5673k, this.f46859a);
        C13410r.m26195a(jSONObject, "ch", this.f46866h);
        C13410r.m26195a(jSONObject, LogConstants.MANUFACTURER, this.f46864f);
        C13410r.m26195a(jSONObject, C2773a.f5670h, this.f46860b);
        C13410r.m26195a(jSONObject, "osd", Build.DISPLAY);
        C13410r.m26195a(jSONObject, "prod", Build.PRODUCT);
        C13410r.m26195a(jSONObject, "tags", Build.TAGS);
        C13410r.m26195a(jSONObject, "id", Build.ID);
        C13410r.m26195a(jSONObject, "fng", Build.FINGERPRINT);
        C13410r.m26195a(jSONObject, "lch", this.f46872n);
        C13410r.m26195a(jSONObject, "ov", Integer.toString(this.f46862d));
        jSONObject.put("os", 1);
        C13410r.m26195a(jSONObject, "op", this.f46867i);
        C13410r.m26195a(jSONObject, "lg", this.f46865g);
        C13410r.m26195a(jSONObject, "md", this.f46863e);
        C13410r.m26195a(jSONObject, "tz", this.f46868j);
        int i = this.f46870l;
        if (i != 0) {
            jSONObject.put("jb", i);
        }
        C13410r.m26195a(jSONObject, "sd", this.f46869k);
        C13410r.m26195a(jSONObject, "apn", this.f46871m);
        C13410r.m26195a(jSONObject, C16041ao.f49894v, this.f46875q);
        C13410r.m26195a(jSONObject, "abi", Build.CPU_ABI);
        C13410r.m26195a(jSONObject, "abi2", Build.CPU_ABI2);
        C13410r.m26195a(jSONObject, "ram", this.f46876r);
        C13410r.m26195a(jSONObject, "rom", this.f46877s);
    }
}
