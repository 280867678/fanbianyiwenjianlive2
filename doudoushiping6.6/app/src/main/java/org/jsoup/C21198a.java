package org.jsoup;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.jsoup.helper.C21212a;
import org.jsoup.helper.C21214b;
import org.jsoup.nodes.Document;
import org.jsoup.p589b.C21202a;
import org.jsoup.p589b.C21206b;
import org.jsoup.parser.C21350e;

/* renamed from: org.jsoup.a */
/* loaded from: classes.dex */
public class C21198a {
    private C21198a() {
    }

    /* renamed from: a */
    public static Document m2545a(String str, String str2) {
        return C21350e.m1798b(str, str2);
    }

    /* renamed from: a */
    public static Document m2542a(String str, String str2, C21350e eVar) {
        return eVar.m1805a(str, str2);
    }

    /* renamed from: a */
    public static Document m2546a(String str) {
        return C21350e.m1798b(str, "");
    }

    /* renamed from: b */
    public static Connection m2539b(String str) {
        return C21214b.m2429g(str);
    }

    /* renamed from: a */
    public static Document m2549a(File file, String str, String str2) throws IOException {
        return C21212a.m2479a(file, str, str2);
    }

    /* renamed from: a */
    public static Document m2550a(File file, String str) throws IOException {
        return C21212a.m2479a(file, str, file.getAbsolutePath());
    }

    /* renamed from: a */
    public static Document m2548a(InputStream inputStream, String str, String str2) throws IOException {
        return C21212a.m2476a(inputStream, str, str2);
    }

    /* renamed from: a */
    public static Document m2547a(InputStream inputStream, String str, String str2, C21350e eVar) throws IOException {
        return C21212a.m2475a(inputStream, str, str2, eVar);
    }

    /* renamed from: b */
    public static Document m2538b(String str, String str2) {
        return C21350e.m1793d(str, str2);
    }

    /* renamed from: c */
    public static Document m2536c(String str) {
        return C21350e.m1793d(str, "");
    }

    /* renamed from: a */
    public static Document m2540a(URL url, int i) throws IOException {
        Connection b = C21214b.m2445b(url);
        b.mo2466a(i);
        return b.mo2467a();
    }

    /* renamed from: a */
    public static String m2544a(String str, String str2, C21206b bVar) {
        return new C21202a(bVar).m2508a(m2538b(str, str2)).m2301f().m2214ac();
    }

    /* renamed from: a */
    public static String m2541a(String str, C21206b bVar) {
        return m2544a(str, "", bVar);
    }

    /* renamed from: a */
    public static String m2543a(String str, String str2, C21206b bVar, Document.OutputSettings outputSettings) {
        Document a = new C21202a(bVar).m2508a(m2538b(str, str2));
        a.m2310a(outputSettings);
        return a.m2301f().m2214ac();
    }

    /* renamed from: b */
    public static boolean m2537b(String str, C21206b bVar) {
        return new C21202a(bVar).m2511a(str);
    }
}
