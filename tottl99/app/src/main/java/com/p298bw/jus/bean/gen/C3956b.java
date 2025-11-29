package com.p298bw.jus.bean.gen;

import com.limit.cache.bean.DownloadMovie;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7784a;
import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7590c;
import p465j.p466a.p467a.p468h.EnumC7598d;
import p465j.p466a.p467a.p469i.C7599a;

/* renamed from: com.bw.jus.bean.gen.b */
/* loaded from: classes.dex */
public class C3956b extends C7590c {

    /* renamed from: c */
    private final C7599a f14979c;

    /* renamed from: d */
    private final DownloadMovieDao f14980d;

    public C3956b(AbstractC7784a abstractC7784a, EnumC7598d enumC7598d, Map<Class<? extends AbstractC7588a<?, ?>>, C7599a> map) {
        super(abstractC7784a);
        C7599a clone = map.get(DownloadMovieDao.class).clone();
        this.f14979c = clone;
        clone.mo26175c(enumC7598d);
        DownloadMovieDao downloadMovieDao = new DownloadMovieDao(clone, this);
        this.f14980d = downloadMovieDao;
        mo26153a(DownloadMovie.class, downloadMovieDao);
    }

    /* renamed from: b */
    public DownloadMovieDao mo13760b() {
        return this.f14980d;
    }
}
