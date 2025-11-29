package com.io.liquidlink.f;

import android.content.Context;

/* loaded from: classes7.dex */
public abstract class a implements e {
    protected Context a;
    private volatile String b = null;
    private volatile boolean c = false;

    public a(Context context) {
        this.a = context;
    }

    @Override // com.io.liquidlink.f.e
    public synchronized String a(String str) {
        if (this.c) {
            return this.b;
        }
        this.b = c(str);
        this.c = true;
        return this.b;
    }

    @Override // com.io.liquidlink.f.e
    public synchronized void a(String str, String str2) {
        if (str2 != null) {
            if (!this.c || !str2.equals(this.b)) {
                if (b(str, str2)) {
                    this.c = true;
                } else {
                    this.c = false;
                }
                this.b = str2;
            }
        }
    }

    @Override // com.io.liquidlink.f.e
    public synchronized void b(String str) {
        if (d(str)) {
            this.b = null;
            this.c = true;
        }
    }

    abstract boolean b(String str, String str2);

    abstract String c(String str);

    abstract boolean d(String str);
}
