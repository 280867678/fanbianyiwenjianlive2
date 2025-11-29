package com.huawei.updatesdk.p353a.p363b.p367c;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* renamed from: com.huawei.updatesdk.a.b.c.b */
/* loaded from: classes.dex */
public final class C3512b {

    /* renamed from: a */
    private Intent f16459a;

    private C3512b(Intent intent) {
        this.f16459a = intent;
    }

    /* renamed from: a */
    public static C3512b m7666a(Intent intent) {
        return new C3512b(intent);
    }

    /* renamed from: a */
    public long m7664a(String str, int i) {
        if (m7659d()) {
            try {
                return this.f16459a.getLongExtra(str, i);
            } catch (Exception unused) {
                Log.e("SecureIntent", "getIntExtra exception!");
            }
        }
        return i;
    }

    /* renamed from: a */
    public Bundle m7667a() {
        if (m7659d()) {
            return this.f16459a.getExtras();
        }
        return null;
    }

    /* renamed from: a */
    public String m7665a(String str) {
        if (!m7659d()) {
            return "";
        }
        try {
            return this.f16459a.getStringExtra(str);
        } catch (Exception unused) {
            Log.e("SecureIntent", "getStringExtra exception!");
            return "";
        }
    }

    /* renamed from: a */
    public boolean m7663a(String str, boolean z) {
        if (m7659d()) {
            try {
                return this.f16459a.getBooleanExtra(str, z);
            } catch (Exception unused) {
                Log.e("SecureIntent", "getBooleanExtra exception!");
            }
        }
        return z;
    }

    /* renamed from: b */
    public int m7661b(String str, int i) {
        if (m7659d()) {
            try {
                return this.f16459a.getIntExtra(str, i);
            } catch (Exception unused) {
                Log.e("SecureIntent", "getIntExtra exception!");
            }
        }
        return i;
    }

    /* renamed from: b */
    public String m7662b() {
        String action;
        return (!m7659d() || (action = this.f16459a.getAction()) == null) ? "" : action;
    }

    /* renamed from: c */
    public Intent m7660c() {
        return this.f16459a;
    }

    /* renamed from: d */
    public boolean m7659d() {
        return this.f16459a != null;
    }
}
