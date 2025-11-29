package com.p037io.liquidlink.p043f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.a */
/* loaded from: classes7.dex */
public abstract class AbstractC3072a implements AbstractC3076e {

    /* renamed from: a */
    protected Context f1332a;

    /* renamed from: b */
    private volatile String f1333b = null;

    /* renamed from: c */
    private volatile boolean f1334c = false;

    public AbstractC3072a(Context context) {
        this.f1332a = context;
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3076e
    /* renamed from: a */
    public synchronized String mo1384a(String str) {
        if (this.f1334c) {
            return this.f1333b;
        }
        this.f1333b = mo1390c(str);
        this.f1334c = true;
        return this.f1333b;
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3076e
    /* renamed from: a */
    public synchronized void mo1383a(String str, String str2) {
        if (str2 != null) {
            if (!this.f1334c || !str2.equals(this.f1333b)) {
                if (mo1391b(str, str2)) {
                    this.f1334c = true;
                } else {
                    this.f1334c = false;
                }
                this.f1333b = str2;
            }
        }
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3076e
    /* renamed from: b */
    public synchronized void mo1382b(String str) {
        if (mo1389d(str)) {
            this.f1333b = null;
            this.f1334c = true;
        }
    }

    /* renamed from: b */
    abstract boolean mo1391b(String str, String str2);

    /* renamed from: c */
    abstract String mo1390c(String str);

    /* renamed from: d */
    abstract boolean mo1389d(String str);
}
