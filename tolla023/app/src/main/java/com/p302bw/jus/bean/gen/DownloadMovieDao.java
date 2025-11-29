package com.p302bw.jus.bean.gen;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.limit.cache.bean.DownloadMovie;
import com.umeng.analytics.pro.C6827aq;
import org.greenrobot.greendao.database.AbstractC8188a;
import org.greenrobot.greendao.database.AbstractC8190c;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7987g;
import p468j.p469a.p470a.p472i.C7992a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.bw.jus.bean.gen.DownloadMovieDao */
/* loaded from: classes.dex */
public class DownloadMovieDao extends AbstractC7981a<DownloadMovie, Long> {
    public static final String TABLENAME = "DOWNLOAD_MOVIE";

    /* renamed from: com.bw.jus.bean.gen.DownloadMovieDao$Properties */
    /* loaded from: classes.dex */
    public static class Properties {

        /* renamed from: Id */
        public static final C7987g f15157Id = new C7987g(0, Long.class, "id", true, C6827aq.f27042d);
        public static final C7987g MovieId = new C7987g(1, String.class, "movieId", false, "MOVIE_ID");
        public static final C7987g Title = new C7987g(2, String.class, "title", false, "TITLE");
        public static final C7987g Cover = new C7987g(3, String.class, "cover", false, "COVER");
        public static final C7987g Url = new C7987g(4, String.class, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, false, "URL");
        public static final C7987g Duration = new C7987g(5, String.class, "duration", false, "DURATION");
        public static final C7987g Username = new C7987g(6, String.class, "username", false, "USERNAME");
        public static final C7987g DownloadId = new C7987g(7, Long.TYPE, "downloadId", false, "DOWNLOAD_ID");
    }

    public DownloadMovieDao(C7992a c7992a, C4047b c4047b) {
        super(c7992a, c4047b);
    }

    /* renamed from: A */
    public static void m13828A(AbstractC8188a abstractC8188a, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"DOWNLOAD_MOVIE\"");
        abstractC8188a.mo118b(sb.toString());
    }

    /* renamed from: z */
    public static void m13822z(AbstractC8188a abstractC8188a, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        abstractC8188a.mo118b("CREATE TABLE " + str + "\"DOWNLOAD_MOVIE\" (\"_id\" INTEGER PRIMARY KEY ,\"MOVIE_ID\" TEXT,\"TITLE\" TEXT,\"COVER\" TEXT,\"URL\" TEXT,\"DURATION\" TEXT,\"USERNAME\" TEXT,\"DOWNLOAD_ID\" INTEGER NOT NULL );");
    }

    @Override // p468j.p469a.p470a.AbstractC7981a
    /* renamed from: B */
    public DownloadMovie mo481t(Cursor cursor, int i) {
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

    @Override // p468j.p469a.p470a.AbstractC7981a
    /* renamed from: C */
    public Long mo480u(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override // p468j.p469a.p470a.AbstractC7981a
    /* renamed from: D */
    public final Long mo479v(DownloadMovie downloadMovie, long j) {
        downloadMovie.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // p468j.p469a.p470a.AbstractC7981a
    /* renamed from: x */
    public final void mo498c(SQLiteStatement sQLiteStatement, DownloadMovie downloadMovie) {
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

    @Override // p468j.p469a.p470a.AbstractC7981a
    /* renamed from: y */
    public final void mo497d(AbstractC8190c abstractC8190c, DownloadMovie downloadMovie) {
        abstractC8190c.mo108c();
        Long id = downloadMovie.getId();
        if (id != null) {
            abstractC8190c.mo109b(1, id.longValue());
        }
        String movieId = downloadMovie.getMovieId();
        if (movieId != null) {
            abstractC8190c.mo110a(2, movieId);
        }
        String title = downloadMovie.getTitle();
        if (title != null) {
            abstractC8190c.mo110a(3, title);
        }
        String cover = downloadMovie.getCover();
        if (cover != null) {
            abstractC8190c.mo110a(4, cover);
        }
        String url = downloadMovie.getUrl();
        if (url != null) {
            abstractC8190c.mo110a(5, url);
        }
        String duration = downloadMovie.getDuration();
        if (duration != null) {
            abstractC8190c.mo110a(6, duration);
        }
        String username = downloadMovie.getUsername();
        if (username != null) {
            abstractC8190c.mo110a(7, username);
        }
        abstractC8190c.mo109b(8, downloadMovie.getDownloadId());
    }
}
