package com.limit.cache.p337d;

import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.DownloadMovie;
import com.p298bw.jus.bean.gen.DownloadMovieDao;
import java.util.List;
import p423f.p437x.p439c.C7234l;
import p465j.p466a.p467a.C7594g;
import p465j.p466a.p467a.p470j.AbstractC7617i;
import p465j.p466a.p467a.p470j.C7615g;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.d.o */
/* loaded from: classes.dex */
public final class C5366o {

    /* renamed from: a */
    public static final C5366o f20750a = new C5366o();

    /* renamed from: b */
    private static DownloadMovieDao f20751b = C5367p.m23928a().mo20845b();

    private C5366o() {
    }

    /* renamed from: a */
    public final void mo20841a(String str) {
        String account;
        C7234l.m30617e(str, "movieId");
        C7615g<DownloadMovie> mo26150s = f20751b.mo26150s();
        AbstractC7617i mo26157a = DownloadMovieDao.Properties.MovieId.mo26157a(str);
        AbstractC7617i[] abstractC7617iArr = new AbstractC7617i[1];
        C7594g c7594g = DownloadMovieDao.Properties.Username;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        String str2 = "";
        if (mo12205h != null && (account = mo12205h.getAccount()) != null) {
            str2 = account;
        }
        abstractC7617iArr[0] = c7594g.mo26157a(str2);
        mo26150s.mo26235k(mo26157a, abstractC7617iArr).mo26232c().mo26226d();
    }

    /* renamed from: b */
    public final void mo20842b(String str, String str2, String str3, String str4, String str5, long j) {
        String account;
        C7234l.m30617e(str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(str5, "duration");
        C7615g<DownloadMovie> mo26150s = f20751b.mo26150s();
        AbstractC7617i mo26157a = DownloadMovieDao.Properties.MovieId.mo26157a(str);
        AbstractC7617i[] abstractC7617iArr = new AbstractC7617i[1];
        C7594g c7594g = DownloadMovieDao.Properties.Username;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        String str6 = "";
        if (mo12205h != null && (account = mo12205h.getAccount()) != null) {
            str6 = account;
        }
        abstractC7617iArr[0] = c7594g.mo26157a(str6);
        if (mo26150s.mo26235k(mo26157a, abstractC7617iArr).mo26234j() == null) {
            DownloadMovie downloadMovie = new DownloadMovie();
            downloadMovie.setMovieId(str);
            downloadMovie.setTitle(str3);
            downloadMovie.setCover(str4);
            downloadMovie.setUrl(str2);
            downloadMovie.setDuration(str5);
            downloadMovie.setUsername(ApplicationC5319b.f20658h.mo12205h().getAccount());
            downloadMovie.setDownloadId(j);
            f20751b.mo26144j(downloadMovie);
        }
    }

    /* renamed from: c */
    public final boolean mo20843c(String str) {
        String account;
        C7615g<DownloadMovie> mo26150s = f20751b.mo26150s();
        AbstractC7617i mo26157a = DownloadMovieDao.Properties.MovieId.mo26157a(str);
        AbstractC7617i[] abstractC7617iArr = new AbstractC7617i[1];
        C7594g c7594g = DownloadMovieDao.Properties.Username;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        String str2 = "";
        if (mo12205h != null && (account = mo12205h.getAccount()) != null) {
            str2 = account;
        }
        abstractC7617iArr[0] = c7594g.mo26157a(str2);
        return mo26150s.mo26235k(mo26157a, abstractC7617iArr).mo26234j() != null;
    }

    /* renamed from: d */
    public final List<DownloadMovie> mo20844d() {
        String account;
        C7615g<DownloadMovie> mo26150s = f20751b.mo26150s();
        C7594g c7594g = DownloadMovieDao.Properties.Username;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        String str = "";
        if (mo12205h != null && (account = mo12205h.getAccount()) != null) {
            str = account;
        }
        List<DownloadMovie> mo26233i = mo26150s.mo26235k(c7594g.mo26157a(str), new AbstractC7617i[0]).mo26233i();
        C7234l.m30616d(mo26233i, "qb.where(DownloadMovieDao.Properties.Username.eq(PlayerApplication.appContext.userInfo?.account ?: \"\"))\n                .list()");
        return mo26233i;
    }
}
