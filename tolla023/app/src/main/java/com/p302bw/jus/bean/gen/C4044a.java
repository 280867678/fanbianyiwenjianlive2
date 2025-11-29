package com.p302bw.jus.bean.gen;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.database.AbstractC8188a;
import org.greenrobot.greendao.database.AbstractC8189b;
import org.greenrobot.greendao.database.C8193f;
import p468j.p469a.p470a.AbstractC7982b;
import p468j.p469a.p470a.p471h.EnumC7991d;

/* renamed from: com.bw.jus.bean.gen.a */
/* loaded from: classes.dex */
public class C4044a extends AbstractC7982b {

    /* renamed from: com.bw.jus.bean.gen.a$a */
    /* loaded from: classes.dex */
    public static class C4045a extends AbstractC4046b {
        public C4045a(Context context, String str) {
            super(context, str);
        }

        @Override // org.greenrobot.greendao.database.AbstractC8189b
        /* renamed from: n */
        public void mo120n(AbstractC8188a abstractC8188a, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            C4044a.m13820c(abstractC8188a, true);
            mo122b(abstractC8188a);
        }
    }

    /* renamed from: com.bw.jus.bean.gen.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4046b extends AbstractC8189b {
        public AbstractC4046b(Context context, String str) {
            super(context, str, 1);
        }

        @Override // org.greenrobot.greendao.database.AbstractC8189b
        /* renamed from: b */
        public void mo122b(AbstractC8188a abstractC8188a) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            C4044a.m13821b(abstractC8188a, false);
        }
    }

    public C4044a(SQLiteDatabase sQLiteDatabase) {
        this(new C8193f(sQLiteDatabase));
    }

    public C4044a(AbstractC8188a abstractC8188a) {
        super(abstractC8188a, 1);
        m477a(DownloadMovieDao.class);
    }

    /* renamed from: b */
    public static void m13821b(AbstractC8188a abstractC8188a, boolean z) {
        DownloadMovieDao.m13822z(abstractC8188a, z);
    }

    /* renamed from: c */
    public static void m13820c(AbstractC8188a abstractC8188a, boolean z) {
        DownloadMovieDao.m13828A(abstractC8188a, z);
    }

    /* renamed from: d */
    public C4047b m13819d() {
        return new C4047b(this.f31208a, EnumC7991d.Session, this.f31210c);
    }
}
