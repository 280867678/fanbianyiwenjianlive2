package org.jsoup.parser;

import org.jsoup.nodes.C21227b;
import org.jsoup.p588a.C21200b;

/* renamed from: org.jsoup.parser.d */
/* loaded from: classes.dex */
public class C21349d {

    /* renamed from: a */
    public static final C21349d f66060a = new C21349d(false, false);

    /* renamed from: b */
    public static final C21349d f66061b = new C21349d(true, true);

    /* renamed from: c */
    private final boolean f66062c;

    /* renamed from: d */
    private final boolean f66063d;

    /* renamed from: a */
    public boolean m1813a() {
        return this.f66062c;
    }

    /* renamed from: b */
    public boolean m1810b() {
        return this.f66063d;
    }

    public C21349d(boolean z, boolean z2) {
        this.f66062c = z;
        this.f66063d = z2;
    }

    /* renamed from: a */
    public String m1812a(String str) {
        String trim = str.trim();
        return !this.f66062c ? C21200b.m2531a(trim) : trim;
    }

    /* renamed from: b */
    public String m1809b(String str) {
        String trim = str.trim();
        return !this.f66063d ? C21200b.m2531a(trim) : trim;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C21227b m1811a(C21227b bVar) {
        if (bVar != null && !this.f66063d) {
            bVar.m2110g();
        }
        return bVar;
    }
}
