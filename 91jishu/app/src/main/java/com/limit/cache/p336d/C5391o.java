package com.limit.cache.p336d;

import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.DownloadMovie;
import com.p297bw.jus.bean.gen.DownloadMovieDao;
import java.util.List;
import p421f.p435x.p437c.C7261l;
import p462j.p463a.p464a.C7621g;
import p462j.p463a.p464a.p467j.AbstractC7644i;
import p462j.p463a.p464a.p467j.C7642g;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.o */
/* loaded from: classes.dex */
public final class C5391o {

    /* renamed from: a */
    public static final C5391o f22903a = new C5391o();

    /* renamed from: b */
    private static DownloadMovieDao f22904b = C5392p.m7409a().m7408b();

    private C5391o() {
    }

    /* renamed from: a */
    public final void m7413a(String str) {
        String account;
        C7261l.m1863e(str, "movieId");
        C7642g<DownloadMovie> m450s = f22904b.m450s();
        AbstractC7644i m437a = DownloadMovieDao.Properties.MovieId.m437a(str);
        AbstractC7644i[] abstractC7644iArr = new AbstractC7644i[1];
        C7621g c7621g = DownloadMovieDao.Properties.Username;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        String str2 = "";
        if (m14601h != null && (account = m14601h.getAccount()) != null) {
            str2 = account;
        }
        abstractC7644iArr[0] = c7621g.m437a(str2);
        m450s.m385k(m437a, abstractC7644iArr).m393c().m402d();
    }

    /* renamed from: b */
    public final void m7412b(String str, String str2, String str3, String str4, String str5, long j) {
        String account;
        C7261l.m1863e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(str5, "duration");
        C7642g<DownloadMovie> m450s = f22904b.m450s();
        AbstractC7644i m437a = DownloadMovieDao.Properties.MovieId.m437a(str);
        AbstractC7644i[] abstractC7644iArr = new AbstractC7644i[1];
        C7621g c7621g = DownloadMovieDao.Properties.Username;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        String str6 = "";
        if (m14601h != null && (account = m14601h.getAccount()) != null) {
            str6 = account;
        }
        abstractC7644iArr[0] = c7621g.m437a(str6);
        if (m450s.m385k(m437a, abstractC7644iArr).m386j() == null) {
            DownloadMovie downloadMovie = new DownloadMovie();
            downloadMovie.setMovieId(str);
            downloadMovie.setTitle(str3);
            downloadMovie.setCover(str4);
            downloadMovie.setUrl(str2);
            downloadMovie.setDuration(str5);
            downloadMovie.setUsername(ApplicationC5344b.f22811h.m14601h().getAccount());
            downloadMovie.setDownloadId(j);
            f22904b.m459j(downloadMovie);
        }
    }

    /* renamed from: c */
    public final boolean m7411c(String str) {
        String account;
        C7642g<DownloadMovie> m450s = f22904b.m450s();
        AbstractC7644i m437a = DownloadMovieDao.Properties.MovieId.m437a(str);
        AbstractC7644i[] abstractC7644iArr = new AbstractC7644i[1];
        C7621g c7621g = DownloadMovieDao.Properties.Username;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        String str2 = "";
        if (m14601h != null && (account = m14601h.getAccount()) != null) {
            str2 = account;
        }
        abstractC7644iArr[0] = c7621g.m437a(str2);
        return m450s.m385k(m437a, abstractC7644iArr).m386j() != null;
    }

    /* renamed from: d */
    public final List<DownloadMovie> m7410d() {
        String account;
        C7642g<DownloadMovie> m450s = f22904b.m450s();
        C7621g c7621g = DownloadMovieDao.Properties.Username;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        String str = "";
        if (m14601h != null && (account = m14601h.getAccount()) != null) {
            str = account;
        }
        List<DownloadMovie> m387i = m450s.m385k(c7621g.m437a(str), new AbstractC7644i[0]).m387i();
        C7261l.m1864d(m387i, "qb.where(DownloadMovieDao.Properties.Username.eq(PlayerApplication.appContext.userInfo?.account ?: \"\"))\n                .list()");
        return m387i;
    }
}
