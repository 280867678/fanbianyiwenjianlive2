package com.p302bw.jus.bean.gen;

import com.limit.cache.bean.DownloadMovie;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC8188a;
import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7983c;
import p468j.p469a.p470a.p471h.EnumC7991d;
import p468j.p469a.p470a.p472i.C7992a;

/* renamed from: com.bw.jus.bean.gen.b */
/* loaded from: classes.dex */
public class C4047b extends C7983c {

    /* renamed from: c */
    private final C7992a f15158c;

    /* renamed from: d */
    private final DownloadMovieDao f15159d;

    public C4047b(AbstractC8188a abstractC8188a, EnumC7991d enumC7991d, Map<Class<? extends AbstractC7981a<?, ?>>, C7992a> map) {
        super(abstractC8188a);
        C7992a clone = map.get(DownloadMovieDao.class).clone();
        this.f15158c = clone;
        clone.m455c(enumC7991d);
        DownloadMovieDao downloadMovieDao = new DownloadMovieDao(clone, this);
        this.f15159d = downloadMovieDao;
        m476a(DownloadMovie.class, downloadMovieDao);
    }

    /* renamed from: b */
    public DownloadMovieDao m13818b() {
        return this.f15159d;
    }
}
