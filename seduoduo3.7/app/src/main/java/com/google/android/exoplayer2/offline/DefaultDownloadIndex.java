package com.google.android.exoplayer2.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import p013c.p017b.p018a.p019a.p038h.DownloadCursor;

/* loaded from: classes.dex */
public final class DefaultDownloadIndex implements WritableDownloadIndex {

    /* renamed from: a */
    public static final String f16341a = m28431b(3, 4);

    /* renamed from: b */
    public static final String[] f16342b = {VUserManagerService.ATTR_ID, "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* renamed from: c */
    public final String f16343c;

    /* renamed from: d */
    public final String f16344d;

    /* renamed from: e */
    public final DatabaseProvider f16345e;

    /* renamed from: f */
    public final Object f16346f;

    /* renamed from: g */
    public boolean f16347g;

    /* loaded from: classes.dex */
    private static final class DownloadCursorImpl implements DownloadCursor {

        /* renamed from: a */
        public final Cursor f16348a;

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        /* renamed from: R */
        public Download mo28420R() {
            return DefaultDownloadIndex.m28432b(this.f16348a);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f16348a.close();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public int getPosition() {
            return this.f16348a.getPosition();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public /* synthetic */ boolean moveToNext() {
            return DownloadCursor.m35953a(this);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadCursor
        public boolean moveToPosition(int i) {
            return this.f16348a.moveToPosition(i);
        }

        public DownloadCursorImpl(Cursor cursor) {
            this.f16348a = cursor;
        }
    }

    /* renamed from: d */
    public static String m28427d(String str) {
        return "dash".equals(str) ? "application/dash+xml" : "hls".equals(str) ? "application/x-mpegURL" : "ss".equals(str) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    @Nullable
    /* renamed from: b */
    public Download mo28417b(String str) throws DatabaseIOException {
        m28430c();
        try {
            Cursor a = m28434a("id = ?", new String[]{str});
            if (a.getCount() == 0) {
                if (a != null) {
                    a.close();
                }
                return null;
            }
            a.moveToNext();
            Download b = m28432b(a);
            if (a != null) {
                a.close();
            }
            return b;
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public final void m28430c() throws DatabaseIOException {
        synchronized (this.f16346f) {
            if (!this.f16347g) {
                try {
                    int a = VersionTable.m29602a(this.f16345e.getReadableDatabase(), 0, this.f16343c);
                    if (a != 3) {
                        SQLiteDatabase writableDatabase = this.f16345e.getWritableDatabase();
                        writableDatabase.beginTransactionNonExclusive();
                        try {
                            VersionTable.m29601a(writableDatabase, 0, this.f16343c, 3);
                            List<Download> a2 = a == 2 ? m28436a(writableDatabase) : new ArrayList<>();
                            String valueOf = String.valueOf(this.f16344d);
                            writableDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
                            String str = this.f16344d;
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT);
                            sb.append("CREATE TABLE ");
                            sb.append(str);
                            sb.append(" ");
                            sb.append("(id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                            writableDatabase.execSQL(sb.toString());
                            for (Download download : a2) {
                                m28435a(download, writableDatabase);
                            }
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                        } catch (Throwable th) {
                            writableDatabase.endTransaction();
                            throw th;
                        }
                    }
                    this.f16347g = true;
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloadIndex
    /* renamed from: a */
    public DownloadCursor mo28418a(int... iArr) throws DatabaseIOException {
        m28430c();
        return new DownloadCursorImpl(m28434a(m28431b(iArr), (String[]) null));
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: a */
    public void mo28310a(Download download) throws DatabaseIOException {
        m28430c();
        try {
            m28435a(download, this.f16345e.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: a */
    public void mo28309a(String str) throws DatabaseIOException {
        m28430c();
        try {
            this.f16345e.getWritableDatabase().delete(this.f16344d, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: b */
    public void mo28307b() throws DatabaseIOException {
        m28430c();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f16345e.getWritableDatabase().update(this.f16344d, contentValues, "state = 2", null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: a */
    public void mo28312a() throws DatabaseIOException {
        m28430c();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f16345e.getWritableDatabase().update(this.f16344d, contentValues, null, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: b */
    public static String m28431b(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("state");
        sb.append(" IN (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: a */
    public void mo28311a(int i) throws DatabaseIOException {
        m28430c();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.f16345e.getWritableDatabase().update(this.f16344d, contentValues, f16341a, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: c */
    public static Download m28429c(Cursor cursor) {
        DownloadRequest a = new DownloadRequest.Builder(cursor.getString(0), Uri.parse(cursor.getString(2))).m28358b(m28427d(cursor.getString(1))).m28360a(m28428c(cursor.getString(3))).m28361a(cursor.getString(4)).m28359a(cursor.getBlob(5)).m28362a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f16409a = cursor.getLong(13);
        downloadProgress.f16410b = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new Download(a, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* renamed from: b */
    public static Download m28432b(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.Builder a = new DownloadRequest.Builder(cursor.getString(0), Uri.parse(cursor.getString(2))).m28358b(cursor.getString(1)).m28360a(m28428c(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest a2 = a.m28357b(blob).m28361a(cursor.getString(4)).m28359a(cursor.getBlob(5)).m28362a();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f16409a = cursor.getLong(13);
        downloadProgress.f16410b = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new Download(a2, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    @Override // com.google.android.exoplayer2.offline.WritableDownloadIndex
    /* renamed from: a */
    public void mo28308a(String str, int i) throws DatabaseIOException {
        m28430c();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            SQLiteDatabase writableDatabase = this.f16345e.getWritableDatabase();
            String str2 = this.f16344d;
            String str3 = f16341a;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 11);
            sb.append(str3);
            sb.append(" AND ");
            sb.append("id = ?");
            writableDatabase.update(str2, contentValues, sb.toString(), new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: a */
    public final void m28435a(Download download, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = download.f16352a.f16415e;
        if (bArr == null) {
            bArr = Util.f19582f;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(VUserManagerService.ATTR_ID, download.f16352a.f16411a);
        contentValues.put("mime_type", download.f16352a.f16413c);
        contentValues.put("uri", download.f16352a.f16412b.toString());
        contentValues.put("stream_keys", m28433a(download.f16352a.f16414d));
        contentValues.put("custom_cache_key", download.f16352a.f16416f);
        contentValues.put("data", download.f16352a.f16417g);
        contentValues.put("state", Integer.valueOf(download.f16353b));
        contentValues.put("start_time_ms", Long.valueOf(download.f16354c));
        contentValues.put("update_time_ms", Long.valueOf(download.f16355d));
        contentValues.put("content_length", Long.valueOf(download.f16356e));
        contentValues.put("stop_reason", Integer.valueOf(download.f16357f));
        contentValues.put("failure_reason", Integer.valueOf(download.f16358g));
        contentValues.put("percent_downloaded", Float.valueOf(download.m28422b()));
        contentValues.put("bytes_downloaded", Long.valueOf(download.m28423a()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f16344d, null, contentValues);
    }

    /* renamed from: c */
    public static List<StreamKey> m28428c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.isEmpty()) {
            return arrayList;
        }
        for (String str2 : Util.m25330a(str, ",")) {
            String[] a = Util.m25330a(str2, "\\.");
            Assertions.m25710b(a.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2])));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final List<Download> m28436a(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!Util.m25351a(sQLiteDatabase, this.f16344d)) {
            return arrayList;
        }
        Cursor query = sQLiteDatabase.query(this.f16344d, new String[]{VUserManagerService.ATTR_ID, NiDongDeListActivity.TITLE, "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (query.moveToNext()) {
            try {
                arrayList.add(m28429c(query));
            } catch (Throwable th) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (query != null) {
            query.close();
        }
        return arrayList;
    }

    /* renamed from: a */
    public final Cursor m28434a(String str, @Nullable String[] strArr) throws DatabaseIOException {
        try {
            return this.f16345e.getReadableDatabase().query(this.f16344d, f16342b, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static String m28433a(List<StreamKey> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            StreamKey streamKey = list.get(i);
            sb.append(streamKey.f16481a);
            sb.append('.');
            sb.append(streamKey.f16482b);
            sb.append('.');
            sb.append(streamKey.f16483c);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }
}
