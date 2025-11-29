package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class m {
    private static final Object o0 = new Object();
    private static m p0;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f6018a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6019b;

        /* renamed from: c  reason: collision with root package name */
        private final ComponentName f6020c;

        /* renamed from: d  reason: collision with root package name */
        private final int f6021d;

        public a(String str, int i) {
            this.f6018a = a0.b(str);
            this.f6019b = "com.google.android.gms";
            this.f6020c = null;
            this.f6021d = TsExtractor.x;
        }

        public final ComponentName a() {
            return this.f6020c;
        }

        public final String b() {
            return this.f6019b;
        }

        public final int c() {
            return this.f6021d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return y.a(this.f6018a, aVar.f6018a) && y.a(this.f6019b, aVar.f6019b) && y.a(this.f6020c, aVar.f6020c) && this.f6021d == aVar.f6021d;
        }

        public final int hashCode() {
            return y.a(this.f6018a, this.f6019b, this.f6020c, Integer.valueOf(this.f6021d));
        }

        public final String toString() {
            String str = this.f6018a;
            return str == null ? this.f6020c.flattenToString() : str;
        }

        public final Intent a(Context context) {
            String str = this.f6018a;
            if (str != null) {
                return new Intent(str).setPackage(this.f6019b);
            }
            return new Intent().setComponent(this.f6020c);
        }

        public a(String str, String str2, int i) {
            this.f6018a = a0.b(str);
            this.f6019b = a0.b(str2);
            this.f6020c = null;
            this.f6021d = i;
        }

        public a(ComponentName componentName, int i) {
            this.f6018a = null;
            this.f6019b = null;
            this.f6020c = (ComponentName) a0.a(componentName);
            this.f6021d = TsExtractor.x;
        }
    }

    @KeepForSdk
    public static m a(Context context) {
        synchronized (o0) {
            if (p0 == null) {
                p0 = new b1(context.getApplicationContext());
            }
        }
        return p0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean a(a aVar, ServiceConnection serviceConnection, String str);

    protected abstract void b(a aVar, ServiceConnection serviceConnection, String str);

    @KeepForSdk
    public void b(String str, ServiceConnection serviceConnection, String str2) {
        b(new a(str, (int) TsExtractor.x), serviceConnection, str2);
    }

    @KeepForSdk
    public void b(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        b(new a(componentName, (int) TsExtractor.x), serviceConnection, str);
    }

    @KeepForSdk
    public boolean a(String str, ServiceConnection serviceConnection, String str2) {
        return a(new a(str, (int) TsExtractor.x), serviceConnection, str2);
    }

    @KeepForSdk
    public boolean a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return a(new a(componentName, (int) TsExtractor.x), serviceConnection, str);
    }

    public final void a(String str, String str2, int i, ServiceConnection serviceConnection, String str3) {
        b(new a(str, str2, i), serviceConnection, str3);
    }
}
