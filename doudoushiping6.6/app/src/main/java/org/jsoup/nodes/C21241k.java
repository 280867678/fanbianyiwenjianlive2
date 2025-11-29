package org.jsoup.nodes;

import org.jsoup.nodes.Document;
import org.jsoup.parser.C21347b;
import org.jsoup.parser.C21350e;

/* renamed from: org.jsoup.nodes.k */
/* loaded from: classes.dex */
final class C21241k {
    C21241k() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Document.OutputSettings m2023a(AbstractC21239j jVar) {
        Document ap = jVar.m2049ap();
        if (ap == null) {
            ap = new Document("");
        }
        return ap.m2293p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C21350e m2022b(AbstractC21239j jVar) {
        Document ap = jVar.m2049ap();
        return (ap == null || ap.m2291r() == null) ? new C21350e(new C21347b()) : ap.m2291r();
    }
}
