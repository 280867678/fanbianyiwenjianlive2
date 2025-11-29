package com.jg.ids;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class f implements k {

    /* renamed from: a  reason: collision with root package name */
    protected Context f5453a;

    /* renamed from: b  reason: collision with root package name */
    private String f5454b;

    /* renamed from: c  reason: collision with root package name */
    private String f5455c;

    /* renamed from: d  reason: collision with root package name */
    private String f5456d;

    public f(Context context) {
        this.f5453a = null;
        this.f5454b = "";
        this.f5455c = "";
        this.f5456d = "";
        this.f5453a = context;
        try {
            this.f5454b = l.a().b();
            this.f5455c = l.a().c();
            this.f5456d = l.a().d();
        } catch (Throwable th) {
        }
    }

    public final void a(String str) {
        try {
            this.f5454b = str;
            l.a().a(this.f5454b);
        } catch (Throwable th) {
        }
    }

    public final void b(String str) {
        try {
            this.f5455c = str;
            l.a().b(this.f5455c);
        } catch (Throwable th) {
        }
    }

    public final void c(String str) {
        try {
            this.f5456d = str;
            l.a().c(this.f5456d);
        } catch (Throwable th) {
        }
    }

    @Override // com.jg.ids.k
    public String a(Context context) {
        return this.f5455c;
    }

    @Override // com.jg.ids.k
    public String b(Context context) {
        return this.f5456d;
    }

    @Override // com.jg.ids.k
    public String c(Context context) {
        return this.f5454b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean c() {
        return TextUtils.isEmpty(this.f5454b) || TextUtils.isEmpty(this.f5455c) || TextUtils.isEmpty(this.f5456d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean d(Context context) {
        return true;
    }
}
