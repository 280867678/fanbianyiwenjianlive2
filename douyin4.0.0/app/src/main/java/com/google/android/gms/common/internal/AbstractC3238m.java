package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.m */
/* loaded from: classes.dex */
public abstract class AbstractC3238m {

    /* renamed from: a */
    private static final Object f21601a = new Object();

    /* renamed from: b */
    private static AbstractC3238m f21602b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract boolean mo21453a(C3239a aVar, ServiceConnection serviceConnection, String str);

    /* renamed from: b */
    protected abstract void mo21449b(C3239a aVar, ServiceConnection serviceConnection, String str);

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3238m m21454a(Context context) {
        synchronized (f21601a) {
            if (f21602b == null) {
                f21602b = new C3184az(context.getApplicationContext());
            }
        }
        return f21602b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.m$a */
    /* loaded from: classes.dex */
    public static final class C3239a {

        /* renamed from: a */
        private final String f21603a;

        /* renamed from: b */
        private final String f21604b;

        /* renamed from: c */
        private final ComponentName f21605c;

        /* renamed from: d */
        private final int f21606d;

        public C3239a(String str, int i) {
            this.f21603a = C3156aa.m21633a(str);
            this.f21604b = "com.google.android.gms";
            this.f21605c = null;
            this.f21606d = TsExtractor.f16804l;
        }

        public C3239a(String str, String str2, int i) {
            this.f21603a = C3156aa.m21633a(str);
            this.f21604b = C3156aa.m21633a(str2);
            this.f21605c = null;
            this.f21606d = i;
        }

        public C3239a(ComponentName componentName, int i) {
            this.f21603a = null;
            this.f21604b = null;
            this.f21605c = (ComponentName) C3156aa.m21635a(componentName);
            this.f21606d = TsExtractor.f16804l;
        }

        public final String toString() {
            String str = this.f21603a;
            return str == null ? this.f21605c.flattenToString() : str;
        }

        /* renamed from: a */
        public final String m21447a() {
            return this.f21604b;
        }

        /* renamed from: b */
        public final ComponentName m21445b() {
            return this.f21605c;
        }

        /* renamed from: c */
        public final int m21444c() {
            return this.f21606d;
        }

        /* renamed from: a */
        public final Intent m21446a(Context context) {
            String str = this.f21603a;
            if (str != null) {
                return new Intent(str).setPackage(this.f21604b);
            }
            return new Intent().setComponent(this.f21605c);
        }

        public final int hashCode() {
            return C3262y.m21260a(this.f21603a, this.f21604b, this.f21605c, Integer.valueOf(this.f21606d));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3239a)) {
                return false;
            }
            C3239a aVar = (C3239a) obj;
            return C3262y.m21261a(this.f21603a, aVar.f21603a) && C3262y.m21261a(this.f21604b, aVar.f21604b) && C3262y.m21261a(this.f21605c, aVar.f21605c) && this.f21606d == aVar.f21606d;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21452a(String str, ServiceConnection serviceConnection, String str2) {
        return mo21453a(new C3239a(str, (int) TsExtractor.f16804l), serviceConnection, str2);
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m21455a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return mo21453a(new C3239a(componentName, (int) TsExtractor.f16804l), serviceConnection, str);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m21448b(String str, ServiceConnection serviceConnection, String str2) {
        mo21449b(new C3239a(str, (int) TsExtractor.f16804l), serviceConnection, str2);
    }

    /* renamed from: a */
    public final void m21451a(String str, String str2, int i, ServiceConnection serviceConnection, String str3) {
        mo21449b(new C3239a(str, str2, i), serviceConnection, str3);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m21450b(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        mo21449b(new C3239a(componentName, (int) TsExtractor.f16804l), serviceConnection, str);
    }
}
