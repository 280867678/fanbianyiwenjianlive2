package com.crashlytics.android.core;

import android.os.AsyncTask;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;

/* renamed from: com.crashlytics.android.core.j */
/* loaded from: classes2.dex */
public class C4242j {
    /* renamed from: a */
    public void m56445a(String str) {
        throw new RuntimeException(str);
    }

    /* renamed from: a */
    public int m56447a() {
        return m56447a() + ((int) Math.random());
    }

    /* renamed from: b */
    public void m56444b() {
        int i = new int[2][10];
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo18001a(C4287m.f12538a, "Out of bounds value: " + i);
    }

    /* renamed from: a */
    public void m56446a(final long j) {
        new AsyncTask<Void, Void, Void>() { // from class: com.crashlytics.android.core.j.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Void doInBackground(Void... voidArr) {
                try {
                    Thread.sleep(j);
                } catch (InterruptedException unused) {
                }
                C4242j.this.m56445a("Background thread crash");
                return null;
            }
        }.execute(null);
    }

    /* renamed from: c */
    public void m56442c() {
        try {
            m56443b("1");
        } catch (Exception e) {
            try {
                throw new RuntimeException("2", e);
            } catch (Exception e2) {
                try {
                    throw new RuntimeException("3", e2);
                } catch (Exception e3) {
                    try {
                        throw new RuntimeException("4", e3);
                    } catch (Exception e4) {
                        throw new RuntimeException("5", e4);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m56443b(String str) {
        throw new RuntimeException(str);
    }
}
