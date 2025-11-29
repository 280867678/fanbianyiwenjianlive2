package org.apache.http.conn.ssl;

import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class SubjectName {

    /* renamed from: a */
    public final String f42905a;

    /* renamed from: b */
    public final int f42906b;

    public SubjectName(String str, int i) {
        Args.m475a(str, "Value");
        this.f42905a = str;
        Args.m471b(i, "Type");
        this.f42906b = i;
    }

    /* renamed from: a */
    public int m1780a() {
        return this.f42906b;
    }

    /* renamed from: b */
    public String m1779b() {
        return this.f42905a;
    }

    public String toString() {
        return this.f42905a;
    }
}
