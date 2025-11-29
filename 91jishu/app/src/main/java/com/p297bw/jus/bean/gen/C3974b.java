package com.p297bw.jus.bean.gen;

import com.limit.cache.bean.DownloadMovie;
import java.util.Map;
import org.greenrobot.greendao.database.AbstractC7812a;
import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.C7617c;
import p462j.p463a.p464a.p465h.EnumC7625d;
import p462j.p463a.p464a.p466i.C7626a;

/* renamed from: com.bw.jus.bean.gen.b */
/* loaded from: classes.dex */
public class C3974b extends C7617c {

    /* renamed from: c */
    private final C7626a f14985c;

    /* renamed from: d */
    private final DownloadMovieDao f14986d;

    public C3974b(AbstractC7812a abstractC7812a, EnumC7625d enumC7625d, Map<Class<? extends AbstractC7615a<?, ?>>, C7626a> map) {
        super(abstractC7812a);
        C7626a clone = map.get(DownloadMovieDao.class).clone();
        this.f14985c = clone;
        clone.m423c(enumC7625d);
        DownloadMovieDao downloadMovieDao = new DownloadMovieDao(clone, this);
        this.f14986d = downloadMovieDao;
        m444a(DownloadMovie.class, downloadMovieDao);
    }

    /* renamed from: b */
    public DownloadMovieDao m12907b() {
        return this.f14986d;
    }
}
