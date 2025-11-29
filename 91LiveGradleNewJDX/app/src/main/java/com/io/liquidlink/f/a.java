package com.io.liquidlink.f;

import android.content.Context;

/* loaded from: classes3.dex */
public abstract class a implements e {

    /* renamed from: a  reason: collision with root package name */
    protected Context f519a;

    /* renamed from: b  reason: collision with root package name */
    private volatile String f520b = null;
    private volatile boolean c = false;

    public a(Context context) {
        this.f519a = context;
    }

    @Override // com.io.liquidlink.f.e
    public synchronized String a(String str) {
        if (this.c) {
            return this.f520b;
        }
        this.f520b = c(str);
        this.c = true;
        return this.f520b;
    }

    @Override // com.io.liquidlink.f.e
    public synchronized void a(String str, String str2) {
        if (str2 != null) {
            if (!this.c || !str2.equals(this.f520b)) {
                if (b(str, str2)) {
                    this.c = true;
                } else {
                    this.c = false;
                }
                this.f520b = str2;
            }
        }
    }

    @Override // com.io.liquidlink.f.e
    public synchronized void b(String str) {
        if (d(str)) {
            this.f520b = null;
            this.c = true;
        }
    }

    abstract boolean b(String str, String str2);

    abstract String c(String str);

    abstract boolean d(String str);
}
