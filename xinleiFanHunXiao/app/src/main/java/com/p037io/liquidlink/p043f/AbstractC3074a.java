package com.p037io.liquidlink.p043f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.a */
/* loaded from: classes7.dex */
public abstract class AbstractC3074a implements AbstractC3078e {

    /* renamed from: a */
    protected Context f1332a;

    /* renamed from: b */
    private volatile String f1333b = null;

    /* renamed from: c */
    private volatile boolean f1334c = false;

    public AbstractC3074a(Context context) {
        this.f1332a = context;
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3078e
    /* renamed from: a */
    public synchronized String mo1511a(String str) {
        if (this.f1334c) {
            return this.f1333b;
        }
        this.f1333b = mo1517c(str);
        this.f1334c = true;
        return this.f1333b;
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3078e
    /* renamed from: a */
    public synchronized void mo1510a(String str, String str2) {
        if (str2 != null) {
            if (!this.f1334c || !str2.equals(this.f1333b)) {
                if (mo1518b(str, str2)) {
                    this.f1334c = true;
                } else {
                    this.f1334c = false;
                }
                this.f1333b = str2;
            }
        }
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3078e
    /* renamed from: b */
    public synchronized void mo1509b(String str) {
        if (mo1516d(str)) {
            this.f1333b = null;
            this.f1334c = true;
        }
    }

    /* renamed from: b */
    abstract boolean mo1518b(String str, String str2);

    /* renamed from: c */
    abstract String mo1517c(String str);

    /* renamed from: d */
    abstract boolean mo1516d(String str);
}
