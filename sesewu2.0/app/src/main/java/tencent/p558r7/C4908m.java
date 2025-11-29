package tencent.p558r7;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.analytics.pro.UContent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.C3671a4;
import tencent.p465o7.C3686b4;
import tencent.p465o7.C3798ib;
import tencent.p465o7.C3836l4;
import tencent.p465o7.C3851m4;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.m */
/* loaded from: classes.dex */
public final class C4908m extends AbstractC5026v9 {

    /* renamed from: f */
    public static final String[] f19076f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: g */
    public static final String[] f19077g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: h */
    public static final String[] f19078h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};

    /* renamed from: i */
    public static final String[] f19079i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: j */
    public static final String[] f19080j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: k */
    public static final String[] f19081k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: l */
    public static final String[] f19082l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m */
    public static final String[] f19083m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: e */
    public final C4978r9 f19085e = new C4978r9(this.f18755a.f18962n);

    /* renamed from: d */
    public final C4896l f19084d = new C4896l(this, this.f18755a.f18949a);

    public C4908m(C4859ha haVar) {
        super(haVar);
        C4836g gVar = this.f18755a.f18955g;
    }

    /* renamed from: u */
    public static final void m4062u(ContentValues contentValues, String str, Object obj) {
        C5817h0.m2436n("value");
        Objects.requireNonNull(obj, "null reference");
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    /* renamed from: A */
    public final SQLiteDatabase m4089A() {
        mo4266h();
        try {
            return this.f19084d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00d3: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:41:0x00d3 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m4088B(java.lang.String r8) {
        /*
            r7 = this;
            r7.mo4266h()
            r7.m3916i()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.m4089A()     // Catch: java.lang.Throwable -> Lbb android.database.sqlite.SQLiteException -> Lbd
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> Lbb android.database.sqlite.SQLiteException -> Lbd
            r3 = 0
            r2[r3] = r8     // Catch: java.lang.Throwable -> Lbb android.database.sqlite.SQLiteException -> Lbd
            java.lang.String r4 = "select parameters from default_event_params where app_id=?"
            android.database.Cursor r1 = r1.rawQuery(r4, r2)     // Catch: java.lang.Throwable -> Lbb android.database.sqlite.SQLiteException -> Lbd
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r2 != 0) goto L31
            tencent.r7.i5 r8 = r7.f18755a     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.r7.z3 r8 = r8.mo4174d()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.r7.x3 r8 = r8.f19586n     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            java.lang.String r2 = "Default event parameters not found"
            r8.m3909a(r2)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r1.close()
            return r0
        L2e:
            r8 = move-exception
            goto Lbf
        L31:
            byte[] r2 = r1.getBlob(r3)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.o7.a4 r3 = tencent.p465o7.C3686b4.m6368w()     // Catch: android.database.sqlite.SQLiteException -> L2e java.io.IOException -> La5 java.lang.Throwable -> Ld2
            tencent.o7.v8 r2 = tencent.p558r7.C4883ja.m4147B(r3, r2)     // Catch: android.database.sqlite.SQLiteException -> L2e java.io.IOException -> La5 java.lang.Throwable -> Ld2
            tencent.o7.a4 r2 = (tencent.p465o7.C3671a4) r2     // Catch: android.database.sqlite.SQLiteException -> L2e java.io.IOException -> La5 java.lang.Throwable -> Ld2
            tencent.o7.u7 r2 = r2.m5789i()     // Catch: android.database.sqlite.SQLiteException -> L2e java.io.IOException -> La5 java.lang.Throwable -> Ld2
            tencent.o7.b4 r2 = (tencent.p465o7.C3686b4) r2     // Catch: android.database.sqlite.SQLiteException -> L2e java.io.IOException -> La5 java.lang.Throwable -> Ld2
            tencent.r7.ha r8 = r7.f19470b     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.r7.ja r8 = r8.f18910g     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.p558r7.C4859ha.m4221I(r8)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            java.util.List r8 = r2.m6385A()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            android.os.Bundle r2 = new android.os.Bundle     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r2.<init>()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            java.util.Iterator r8 = r8.iterator()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
        L59:
            boolean r3 = r8.hasNext()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r3 == 0) goto La1
            java.lang.Object r3 = r8.next()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.o7.f4 r3 = (tencent.p465o7.C3746f4) r3     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            java.lang.String r4 = r3.m6205y()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            boolean r5 = r3.m6216L()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r5 == 0) goto L77
            double r5 = r3.m6211s()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r2.putDouble(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            goto L59
        L77:
            boolean r5 = r3.m6215M()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r5 == 0) goto L85
            float r3 = r3.m6210t()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r2.putFloat(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            goto L59
        L85:
            boolean r5 = r3.m6212P()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r5 == 0) goto L93
            java.lang.String r3 = r3.m6204z()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r2.putString(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            goto L59
        L93:
            boolean r5 = r3.m6214N()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            if (r5 == 0) goto L59
            long r5 = r3.m6208v()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r2.putLong(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            goto L59
        La1:
            r1.close()
            return r2
        La5:
            r2 = move-exception
            tencent.r7.i5 r3 = r7.f18755a     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.r7.z3 r3 = r3.mo4174d()     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            tencent.r7.x3 r3 = r3.f19578f     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r8 = tencent.p558r7.C5068z3.m3890t(r8)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r3.m3907c(r4, r8, r2)     // Catch: android.database.sqlite.SQLiteException -> L2e java.lang.Throwable -> Ld2
            r1.close()
            return r0
        Lbb:
            r8 = move-exception
            goto Ld4
        Lbd:
            r8 = move-exception
            r1 = r0
        Lbf:
            tencent.r7.i5 r2 = r7.f18755a     // Catch: java.lang.Throwable -> Ld2
            tencent.r7.z3 r2 = r2.mo4174d()     // Catch: java.lang.Throwable -> Ld2
            tencent.r7.x3 r2 = r2.f19578f     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r3 = "Error selecting default event parameters"
            r2.m3908b(r3, r8)     // Catch: java.lang.Throwable -> Ld2
            if (r1 == 0) goto Ld1
            r1.close()
        Ld1:
            return r0
        Ld2:
            r8 = move-exception
            r0 = r1
        Ld4:
            if (r0 == 0) goto Ld9
            r0.close()
        Ld9:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4088B(java.lang.String):android.os.Bundle");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x028d: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:80:0x028d */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0173 A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d9 A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020f A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021e A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023f A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0259 A[Catch: SQLiteException -> 0x026b, all -> 0x028c, TRY_LEAVE, TryCatch #2 {all -> 0x028c, blocks: (B:4:0x0061, B:8:0x006b, B:10:0x00cc, B:15:0x00d6, B:19:0x00f3, B:23:0x0112, B:27:0x0131, B:31:0x0150, B:34:0x0173, B:35:0x0178, B:39:0x019e, B:43:0x01bd, B:45:0x01d9, B:48:0x01e3, B:49:0x01e7, B:50:0x01ea, B:52:0x01f2, B:56:0x01fa, B:59:0x020f, B:60:0x0213, B:62:0x021e, B:63:0x0230, B:65:0x023f, B:66:0x0248, B:68:0x0259, B:75:0x0275), top: B:84:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0290  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p558r7.C4782b5 m4087C(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4087C(java.lang.String):tencent.r7.b5");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p558r7.C4788c m4086D(java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4086D(java.lang.String, java.lang.String):tencent.r7.c");
    }

    /* renamed from: E */
    public final C4884k m4085E(long j, String str, boolean z, boolean z2) {
        return m4084F(j, str, 1L, false, false, z, false, z2);
    }

    /* renamed from: F */
    public final C4884k m4084F(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C5817h0.m2436n(str);
        mo4266h();
        m3916i();
        String[] strArr = {str};
        C4884k kVar = new C4884k();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase A = m4089A();
                Cursor query = A.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    this.f18755a.mo4174d().f19581i.m3908b("Not updating daily counts, app is not known. appId", C5068z3.m3890t(str));
                    query.close();
                    return kVar;
                }
                if (query.getLong(0) == j) {
                    kVar.f19007b = query.getLong(1);
                    kVar.f19006a = query.getLong(2);
                    kVar.f19008c = query.getLong(3);
                    kVar.f19009d = query.getLong(4);
                    kVar.f19010e = query.getLong(5);
                }
                if (z) {
                    kVar.f19007b += j2;
                }
                if (z2) {
                    kVar.f19006a += j2;
                }
                if (z3) {
                    kVar.f19008c += j2;
                }
                if (z4) {
                    kVar.f19009d += j2;
                }
                if (z5) {
                    kVar.f19010e += j2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(kVar.f19006a));
                contentValues.put("daily_events_count", Long.valueOf(kVar.f19007b));
                contentValues.put("daily_conversions_count", Long.valueOf(kVar.f19008c));
                contentValues.put("daily_error_events_count", Long.valueOf(kVar.f19009d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(kVar.f19010e));
                A.update("apps", contentValues, "app_id=?", strArr);
                query.close();
                return kVar;
            } catch (SQLiteException e) {
                this.f18755a.mo4174d().f19578f.m3907c("Error updating daily counts. appId", C5068z3.m3890t(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return kVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p558r7.C4968r m4083G(java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4083G(java.lang.String, java.lang.String):tencent.r7.r");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p558r7.C4919ma m4082H(java.lang.String r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r9 = r21
            tencent.p681v6.C5817h0.m2436n(r20)
            tencent.p681v6.C5817h0.m2436n(r21)
            r19.mo4266h()
            r19.m3916i()
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r19.m4089A()     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            java.lang.String r0 = "set_timestamp"
            java.lang.String r2 = "value"
            java.lang.String r3 = "origin"
            java.lang.String[] r13 = new java.lang.String[]{r0, r2, r3}     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            r0 = 2
            java.lang.String[] r15 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            r2 = 0
            r15[r2] = r20     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            r3 = 1
            r15[r3] = r9     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            java.lang.String r12 = "user_attributes"
            java.lang.String r14 = "app_id=? and name=?"
            r16 = 0
            r17 = 0
            r18 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L7a android.database.sqlite.SQLiteException -> L7c
            boolean r4 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            if (r4 != 0) goto L40
            r11.close()
            return r10
        L40:
            long r6 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            java.lang.Object r8 = r1.m4081I(r11, r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            if (r8 != 0) goto L4e
            r11.close()
            return r10
        L4e:
            java.lang.String r4 = r11.getString(r0)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            tencent.r7.ma r0 = new tencent.r7.ma     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            r2 = r0
            r3 = r20
            r5 = r21
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            boolean r2 = r11.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            if (r2 == 0) goto L76
            tencent.r7.i5 r2 = r1.f18755a     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            tencent.r7.z3 r2 = r2.mo4174d()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            tencent.r7.x3 r2 = r2.f19578f     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            java.lang.String r3 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r4 = tencent.p558r7.C5068z3.m3890t(r20)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            r2.m3908b(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> L9d
            goto L76
        L74:
            r0 = move-exception
            goto L7e
        L76:
            r11.close()
            return r0
        L7a:
            r0 = move-exception
            goto L9f
        L7c:
            r0 = move-exception
            r11 = r10
        L7e:
            tencent.r7.i5 r2 = r1.f18755a     // Catch: java.lang.Throwable -> L9d
            tencent.r7.z3 r2 = r2.mo4174d()     // Catch: java.lang.Throwable -> L9d
            tencent.r7.x3 r2 = r2.f19578f     // Catch: java.lang.Throwable -> L9d
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = tencent.p558r7.C5068z3.m3890t(r20)     // Catch: java.lang.Throwable -> L9d
            tencent.r7.i5 r5 = r1.f18755a     // Catch: java.lang.Throwable -> L9d
            tencent.r7.u3 r5 = r5.f18961m     // Catch: java.lang.Throwable -> L9d
            java.lang.String r5 = r5.m3921f(r9)     // Catch: java.lang.Throwable -> L9d
            r2.m3906d(r3, r4, r5, r0)     // Catch: java.lang.Throwable -> L9d
            if (r11 == 0) goto L9c
            r11.close()
        L9c:
            return r10
        L9d:
            r0 = move-exception
            r10 = r11
        L9f:
            if (r10 == 0) goto La4
            r10.close()
        La4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4082H(java.lang.String, java.lang.String):tencent.r7.ma");
    }

    /* renamed from: I */
    public final Object m4081I(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            this.f18755a.mo4174d().f19578f.m3909a("Loaded invalid null value from database");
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
                this.f18755a.mo4174d().f19578f.m3908b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
            }
            this.f18755a.mo4174d().f19578f.m3909a("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m4080J() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.m4089A()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L38
            if (r2 == 0) goto L1a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L38
            r0.close()
            return r1
        L1a:
            r0.close()
            return r1
        L1e:
            r2 = move-exception
            goto L25
        L20:
            r0 = move-exception
            goto L3c
        L22:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L25:
            tencent.r7.i5 r3 = r6.f18755a     // Catch: java.lang.Throwable -> L38
            tencent.r7.z3 r3 = r3.mo4174d()     // Catch: java.lang.Throwable -> L38
            tencent.r7.x3 r3 = r3.f19578f     // Catch: java.lang.Throwable -> L38
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.m3908b(r4, r2)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L37
            r0.close()
        L37:
            return r1
        L38:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L3c:
            if (r1 == 0) goto L41
            r1.close()
        L41:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4080J():java.lang.String");
    }

    /* renamed from: K */
    public final List m4079K(String str, String str2, String str3) {
        C5817h0.m2436n(str);
        mo4266h();
        m3916i();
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
        return m4078L(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0056, code lost:
        r2 = r3.mo4174d().f19578f;
        r5 = r27.f18755a.f18955g;
        r2.m3908b("Read more than the max allowed conditional properties, ignoring extra", java.lang.Integer.valueOf((int) tv.danmaku.ijk.media.player.IjkMediaCodecInfo.RANK_MAX));
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m4078L(java.lang.String r28, java.lang.String[] r29) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4078L(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* renamed from: M */
    public final List m4077M(String str) {
        C5817h0.m2436n(str);
        mo4266h();
        m3916i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                C4836g gVar = this.f18755a.f18955g;
                cursor = m4089A().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(0);
                        String string2 = cursor.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str2 = string2;
                        long j = cursor.getLong(2);
                        Object I = m4081I(cursor, 3);
                        if (I == null) {
                            this.f18755a.mo4174d().f19578f.m3908b("Read invalid user property value, ignoring it. appId", C5068z3.m3890t(str));
                        } else {
                            arrayList.add(new C4919ma(str, str2, string, j, I));
                        }
                    } while (cursor.moveToNext());
                    cursor.close();
                    return arrayList;
                }
                cursor.close();
                return arrayList;
            } catch (SQLiteException e) {
                this.f18755a.mo4174d().f19578f.m3907c("Error querying user properties. appId", C5068z3.m3890t(str), e);
                List emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a5, code lost:
        r0 = r4.mo4174d().f19578f;
        r4 = r17.f18755a.f18955g;
        r0.m3908b("Read more than the max allowed user properties, ignoring excess", java.lang.Integer.valueOf((int) tv.danmaku.ijk.media.player.IjkMediaCodecInfo.RANK_MAX));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m4076N(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4908m.m4076N(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* renamed from: O */
    public final void m4075O() {
        m3916i();
        m4089A().beginTransaction();
    }

    /* renamed from: P */
    public final void m4074P() {
        m3916i();
        m4089A().endTransaction();
    }

    /* renamed from: Q */
    public final void m4073Q(List list) {
        mo4266h();
        m3916i();
        if (list.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        } else if (m4067p()) {
            String E = outline.m3661E("(", TextUtils.join(",", list), ")");
            if (m4061v("SELECT COUNT(1) FROM queue WHERE rowid IN " + E + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.f18755a.mo4174d().f19581i.m3909a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase A = m4089A();
                A.execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + E + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                this.f18755a.mo4174d().f19578f.m3908b("Error incrementing retry count. error", e);
            }
        }
    }

    /* renamed from: R */
    public final void m4072R() {
        mo4266h();
        m3916i();
        if (m4067p()) {
            long a = this.f19470b.f18912i.f18766h.m4119a();
            Objects.requireNonNull((C2384c) this.f18755a.f18962n);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(elapsedRealtime - a);
            C4836g gVar = this.f18755a.f18955g;
            if (abs > ((Long) C4924n3.f19206y.m4056a(null)).longValue()) {
                this.f19470b.f18912i.f18766h.m4118b(elapsedRealtime);
                mo4266h();
                m3916i();
                if (m4067p()) {
                    SQLiteDatabase A = m4089A();
                    Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                    C4836g gVar2 = this.f18755a.f18955g;
                    int delete = A.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(C4836g.m4254i())});
                    if (delete > 0) {
                        this.f18755a.mo4174d().f19586n.m3908b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        return false;
    }

    /* renamed from: l */
    public final void m4071l(String str, String str2) {
        C5817h0.m2436n(str);
        C5817h0.m2436n(str2);
        mo4266h();
        m3916i();
        try {
            m4089A().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3906d("Error deleting user property. appId", C5068z3.m3890t(str), this.f18755a.f18961m.m3921f(str2), e);
        }
    }

    /* renamed from: m */
    public final void m4070m() {
        m3916i();
        m4089A().setTransactionSuccessful();
    }

    /* renamed from: n */
    public final void m4069n(C4782b5 b5Var) {
        mo4266h();
        m3916i();
        String M = b5Var.m4320M();
        Objects.requireNonNull(M, "null reference");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", M);
        contentValues.put("app_instance_id", b5Var.m4319N());
        contentValues.put("gmp_app_id", b5Var.m4315R());
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("resettable_device_id_hash", b5Var.f18698e);
        contentValues.put("last_bundle_index", Long.valueOf(b5Var.m4324I()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(b5Var.m4323J()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(b5Var.m4325H()));
        contentValues.put("app_version", b5Var.m4317P());
        contentValues.put("app_store", b5Var.m4318O());
        contentValues.put("gmp_version", Long.valueOf(b5Var.m4326G()));
        contentValues.put("dev_cert_hash", Long.valueOf(b5Var.m4329D()));
        contentValues.put("measurement_enabled", Boolean.valueOf(b5Var.m4332A()));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("day", Long.valueOf(b5Var.f18716w));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("daily_public_events_count", Long.valueOf(b5Var.f18717x));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("daily_events_count", Long.valueOf(b5Var.f18718y));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("daily_conversions_count", Long.valueOf(b5Var.f18719z));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("config_fetched_time", Long.valueOf(b5Var.f18692E));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("failed_config_fetch_time", Long.valueOf(b5Var.f18693F));
        contentValues.put("app_version_int", Long.valueOf(b5Var.m4331B()));
        contentValues.put("firebase_instance_id", b5Var.m4316Q());
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("daily_error_events_count", Long.valueOf(b5Var.f18688A));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("daily_realtime_events_count", Long.valueOf(b5Var.f18689B));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("health_monitor_sample", b5Var.f18690C);
        contentValues.put("android_id", Long.valueOf(b5Var.m4297r()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(b5Var.m4289z()));
        contentValues.put("admob_app_id", b5Var.m4322K());
        contentValues.put("dynamite_version", Long.valueOf(b5Var.m4328E()));
        b5Var.f18694a.mo4177a().mo4266h();
        contentValues.put("session_stitching_token", b5Var.f18715v);
        List a = b5Var.m4314a();
        if (a != null) {
            if (a.isEmpty()) {
                this.f18755a.mo4174d().f19581i.m3908b("Safelisted events should not be an empty list. appId", M);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", a));
            }
        }
        C3798ib.m6116b();
        if (this.f18755a.f18955g.m4241v(null, C4924n3.f19203w0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase A = m4089A();
            if (A.update("apps", contentValues, "app_id = ?", new String[]{M}) == 0 && A.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.f18755a.mo4174d().f19578f.m3908b("Failed to insert/update app (got -1). appId", C5068z3.m3890t(M));
            }
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3907c("Error storing app. appId", C5068z3.m3890t(M), e);
        }
    }

    /* renamed from: o */
    public final void m4068o(C4968r rVar) {
        Objects.requireNonNull(rVar, "null reference");
        mo4266h();
        m3916i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rVar.f19328a);
        contentValues.put("name", rVar.f19329b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f19330c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f19331d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f19333f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f19334g));
        contentValues.put("last_bundled_day", rVar.f19335h);
        contentValues.put("last_sampled_complex_event_id", rVar.f19336i);
        contentValues.put("last_sampling_rate", rVar.f19337j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f19332e));
        Boolean bool = rVar.f19338k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m4089A().insertWithOnConflict(UContent.f3514ao, null, contentValues, 5) == -1) {
                this.f18755a.mo4174d().f19578f.m3908b("Failed to insert/update event aggregates (got -1). appId", C5068z3.m3890t(rVar.f19328a));
            }
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3907c("Error storing event aggregates. appId", C5068z3.m3890t(rVar.f19328a), e);
        }
    }

    /* renamed from: p */
    public final boolean m4067p() {
        C4866i5 i5Var = this.f18755a;
        Context context = i5Var.f18949a;
        C4836g gVar = i5Var.f18955g;
        return context.getDatabasePath("google_app_measurement.db").exists();
    }

    /* renamed from: q */
    public final boolean m4066q(String str, Long l, long j, C3686b4 b4Var) {
        mo4266h();
        m3916i();
        Objects.requireNonNull(b4Var, "null reference");
        C5817h0.m2436n(str);
        byte[] i = b4Var.m5991i();
        this.f18755a.mo4174d().f19586n.m3907c("Saving complex main event, appId, data size", this.f18755a.f18961m.m3923d(str), Integer.valueOf(i.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", i);
        try {
            if (m4089A().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.f18755a.mo4174d().f19578f.m3908b("Failed to insert complex main event (got -1). appId", C5068z3.m3890t(str));
            return false;
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3907c("Error storing complex main event. appId", C5068z3.m3890t(str), e);
            return false;
        }
    }

    /* renamed from: r */
    public final boolean m4065r(C4788c cVar) {
        mo4266h();
        m3916i();
        String str = cVar.f18736a;
        Objects.requireNonNull(str, "null reference");
        if (m4082H(str, cVar.f18738c.f19040b) == null) {
            long v = m4061v("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            C4836g gVar = this.f18755a.f18955g;
            if (v >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", cVar.f18737b);
        contentValues.put("name", cVar.f18738c.f19040b);
        Object w = cVar.f18738c.m4117w();
        Objects.requireNonNull(w, "null reference");
        m4062u(contentValues, "value", w);
        contentValues.put("active", Boolean.valueOf(cVar.f18740e));
        contentValues.put("trigger_event_name", cVar.f18741f);
        contentValues.put("trigger_timeout", Long.valueOf(cVar.f18743h));
        contentValues.put("timed_out_event", this.f18755a.m4178A().m4011b0(cVar.f18742g));
        contentValues.put("creation_timestamp", Long.valueOf(cVar.f18739d));
        contentValues.put("triggered_event", this.f18755a.m4178A().m4011b0(cVar.f18744i));
        contentValues.put("triggered_timestamp", Long.valueOf(cVar.f18738c.f19041c));
        contentValues.put("time_to_live", Long.valueOf(cVar.f18745j));
        contentValues.put("expired_event", this.f18755a.m4178A().m4011b0(cVar.f18746k));
        try {
            if (m4089A().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.f18755a.mo4174d().f19578f.m3908b("Failed to insert/update conditional user property (got -1)", C5068z3.m3890t(str));
            }
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3907c("Error storing conditional user property", C5068z3.m3890t(str), e);
        }
        return true;
    }

    /* renamed from: s */
    public final boolean m4064s(C4919ma maVar) {
        mo4266h();
        m3916i();
        if (m4082H(maVar.f19110a, maVar.f19112c) == null) {
            if (C4943oa.m4016W(maVar.f19112c)) {
                if (m4061v("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{maVar.f19110a}) >= this.f18755a.f18955g.m4247p(maVar.f19110a, C4924n3.f19132G, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(maVar.f19112c)) {
                long v = m4061v("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{maVar.f19110a, maVar.f19111b});
                C4836g gVar = this.f18755a.f18955g;
                if (v >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", maVar.f19110a);
        contentValues.put("origin", maVar.f19111b);
        contentValues.put("name", maVar.f19112c);
        contentValues.put("set_timestamp", Long.valueOf(maVar.f19113d));
        m4062u(contentValues, "value", maVar.f19114e);
        try {
            if (m4089A().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.f18755a.mo4174d().f19578f.m3908b("Failed to insert/update user property (got -1). appId", C5068z3.m3890t(maVar.f19110a));
            }
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3907c("Error storing user property. appId", C5068z3.m3890t(maVar.f19110a), e);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0209: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:81:0x0209 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* renamed from: t */
    public final void m4063t(String str, long j, long j2, C4823ea eaVar) {
        Cursor cursor;
        SQLiteException e;
        String str2;
        int i;
        String[] strArr;
        String str3;
        mo4266h();
        m3916i();
        String str4 = null;
        String str5 = null;
        str4 = null;
        Cursor cursor2 = null;
        try {
            try {
                try {
                    SQLiteDatabase A = m4089A();
                    String str6 = "";
                    try {
                        if (TextUtils.isEmpty(null)) {
                            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
                            String[] strArr2 = i2 != 0 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                            if (i2 != 0) {
                                str6 = "rowid <= ? and ";
                            }
                            cursor = A.rawQuery("select app_id, metadata_fingerprint from raw_events where " + str6 + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", strArr2);
                            if (!cursor.moveToFirst()) {
                                cursor.close();
                                return;
                            }
                            str5 = cursor.getString(0);
                            str2 = cursor.getString(1);
                            cursor.close();
                        } else {
                            int i3 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
                            String[] strArr3 = i3 != 0 ? new String[]{null, String.valueOf(j2)} : new String[]{null};
                            if (i3 != 0) {
                                str6 = " and rowid <= ?";
                            }
                            cursor = A.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + str6 + " order by rowid limit 1;", strArr3);
                            if (!cursor.moveToFirst()) {
                                cursor.close();
                                return;
                            } else {
                                str2 = cursor.getString(0);
                                cursor.close();
                            }
                        }
                        String str7 = str5;
                        str4 = cursor;
                        String str8 = str2;
                        try {
                            Cursor query = A.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str7, str8}, null, null, "rowid", "2");
                            if (!query.moveToFirst()) {
                                this.f18755a.mo4174d().f19578f.m3908b("Raw event metadata record is missing. appId", C5068z3.m3890t(str7));
                                query.close();
                                return;
                            }
                            try {
                                C3851m4 m4Var = (C3851m4) ((C3836l4) C4883ja.m4147B(C3851m4.m5962F1(), query.getBlob(0))).m5789i();
                                if (query.moveToNext()) {
                                    this.f18755a.mo4174d().f19581i.m3908b("Get multiple raw event metadata records, expected one. appId", C5068z3.m3890t(str7));
                                }
                                query.close();
                                eaVar.f18820a = m4Var;
                                if (j2 != -1) {
                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    i = 1;
                                    strArr = new String[]{str7, str8, String.valueOf(j2)};
                                } else {
                                    i = 1;
                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr = new String[]{str7, str8};
                                }
                                Cursor query2 = A.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr, null, null, "rowid", null);
                                if (query2.moveToFirst()) {
                                    do {
                                        long j3 = query2.getLong(0);
                                        try {
                                            C3671a4 a4Var = (C3671a4) C4883ja.m4147B(C3686b4.m6368w(), query2.getBlob(3));
                                            a4Var.m6406q(query2.getString(i));
                                            long j4 = query2.getLong(2);
                                            if (a4Var.f16030c) {
                                                a4Var.m5787k();
                                                a4Var.f16030c = false;
                                            }
                                            C3686b4.m6378H((C3686b4) a4Var.f16029b, j4);
                                            if (!eaVar.m4270a(j3, (C3686b4) a4Var.m5789i())) {
                                                query2.close();
                                                return;
                                            }
                                        } catch (IOException e2) {
                                            this.f18755a.mo4174d().f19578f.m3907c("Data loss. Failed to merge raw event. appId", C5068z3.m3890t(str7), e2);
                                        }
                                    } while (query2.moveToNext());
                                    query2.close();
                                    return;
                                }
                                this.f18755a.mo4174d().f19581i.m3908b("Raw event data disappeared while in transaction. appId", C5068z3.m3890t(str7));
                                query2.close();
                            } catch (IOException e3) {
                                this.f18755a.mo4174d().f19578f.m3907c("Data loss. Failed to merge raw event metadata. appId", C5068z3.m3890t(str7), e3);
                                query.close();
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            cursor = str4;
                            str4 = str7;
                            this.f18755a.mo4174d().f19578f.m3907c("Data loss. Error selecting raw event. appId", C5068z3.m3890t(str4), e);
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e6) {
                e = e6;
                cursor = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: v */
    public final long m4061v(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = m4089A().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j = rawQuery.getLong(0);
                    rawQuery.close();
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                this.f18755a.mo4174d().f19578f.m3907c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: w */
    public final int m4060w(String str, String str2) {
        C5817h0.m2436n(str);
        C5817h0.m2436n(str2);
        mo4266h();
        m3916i();
        try {
            return m4089A().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3906d("Error deleting conditional property", C5068z3.m3890t(str), this.f18755a.f18961m.m3921f(str2), e);
            return 0;
        }
    }

    /* renamed from: x */
    public final long m4059x(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = m4089A().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    long j2 = cursor.getLong(0);
                    cursor.close();
                    return j2;
                }
                cursor.close();
                return j;
            } catch (SQLiteException e) {
                this.f18755a.mo4174d().f19578f.m3907c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: y */
    public final long m4058y(String str, String str2) {
        SQLiteException e;
        long x;
        C5817h0.m2436n(str);
        C5817h0.m2436n("first_open_count");
        mo4266h();
        m3916i();
        SQLiteDatabase A = m4089A();
        A.beginTransaction();
        long j = 0;
        try {
            try {
                x = m4059x("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (x == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (A.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.f18755a.mo4174d().f19578f.m3907c("Failed to insert column (got -1). appId", C5068z3.m3890t(str), "first_open_count");
                        return -1L;
                    }
                    x = 0;
                }
            } finally {
                A.endTransaction();
            }
        } catch (SQLiteException e2) {
            e = e2;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put("first_open_count", Long.valueOf(1 + x));
            if (A.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                this.f18755a.mo4174d().f19578f.m3907c("Failed to update column (got 0). appId", C5068z3.m3890t(str), "first_open_count");
                return -1L;
            }
            A.setTransactionSuccessful();
            return x;
        } catch (SQLiteException e3) {
            e = e3;
            j = x;
            this.f18755a.mo4174d().f19578f.m3906d("Error inserting column. appId", C5068z3.m3890t(str), "first_open_count", e);
            A.endTransaction();
            return j;
        }
    }

    /* renamed from: z */
    public final long m4057z(String str) {
        C5817h0.m2436n(str);
        return m4059x("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }
}
