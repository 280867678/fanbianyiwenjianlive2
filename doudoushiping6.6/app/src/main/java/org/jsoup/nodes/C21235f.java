package org.jsoup.nodes;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import kotlin.text.C19749ac;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.nodes.f */
/* loaded from: classes.dex */
public class C21235f extends AbstractC21238i {

    /* renamed from: a */
    public static final String f65937a = "PUBLIC";

    /* renamed from: b */
    public static final String f65938b = "SYSTEM";

    /* renamed from: g */
    private static final String f65939g = "name";

    /* renamed from: h */
    private static final String f65940h = "pubSysKey";

    /* renamed from: i */
    private static final String f65941i = "publicId";

    /* renamed from: j */
    private static final String f65942j = "systemId";

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    void mo2006b(Appendable appendable, int i, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC21239j mo2008a(String str, String str2) {
        return super.mo2008a(str, str2);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    public /* bridge */ /* synthetic */ String mo2005b(String str) {
        return super.mo2005b(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC21239j mo2003c(String str) {
        return super.mo2003c(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: d */
    public /* bridge */ /* synthetic */ boolean mo2001d(String str) {
        return super.mo2001d(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo1999e(String str) {
        return super.mo1999e(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: g */
    public /* bridge */ /* synthetic */ AbstractC21239j mo1998g() {
        return super.mo1998g();
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: h */
    public /* bridge */ /* synthetic */ int mo1997h() {
        return super.mo1997h();
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    public /* bridge */ /* synthetic */ String mo1996i() {
        return super.mo1996i();
    }

    public C21235f(String str, String str2, String str3) {
        C21220c.m2337a((Object) str);
        C21220c.m2337a((Object) str2);
        C21220c.m2337a((Object) str3);
        mo2008a("name", str);
        mo2008a(f65941i, str2);
        mo2008a(f65942j, str3);
        m2082f();
    }

    /* renamed from: a */
    public void m2086a(String str) {
        if (str != null) {
            mo2008a(f65940h, str);
        }
    }

    /* renamed from: f */
    private void m2082f() {
        if (m2081g(f65941i)) {
            mo2008a(f65940h, f65937a);
        } else if (m2081g(f65942j)) {
            mo2008a(f65940h, f65938b);
        }
    }

    /* renamed from: b */
    public String m2085b() {
        return mo1999e("name");
    }

    /* renamed from: c */
    public String m2084c() {
        return mo1999e(f65941i);
    }

    /* renamed from: d */
    public String m2083d() {
        return mo1999e(f65942j);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.m2279e() != Document.OutputSettings.Syntax.html || m2081g(f65941i) || m2081g(f65942j)) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (m2081g("name")) {
            appendable.append(ConstantUtils.PLACEHOLDER_STR_ONE).append(mo1999e("name"));
        }
        if (m2081g(f65940h)) {
            appendable.append(ConstantUtils.PLACEHOLDER_STR_ONE).append(mo1999e(f65940h));
        }
        if (m2081g(f65941i)) {
            appendable.append(" \"").append(mo1999e(f65941i)).append(C19749ac.f60351a);
        }
        if (m2081g(f65942j)) {
            appendable.append(" \"").append(mo1999e(f65942j)).append(C19749ac.f60351a);
        }
        appendable.append(C19749ac.f60355e);
    }

    /* renamed from: g */
    private boolean m2081g(String str) {
        return !C21201c.m2526a(mo1999e(str));
    }
}
