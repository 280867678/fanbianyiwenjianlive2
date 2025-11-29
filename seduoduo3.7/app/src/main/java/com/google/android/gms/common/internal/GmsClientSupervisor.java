package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class GmsClientSupervisor {

    /* renamed from: a */
    public static final Object f19996a = new Object();

    /* renamed from: b */
    public static GmsClientSupervisor f19997b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class zza {

        /* renamed from: a */
        public final String f19998a;

        /* renamed from: b */
        public final String f19999b;

        /* renamed from: c */
        public final ComponentName f20000c = null;

        /* renamed from: d */
        public final int f20001d;

        public zza(String str, String str2, int i) {
            Preconditions.m24851b(str);
            this.f19998a = str;
            Preconditions.m24851b(str2);
            this.f19999b = str2;
            this.f20001d = i;
        }

        /* renamed from: a */
        public final ComponentName m24874a() {
            return this.f20000c;
        }

        /* renamed from: b */
        public final String m24872b() {
            return this.f19999b;
        }

        /* renamed from: c */
        public final int m24871c() {
            return this.f20001d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return Objects.m24863a(this.f19998a, zzaVar.f19998a) && Objects.m24863a(this.f19999b, zzaVar.f19999b) && Objects.m24863a(this.f20000c, zzaVar.f20000c) && this.f20001d == zzaVar.f20001d;
        }

        public final int hashCode() {
            return Objects.m24862a(this.f19998a, this.f19999b, this.f20000c, Integer.valueOf(this.f20001d));
        }

        public final String toString() {
            String str = this.f19998a;
            return str == null ? this.f20000c.flattenToString() : str;
        }

        /* renamed from: a */
        public final Intent m24873a(Context context) {
            String str = this.f19998a;
            if (str != null) {
                return new Intent(str).setPackage(this.f19999b);
            }
            return new Intent().setComponent(this.f20000c);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static GmsClientSupervisor m24876a(Context context) {
        synchronized (f19996a) {
            if (f19997b == null) {
                f19997b = new zze(context.getApplicationContext());
            }
        }
        return f19997b;
    }

    /* renamed from: a */
    public abstract boolean mo24804a(zza zzaVar, ServiceConnection serviceConnection, String str);

    /* renamed from: b */
    public abstract void mo24802b(zza zzaVar, ServiceConnection serviceConnection, String str);

    /* renamed from: a */
    public final void m24875a(String str, String str2, int i, ServiceConnection serviceConnection, String str3) {
        mo24802b(new zza(str, str2, i), serviceConnection, str3);
    }
}
