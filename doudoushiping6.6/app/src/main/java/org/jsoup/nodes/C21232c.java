package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;
import org.seamless.xml.AbstractC21512b;

/* renamed from: org.jsoup.nodes.c */
/* loaded from: classes.dex */
public class C21232c extends C21243m {
    @Override // org.jsoup.nodes.C21243m, org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#cdata";
    }

    public C21232c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.C21243m
    /* renamed from: b */
    public String mo2018b() {
        return m2016f();
    }

    @Override // org.jsoup.nodes.C21243m, org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(AbstractC21512b.CDATA_BEGIN).append(m2016f());
    }

    @Override // org.jsoup.nodes.C21243m, org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    void mo2006b(Appendable appendable, int i, Document.OutputSettings outputSettings) {
        try {
            appendable.append(AbstractC21512b.CDATA_END);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /* renamed from: c */
    public C21232c mo2000e() {
        return (C21232c) super.mo2000e();
    }
}
