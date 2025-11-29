package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzbv;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzhv;
import com.google.android.gms.internal.measurement.zznq;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzac extends zzkm {

    /* renamed from: d */
    public static final String[] f21062d = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: e */
    public static final String[] f21063e = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: f */
    public static final String[] f21064f = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};

    /* renamed from: g */
    public static final String[] f21065g = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: h */
    public static final String[] f21066h = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: i */
    public static final String[] f21067i = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: j */
    public static final String[] f21068j = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: k */
    public static final String[] f21069k = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: m */
    public final zzki f21071m = new zzki(mo22132a());

    /* renamed from: l */
    public final zzah f21070l = new zzah(this, mo22088f(), "google_app_measurement.db");

    public zzac(zzkp zzkpVar) {
        super(zzkpVar);
    }

    @VisibleForTesting
    /* renamed from: H */
    public final boolean m22835H() {
        return mo22088f().getDatabasePath("google_app_measurement.db").exists();
    }

    @WorkerThread
    /* renamed from: I */
    public final void m22834I() {
        m22143s();
        m22779w().beginTransaction();
    }

    @WorkerThread
    /* renamed from: J */
    public final void m22833J() {
        m22143s();
        m22779w().endTransaction();
    }

    @WorkerThread
    /* renamed from: K */
    public final void m22832K() {
        int delete;
        mo22342c();
        m22143s();
        if (m22835H()) {
            long a = m22338k().f21436i.m22460a();
            long a2 = mo22132a().mo24757a();
            if (Math.abs(a2 - a) > zzat.f21217z.m22624a(null).longValue()) {
                m22338k().f21436i.m22459a(a2);
                mo22342c();
                m22143s();
                if (m22835H() && (delete = m22779w().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(mo22132a().mo24756b()), String.valueOf(zzy.m21904r())})) > 0) {
                    mo22086h().m22590A().m22566a("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
    }

    @WorkerThread
    /* renamed from: L */
    public final long m22831L() {
        return m22802a("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    @WorkerThread
    /* renamed from: M */
    public final long m22830M() {
        return m22802a("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    /* renamed from: N */
    public final boolean m22829N() {
        return m22795b("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    /* renamed from: O */
    public final boolean m22828O() {
        return m22795b("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    /* renamed from: P */
    public final long m22827P() {
        Cursor cursor = null;
        try {
            try {
                cursor = m22779w().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1L;
                }
                long j = cursor.getLong(0);
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22566a("Error querying raw events", e);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final long m22802a(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = m22779w().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22565a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final long m22795b(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = m22779w().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22565a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    @androidx.annotation.WorkerThread
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzky m22793c(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            com.google.android.gms.common.internal.Preconditions.m24851b(r19)
            com.google.android.gms.common.internal.Preconditions.m24851b(r20)
            r18.mo22342c()
            r18.m22143s()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.m22779w()     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            java.lang.String r11 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r1 = "value"
            java.lang.String r2 = "origin"
            java.lang.String[] r12 = new java.lang.String[]{r0, r1, r2}     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            java.lang.String r13 = "app_id=? and name=?"
            r0 = 2
            java.lang.String[] r14 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            r1 = 0
            r14[r1] = r19     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            r2 = 1
            r14[r2] = r8     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            r15 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L7e android.database.sqlite.SQLiteException -> L83
            boolean r3 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L7a
            if (r3 != 0) goto L3f
            if (r10 == 0) goto L3e
            r10.close()
        L3e:
            return r9
        L3f:
            long r5 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L7a
            r11 = r18
            java.lang.Object r7 = r11.m22822a(r10, r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            java.lang.String r3 = r10.getString(r0)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzky r0 = new com.google.android.gms.measurement.internal.zzky     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            boolean r1 = r10.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            if (r1 == 0) goto L6e
            com.google.android.gms.measurement.internal.zzex r1 = r18.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzez r1 = r1.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzex.m22581a(r19)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
            r1.m22566a(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> La6
        L6e:
            if (r10 == 0) goto L73
            r10.close()
        L73:
            return r0
        L74:
            r0 = move-exception
            goto L87
        L76:
            r0 = move-exception
            r11 = r18
            goto La7
        L7a:
            r0 = move-exception
            r11 = r18
            goto L87
        L7e:
            r0 = move-exception
            r11 = r18
            r10 = r9
            goto La7
        L83:
            r0 = move-exception
            r11 = r18
            r10 = r9
        L87:
            com.google.android.gms.measurement.internal.zzex r1 = r18.mo22086h()     // Catch: java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzez r1 = r1.m22576s()     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = "Error querying user property. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzex.m22581a(r19)     // Catch: java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzev r4 = r18.m22340e()     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = r4.m22592c(r8)     // Catch: java.lang.Throwable -> La6
            r1.m22564a(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> La6
            if (r10 == 0) goto La5
            r10.close()
        La5:
            return r9
        La6:
            r0 = move-exception
        La7:
            if (r10 == 0) goto Lac
            r10.close()
        Lac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22793c(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzky");
    }

    @WorkerThread
    /* renamed from: d */
    public final zzw m22791d(String str, String str2) {
        Cursor cursor;
        Throwable th;
        SQLiteException e;
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        mo22342c();
        m22143s();
        try {
            try {
                cursor = m22779w().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
                String string = cursor.getString(0);
                try {
                    Object a = m22822a(cursor, 1);
                    zzw zzwVar = new zzw(str, string, new zzkw(str2, cursor.getLong(8), a, string), cursor.getLong(6), cursor.getInt(2) != 0, cursor.getString(3), (zzar) m22141m().m22039a(cursor.getBlob(5), zzar.CREATOR), cursor.getLong(4), (zzar) m22141m().m22039a(cursor.getBlob(7), zzar.CREATOR), cursor.getLong(9), (zzar) m22141m().m22039a(cursor.getBlob(10), zzar.CREATOR));
                    if (cursor.moveToNext()) {
                        mo22086h().m22576s().m22565a("Got multiple records for conditional property, expected one", zzex.m22581a(str), m22340e().m22592c(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzwVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    mo22086h().m22576s().m22564a("Error querying conditional property", zzex.m22581a(str), m22340e().m22592c(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    @WorkerThread
    /* renamed from: e */
    public final int m22789e(String str, String str2) {
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        mo22342c();
        m22143s();
        try {
            return m22779w().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22564a("Error deleting conditional property", zzex.m22581a(str), m22340e().m22592c(str2), e);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbv.zzb>> m22787f(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m22143s()
            r12.mo22342c()
            com.google.android.gms.common.internal.Preconditions.m24851b(r13)
            com.google.android.gms.common.internal.Preconditions.m24851b(r14)
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m22779w()
            r9 = 0
            java.lang.String r2 = "event_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            java.lang.String r4 = "app_id=? AND event_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r10 = 0
            r5[r10] = r13     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r11 = 1
            r5[r11] = r14     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r1 != 0) goto L42
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r14 == 0) goto L41
            r14.close()
        L41:
            return r13
        L42:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zzb$zza r2 = com.google.android.gms.internal.measurement.zzbv.zzb.m24533y()     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzjf r1 = com.google.android.gms.measurement.internal.zzkt.m22054a(r2, r1)     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zzb$zza r1 = (com.google.android.gms.internal.measurement.zzbv.zzb.zza) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzjg r1 = r1.mo23467z()     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzhv r1 = (com.google.android.gms.internal.measurement.zzhv) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zzb r1 = (com.google.android.gms.internal.measurement.zzbv.zzb) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r3 != 0) goto L74
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
        L74:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            goto L8a
        L78:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzex r2 = r12.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzez r2 = r2.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzex.m22581a(r13)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r2.m22565a(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
        L8a:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r1 != 0) goto L42
            if (r14 == 0) goto L95
            r14.close()
        L95:
            return r0
        L96:
            r0 = move-exception
            goto L9d
        L98:
            r13 = move-exception
            r14 = r9
            goto Ld1
        L9b:
            r0 = move-exception
            r14 = r9
        L9d:
            com.google.android.gms.measurement.internal.zzex r1 = r12.mo22086h()     // Catch: java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzez r1 = r1.m22576s()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzex.m22581a(r13)     // Catch: java.lang.Throwable -> Ld0
            r1.m22565a(r2, r3, r0)     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Lca
            com.google.android.gms.measurement.internal.zzy r0 = r12.m22337l()     // Catch: java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r1 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: java.lang.Throwable -> Ld0
            boolean r13 = r0.m21916e(r13, r1)     // Catch: java.lang.Throwable -> Ld0
            if (r13 == 0) goto Lca
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> Ld0
            if (r14 == 0) goto Lc9
            r14.close()
        Lc9:
            return r13
        Lca:
            if (r14 == 0) goto Lcf
            r14.close()
        Lcf:
            return r9
        Ld0:
            r13 = move-exception
        Ld1:
            if (r14 == 0) goto Ld6
            r14.close()
        Ld6:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22787f(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbv.zze>> m22785g(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m22143s()
            r12.mo22342c()
            com.google.android.gms.common.internal.Preconditions.m24851b(r13)
            com.google.android.gms.common.internal.Preconditions.m24851b(r14)
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m22779w()
            r9 = 0
            java.lang.String r2 = "property_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            java.lang.String r4 = "app_id=? AND property_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r10 = 0
            r5[r10] = r13     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r11 = 1
            r5[r11] = r14     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteException -> L9b
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r1 != 0) goto L42
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r14 == 0) goto L41
            r14.close()
        L41:
            return r13
        L42:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zze$zza r2 = com.google.android.gms.internal.measurement.zzbv.zze.m24492v()     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzjf r1 = com.google.android.gms.measurement.internal.zzkt.m22054a(r2, r1)     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zze$zza r1 = (com.google.android.gms.internal.measurement.zzbv.zze.zza) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzjg r1 = r1.mo23467z()     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzhv r1 = (com.google.android.gms.internal.measurement.zzhv) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.internal.measurement.zzbv$zze r1 = (com.google.android.gms.internal.measurement.zzbv.zze) r1     // Catch: java.io.IOException -> L78 android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r3 != 0) goto L74
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
        L74:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            goto L8a
        L78:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzex r2 = r12.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzez r2 = r2.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzex.m22581a(r13)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            r2.m22565a(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
        L8a:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L96 java.lang.Throwable -> Ld0
            if (r1 != 0) goto L42
            if (r14 == 0) goto L95
            r14.close()
        L95:
            return r0
        L96:
            r0 = move-exception
            goto L9d
        L98:
            r13 = move-exception
            r14 = r9
            goto Ld1
        L9b:
            r0 = move-exception
            r14 = r9
        L9d:
            com.google.android.gms.measurement.internal.zzex r1 = r12.mo22086h()     // Catch: java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzez r1 = r1.m22576s()     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzex.m22581a(r13)     // Catch: java.lang.Throwable -> Ld0
            r1.m22565a(r2, r3, r0)     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Lca
            com.google.android.gms.measurement.internal.zzy r0 = r12.m22337l()     // Catch: java.lang.Throwable -> Ld0
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r1 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: java.lang.Throwable -> Ld0
            boolean r13 = r0.m21916e(r13, r1)     // Catch: java.lang.Throwable -> Ld0
            if (r13 == 0) goto Lca
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> Ld0
            if (r14 == 0) goto Lc9
            r14.close()
        Lc9:
            return r13
        Lca:
            if (r14 == 0) goto Lcf
            r14.close()
        Lcf:
            return r9
        Ld0:
            r13 = move-exception
        Ld1:
            if (r14 == 0) goto Ld6
            r14.close()
        Ld6:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22785g(java.lang.String, java.lang.String):java.util.Map");
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: h */
    public final long m22783h(String str, String str2) {
        Throwable th;
        long j;
        SQLiteException e;
        ContentValues contentValues;
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        mo22342c();
        m22143s();
        SQLiteDatabase w = m22779w();
        w.beginTransaction();
        try {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
            sb.append("select ");
            sb.append(str2);
            sb.append(" from app2 where app_id=?");
            try {
                try {
                    j = m22802a(sb.toString(), new String[]{str}, -1L);
                    if (j == -1) {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", str);
                        contentValues2.put("first_open_count", (Integer) 0);
                        contentValues2.put("previous_install_count", (Integer) 0);
                        if (w.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                            mo22086h().m22576s().m22565a("Failed to insert column (got -1). appId", zzex.m22581a(str), str2);
                            w.endTransaction();
                            return -1L;
                        }
                        j = 0;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    j = 0;
                    mo22086h().m22576s().m22564a("Error inserting column. appId", zzex.m22581a(str), str2, e);
                    w.endTransaction();
                    return j;
                }
                try {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put(str2, Long.valueOf(1 + j));
                } catch (SQLiteException e3) {
                    e = e3;
                    mo22086h().m22576s().m22564a("Error inserting column. appId", zzex.m22581a(str), str2, e);
                    w.endTransaction();
                    return j;
                }
            } catch (Throwable th2) {
                th = th2;
                w.endTransaction();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
        }
        if (w.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
            mo22086h().m22576s().m22565a("Failed to update column (got 0). appId", zzex.m22581a(str), str2);
            w.endTransaction();
            return -1L;
        }
        w.setTransactionSuccessful();
        w.endTransaction();
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m22782i(java.lang.String r8) {
        /*
            r7 = this;
            r7.mo22342c()
            r7.m22143s()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.m22779w()     // Catch: java.lang.Throwable -> Lbe android.database.sqlite.SQLiteException -> Lc1
            java.lang.String r2 = "select parameters from default_event_params where app_id=?"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> Lbe android.database.sqlite.SQLiteException -> Lc1
            r4 = 0
            r3[r4] = r8     // Catch: java.lang.Throwable -> Lbe android.database.sqlite.SQLiteException -> Lc1
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> Lbe android.database.sqlite.SQLiteException -> Lc1
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r2 != 0) goto L30
            com.google.android.gms.measurement.internal.zzex r8 = r7.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.measurement.internal.zzez r8 = r8.m22590A()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            java.lang.String r2 = "Default event parameters not found"
            r8.m22567a(r2)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r1 == 0) goto L2f
            r1.close()
        L2f:
            return r0
        L30:
            byte[] r2 = r1.getBlob(r4)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzcd$zzc$zza r3 = com.google.android.gms.internal.measurement.zzcd.zzc.m24382w()     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzjf r2 = com.google.android.gms.measurement.internal.zzkt.m22054a(r3, r2)     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzcd$zzc$zza r2 = (com.google.android.gms.internal.measurement.zzcd.zzc.zza) r2     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzjg r2 = r2.mo23467z()     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzhv r2 = (com.google.android.gms.internal.measurement.zzhv) r2     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzcd$zzc r2 = (com.google.android.gms.internal.measurement.zzcd.zzc) r2     // Catch: java.io.IOException -> La4 android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r7.m22141m()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            java.util.List r8 = r2.m24395b()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            android.os.Bundle r2 = new android.os.Bundle     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r2.<init>()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            java.util.Iterator r8 = r8.iterator()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
        L56:
            boolean r3 = r8.hasNext()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r3 == 0) goto L9e
            java.lang.Object r3 = r8.next()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.internal.measurement.zzcd$zze r3 = (com.google.android.gms.internal.measurement.zzcd.zze) r3     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            java.lang.String r4 = r3.m24332o()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            boolean r5 = r3.m24325v()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r5 == 0) goto L74
            double r5 = r3.m24324w()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r2.putDouble(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            goto L56
        L74:
            boolean r5 = r3.m24327t()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r5 == 0) goto L82
            float r3 = r3.m24326u()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r2.putFloat(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            goto L56
        L82:
            boolean r5 = r3.m24331p()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r5 == 0) goto L90
            java.lang.String r3 = r3.m24330q()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r2.putString(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            goto L56
        L90:
            boolean r5 = r3.m24329r()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r5 == 0) goto L56
            long r5 = r3.m24328s()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r2.putLong(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            goto L56
        L9e:
            if (r1 == 0) goto La3
            r1.close()
        La3:
            return r2
        La4:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzex r3 = r7.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.zzex.m22581a(r8)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            r3.m22565a(r4, r8, r2)     // Catch: android.database.sqlite.SQLiteException -> Lbc java.lang.Throwable -> Ld6
            if (r1 == 0) goto Lbb
            r1.close()
        Lbb:
            return r0
        Lbc:
            r8 = move-exception
            goto Lc3
        Lbe:
            r8 = move-exception
            r1 = r0
            goto Ld7
        Lc1:
            r8 = move-exception
            r1 = r0
        Lc3:
            com.google.android.gms.measurement.internal.zzex r2 = r7.mo22086h()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.measurement.internal.zzez r2 = r2.m22576s()     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r3 = "Error selecting default event parameters"
            r2.m22566a(r3, r8)     // Catch: java.lang.Throwable -> Ld6
            if (r1 == 0) goto Ld5
            r1.close()
        Ld5:
            return r0
        Ld6:
            r8 = move-exception
        Ld7:
            if (r1 == 0) goto Ldc
            r1.close()
        Ldc:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22782i(java.lang.String):android.os.Bundle");
    }

    /* renamed from: j */
    public final zzad m22781j(String str) {
        Preconditions.m24858a(str);
        mo22342c();
        m22143s();
        return zzad.m22768a(m22801a("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str}, "G1"));
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    @WorkerThread
    /* renamed from: v */
    public final void m22780v() {
        m22143s();
        m22779w().setTransactionSuccessful();
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: w */
    public final SQLiteDatabase m22779w() {
        mo22342c();
        try {
            return this.f21070l.getWritableDatabase();
        } catch (SQLiteException e) {
            mo22086h().m22573v().m22566a("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    @androidx.annotation.WorkerThread
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m22778x() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.m22779w()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L24 android.database.sqlite.SQLiteException -> L29
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L3e
            if (r2 == 0) goto L1c
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L3e
            if (r0 == 0) goto L1b
            r0.close()
        L1b:
            return r1
        L1c:
            if (r0 == 0) goto L21
            r0.close()
        L21:
            return r1
        L22:
            r2 = move-exception
            goto L2b
        L24:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3f
        L29:
            r2 = move-exception
            r0 = r1
        L2b:
            com.google.android.gms.measurement.internal.zzex r3 = r6.mo22086h()     // Catch: java.lang.Throwable -> L3e
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.m22566a(r4, r2)     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3d
            r0.close()
        L3d:
            return r1
        L3e:
            r1 = move-exception
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22778x():java.lang.String");
    }

    /* renamed from: y */
    public final boolean m22777y() {
        return m22795b("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    @WorkerThread
    /* renamed from: a */
    public final String m22801a(String str, String[] strArr, String str2) {
        Cursor cursor = null;
        try {
            try {
                cursor = m22779w().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getString(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return str2;
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22565a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22798b(String str, String str2) {
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        mo22342c();
        m22143s();
        try {
            m22779w().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22564a("Error deleting user property. appId", zzex.m22581a(str), m22340e().m22592c(str2), e);
        }
    }

    /* renamed from: e */
    public final Map<Integer, List<zzbv.zzb>> m22790e(String str) {
        Preconditions.m24851b(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = m22779w().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    Map<Integer, List<zzbv.zzb>> emptyMap = Collections.emptyMap();
                    if (query != null) {
                        query.close();
                    }
                    return emptyMap;
                }
                do {
                    try {
                        zzbv.zzb zzbVar = (zzbv.zzb) ((zzhv) ((zzbv.zzb.zza) zzkt.m22054a(zzbv.zzb.m24533y(), query.getBlob(1))).mo23467z());
                        if (zzbVar.m24539s()) {
                            int i = query.getInt(0);
                            List list = (List) arrayMap.get(Integer.valueOf(i));
                            if (list == null) {
                                list = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), list);
                            }
                            list.add(zzbVar);
                        }
                    } catch (IOException e) {
                        mo22086h().m22576s().m22565a("Failed to merge filter. appId", zzex.m22581a(str), e);
                    }
                } while (query.moveToNext());
                if (query != null) {
                    query.close();
                }
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            mo22086h().m22576s().m22565a("Database error querying filters. appId", zzex.m22581a(str), e2);
            Map<Integer, List<zzbv.zzb>> emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final zzan m22806a(String str, String str2) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2;
        SQLiteException e;
        boolean z;
        Cursor query;
        Boolean bool;
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        mo22342c();
        m22143s();
        try {
            try {
                z = false;
                query = m22779w().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!query.moveToFirst()) {
                    if (query != null) {
                        query.close();
                    }
                    return null;
                }
                long j = query.getLong(0);
                long j2 = query.getLong(1);
                long j3 = query.getLong(2);
                long j4 = query.isNull(3) ? 0L : query.getLong(3);
                Long valueOf = query.isNull(4) ? null : Long.valueOf(query.getLong(4));
                Long valueOf2 = query.isNull(5) ? null : Long.valueOf(query.getLong(5));
                Long valueOf3 = query.isNull(6) ? null : Long.valueOf(query.getLong(6));
                if (!query.isNull(7)) {
                    if (query.getLong(7) == 1) {
                        z = true;
                    }
                    bool = Boolean.valueOf(z);
                } else {
                    bool = null;
                }
                cursor2 = query;
                try {
                    zzan zzanVar = new zzan(str, str2, j, j2, query.isNull(8) ? 0L : query.getLong(8), j3, j4, valueOf, valueOf2, valueOf3, bool);
                    if (cursor2.moveToNext()) {
                        mo22086h().m22576s().m22566a("Got multiple records for event aggregates, expected one. appId", zzex.m22581a(str));
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return zzanVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    mo22086h().m22576s().m22564a("Error querying events. appId", zzex.m22581a(str), m22340e().m22596a(str2), e);
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursor2 = query;
            } catch (Throwable th3) {
                th = th3;
                cursor = query;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor2 = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final List<zzw> m22797b(String str, String str2, String str3) {
        Preconditions.m24851b(str);
        mo22342c();
        m22143s();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return m22803a(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* renamed from: c */
    public final long m22794c(String str) {
        Preconditions.m24851b(str);
        mo22342c();
        m22143s();
        try {
            return m22779w().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, m22337l().m21922b(str, zzat.f21199q))))});
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error deleting over the limit events. appId", zzex.m22581a(str), e);
            return 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzcd.zzi> m22786g(java.lang.String r12) {
        /*
            r11 = this;
            r11.m22143s()
            r11.mo22342c()
            com.google.android.gms.common.internal.Preconditions.m24851b(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.m22779w()
            r8 = 0
            java.lang.String r1 = "audience_filter_values"
            java.lang.String r2 = "audience_id"
            java.lang.String r3 = "current_results"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9d
            java.lang.String r3 = "app_id=?"
            r9 = 1
            java.lang.String[] r4 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9d
            r10 = 0
            r4[r10] = r12     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9d
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9d
            boolean r1 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            if (r1 != 0) goto L4f
            boolean r1 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            if (r1 == 0) goto L49
            com.google.android.gms.measurement.internal.zzy r1 = r11.m22337l()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            boolean r1 = r1.m21916e(r12, r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            if (r1 == 0) goto L49
            java.util.Map r12 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            if (r0 == 0) goto L48
            r0.close()
        L48:
            return r12
        L49:
            if (r0 == 0) goto L4e
            r0.close()
        L4e:
            return r8
        L4f:
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            r1.<init>()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
        L54:
            int r2 = r0.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            byte[] r3 = r0.getBlob(r9)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzcd$zzi$zza r4 = com.google.android.gms.internal.measurement.zzcd.zzi.m24022v()     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzjf r3 = com.google.android.gms.measurement.internal.zzkt.m22054a(r4, r3)     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzcd$zzi$zza r3 = (com.google.android.gms.internal.measurement.zzcd.zzi.zza) r3     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzjg r3 = r3.mo23467z()     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzhv r3 = (com.google.android.gms.internal.measurement.zzhv) r3     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.internal.measurement.zzcd$zzi r3 = (com.google.android.gms.internal.measurement.zzcd.zzi) r3     // Catch: java.io.IOException -> L76 android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            r1.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            goto L8c
        L76:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzex r4 = r11.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.zzez r4 = r4.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzex.m22581a(r12)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            r4.m22564a(r5, r6, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
        L8c:
            boolean r2 = r0.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Ld2
            if (r2 != 0) goto L54
            if (r0 == 0) goto L97
            r0.close()
        L97:
            return r1
        L98:
            r1 = move-exception
            goto L9f
        L9a:
            r12 = move-exception
            r0 = r8
            goto Ld3
        L9d:
            r1 = move-exception
            r0 = r8
        L9f:
            com.google.android.gms.measurement.internal.zzex r2 = r11.mo22086h()     // Catch: java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.zzez r2 = r2.m22576s()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzex.m22581a(r12)     // Catch: java.lang.Throwable -> Ld2
            r2.m22565a(r3, r4, r1)     // Catch: java.lang.Throwable -> Ld2
            boolean r1 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: java.lang.Throwable -> Ld2
            if (r1 == 0) goto Lcc
            com.google.android.gms.measurement.internal.zzy r1 = r11.m22337l()     // Catch: java.lang.Throwable -> Ld2
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: java.lang.Throwable -> Ld2
            boolean r12 = r1.m21916e(r12, r2)     // Catch: java.lang.Throwable -> Ld2
            if (r12 == 0) goto Lcc
            java.util.Map r12 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> Ld2
            if (r0 == 0) goto Lcb
            r0.close()
        Lcb:
            return r12
        Lcc:
            if (r0 == 0) goto Ld1
            r0.close()
        Ld1:
            return r8
        Ld2:
            r12 = move-exception
        Ld3:
            if (r0 == 0) goto Ld8
            r0.close()
        Ld8:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22786g(java.lang.String):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> m22788f(java.lang.String r8) {
        /*
            r7 = this;
            r7.m22143s()
            r7.mo22342c()
            com.google.android.gms.common.internal.Preconditions.m24851b(r8)
            androidx.collection.ArrayMap r0 = new androidx.collection.ArrayMap
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r7.m22779w()
            r2 = 0
            java.lang.String r3 = "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r5 = 0
            r4[r5] = r8     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r6 = 1
            r4[r6] = r8     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            android.database.Cursor r1 = r1.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            boolean r3 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            if (r3 != 0) goto L32
            java.util.Map r8 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            if (r1 == 0) goto L31
            r1.close()
        L31:
            return r8
        L32:
            int r3 = r1.getInt(r5)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            java.lang.Object r4 = r0.get(r4)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            if (r4 != 0) goto L4e
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            r4.<init>()     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            r0.put(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
        L4e:
            int r3 = r1.getInt(r6)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            r4.add(r3)     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L65 java.lang.Throwable -> L9f
            if (r3 != 0) goto L32
            if (r1 == 0) goto L64
            r1.close()
        L64:
            return r0
        L65:
            r0 = move-exception
            goto L6c
        L67:
            r8 = move-exception
            r1 = r2
            goto La0
        L6a:
            r0 = move-exception
            r1 = r2
        L6c:
            com.google.android.gms.measurement.internal.zzex r3 = r7.mo22086h()     // Catch: java.lang.Throwable -> L9f
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r4 = "Database error querying scoped filters. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzex.m22581a(r8)     // Catch: java.lang.Throwable -> L9f
            r3.m22565a(r4, r5, r0)     // Catch: java.lang.Throwable -> L9f
            boolean r0 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L99
            com.google.android.gms.measurement.internal.zzy r0 = r7.m22337l()     // Catch: java.lang.Throwable -> L9f
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r3 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: java.lang.Throwable -> L9f
            boolean r8 = r0.m21916e(r8, r3)     // Catch: java.lang.Throwable -> L9f
            if (r8 == 0) goto L99
            java.util.Map r8 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> L9f
            if (r1 == 0) goto L98
            r1.close()
        L98:
            return r8
        L99:
            if (r1 == 0) goto L9e
            r1.close()
        L9e:
            return r2
        L9f:
            r8 = move-exception
        La0:
            if (r1 == 0) goto La5
            r1.close()
        La5:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22788f(java.lang.String):java.util.Map");
    }

    /* renamed from: h */
    public final long m22784h(String str) {
        Preconditions.m24851b(str);
        return m22802a("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011f A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0159 A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0187 A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a4 A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b3 A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01cb A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e9 A[Catch: SQLiteException -> 0x0200, all -> 0x022a, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0200, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:24:0x0159, B:27:0x0163, B:28:0x0167, B:29:0x016a, B:31:0x0172, B:36:0x017c, B:38:0x0187, B:42:0x018f, B:45:0x01a4, B:46:0x01a8, B:48:0x01b3, B:49:0x01c5, B:51:0x01cb, B:53:0x01d7, B:54:0x01e0, B:56:0x01e9), top: B:77:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022d  */
    @androidx.annotation.WorkerThread
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzf m22799b(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22799b(java.lang.String):com.google.android.gms.measurement.internal.zzf");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @androidx.annotation.WorkerThread
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] m22792d(java.lang.String r11) {
        /*
            r10 = this;
            com.google.android.gms.common.internal.Preconditions.m24851b(r11)
            r10.mo22342c()
            r10.m22143s()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.m22779w()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r2 = "apps"
            java.lang.String r3 = "remote_config"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r4 = "app_id=?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            r9 = 0
            r5[r9] = r11     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            if (r2 != 0) goto L31
            if (r1 == 0) goto L30
            r1.close()
        L30:
            return r0
        L31:
            byte[] r2 = r1.getBlob(r9)     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            if (r3 == 0) goto L4c
            com.google.android.gms.measurement.internal.zzex r3 = r10.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzex.m22581a(r11)     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
            r3.m22566a(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L52 java.lang.Throwable -> L70
        L4c:
            if (r1 == 0) goto L51
            r1.close()
        L51:
            return r2
        L52:
            r2 = move-exception
            goto L59
        L54:
            r11 = move-exception
            r1 = r0
            goto L71
        L57:
            r2 = move-exception
            r1 = r0
        L59:
            com.google.android.gms.measurement.internal.zzex r3 = r10.mo22086h()     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: java.lang.Throwable -> L70
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.zzex.m22581a(r11)     // Catch: java.lang.Throwable -> L70
            r3.m22565a(r4, r11, r2)     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L6f
            r1.close()
        L6f:
            return r0
        L70:
            r11 = move-exception
        L71:
            if (r1 == 0) goto L76
            r1.close()
        L76:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22792d(java.lang.String):byte[]");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22817a(zzan zzanVar) {
        Preconditions.m24858a(zzanVar);
        mo22342c();
        m22143s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzanVar.f21100a);
        contentValues.put(VUserManagerService.TAG_NAME, zzanVar.f21101b);
        contentValues.put("lifetime_count", Long.valueOf(zzanVar.f21102c));
        contentValues.put("current_bundle_count", Long.valueOf(zzanVar.f21103d));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzanVar.f21105f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzanVar.f21106g));
        contentValues.put("last_bundled_day", zzanVar.f21107h);
        contentValues.put("last_sampled_complex_event_id", zzanVar.f21108i);
        contentValues.put("last_sampling_rate", zzanVar.f21109j);
        contentValues.put("current_session_count", Long.valueOf(zzanVar.f21104e));
        Boolean bool = zzanVar.f21110k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m22779w().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                mo22086h().m22576s().m22566a("Failed to insert/update event aggregates (got -1). appId", zzex.m22581a(zzanVar.f21100a));
            }
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing event aggregates. appId", zzex.m22581a(zzanVar.f21100a), e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22815a(zzky zzkyVar) {
        Preconditions.m24858a(zzkyVar);
        mo22342c();
        m22143s();
        if (m22793c(zzkyVar.f21957a, zzkyVar.f21959c) == null) {
            if (zzkx.m22005a(zzkyVar.f21959c)) {
                if (m22795b("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzkyVar.f21957a}) >= m22337l().m21919d(zzkyVar.f21957a)) {
                    return false;
                }
            } else if (!"_npa".equals(zzkyVar.f21959c) && m22795b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzkyVar.f21957a, zzkyVar.f21958b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkyVar.f21957a);
        contentValues.put("origin", zzkyVar.f21958b);
        contentValues.put(VUserManagerService.TAG_NAME, zzkyVar.f21959c);
        contentValues.put("set_timestamp", Long.valueOf(zzkyVar.f21960d));
        m22823a(contentValues, "value", zzkyVar.f21961e);
        try {
            if (m22779w().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                mo22086h().m22576s().m22566a("Failed to insert/update user property (got -1). appId", zzex.m22581a(zzkyVar.f21957a));
            }
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing user property. appId", zzex.m22581a(zzkyVar.f21957a), e);
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m22796b(String str, List<Integer> list) {
        Preconditions.m24851b(str);
        m22143s();
        mo22342c();
        SQLiteDatabase w = m22779w();
        try {
            long b = m22795b("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min((int) GSYVideoView.CHANGE_DELAY_TIME, m22337l().m21922b(str, zzat.f21130G)));
            if (b <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Integer num = list.get(i);
                if (num == null || !(num instanceof Integer)) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + TbsListener.ErrorCode.NEEDDOWNLOAD_1);
            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb3.append(sb2);
            sb3.append(" order by rowid desc limit -1 offset ?)");
            return w.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Database error querying filters. appId", zzex.m22581a(str), e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzky> m22813a(java.lang.String r14) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.Preconditions.m24851b(r14)
            r13.mo22342c()
            r13.m22143s()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.m22779w()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            java.lang.String r5 = "app_id=?"
            r11 = 1
            java.lang.String[] r6 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            r12 = 0
            r6[r12] = r14     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteException -> L85
            boolean r3 = r2.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            if (r3 != 0) goto L3f
            if (r2 == 0) goto L3e
            r2.close()
        L3e:
            return r0
        L3f:
            java.lang.String r7 = r2.getString(r12)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            java.lang.String r3 = r2.getString(r11)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            if (r3 != 0) goto L4b
            java.lang.String r3 = ""
        L4b:
            r6 = r3
            r3 = 2
            long r8 = r2.getLong(r3)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            r3 = 3
            java.lang.Object r10 = r13.m22822a(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            if (r10 != 0) goto L6a
            com.google.android.gms.measurement.internal.zzex r3 = r13.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzex.m22581a(r14)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            r3.m22566a(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            goto L74
        L6a:
            com.google.android.gms.measurement.internal.zzky r3 = new com.google.android.gms.measurement.internal.zzky     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            r4 = r3
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            r0.add(r3)     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
        L74:
            boolean r3 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L80 java.lang.Throwable -> Lba
            if (r3 != 0) goto L3f
            if (r2 == 0) goto L7f
            r2.close()
        L7f:
            return r0
        L80:
            r0 = move-exception
            goto L87
        L82:
            r14 = move-exception
            r2 = r1
            goto Lbb
        L85:
            r0 = move-exception
            r2 = r1
        L87:
            com.google.android.gms.measurement.internal.zzex r3 = r13.mo22086h()     // Catch: java.lang.Throwable -> Lba
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: java.lang.Throwable -> Lba
            java.lang.String r4 = "Error querying user properties. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzex.m22581a(r14)     // Catch: java.lang.Throwable -> Lba
            r3.m22565a(r4, r5, r0)     // Catch: java.lang.Throwable -> Lba
            boolean r0 = com.google.android.gms.internal.measurement.zzmy.m22965a()     // Catch: java.lang.Throwable -> Lba
            if (r0 == 0) goto Lb4
            com.google.android.gms.measurement.internal.zzy r0 = r13.m22337l()     // Catch: java.lang.Throwable -> Lba
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r3 = com.google.android.gms.measurement.internal.zzat.f21149Pa     // Catch: java.lang.Throwable -> Lba
            boolean r14 = r0.m21916e(r14, r3)     // Catch: java.lang.Throwable -> Lba
            if (r14 == 0) goto Lb4
            java.util.List r14 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> Lba
            if (r2 == 0) goto Lb3
            r2.close()
        Lb3:
            return r14
        Lb4:
            if (r2 == 0) goto Lb9
            r2.close()
        Lb9:
            return r1
        Lba:
            r14 = move-exception
        Lbb:
            if (r2 == 0) goto Lc0
            r2.close()
        Lc0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22813a(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
        mo22086h().m22576s().m22566a("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013c  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzky> m22805a(java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22805a(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22814a(zzw zzwVar) {
        Preconditions.m24858a(zzwVar);
        mo22342c();
        m22143s();
        if (m22793c(zzwVar.f22021a, zzwVar.f22023c.f21944b) == null && m22795b("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzwVar.f22021a}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzwVar.f22021a);
        contentValues.put("origin", zzwVar.f22022b);
        contentValues.put(VUserManagerService.TAG_NAME, zzwVar.f22023c.f21944b);
        m22823a(contentValues, "value", zzwVar.f22023c.m22033b());
        contentValues.put("active", Boolean.valueOf(zzwVar.f22025e));
        contentValues.put("trigger_event_name", zzwVar.f22026f);
        contentValues.put("trigger_timeout", Long.valueOf(zzwVar.f22028h));
        m22339j();
        contentValues.put("timed_out_event", zzkx.m22017a((Parcelable) zzwVar.f22027g));
        contentValues.put("creation_timestamp", Long.valueOf(zzwVar.f22024d));
        m22339j();
        contentValues.put("triggered_event", zzkx.m22017a((Parcelable) zzwVar.f22029i));
        contentValues.put("triggered_timestamp", Long.valueOf(zzwVar.f22023c.f21945c));
        contentValues.put("time_to_live", Long.valueOf(zzwVar.f22030j));
        m22339j();
        contentValues.put("expired_event", zzkx.m22017a((Parcelable) zzwVar.f22031k));
        try {
            if (m22779w().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                mo22086h().m22576s().m22566a("Failed to insert/update conditional user property (got -1)", zzex.m22581a(zzwVar.f22021a));
            }
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing conditional user property", zzex.m22581a(zzwVar.f22021a), e);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        mo22086h().m22576s().m22566a("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzw> m22803a(java.lang.String r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22803a(java.lang.String, java.lang.String[]):java.util.List");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22816a(zzf zzfVar) {
        Preconditions.m24858a(zzfVar);
        mo22342c();
        m22143s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzfVar.m22518l());
        contentValues.put("app_instance_id", zzfVar.m22516m());
        contentValues.put("gmp_app_id", zzfVar.m22514n());
        contentValues.put("resettable_device_id_hash", zzfVar.m22508q());
        contentValues.put("last_bundle_index", Long.valueOf(zzfVar.m22562B()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzfVar.m22506s()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzfVar.m22505t()));
        contentValues.put("app_version", zzfVar.m22504u());
        contentValues.put("app_store", zzfVar.m22502w());
        contentValues.put("gmp_version", Long.valueOf(zzfVar.m22501x()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzfVar.m22500y()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzfVar.m22563A()));
        contentValues.put("day", Long.valueOf(zzfVar.m22558F()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzfVar.m22557G()));
        contentValues.put("daily_events_count", Long.valueOf(zzfVar.m22556H()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzfVar.m22555I()));
        contentValues.put("config_fetched_time", Long.valueOf(zzfVar.m22561C()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzfVar.m22560D()));
        contentValues.put("app_version_int", Long.valueOf(zzfVar.m22503v()));
        contentValues.put("firebase_instance_id", zzfVar.m22507r());
        contentValues.put("daily_error_events_count", Long.valueOf(zzfVar.m22544c()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzfVar.m22548b()));
        contentValues.put("health_monitor_sample", zzfVar.m22540d());
        contentValues.put("android_id", Long.valueOf(zzfVar.m22534f()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzfVar.m22531g()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(zzfVar.m22528h()));
        contentValues.put("admob_app_id", zzfVar.m22512o());
        contentValues.put("dynamite_version", Long.valueOf(zzfVar.m22499z()));
        if (zzfVar.m22522j() != null) {
            if (zzfVar.m22522j().size() == 0) {
                mo22086h().m22573v().m22566a("Safelisted events should not be an empty list. appId", zzfVar.m22518l());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", zzfVar.m22522j()));
            }
        }
        if (zznq.m22943a() && m22337l().m21916e(zzfVar.m22518l(), zzat.f21190la)) {
            contentValues.put("ga_app_id", zzfVar.m22510p());
        }
        try {
            SQLiteDatabase w = m22779w();
            if (w.update("apps", contentValues, "app_id = ?", new String[]{zzfVar.m22518l()}) == 0 && w.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                mo22086h().m22576s().m22566a("Failed to insert/update app (got -1). appId", zzex.m22581a(zzfVar.m22518l()));
            }
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing app. appId", zzex.m22581a(zzfVar.m22518l()), e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final zzaf m22824a(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return m22825a(j, str, 1L, false, false, z3, false, z5);
    }

    @WorkerThread
    /* renamed from: a */
    public final zzaf m22825a(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Preconditions.m24851b(str);
        mo22342c();
        m22143s();
        String[] strArr = {str};
        zzaf zzafVar = new zzaf();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase w = m22779w();
                Cursor query = w.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    mo22086h().m22573v().m22566a("Not updating daily counts, app is not known. appId", zzex.m22581a(str));
                    if (query != null) {
                        query.close();
                    }
                    return zzafVar;
                }
                if (query.getLong(0) == j) {
                    zzafVar.f21076b = query.getLong(1);
                    zzafVar.f21075a = query.getLong(2);
                    zzafVar.f21077c = query.getLong(3);
                    zzafVar.f21078d = query.getLong(4);
                    zzafVar.f21079e = query.getLong(5);
                }
                if (z) {
                    zzafVar.f21076b += j2;
                }
                if (z2) {
                    zzafVar.f21075a += j2;
                }
                if (z3) {
                    zzafVar.f21077c += j2;
                }
                if (z4) {
                    zzafVar.f21078d += j2;
                }
                if (z5) {
                    zzafVar.f21079e += j2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(zzafVar.f21075a));
                contentValues.put("daily_events_count", Long.valueOf(zzafVar.f21076b));
                contentValues.put("daily_conversions_count", Long.valueOf(zzafVar.f21077c));
                contentValues.put("daily_error_events_count", Long.valueOf(zzafVar.f21078d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(zzafVar.f21079e));
                w.update("apps", contentValues, "app_id=?", strArr);
                if (query != null) {
                    query.close();
                }
                return zzafVar;
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22565a("Error updating daily counts. appId", zzex.m22581a(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return zzafVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22820a(zzcd.zzg zzgVar, boolean z) {
        mo22342c();
        m22143s();
        Preconditions.m24858a(zzgVar);
        Preconditions.m24851b(zzgVar.m24301B());
        Preconditions.m24850b(zzgVar.m24135ua());
        m22832K();
        long b = mo22132a().mo24756b();
        if (zzgVar.m24133va() < b - zzy.m21904r() || zzgVar.m24133va() > zzy.m21904r() + b) {
            mo22086h().m22573v().m22564a("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzex.m22581a(zzgVar.m24301B()), Long.valueOf(b), Long.valueOf(zzgVar.m24133va()));
        }
        try {
            byte[] c = m22141m().m22035c(zzgVar.m23811h());
            mo22086h().m22590A().m22566a("Saving bundle, size", Integer.valueOf(c.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzgVar.m24301B());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzgVar.m24133va()));
            contentValues.put("data", c);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzgVar.m24280P()) {
                contentValues.put("retry_count", Integer.valueOf(zzgVar.m24278R()));
            }
            try {
                if (m22779w().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                mo22086h().m22576s().m22566a("Failed to insert bundle (got -1). appId", zzex.m22581a(zzgVar.m24301B()));
                return false;
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22565a("Error storing bundle. appId", zzex.m22581a(zzgVar.m24301B()), e);
                return false;
            }
        } catch (IOException e2) {
            mo22086h().m22576s().m22565a("Data loss. Failed to serialize bundle. appId", zzex.m22581a(zzgVar.m24301B()), e2);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final List<Pair<zzcd.zzg, Long>> m22812a(String str, int i, int i2) {
        byte[] b;
        mo22342c();
        m22143s();
        Preconditions.m24854a(i > 0);
        Preconditions.m24854a(i2 > 0);
        Preconditions.m24851b(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = m22779w().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
                if (!query.moveToFirst()) {
                    List<Pair<zzcd.zzg, Long>> emptyList = Collections.emptyList();
                    if (query != null) {
                        query.close();
                    }
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                do {
                    long j = query.getLong(0);
                    try {
                        b = m22141m().m22036b(query.getBlob(1));
                    } catch (IOException e) {
                        mo22086h().m22576s().m22565a("Failed to unzip queued bundle. appId", zzex.m22581a(str), e);
                    }
                    if (!arrayList.isEmpty() && b.length + i3 > i2) {
                        break;
                    }
                    try {
                        zzcd.zzg.zza zzaVar = (zzcd.zzg.zza) zzkt.m22054a(zzcd.zzg.m24271Y(), b);
                        if (!query.isNull(2)) {
                            zzaVar.m24084i(query.getInt(2));
                        }
                        i3 += b.length;
                        arrayList.add(Pair.create((zzcd.zzg) ((zzhv) zzaVar.mo23467z()), Long.valueOf(j)));
                    } catch (IOException e2) {
                        mo22086h().m22576s().m22565a("Failed to merge queued bundle. appId", zzex.m22581a(str), e2);
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } while (i3 <= i2);
                if (query != null) {
                    query.close();
                }
                return arrayList;
            } catch (SQLiteException e3) {
                mo22086h().m22576s().m22565a("Error querying bundles. appId", zzex.m22581a(str), e3);
                List<Pair<zzcd.zzg, Long>> emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m22800a(List<Long> list) {
        mo22342c();
        m22143s();
        Preconditions.m24858a(list);
        Preconditions.m24859a(list.size());
        if (m22835H()) {
            String join = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m22795b(sb3.toString(), (String[]) null) > 0) {
                mo22086h().m22573v().m22567a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase w = m22779w();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                w.execSQL(sb4.toString());
            } catch (SQLiteException e) {
                mo22086h().m22576s().m22566a("Error incrementing retry count. error", e);
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22811a(String str, int i, zzbv.zzb zzbVar) {
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        Preconditions.m24858a(zzbVar);
        Integer num = null;
        if (TextUtils.isEmpty(zzbVar.m24542p())) {
            zzez v = mo22086h().m22573v();
            Object a = zzex.m22581a(str);
            Integer valueOf = Integer.valueOf(i);
            if (zzbVar.m24545b()) {
                num = Integer.valueOf(zzbVar.m24543o());
            }
            v.m22564a("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] h = zzbVar.m23811h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzbVar.m24545b() ? Integer.valueOf(zzbVar.m24543o()) : null);
        contentValues.put("event_name", zzbVar.m24542p());
        contentValues.put("session_scoped", zzbVar.m24535w() ? Boolean.valueOf(zzbVar.m24534x()) : null);
        contentValues.put("data", h);
        try {
            if (m22779w().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo22086h().m22576s().m22566a("Failed to insert event filter (got -1). appId", zzex.m22581a(str));
            return true;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing event filter. appId", zzex.m22581a(str), e);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22810a(String str, int i, zzbv.zze zzeVar) {
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        Preconditions.m24858a(zzeVar);
        Integer num = null;
        if (TextUtils.isEmpty(zzeVar.m24498p())) {
            zzez v = mo22086h().m22573v();
            Object a = zzex.m22581a(str);
            Integer valueOf = Integer.valueOf(i);
            if (zzeVar.m24500b()) {
                num = Integer.valueOf(zzeVar.m24499o());
            }
            v.m22564a("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] h = zzeVar.m23811h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzeVar.m24500b() ? Integer.valueOf(zzeVar.m24499o()) : null);
        contentValues.put("property_name", zzeVar.m24498p());
        contentValues.put("session_scoped", zzeVar.m24494t() ? Boolean.valueOf(zzeVar.m24493u()) : null);
        contentValues.put("data", h);
        try {
            if (m22779w().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo22086h().m22576s().m22566a("Failed to insert property filter (got -1). appId", zzex.m22581a(str));
            return false;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing property filter. appId", zzex.m22581a(str), e);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public static void m22823a(ContentValues contentValues, String str, Object obj) {
        Preconditions.m24851b(str);
        Preconditions.m24858a(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put(str, (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final Object m22822a(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            mo22086h().m22576s().m22567a("Loaded invalid null value from database");
            return null;
        } else if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        } else {
            if (type == 2) {
                return Double.valueOf(cursor.getDouble(i));
            }
            if (type == 3) {
                return cursor.getString(i);
            }
            if (type != 4) {
                mo22086h().m22576s().m22566a("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
            }
            mo22086h().m22576s().m22567a("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    /* renamed from: a */
    public final long m22821a(zzcd.zzg zzgVar) throws IOException {
        mo22342c();
        m22143s();
        Preconditions.m24858a(zzgVar);
        Preconditions.m24851b(zzgVar.m24301B());
        byte[] h = zzgVar.m23811h();
        long a = m22141m().m22040a(h);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzgVar.m24301B());
        contentValues.put("metadata_fingerprint", Long.valueOf(a));
        contentValues.put("metadata", h);
        try {
            m22779w().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return a;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing raw event metadata. appId", zzex.m22581a(zzgVar.m24301B()), e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m22826a(long r5) {
        /*
            r4 = this;
            r4.mo22342c()
            r4.m22143s()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.m22779w()     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L43
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L43
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L43
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L43
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L43
            boolean r1 = r5.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L3e java.lang.Throwable -> L58
            if (r1 != 0) goto L34
            com.google.android.gms.measurement.internal.zzex r6 = r4.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L3e java.lang.Throwable -> L58
            com.google.android.gms.measurement.internal.zzez r6 = r6.m22590A()     // Catch: android.database.sqlite.SQLiteException -> L3e java.lang.Throwable -> L58
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.m22567a(r1)     // Catch: android.database.sqlite.SQLiteException -> L3e java.lang.Throwable -> L58
            if (r5 == 0) goto L33
            r5.close()
        L33:
            return r0
        L34:
            java.lang.String r6 = r5.getString(r6)     // Catch: android.database.sqlite.SQLiteException -> L3e java.lang.Throwable -> L58
            if (r5 == 0) goto L3d
            r5.close()
        L3d:
            return r6
        L3e:
            r6 = move-exception
            goto L45
        L40:
            r6 = move-exception
            r5 = r0
            goto L59
        L43:
            r6 = move-exception
            r5 = r0
        L45:
            com.google.android.gms.measurement.internal.zzex r1 = r4.mo22086h()     // Catch: java.lang.Throwable -> L58
            com.google.android.gms.measurement.internal.zzez r1 = r1.m22576s()     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "Error selecting expired configs"
            r1.m22566a(r2, r6)     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L57
            r5.close()
        L57:
            return r0
        L58:
            r6 = move-exception
        L59:
            if (r5 == 0) goto L5e
            r5.close()
        L5e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22826a(long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzcd.zzc, java.lang.Long> m22808a(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.mo22342c()
            r7.m22143s()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.m22779w()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            r4 = 0
            r3[r4] = r8     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            java.lang.String r5 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            r6 = 1
            r3[r6] = r5     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7c
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            if (r2 != 0) goto L37
            com.google.android.gms.measurement.internal.zzex r8 = r7.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.measurement.internal.zzez r8 = r8.m22590A()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            java.lang.String r9 = "Main event not found"
            r8.m22567a(r9)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            if (r1 == 0) goto L36
            r1.close()
        L36:
            return r0
        L37:
            byte[] r2 = r1.getBlob(r4)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            long r3 = r1.getLong(r6)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzcd$zzc$zza r4 = com.google.android.gms.internal.measurement.zzcd.zzc.m24382w()     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzjf r2 = com.google.android.gms.measurement.internal.zzkt.m22054a(r4, r2)     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzcd$zzc$zza r2 = (com.google.android.gms.internal.measurement.zzcd.zzc.zza) r2     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzjg r2 = r2.mo23467z()     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzhv r2 = (com.google.android.gms.internal.measurement.zzhv) r2     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.internal.measurement.zzcd$zzc r2 = (com.google.android.gms.internal.measurement.zzcd.zzc) r2     // Catch: java.io.IOException -> L5f android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            if (r1 == 0) goto L5e
            r1.close()
        L5e:
            return r8
        L5f:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzex r3 = r7.mo22086h()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            com.google.android.gms.measurement.internal.zzez r3 = r3.m22576s()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.zzex.m22581a(r8)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            r3.m22564a(r4, r8, r9, r2)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> L91
            if (r1 == 0) goto L76
            r1.close()
        L76:
            return r0
        L77:
            r8 = move-exception
            goto L7e
        L79:
            r8 = move-exception
            r1 = r0
            goto L92
        L7c:
            r8 = move-exception
            r1 = r0
        L7e:
            com.google.android.gms.measurement.internal.zzex r9 = r7.mo22086h()     // Catch: java.lang.Throwable -> L91
            com.google.android.gms.measurement.internal.zzez r9 = r9.m22576s()     // Catch: java.lang.Throwable -> L91
            java.lang.String r2 = "Error selecting main event"
            r9.m22566a(r2, r8)     // Catch: java.lang.Throwable -> L91
            if (r1 == 0) goto L90
            r1.close()
        L90:
            return r0
        L91:
            r8 = move-exception
        L92:
            if (r1 == 0) goto L97
            r1.close()
        L97:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzac.m22808a(java.lang.String, java.lang.Long):android.util.Pair");
    }

    /* renamed from: a */
    public final boolean m22807a(String str, Long l, long j, zzcd.zzc zzcVar) {
        mo22342c();
        m22143s();
        Preconditions.m24858a(zzcVar);
        Preconditions.m24851b(str);
        Preconditions.m24858a(l);
        byte[] h = zzcVar.m23811h();
        mo22086h().m22590A().m22565a("Saving complex main event, appId, data size", m22340e().m22596a(str), Integer.valueOf(h.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", h);
        try {
            if (m22779w().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            mo22086h().m22576s().m22566a("Failed to insert complex main event (got -1). appId", zzex.m22581a(str));
            return false;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing complex main event. appId", zzex.m22581a(str), e);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m22809a(String str, Bundle bundle) {
        mo22342c();
        m22143s();
        byte[] h = m22141m().m22053a(new zzak(this.f21601a, "", str, "dep", 0L, 0L, bundle)).m23811h();
        mo22086h().m22590A().m22565a("Saving default event parameters, appId, data size", m22340e().m22596a(str), Integer.valueOf(h.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", h);
        try {
            if (m22779w().insertWithOnConflict("default_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            mo22086h().m22576s().m22566a("Failed to insert default event parameters (got -1). appId", zzex.m22581a(str));
            return false;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing default event parameters. appId", zzex.m22581a(str), e);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m22818a(zzak zzakVar, long j, boolean z) {
        mo22342c();
        m22143s();
        Preconditions.m24858a(zzakVar);
        Preconditions.m24851b(zzakVar.f21087a);
        byte[] h = m22141m().m22053a(zzakVar).m23811h();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzakVar.f21087a);
        contentValues.put(VUserManagerService.TAG_NAME, zzakVar.f21088b);
        contentValues.put("timestamp", Long.valueOf(zzakVar.f21090d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put("data", h);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (m22779w().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            mo22086h().m22576s().m22566a("Failed to insert raw event (got -1). appId", zzex.m22581a(zzakVar.f21087a));
            return false;
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22565a("Error storing raw event. appId", zzex.m22581a(zzakVar.f21087a), e);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22804a(String str, List<zzbv.zza> list) {
        boolean z;
        boolean z2;
        Preconditions.m24858a(list);
        for (int i = 0; i < list.size(); i++) {
            zzbv.zza.C5458zza k = list.get(i).m23572k();
            if (k.m24551l() != 0) {
                zzbv.zza.C5458zza zzaVar = k;
                for (int i2 = 0; i2 < zzaVar.m24551l(); i2++) {
                    zzbv.zzb.zza k2 = zzaVar.m24552b(i2).m23572k();
                    zzbv.zzb.zza zzaVar2 = (zzbv.zzb.zza) k2.clone();
                    String b = zzgy.m22331b(k2.m24530b());
                    if (b != null) {
                        zzaVar2.mo23810a(b);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z3 = z2;
                    for (int i3 = 0; i3 < k2.m24529l(); i3++) {
                        zzbv.zzc a = k2.m24532a(i3);
                        String a2 = zzhb.m22327a(a.m24519u());
                        if (a2 != null) {
                            zzaVar2.m24531a(i3, (zzbv.zzc) a.m23572k().mo23810a(a2).mo23467z());
                            z3 = true;
                        }
                    }
                    if (z3) {
                        zzaVar = zzaVar.m24555a(i2, zzaVar2);
                        list.set(i, (zzbv.zza) zzaVar.mo23467z());
                    }
                }
                k = zzaVar;
            }
            if (k.m24553b() != 0) {
                for (int i4 = 0; i4 < k.m24553b(); i4++) {
                    zzbv.zze a3 = k.m24556a(i4);
                    String a4 = zzha.m22328a(a3.m24498p());
                    if (a4 != null) {
                        k = k.m24554a(i4, a3.m23572k().mo23810a(a4));
                        list.set(i, (zzbv.zza) k.mo23467z());
                    }
                }
            }
        }
        m22143s();
        mo22342c();
        Preconditions.m24851b(str);
        Preconditions.m24858a(list);
        SQLiteDatabase w = m22779w();
        w.beginTransaction();
        try {
            m22143s();
            mo22342c();
            Preconditions.m24851b(str);
            SQLiteDatabase w2 = m22779w();
            w2.delete("property_filters", "app_id=?", new String[]{str});
            w2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzbv.zza zzaVar3 : list) {
                m22143s();
                mo22342c();
                Preconditions.m24851b(str);
                Preconditions.m24858a(zzaVar3);
                if (!zzaVar3.m24565b()) {
                    mo22086h().m22573v().m22566a("Audience with no ID. appId", zzex.m22581a(str));
                } else {
                    int o = zzaVar3.m24562o();
                    Iterator<zzbv.zzb> it = zzaVar3.m24559r().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().m24545b()) {
                                mo22086h().m22573v().m22565a("Event filter with no ID. Audience definition ignored. appId, audienceId", zzex.m22581a(str), Integer.valueOf(o));
                                break;
                            }
                        } else {
                            Iterator<zzbv.zze> it2 = zzaVar3.m24561p().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().m24500b()) {
                                        mo22086h().m22573v().m22565a("Property filter with no ID. Audience definition ignored. appId, audienceId", zzex.m22581a(str), Integer.valueOf(o));
                                        break;
                                    }
                                } else {
                                    Iterator<zzbv.zzb> it3 = zzaVar3.m24559r().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!m22811a(str, o, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzbv.zze> it4 = zzaVar3.m24561p().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!m22810a(str, o, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        m22143s();
                                        mo22342c();
                                        Preconditions.m24851b(str);
                                        SQLiteDatabase w3 = m22779w();
                                        w3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(o)});
                                        w3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(o)});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzbv.zza zzaVar4 : list) {
                arrayList.add(zzaVar4.m24565b() ? Integer.valueOf(zzaVar4.m24562o()) : null);
            }
            m22796b(str, arrayList);
            w.setTransactionSuccessful();
        } finally {
            w.endTransaction();
        }
    }
}
