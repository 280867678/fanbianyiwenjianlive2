package com.p298bw.jus.bean.gen;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.database.AbstractC7784a;
import org.greenrobot.greendao.database.AbstractC7785b;
import org.greenrobot.greendao.database.C7789f;
import p465j.p466a.p467a.AbstractC7589b;
import p465j.p466a.p467a.p468h.EnumC7598d;

/* renamed from: com.bw.jus.bean.gen.a */
/* loaded from: classes.dex */
public class C3953a extends AbstractC7589b {

    /* renamed from: com.bw.jus.bean.gen.a$a */
    /* loaded from: classes.dex */
    public static class C3954a extends AbstractC3955b {
        public C3954a(Context context, String str) {
            super(context, str);
        }

        @Override // org.greenrobot.greendao.database.AbstractC7785b
        /* renamed from: l */
        public void mo13758l(AbstractC7784a abstractC7784a, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            C3953a.m17500c(abstractC7784a, true);
            mo13759b(abstractC7784a);
        }
    }

    /* renamed from: com.bw.jus.bean.gen.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3955b extends AbstractC7785b {
        public AbstractC3955b(Context context, String str) {
            super(context, str, 1);
        }

        @Override // org.greenrobot.greendao.database.AbstractC7785b
        /* renamed from: b */
        public void mo13759b(AbstractC7784a abstractC7784a) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            C3953a.m17499b(abstractC7784a, false);
        }
    }

    public C3953a(SQLiteDatabase sQLiteDatabase) {
        this(new C7789f(sQLiteDatabase));
    }

    public C3953a(AbstractC7784a abstractC7784a) {
        super(abstractC7784a, 1);
        mo26152a(DownloadMovieDao.class);
    }

    /* renamed from: b */
    public static void m17499b(AbstractC7784a abstractC7784a, boolean z) {
        DownloadMovieDao.m17488z(abstractC7784a, z);
    }

    /* renamed from: c */
    public static void m17500c(AbstractC7784a abstractC7784a, boolean z) {
        DownloadMovieDao.m17487A(abstractC7784a, z);
    }

    /* renamed from: d */
    public C3956b mo13757d() {
        return new C3956b(this.f27487a, EnumC7598d.Session, this.f27489c);
    }
}
