package org.jsoup.parser;

/* renamed from: org.jsoup.parser.c */
/* loaded from: classes.dex */
public class C21348c {

    /* renamed from: a */
    private int f66058a;

    /* renamed from: b */
    private String f66059b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21348c(int i, String str) {
        this.f66058a = i;
        this.f66059b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21348c(int i, String str, Object... objArr) {
        this.f66059b = String.format(str, objArr);
        this.f66058a = i;
    }

    /* renamed from: a */
    public String m1815a() {
        return this.f66059b;
    }

    /* renamed from: b */
    public int m1814b() {
        return this.f66058a;
    }

    public String toString() {
        return this.f66058a + ": " + this.f66059b;
    }
}
