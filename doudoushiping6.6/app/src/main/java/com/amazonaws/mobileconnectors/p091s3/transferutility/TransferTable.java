package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferTable */
/* loaded from: classes2.dex */
class TransferTable {

    /* renamed from: A */
    public static final String f7640A = "header_content_encoding";

    /* renamed from: B */
    public static final String f7641B = "header_cache_control";

    /* renamed from: C */
    public static final String f7642C = "header_storage_class";

    /* renamed from: D */
    public static final String f7643D = "expiration_time_rule_id";

    /* renamed from: E */
    public static final String f7644E = "http_expires_date";

    /* renamed from: F */
    public static final String f7645F = "sse_algorithm";

    /* renamed from: G */
    public static final String f7646G = "content_md5";

    /* renamed from: H */
    public static final String f7647H = "user_metadata";

    /* renamed from: I */
    public static final String f7648I = "kms_key";

    /* renamed from: J */
    public static final String f7649J = "canned_acl";

    /* renamed from: K */
    public static final String f7650K = "transfer_utility_options";

    /* renamed from: L */
    private static final String f7651L = "create table awstransfer(_id integer primary key autoincrement, main_upload_id integer, type text not null, state text not null, bucket_name text not null, key text not null, version_id text, bytes_total bigint, bytes_current bigint, speed bigint, is_requester_pays integer, is_encrypted integer, file text not null, file_offset bigint, is_multipart int, part_num int not null, is_last_part integer, multipart_id text, etag text, range_start bigint, range_last bigint, header_content_type text, header_content_language text, header_content_disposition text, header_content_encoding text, header_cache_control text, header_expire text);";

    /* renamed from: M */
    private static final int f7652M = 2;

    /* renamed from: N */
    private static final int f7653N = 3;

    /* renamed from: O */
    private static final int f7654O = 4;

    /* renamed from: P */
    private static final int f7655P = 5;

    /* renamed from: Q */
    private static final int f7656Q = 6;

    /* renamed from: a */
    public static final String f7657a = "awstransfer";

    /* renamed from: b */
    public static final String f7658b = "_id";

    /* renamed from: c */
    public static final String f7659c = "main_upload_id";

    /* renamed from: d */
    public static final String f7660d = "type";

    /* renamed from: e */
    public static final String f7661e = "state";

    /* renamed from: f */
    public static final String f7662f = "bucket_name";

    /* renamed from: g */
    public static final String f7663g = "key";

    /* renamed from: h */
    public static final String f7664h = "bytes_total";

    /* renamed from: i */
    public static final String f7665i = "bytes_current";

    /* renamed from: j */
    public static final String f7666j = "file";

    /* renamed from: k */
    public static final String f7667k = "file_offset";

    /* renamed from: l */
    public static final String f7668l = "is_multipart";

    /* renamed from: m */
    public static final String f7669m = "is_last_part";

    /* renamed from: n */
    public static final String f7670n = "part_num";

    /* renamed from: o */
    public static final String f7671o = "multipart_id";

    /* renamed from: p */
    public static final String f7672p = "etag";

    /* renamed from: q */
    public static final String f7673q = "range_start";

    /* renamed from: r */
    public static final String f7674r = "range_last";

    /* renamed from: s */
    public static final String f7675s = "is_encrypted";

    /* renamed from: t */
    public static final String f7676t = "speed";

    /* renamed from: u */
    public static final String f7677u = "version_id";

    /* renamed from: v */
    public static final String f7678v = "header_expire";

    /* renamed from: w */
    public static final String f7679w = "is_requester_pays";

    /* renamed from: x */
    public static final String f7680x = "header_content_type";

    /* renamed from: y */
    public static final String f7681y = "header_content_language";

    /* renamed from: z */
    public static final String f7682z = "header_content_disposition";

    TransferTable() {
    }

    /* renamed from: a */
    public static void m64669a(SQLiteDatabase sQLiteDatabase, int i) {
        sQLiteDatabase.execSQL(f7651L);
        m64668a(sQLiteDatabase, 1, i);
    }

    /* renamed from: a */
    public static void m64668a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2 && i2 >= 2) {
            m64670a(sQLiteDatabase);
        }
        if (i < 3 && i2 >= 3) {
            m64667b(sQLiteDatabase);
        }
        if (i < 4 && i2 >= 4) {
            m64666c(sQLiteDatabase);
        }
        if (i < 5 && i2 >= 5) {
            m64665d(sQLiteDatabase);
        }
        if (i < 6 && i2 >= 6) {
            m64664e(sQLiteDatabase);
        }
    }

    /* renamed from: a */
    private static void m64670a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN user_metadata text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN expiration_time_rule_id text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN http_expires_date text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN sse_algorithm text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN content_md5 text;");
    }

    /* renamed from: b */
    private static void m64667b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN kms_key text;");
    }

    /* renamed from: c */
    private static void m64666c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN canned_acl text;");
    }

    /* renamed from: d */
    private static void m64665d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN header_storage_class text;");
    }

    /* renamed from: e */
    private static void m64664e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN transfer_utility_options text;");
    }
}
