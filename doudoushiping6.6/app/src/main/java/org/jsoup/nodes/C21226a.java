package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import kotlin.text.C19749ac;
import org.jsoup.SerializationException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.nodes.a */
/* loaded from: classes.dex */
public class C21226a implements Cloneable, Map.Entry<String, String> {

    /* renamed from: b */
    private static final String[] f65916b = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* renamed from: a */
    C21227b f65917a;

    /* renamed from: c */
    private String f65918c;

    /* renamed from: d */
    private String f65919d;

    public C21226a(String str, String str2) {
        this(str, str2, null);
    }

    public C21226a(String str, String str2, C21227b bVar) {
        C21220c.m2337a((Object) str);
        String trim = str.trim();
        C21220c.m2335a(trim);
        this.f65918c = trim;
        this.f65919d = str2;
        this.f65917a = bVar;
    }

    /* renamed from: a */
    public String getKey() {
        return this.f65918c;
    }

    /* renamed from: a */
    public void m2149a(String str) {
        int a;
        C21220c.m2337a((Object) str);
        String trim = str.trim();
        C21220c.m2335a(trim);
        C21227b bVar = this.f65917a;
        if (!(bVar == null || (a = bVar.m2133a(this.f65918c)) == -1)) {
            this.f65917a.f65927d[a] = trim;
        }
        this.f65918c = trim;
    }

    /* renamed from: b */
    public String getValue() {
        return C21227b.m2122b(this.f65919d);
    }

    /* renamed from: c */
    public boolean m2142c() {
        return this.f65919d != null;
    }

    /* renamed from: b */
    public String setValue(String str) {
        String str2 = this.f65919d;
        C21227b bVar = this.f65917a;
        if (bVar != null) {
            str2 = bVar.m2118c(this.f65918c);
            int a = this.f65917a.m2133a(this.f65918c);
            if (a != -1) {
                this.f65917a.f65928e[a] = str;
            }
        }
        this.f65919d = str;
        return C21227b.m2122b(str2);
    }

    /* renamed from: d */
    public String m2140d() {
        StringBuilder a = C21201c.m2528a();
        try {
            m2150a(a, new Document("").m2293p());
            return C21201c.m2523a(a);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    /* renamed from: a */
    protected static void m2147a(String str, String str2, Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(str);
        if (!m2146a(str, str2, outputSettings)) {
            appendable.append("=\"");
            Entities.m2165a(appendable, C21227b.m2122b(str2), outputSettings, true, false, false);
            appendable.append(C19749ac.f60351a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m2150a(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        m2147a(this.f65918c, this.f65919d, appendable, outputSettings);
    }

    public String toString() {
        return m2140d();
    }

    /* renamed from: a */
    public static C21226a m2148a(String str, String str2) {
        return new C21226a(str, Entities.m2161a(str2, true), null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public boolean m2138e() {
        return m2141c(this.f65918c);
    }

    /* renamed from: c */
    protected static boolean m2141c(String str) {
        return str.startsWith("data-") && str.length() > 5;
    }

    /* renamed from: a */
    protected final boolean m2145a(Document.OutputSettings outputSettings) {
        return m2146a(this.f65918c, this.f65919d, outputSettings);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m2146a(String str, String str2, Document.OutputSettings outputSettings) {
        return outputSettings.m2279e() == Document.OutputSettings.Syntax.html && (str2 == null || (("".equals(str2) || str2.equalsIgnoreCase(str)) && m2139d(str)));
    }

    /* renamed from: d */
    protected static boolean m2139d(String str) {
        return Arrays.binarySearch(f65916b, str) >= 0;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21226a aVar = (C21226a) obj;
        String str = this.f65918c;
        if (str == null ? aVar.f65918c != null : !str.equals(aVar.f65918c)) {
            return false;
        }
        String str2 = this.f65919d;
        return str2 != null ? str2.equals(aVar.f65919d) : aVar.f65919d == null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.f65918c;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f65919d;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    /* renamed from: f */
    public C21226a clone() {
        try {
            return (C21226a) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
