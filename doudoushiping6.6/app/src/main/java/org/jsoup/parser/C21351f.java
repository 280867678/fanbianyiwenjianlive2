package org.jsoup.parser;

import android.support.p019v4.app.NotificationCompat;
import co.tinode.tinodesdk.model.MsgGetMeta;
import com.alipay.sdk.p078a.C2721c;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.p292ui.search.SearchItemFragment;
import com.p117c.p118a.p119a.C3819ag;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.p412qq.handler.QQConstant;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.HashMap;
import java.util.Map;
import org.jsoup.helper.C21220c;
import org.jsoup.p588a.C21200b;

/* renamed from: org.jsoup.parser.f */
/* loaded from: classes.dex */
public class C21351f implements Cloneable {

    /* renamed from: a */
    private static final Map<String, C21351f> f66067a = new HashMap();

    /* renamed from: k */
    private static final String[] f66068k = {"html", C6639b.f21506b, C6639b.f21507c, "frameset", "script", "noscript", C6639b.f21512h, C3819ag.f11223a, "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", C6639b.f21508d, "blockquote", "hr", "address", "figure", "figcaption", C2721c.f5373c, "fieldset", "ins", MsgGetMeta.DEL, "dl", C16443b.f51501m, "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", C6639b.f21501J};

    /* renamed from: l */
    private static final String[] f66069l = {"object", "base", "font", C6639b.f21505a, "i", "b", "u", "big", "small", "em", "strong", "dfn", C16323b.f50960t, "samp", "kbd", "var", "cite", "abbr", AopConstants.TIME_KEY, "acronym", "mark", "ruby", "rt", "rp", "a", C16323b.f50959s, C6639b.f21511g, "wbr", "map", "q", MsgGetMeta.SUB, "sup", "bdo", "iframe", "embed", C6639b.f21510f, "input", "select", "textarea", SearchItemFragment.f33956c, "button", "optgroup", "option", "legend", "datalist", "keygen", "output", NotificationCompat.CATEGORY_PROGRESS, "meter", "area", "param", "source", "track", QQConstant.f50556d, "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", C16041ao.f49863ap};

    /* renamed from: m */
    private static final String[] f66070m = {C3819ag.f11223a, "link", "base", "frame", C16323b.f50959s, C6639b.f21511g, "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};

    /* renamed from: n */
    private static final String[] f66071n = {"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", C6639b.f21512h, "ins", MsgGetMeta.DEL, C16041ao.f49863ap};

    /* renamed from: o */
    private static final String[] f66072o = {"pre", "plaintext", "title", "textarea"};

    /* renamed from: p */
    private static final String[] f66073p = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};

    /* renamed from: q */
    private static final String[] f66074q = {"input", "keygen", "object", "select", "textarea"};

    /* renamed from: b */
    private String f66075b;

    /* renamed from: c */
    private String f66076c;

    /* renamed from: d */
    private boolean f66077d = true;

    /* renamed from: e */
    private boolean f66078e = true;

    /* renamed from: f */
    private boolean f66079f = false;

    /* renamed from: g */
    private boolean f66080g = false;

    /* renamed from: h */
    private boolean f66081h = false;

    /* renamed from: i */
    private boolean f66082i = false;

    /* renamed from: j */
    private boolean f66083j = false;

    static {
        for (String str : f66068k) {
            m1787a(new C21351f(str));
        }
        for (String str2 : f66069l) {
            C21351f fVar = new C21351f(str2);
            fVar.f66077d = false;
            fVar.f66078e = false;
            m1787a(fVar);
        }
        for (String str3 : f66070m) {
            C21351f fVar2 = f66067a.get(str3);
            C21220c.m2337a(fVar2);
            fVar2.f66079f = true;
        }
        for (String str4 : f66071n) {
            C21351f fVar3 = f66067a.get(str4);
            C21220c.m2337a(fVar3);
            fVar3.f66078e = false;
        }
        for (String str5 : f66072o) {
            C21351f fVar4 = f66067a.get(str5);
            C21220c.m2337a(fVar4);
            fVar4.f66081h = true;
        }
        for (String str6 : f66073p) {
            C21351f fVar5 = f66067a.get(str6);
            C21220c.m2337a(fVar5);
            fVar5.f66082i = true;
        }
        for (String str7 : f66074q) {
            C21351f fVar6 = f66067a.get(str7);
            C21220c.m2337a(fVar6);
            fVar6.f66083j = true;
        }
    }

    private C21351f(String str) {
        this.f66075b = str;
        this.f66076c = C21200b.m2531a(str);
    }

    /* renamed from: a */
    public String m1790a() {
        return this.f66075b;
    }

    /* renamed from: b */
    public String m1786b() {
        return this.f66076c;
    }

    /* renamed from: a */
    public static C21351f m1788a(String str, C21349d dVar) {
        C21220c.m2337a((Object) str);
        C21351f fVar = f66067a.get(str);
        if (fVar != null) {
            return fVar;
        }
        String a = dVar.m1812a(str);
        C21220c.m2335a(a);
        String a2 = C21200b.m2531a(a);
        C21351f fVar2 = f66067a.get(a2);
        if (fVar2 == null) {
            C21351f fVar3 = new C21351f(a);
            fVar3.f66077d = false;
            return fVar3;
        } else if (!dVar.m1813a() || a.equals(a2)) {
            return fVar2;
        } else {
            C21351f m = fVar2.clone();
            m.f66075b = a;
            return m;
        }
    }

    /* renamed from: a */
    public static C21351f m1789a(String str) {
        return m1788a(str, C21349d.f66061b);
    }

    /* renamed from: c */
    public boolean m1784c() {
        return this.f66077d;
    }

    /* renamed from: d */
    public boolean m1783d() {
        return this.f66078e;
    }

    /* renamed from: e */
    public boolean m1782e() {
        return !this.f66077d;
    }

    /* renamed from: f */
    public boolean m1781f() {
        return this.f66079f;
    }

    /* renamed from: g */
    public boolean m1780g() {
        return this.f66079f || this.f66080g;
    }

    /* renamed from: h */
    public boolean m1779h() {
        return f66067a.containsKey(this.f66075b);
    }

    /* renamed from: b */
    public static boolean m1785b(String str) {
        return f66067a.containsKey(str);
    }

    /* renamed from: i */
    public boolean m1778i() {
        return this.f66081h;
    }

    /* renamed from: j */
    public boolean m1777j() {
        return this.f66082i;
    }

    /* renamed from: k */
    public boolean m1776k() {
        return this.f66083j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public C21351f m1775l() {
        this.f66080g = true;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21351f)) {
            return false;
        }
        C21351f fVar = (C21351f) obj;
        return this.f66075b.equals(fVar.f66075b) && this.f66079f == fVar.f66079f && this.f66078e == fVar.f66078e && this.f66077d == fVar.f66077d && this.f66081h == fVar.f66081h && this.f66080g == fVar.f66080g && this.f66082i == fVar.f66082i && this.f66083j == fVar.f66083j;
    }

    public int hashCode() {
        return (((((((((((((this.f66075b.hashCode() * 31) + (this.f66077d ? 1 : 0)) * 31) + (this.f66078e ? 1 : 0)) * 31) + (this.f66079f ? 1 : 0)) * 31) + (this.f66080g ? 1 : 0)) * 31) + (this.f66081h ? 1 : 0)) * 31) + (this.f66082i ? 1 : 0)) * 31) + (this.f66083j ? 1 : 0);
    }

    public String toString() {
        return this.f66075b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public C21351f clone() {
        try {
            return (C21351f) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static void m1787a(C21351f fVar) {
        f66067a.put(fVar.f66075b, fVar);
    }
}
