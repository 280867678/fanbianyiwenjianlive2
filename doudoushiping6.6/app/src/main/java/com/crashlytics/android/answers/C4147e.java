package com.crashlytics.android.answers;

import io.fabric.sdk.android.C17558d;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.crashlytics.android.answers.e */
/* loaded from: classes2.dex */
class C4147e {

    /* renamed from: a */
    final int f12126a;

    /* renamed from: b */
    final int f12127b;

    /* renamed from: c */
    boolean f12128c;

    public C4147e(int i, int i2, boolean z) {
        this.f12126a = i;
        this.f12127b = i2;
        this.f12128c = z;
    }

    /* renamed from: a */
    public String m56791a(String str) {
        if (str.length() <= this.f12127b) {
            return str;
        }
        m56792a(new IllegalArgumentException(String.format(Locale.US, "String is too long, truncating to %d characters", Integer.valueOf(this.f12127b))));
        return str.substring(0, this.f12127b);
    }

    /* renamed from: a */
    public boolean m56793a(Object obj, String str) {
        if (obj != null) {
            return false;
        }
        m56792a(new NullPointerException(str + " must not be null"));
        return true;
    }

    /* renamed from: a */
    public boolean m56790a(Map<String, Object> map, String str) {
        if (map.size() < this.f12126a || map.containsKey(str)) {
            return false;
        }
        m56792a(new IllegalArgumentException(String.format(Locale.US, "Limit of %d attributes reached, skipping attribute", Integer.valueOf(this.f12126a))));
        return true;
    }

    /* renamed from: a */
    private void m56792a(RuntimeException runtimeException) {
        if (!this.f12128c) {
            C17558d.m18063i().mo17992e(C4144b.f12116a, "Invalid user input detected", runtimeException);
            return;
        }
        throw runtimeException;
    }
}
