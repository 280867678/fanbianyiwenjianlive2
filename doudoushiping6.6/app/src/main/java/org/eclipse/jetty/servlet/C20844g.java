package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: org.eclipse.jetty.servlet.g */
/* loaded from: classes.dex */
public class C20844g {

    /* renamed from: a */
    private String[] f64959a;

    /* renamed from: b */
    private String f64960b;

    /* renamed from: c */
    private boolean f64961c;

    /* renamed from: a */
    public String[] m3661a() {
        return this.f64959a;
    }

    /* renamed from: b */
    public String m3656b() {
        return this.f64960b;
    }

    /* renamed from: a */
    public void m3657a(String[] strArr) {
        this.f64959a = strArr;
    }

    /* renamed from: a */
    public void m3659a(String str) {
        this.f64959a = new String[]{str};
    }

    /* renamed from: b */
    public void m3655b(String str) {
        this.f64960b = str;
    }

    /* renamed from: c */
    public boolean m3654c() {
        return this.f64961c;
    }

    /* renamed from: a */
    public void m3658a(boolean z) {
        this.f64961c = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String[] strArr = this.f64959a;
        sb.append(strArr == null ? "[]" : Arrays.asList(strArr).toString());
        sb.append("=>");
        sb.append(this.f64960b);
        return sb.toString();
    }

    /* renamed from: a */
    public void m3660a(Appendable appendable, String str) throws IOException {
        appendable.append(String.valueOf(this)).append("\n");
    }
}
