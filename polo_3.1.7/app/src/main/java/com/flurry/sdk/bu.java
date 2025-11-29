package com.flurry.sdk;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class bu {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1712a;

    /* renamed from: b  reason: collision with root package name */
    public final bv f1713b;

    /* renamed from: c  reason: collision with root package name */
    public final File f1714c;

    /* renamed from: d  reason: collision with root package name */
    public String f1715d;

    public bu() {
        this(b.a());
    }

    private void b(String str) {
        if (str != null) {
            this.f1715d = str;
        }
    }

    public final synchronized void a(String str) {
        this.f1712a = true;
        b(str);
        dy.a(this.f1714c, this.f1715d);
    }

    public bu(Context context) {
        this.f1713b = new bv();
        this.f1714c = context.getFileStreamPath(".flurryinstallreceiver.");
        cy.a(3, "InstallLogger", "Referrer file name if it exists:  " + this.f1714c);
    }

    public final synchronized Map<String, List<String>> a() {
        if (!this.f1712a) {
            this.f1712a = true;
            cy.a(4, "InstallLogger", "Loading referrer info from file: " + this.f1714c.getAbsolutePath());
            String c2 = dy.c(this.f1714c);
            cy.a("InstallLogger", "Referrer file contents: ".concat(String.valueOf(c2)));
            b(c2);
        }
        return bv.a(this.f1715d);
    }
}
