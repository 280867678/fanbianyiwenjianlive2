package com.limit.cache.p341d;

import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.DownloadMovie;
import com.p302bw.jus.bean.gen.DownloadMovieDao;
import java.util.List;
import p426f.p440x.p442c.C7603l;
import p468j.p469a.p470a.C7987g;
import p468j.p469a.p470a.p473j.AbstractC8010i;
import p468j.p469a.p470a.p473j.C8008g;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.p */
/* loaded from: classes.dex */
public final class C5492p {

    /* renamed from: a */
    public static final C5492p f23183a = new C5492p();

    /* renamed from: b */
    private static DownloadMovieDao f23184b = C5493q.m8201a().m8200b();

    private C5492p() {
    }

    /* renamed from: a */
    public final void m8205a(String str) {
        String account;
        C7603l.m1980e(str, "movieId");
        C8008g<DownloadMovie> m482s = f23184b.m482s();
        AbstractC8010i m469a = DownloadMovieDao.Properties.MovieId.m469a(str);
        AbstractC8010i[] abstractC8010iArr = new AbstractC8010i[1];
        C7987g c7987g = DownloadMovieDao.Properties.Username;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        String str2 = "";
        if (m15538h != null && (account = m15538h.getAccount()) != null) {
            str2 = account;
        }
        abstractC8010iArr[0] = c7987g.m469a(str2);
        m482s.m417k(m469a, abstractC8010iArr).m425c().m434d();
    }

    /* renamed from: b */
    public final void m8204b(String str, String str2, String str3, String str4, String str5, long j) {
        String account;
        C7603l.m1980e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str5, "duration");
        C8008g<DownloadMovie> m482s = f23184b.m482s();
        AbstractC8010i m469a = DownloadMovieDao.Properties.MovieId.m469a(str);
        AbstractC8010i[] abstractC8010iArr = new AbstractC8010i[1];
        C7987g c7987g = DownloadMovieDao.Properties.Username;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        String str6 = "";
        if (m15538h != null && (account = m15538h.getAccount()) != null) {
            str6 = account;
        }
        abstractC8010iArr[0] = c7987g.m469a(str6);
        if (m482s.m417k(m469a, abstractC8010iArr).m418j() == null) {
            DownloadMovie downloadMovie = new DownloadMovie();
            downloadMovie.setMovieId(str);
            downloadMovie.setTitle(str3);
            downloadMovie.setCover(str4);
            downloadMovie.setUrl(str2);
            downloadMovie.setDuration(str5);
            downloadMovie.setUsername(ApplicationC5437b.f23061h.m15538h().getAccount());
            downloadMovie.setDownloadId(j);
            f23184b.m491j(downloadMovie);
        }
    }

    /* renamed from: c */
    public final boolean m8203c(String str) {
        String account;
        C8008g<DownloadMovie> m482s = f23184b.m482s();
        AbstractC8010i m469a = DownloadMovieDao.Properties.MovieId.m469a(str);
        AbstractC8010i[] abstractC8010iArr = new AbstractC8010i[1];
        C7987g c7987g = DownloadMovieDao.Properties.Username;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        String str2 = "";
        if (m15538h != null && (account = m15538h.getAccount()) != null) {
            str2 = account;
        }
        abstractC8010iArr[0] = c7987g.m469a(str2);
        return m482s.m417k(m469a, abstractC8010iArr).m418j() != null;
    }

    /* renamed from: d */
    public final List<DownloadMovie> m8202d() {
        String account;
        C8008g<DownloadMovie> m482s = f23184b.m482s();
        C7987g c7987g = DownloadMovieDao.Properties.Username;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        String str = "";
        if (m15538h != null && (account = m15538h.getAccount()) != null) {
            str = account;
        }
        List<DownloadMovie> m419i = m482s.m417k(c7987g.m469a(str), new AbstractC8010i[0]).m419i();
        C7603l.m1981d(m419i, "qb.where(DownloadMovieDao.Properties.Username.eq(PlayerApplication.appContext.userInfo?.account ?: \"\"))\n                .list()");
        return m419i;
    }
}
