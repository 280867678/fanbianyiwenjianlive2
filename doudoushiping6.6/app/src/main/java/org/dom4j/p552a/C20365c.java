package org.dom4j.p552a;

import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: org.dom4j.a.c */
/* loaded from: classes.dex */
public class C20365c implements AbstractC20364b {

    /* renamed from: a */
    private String f62694a;

    /* renamed from: b */
    private String f62695b;

    public C20365c() {
    }

    public C20365c(String str, String str2) {
        this.f62694a = str;
        this.f62695b = str2;
    }

    /* renamed from: a */
    public String m6880a() {
        return this.f62694a;
    }

    /* renamed from: a */
    public void m6879a(String str) {
        this.f62694a = str;
    }

    /* renamed from: b */
    public String m6878b() {
        return this.f62695b;
    }

    /* renamed from: b */
    public void m6877b(String str) {
        this.f62695b = str;
    }

    public String toString() {
        return "<!ELEMENT " + this.f62694a + ConstantUtils.PLACEHOLDER_STR_ONE + this.f62695b + ">";
    }
}
