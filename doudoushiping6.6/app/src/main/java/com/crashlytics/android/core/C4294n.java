package com.crashlytics.android.core;

import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.p463c.AbstractC17599a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.n */
/* loaded from: classes2.dex */
public class C4294n {

    /* renamed from: a */
    private final String f12572a;

    /* renamed from: b */
    private final AbstractC17599a f12573b;

    public C4294n(String str, AbstractC17599a aVar) {
        this.f12572a = str;
        this.f12573b = aVar;
    }

    /* renamed from: a */
    public boolean m56278a() {
        try {
            return m56275d().createNewFile();
        } catch (IOException e) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo17992e(C4287m.f12538a, "Error creating marker: " + this.f12572a, e);
            return false;
        }
    }

    /* renamed from: b */
    public boolean m56277b() {
        return m56275d().exists();
    }

    /* renamed from: c */
    public boolean m56276c() {
        return m56275d().delete();
    }

    /* renamed from: d */
    private File m56275d() {
        return new File(this.f12573b.mo17933c(), this.f12572a);
    }
}
