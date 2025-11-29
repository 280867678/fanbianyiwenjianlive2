package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzma;
import com.google.android.gms.internal.measurement.zzod;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzy extends zzgu {

    /* renamed from: b */
    public Boolean f22033b;
    @NonNull

    /* renamed from: c */
    public zzaa f22034c = zzab.f21061a;

    /* renamed from: d */
    public Boolean f22035d;

    public zzy(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: r */
    public static long m21904r() {
        return zzat.f21126E.m22624a(null).longValue();
    }

    /* renamed from: s */
    public static long m21903s() {
        return zzat.f21175e.m22624a(null).longValue();
    }

    /* renamed from: a */
    public final void m21930a(@NonNull zzaa zzaaVar) {
        this.f22034c = zzaaVar;
    }

    /* renamed from: b */
    public final int m21923b(@Size(min = 1) String str) {
        return (!zzma.m23013a() || !m21918d(null, zzat.f21131Ga)) ? TbsListener.ErrorCode.INFO_CODE_MINIQB : m21925a(str, zzat.f21134I, TbsListener.ErrorCode.INFO_CODE_MINIQB, GSYVideoView.CHANGE_DELAY_TIME);
    }

    @WorkerThread
    /* renamed from: c */
    public final int m21921c(@Size(min = 1) String str) {
        return m21922b(str, zzat.f21197p);
    }

    /* renamed from: d */
    public final int m21919d(@Size(min = 1) String str) {
        if (!zzma.m23013a() || !m21918d(null, zzat.f21131Ga)) {
            return 25;
        }
        return m21925a(str, zzat.f21132H, 25, 100);
    }

    @WorkerThread
    /* renamed from: e */
    public final long m21917e(String str) {
        return m21926a(str, zzat.f21171c);
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: f */
    public final Boolean m21915f(@Size(min = 1) String str) {
        Preconditions.m24851b(str);
        Bundle w = m21899w();
        if (w == null) {
            mo22086h().m22576s().m22567a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!w.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(w.getBoolean(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.Nullable
    @com.google.android.gms.common.util.VisibleForTesting
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.lang.String> m21914g(@androidx.annotation.Size(min = 1) java.lang.String r4) {
        /*
            r3 = this;
            com.google.android.gms.common.internal.Preconditions.m24851b(r4)
            android.os.Bundle r0 = r3.m21899w()
            r1 = 0
            if (r0 != 0) goto L19
            com.google.android.gms.measurement.internal.zzex r4 = r3.mo22086h()
            com.google.android.gms.measurement.internal.zzez r4 = r4.m22576s()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.m22567a(r0)
        L17:
            r4 = r1
            goto L28
        L19:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L20
            goto L17
        L20:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L28:
            if (r4 != 0) goto L2b
            return r1
        L2b:
            android.content.Context r0 = r3.mo22088f()     // Catch: android.content.res.Resources.NotFoundException -> L43
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L43
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L43
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            if (r4 != 0) goto L3e
            return r1
        L3e:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            return r4
        L43:
            r4 = move-exception
            com.google.android.gms.measurement.internal.zzex r0 = r3.mo22086h()
            com.google.android.gms.measurement.internal.zzez r0 = r0.m22576s()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.m22566a(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.m21914g(java.lang.String):java.util.List");
    }

    /* renamed from: h */
    public final boolean m21913h(String str) {
        return "1".equals(this.f22034c.mo22430a(str, "gaia_collection_enabled"));
    }

    /* renamed from: i */
    public final boolean m21912i(String str) {
        return "1".equals(this.f22034c.mo22430a(str, "measurement.event_sampling_enabled"));
    }

    @WorkerThread
    /* renamed from: j */
    public final boolean m21911j(String str) {
        return m21918d(str, zzat.f21140L);
    }

    @WorkerThread
    /* renamed from: k */
    public final String m21910k(String str) {
        zzem<String> zzemVar = zzat.f21142M;
        if (str == null) {
            return zzemVar.m22624a(null);
        }
        return zzemVar.m22624a(this.f22034c.mo22430a(str, zzemVar.m22625a()));
    }

    /* renamed from: m */
    public final int m21909m() {
        if (zzma.m23013a() && m22337l().m21918d(null, zzat.f21133Ha)) {
            zzkx j = m22339j();
            Boolean F = j.f21601a.m22405D().m22234F();
            if (j.m21959v() >= 201500 || (F != null && !F.booleanValue())) {
                return 100;
            }
        }
        return 25;
    }

    /* renamed from: n */
    public final boolean m21908n() {
        if (this.f22035d == null) {
            synchronized (this) {
                if (this.f22035d == null) {
                    ApplicationInfo applicationInfo = mo22088f().getApplicationInfo();
                    String a = ProcessUtils.m24737a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.f22035d = Boolean.valueOf(str != null && str.equals(a));
                    }
                    if (this.f22035d == null) {
                        this.f22035d = Boolean.TRUE;
                        mo22086h().m22576s().m22567a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f22035d.booleanValue();
    }

    /* renamed from: o */
    public final boolean m21907o() {
        Boolean f = m21915f("firebase_analytics_collection_deactivated");
        return f != null && f.booleanValue();
    }

    /* renamed from: p */
    public final Boolean m21906p() {
        Boolean f = m21915f("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(f == null || f.booleanValue());
    }

    /* renamed from: q */
    public final Boolean m21905q() {
        boolean z = true;
        if (!zzod.m22916a() || !m21929a(zzat.f21214xa)) {
            return true;
        }
        Boolean f = m21915f("google_analytics_automatic_screen_reporting_enabled");
        if (f != null && !f.booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: t */
    public final String m21902t() {
        return m21924a("debug.firebase.analytics.app", "");
    }

    /* renamed from: u */
    public final String m21901u() {
        return m21924a("debug.deferred.deeplink", "");
    }

    @WorkerThread
    /* renamed from: v */
    public final boolean m21900v() {
        if (this.f22033b == null) {
            this.f22033b = m21915f("app_measurement_lite");
            if (this.f22033b == null) {
                this.f22033b = false;
            }
        }
        return this.f22033b.booleanValue() || !this.f21601a.m22407B();
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: w */
    public final Bundle m21899w() {
        try {
            if (mo22088f().getPackageManager() == null) {
                mo22086h().m22576s().m22567a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a = Wrappers.m24714a(mo22088f()).m24717a(mo22088f().getPackageName(), 128);
            if (a != null) {
                return a.metaData;
            }
            mo22086h().m22576s().m22567a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            mo22086h().m22576s().m22566a("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* renamed from: a */
    public final int m21927a(@Size(min = 1) String str) {
        return m21925a(str, zzat.f21136J, 25, 100);
    }

    @WorkerThread
    /* renamed from: c */
    public final double m21920c(String str, @NonNull zzem<Double> zzemVar) {
        if (str == null) {
            return zzemVar.m22624a(null).doubleValue();
        }
        String a = this.f22034c.mo22430a(str, zzemVar.m22625a());
        if (TextUtils.isEmpty(a)) {
            return zzemVar.m22624a(null).doubleValue();
        }
        try {
            return zzemVar.m22624a(Double.valueOf(Double.parseDouble(a))).doubleValue();
        } catch (NumberFormatException unused) {
            return zzemVar.m22624a(null).doubleValue();
        }
    }

    /* renamed from: e */
    public final boolean m21916e(String str, zzem<Boolean> zzemVar) {
        return m21918d(str, zzemVar);
    }

    @WorkerThread
    /* renamed from: a */
    public final long m21926a(String str, @NonNull zzem<Long> zzemVar) {
        if (str == null) {
            return zzemVar.m22624a(null).longValue();
        }
        String a = this.f22034c.mo22430a(str, zzemVar.m22625a());
        if (TextUtils.isEmpty(a)) {
            return zzemVar.m22624a(null).longValue();
        }
        try {
            return zzemVar.m22624a(Long.valueOf(Long.parseLong(a))).longValue();
        } catch (NumberFormatException unused) {
            return zzemVar.m22624a(null).longValue();
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final int m21922b(String str, @NonNull zzem<Integer> zzemVar) {
        if (str == null) {
            return zzemVar.m22624a(null).intValue();
        }
        String a = this.f22034c.mo22430a(str, zzemVar.m22625a());
        if (TextUtils.isEmpty(a)) {
            return zzemVar.m22624a(null).intValue();
        }
        try {
            return zzemVar.m22624a(Integer.valueOf(Integer.parseInt(a))).intValue();
        } catch (NumberFormatException unused) {
            return zzemVar.m22624a(null).intValue();
        }
    }

    @WorkerThread
    /* renamed from: d */
    public final boolean m21918d(String str, @NonNull zzem<Boolean> zzemVar) {
        if (str == null) {
            return zzemVar.m22624a(null).booleanValue();
        }
        String a = this.f22034c.mo22430a(str, zzemVar.m22625a());
        if (TextUtils.isEmpty(a)) {
            return zzemVar.m22624a(null).booleanValue();
        }
        return zzemVar.m22624a(Boolean.valueOf(Boolean.parseBoolean(a))).booleanValue();
    }

    @WorkerThread
    /* renamed from: a */
    public final int m21925a(String str, @NonNull zzem<Integer> zzemVar, int i, int i2) {
        return Math.max(Math.min(m21922b(str, zzemVar), i2), i);
    }

    /* renamed from: a */
    public final boolean m21929a(zzem<Boolean> zzemVar) {
        return m21918d(null, zzemVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (android.text.TextUtils.isEmpty(r1) != false) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m21928a(com.google.android.gms.measurement.internal.zzf r6) {
        /*
            r5 = this;
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = r6.m22514n()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L33
            boolean r1 = com.google.android.gms.internal.measurement.zznq.m22943a()
            if (r1 == 0) goto L2f
            com.google.android.gms.measurement.internal.zzy r1 = r5.m22337l()
            java.lang.String r2 = r6.m22518l()
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r3 = com.google.android.gms.measurement.internal.zzat.f21190la
            boolean r1 = r1.m21918d(r2, r3)
            if (r1 == 0) goto L2f
            java.lang.String r1 = r6.m22510p()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L33
        L2f:
            java.lang.String r1 = r6.m22512o()
        L33:
            com.google.android.gms.measurement.internal.zzem<java.lang.String> r2 = com.google.android.gms.measurement.internal.zzat.f21177f
            r3 = 0
            java.lang.Object r2 = r2.m22624a(r3)
            java.lang.String r2 = (java.lang.String) r2
            android.net.Uri$Builder r2 = r0.scheme(r2)
            com.google.android.gms.measurement.internal.zzem<java.lang.String> r4 = com.google.android.gms.measurement.internal.zzat.f21179g
            java.lang.Object r3 = r4.m22624a(r3)
            java.lang.String r3 = (java.lang.String) r3
            android.net.Uri$Builder r2 = r2.encodedAuthority(r3)
            java.lang.String r3 = "config/app/"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r4 = r1.length()
            if (r4 == 0) goto L5d
            java.lang.String r1 = r3.concat(r1)
            goto L62
        L5d:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r3)
        L62:
            android.net.Uri$Builder r1 = r2.path(r1)
            java.lang.String r6 = r6.m22516m()
            java.lang.String r2 = "app_instance_id"
            android.net.Uri$Builder r6 = r1.appendQueryParameter(r2, r6)
            java.lang.String r1 = "platform"
            java.lang.String r2 = "android"
            android.net.Uri$Builder r6 = r6.appendQueryParameter(r1, r2)
            java.lang.String r1 = "gmp_version"
            java.lang.String r2 = "31049"
            r6.appendQueryParameter(r1, r2)
            android.net.Uri r6 = r0.build()
            java.lang.String r6 = r6.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzy.m21928a(com.google.android.gms.measurement.internal.zzf):java.lang.String");
    }

    /* renamed from: a */
    public final String m21924a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e) {
            mo22086h().m22576s().m22566a("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            mo22086h().m22576s().m22566a("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            mo22086h().m22576s().m22566a("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            mo22086h().m22576s().m22566a("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }
}
