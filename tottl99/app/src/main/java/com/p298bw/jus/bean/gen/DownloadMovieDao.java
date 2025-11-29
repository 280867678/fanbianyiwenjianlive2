package com.p298bw.jus.bean.gen;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.limit.cache.bean.DownloadMovie;
import com.umeng.analytics.pro.C6458aq;
import org.greenrobot.greendao.database.AbstractC7784a;
import org.greenrobot.greendao.database.AbstractC7786c;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7594g;
import p465j.p466a.p467a.p469i.C7599a;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.bw.jus.bean.gen.DownloadMovieDao */
/* loaded from: classes.dex */
public class DownloadMovieDao extends AbstractC7588a<DownloadMovie, Long> {
    public static final String TABLENAME = "DOWNLOAD_MOVIE";

    /* renamed from: com.bw.jus.bean.gen.DownloadMovieDao$Properties */
    /* loaded from: classes.dex */
    public static class Properties {

        /* renamed from: Id */
        public static final C7594g f14978Id = new C7594g(0, Long.class, "id", true, C6458aq.f24123d);
        public static final C7594g MovieId = new C7594g(1, String.class, "movieId", false, "MOVIE_ID");
        public static final C7594g Title = new C7594g(2, String.class, "title", false, "TITLE");
        public static final C7594g Cover = new C7594g(3, String.class, "cover", false, "COVER");
        public static final C7594g Url = new C7594g(4, String.class, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, false, "URL");
        public static final C7594g Duration = new C7594g(5, String.class, "duration", false, "DURATION");
        public static final C7594g Username = new C7594g(6, String.class, "username", false, "USERNAME");
        public static final C7594g DownloadId = new C7594g(7, Long.TYPE, "downloadId", false, "DOWNLOAD_ID");
    }

    public DownloadMovieDao(C7599a c7599a, C3956b c3956b) {
        super(c7599a, c3956b);
    }

    /* renamed from: A */
    public static void m17487A(AbstractC7784a abstractC7784a, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"DOWNLOAD_MOVIE\"");
        abstractC7784a.mo26466b(sb.toString());
    }

    /* renamed from: z */
    public static void m17488z(AbstractC7784a abstractC7784a, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        abstractC7784a.mo26466b("CREATE TABLE " + str + "\"DOWNLOAD_MOVIE\" (\"_id\" INTEGER PRIMARY KEY ,\"MOVIE_ID\" TEXT,\"TITLE\" TEXT,\"COVER\" TEXT,\"URL\" TEXT,\"DURATION\" TEXT,\"USERNAME\" TEXT,\"DOWNLOAD_ID\" INTEGER NOT NULL );");
    }

    @Override // p465j.p466a.p467a.AbstractC7588a
    /* renamed from: B */
    public DownloadMovie mo13752t(Cursor cursor, int i) {
        int i2 = i + 0;
        Long valueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string4 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        String string5 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        return new DownloadMovie(valueOf, string, string2, string3, string4, string5, cursor.isNull(i8) ? null : cursor.getString(i8), cursor.getLong(i + 7));
    }

    @Override // p465j.p466a.p467a.AbstractC7588a
    /* renamed from: C */
    public Long mo13753u(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override // p465j.p466a.p467a.AbstractC7588a
    /* renamed from: D */
    public final Long mo13754v(DownloadMovie downloadMovie, long j) {
        downloadMovie.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // p465j.p466a.p467a.AbstractC7588a
    /* renamed from: x */
    public final void mo13750c(SQLiteStatement sQLiteStatement, DownloadMovie downloadMovie) {
        sQLiteStatement.clearBindings();
        Long id = downloadMovie.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String movieId = downloadMovie.getMovieId();
        if (movieId != null) {
            sQLiteStatement.bindString(2, movieId);
        }
        String title = downloadMovie.getTitle();
        if (title != null) {
            sQLiteStatement.bindString(3, title);
        }
        String cover = downloadMovie.getCover();
        if (cover != null) {
            sQLiteStatement.bindString(4, cover);
        }
        String url = downloadMovie.getUrl();
        if (url != null) {
            sQLiteStatement.bindString(5, url);
        }
        String duration = downloadMovie.getDuration();
        if (duration != null) {
            sQLiteStatement.bindString(6, duration);
        }
        String username = downloadMovie.getUsername();
        if (username != null) {
            sQLiteStatement.bindString(7, username);
        }
        sQLiteStatement.bindLong(8, downloadMovie.getDownloadId());
    }

    @Override // p465j.p466a.p467a.AbstractC7588a
    /* renamed from: y */
    public final void mo13751d(AbstractC7786c abstractC7786c, DownloadMovie downloadMovie) {
        abstractC7786c.mo26481c();
        Long id = downloadMovie.getId();
        if (id != null) {
            abstractC7786c.mo26480b(1, id.longValue());
        }
        String movieId = downloadMovie.getMovieId();
        if (movieId != null) {
            abstractC7786c.mo26479a(2, movieId);
        }
        String title = downloadMovie.getTitle();
        if (title != null) {
            abstractC7786c.mo26479a(3, title);
        }
        String cover = downloadMovie.getCover();
        if (cover != null) {
            abstractC7786c.mo26479a(4, cover);
        }
        String url = downloadMovie.getUrl();
        if (url != null) {
            abstractC7786c.mo26479a(5, url);
        }
        String duration = downloadMovie.getDuration();
        if (duration != null) {
            abstractC7786c.mo26479a(6, duration);
        }
        String username = downloadMovie.getUsername();
        if (username != null) {
            abstractC7786c.mo26479a(7, username);
        }
        abstractC7786c.mo26480b(8, downloadMovie.getDownloadId());
    }
}
