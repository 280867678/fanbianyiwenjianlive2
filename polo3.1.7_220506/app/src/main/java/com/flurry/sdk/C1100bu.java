package com.flurry.sdk;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* renamed from: com.flurry.sdk.bu */
/* loaded from: classes.dex */
public final class C1100bu {

    /* renamed from: a */
    public boolean f2484a;

    /* renamed from: b */
    public final C1101bv f2485b;

    /* renamed from: c */
    public final File f2486c;

    /* renamed from: d */
    public String f2487d;

    public C1100bu() {
        this(C1038b.m19815a());
    }

    /* renamed from: b */
    private void m19745b(String str) {
        if (str != null) {
            this.f2487d = str;
        }
    }

    /* renamed from: a */
    public final synchronized void m19746a(String str) {
        this.f2484a = true;
        m19745b(str);
        C1198dy.m19518a(this.f2486c, this.f2487d);
    }

    public C1100bu(Context context) {
        this.f2485b = new C1101bv();
        this.f2486c = context.getFileStreamPath(".flurryinstallreceiver.");
        C1150cy.m19609a(3, "InstallLogger", "Referrer file name if it exists:  " + this.f2486c);
    }

    /* renamed from: a */
    public final synchronized Map<String, List<String>> m19747a() {
        if (!this.f2484a) {
            this.f2484a = true;
            C1150cy.m19609a(4, "InstallLogger", "Loading referrer info from file: " + this.f2486c.getAbsolutePath());
            String c = C1198dy.m19514c(this.f2486c);
            C1150cy.m19607a("InstallLogger", "Referrer file contents: ".concat(String.valueOf(c)));
            m19745b(c);
        }
        return C1101bv.m19744a(this.f2487d);
    }
}
