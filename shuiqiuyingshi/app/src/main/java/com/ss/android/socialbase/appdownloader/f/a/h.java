package com.ss.android.socialbase.appdownloader.f.a;

import java.io.PrintStream;

/* compiled from: XmlPullParserException.java */
/* loaded from: classes6.dex */
public class h extends Exception {

    /* renamed from: a  reason: collision with root package name */
    protected Throwable f4498a;

    /* renamed from: b  reason: collision with root package name */
    protected int f4499b;
    protected int c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(String str, g gVar, Throwable th) {
        super(r0.toString());
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        String str4 = "";
        if (str == null) {
            str2 = str4;
        } else {
            str2 = str + " ";
        }
        sb.append(str2);
        if (gVar == null) {
            str3 = str4;
        } else {
            str3 = "(position:" + gVar.d() + ") ";
        }
        sb.append(str3);
        if (th != null) {
            str4 = "caused by: " + th;
        }
        sb.append(str4);
        this.f4499b = -1;
        this.c = -1;
        if (gVar != null) {
            this.f4499b = gVar.c();
            this.c = gVar.f();
        }
        this.f4498a = th;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.f4498a == null) {
            super.printStackTrace();
            return;
        }
        synchronized (System.err) {
            PrintStream printStream = System.err;
            printStream.println(super.getMessage() + "; nested exception is:");
            this.f4498a.printStackTrace();
        }
    }
}
