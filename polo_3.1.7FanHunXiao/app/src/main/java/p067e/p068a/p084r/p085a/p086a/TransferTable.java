package p067e.p068a.p084r.p085a.p086a;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: e.a.r.a.a.i */
/* loaded from: classes.dex */
public class TransferTable {
    /* renamed from: a */
    public static void m10710a(SQLiteDatabase sQLiteDatabase, int i) {
        sQLiteDatabase.execSQL("create table awstransfer(_id integer primary key autoincrement, main_upload_id integer, type text not null, state text not null, bucket_name text not null, key text not null, version_id text, bytes_total bigint, bytes_current bigint, speed bigint, is_requester_pays integer, is_encrypted integer, file text not null, file_offset bigint, is_multipart int, part_num int not null, is_last_part integer, multipart_id text, etag text, range_start bigint, range_last bigint, header_content_type text, header_content_language text, header_content_disposition text, header_content_encoding text, header_cache_control text, header_expire text);");
        m10709a(sQLiteDatabase, 1, i);
    }

    /* renamed from: b */
    public static void m10708b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN kms_key text;");
    }

    /* renamed from: c */
    public static void m10707c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN canned_acl text;");
    }

    /* renamed from: d */
    public static void m10706d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN header_storage_class text;");
    }

    /* renamed from: e */
    public static void m10705e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN transfer_utility_options text;");
    }

    /* renamed from: a */
    public static void m10709a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2 && i2 >= 2) {
            m10711a(sQLiteDatabase);
        }
        if (i < 3 && i2 >= 3) {
            m10708b(sQLiteDatabase);
        }
        if (i < 4 && i2 >= 4) {
            m10707c(sQLiteDatabase);
        }
        if (i < 5 && i2 >= 5) {
            m10706d(sQLiteDatabase);
        }
        if (i < 6 && i2 >= 6) {
            m10705e(sQLiteDatabase);
        }
    }

    /* renamed from: a */
    public static void m10711a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN user_metadata text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN expiration_time_rule_id text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN http_expires_date text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN sse_algorithm text;");
        sQLiteDatabase.execSQL("ALTER TABLE awstransfer ADD COLUMN content_md5 text;");
    }
}
