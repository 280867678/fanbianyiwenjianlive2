package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.m */
/* loaded from: classes.dex */
public abstract class AbstractC2875m {

    /* renamed from: a */
    private static final Object f19575a = new Object();

    /* renamed from: b */
    private static AbstractC2875m f19576b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract boolean mo18868a(C2876a aVar, ServiceConnection serviceConnection, String str);

    /* renamed from: b */
    protected abstract void mo18864b(C2876a aVar, ServiceConnection serviceConnection, String str);

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2875m m18869a(Context context) {
        synchronized (f19575a) {
            if (f19576b == null) {
                f19576b = new C2821az(context.getApplicationContext());
            }
        }
        return f19576b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.gms.common.internal.m$a */
    /* loaded from: classes.dex */
    public static final class C2876a {

        /* renamed from: a */
        private final String f19577a;

        /* renamed from: b */
        private final String f19578b;

        /* renamed from: c */
        private final ComponentName f19579c;

        /* renamed from: d */
        private final int f19580d;

        public C2876a(String str, int i) {
            this.f19577a = C2793aa.m19048a(str);
            this.f19578b = "com.google.android.gms";
            this.f19579c = null;
            this.f19580d = TsExtractor.f14778l;
        }

        public C2876a(String str, String str2, int i) {
            this.f19577a = C2793aa.m19048a(str);
            this.f19578b = C2793aa.m19048a(str2);
            this.f19579c = null;
            this.f19580d = i;
        }

        public C2876a(ComponentName componentName, int i) {
            this.f19577a = null;
            this.f19578b = null;
            this.f19579c = (ComponentName) C2793aa.m19050a(componentName);
            this.f19580d = TsExtractor.f14778l;
        }

        public final String toString() {
            String str = this.f19577a;
            return str == null ? this.f19579c.flattenToString() : str;
        }

        /* renamed from: a */
        public final String m18862a() {
            return this.f19578b;
        }

        /* renamed from: b */
        public final ComponentName m18860b() {
            return this.f19579c;
        }

        /* renamed from: c */
        public final int m18859c() {
            return this.f19580d;
        }

        /* renamed from: a */
        public final Intent m18861a(Context context) {
            String str = this.f19577a;
            if (str != null) {
                return new Intent(str).setPackage(this.f19578b);
            }
            return new Intent().setComponent(this.f19579c);
        }

        public final int hashCode() {
            return C2899y.m18675a(this.f19577a, this.f19578b, this.f19579c, Integer.valueOf(this.f19580d));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2876a)) {
                return false;
            }
            C2876a aVar = (C2876a) obj;
            return C2899y.m18676a(this.f19577a, aVar.f19577a) && C2899y.m18676a(this.f19578b, aVar.f19578b) && C2899y.m18676a(this.f19579c, aVar.f19579c) && this.f19580d == aVar.f19580d;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m18867a(String str, ServiceConnection serviceConnection, String str2) {
        return mo18868a(new C2876a(str, (int) TsExtractor.f14778l), serviceConnection, str2);
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean m18870a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return mo18868a(new C2876a(componentName, (int) TsExtractor.f14778l), serviceConnection, str);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m18863b(String str, ServiceConnection serviceConnection, String str2) {
        mo18864b(new C2876a(str, (int) TsExtractor.f14778l), serviceConnection, str2);
    }

    /* renamed from: a */
    public final void m18866a(String str, String str2, int i, ServiceConnection serviceConnection, String str3) {
        mo18864b(new C2876a(str, str2, i), serviceConnection, str3);
    }

    @KeepForSdk
    /* renamed from: b */
    public void m18865b(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        mo18864b(new C2876a(componentName, (int) TsExtractor.f14778l), serviceConnection, str);
    }
}
