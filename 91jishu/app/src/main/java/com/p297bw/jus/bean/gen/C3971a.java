package com.p297bw.jus.bean.gen;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.database.AbstractC7812a;
import org.greenrobot.greendao.database.AbstractC7813b;
import org.greenrobot.greendao.database.C7817f;
import p462j.p463a.p464a.AbstractC7616b;
import p462j.p463a.p464a.p465h.EnumC7625d;

/* renamed from: com.bw.jus.bean.gen.a */
/* loaded from: classes.dex */
public class C3971a extends AbstractC7616b {

    /* renamed from: com.bw.jus.bean.gen.a$a */
    /* loaded from: classes.dex */
    public static class C3972a extends AbstractC3973b {
        public C3972a(Context context, String str) {
            super(context, str);
        }

        @Override // org.greenrobot.greendao.database.AbstractC7813b
        /* renamed from: l */
        public void mo120l(AbstractC7812a abstractC7812a, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            C3971a.m12909c(abstractC7812a, true);
            mo122b(abstractC7812a);
        }
    }

    /* renamed from: com.bw.jus.bean.gen.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3973b extends AbstractC7813b {
        public AbstractC3973b(Context context, String str) {
            super(context, str, 1);
        }

        @Override // org.greenrobot.greendao.database.AbstractC7813b
        /* renamed from: b */
        public void mo122b(AbstractC7812a abstractC7812a) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            C3971a.m12910b(abstractC7812a, false);
        }
    }

    public C3971a(SQLiteDatabase sQLiteDatabase) {
        this(new C7817f(sQLiteDatabase));
    }

    public C3971a(AbstractC7812a abstractC7812a) {
        super(abstractC7812a, 1);
        m445a(DownloadMovieDao.class);
    }

    /* renamed from: b */
    public static void m12910b(AbstractC7812a abstractC7812a, boolean z) {
        DownloadMovieDao.m12911z(abstractC7812a, z);
    }

    /* renamed from: c */
    public static void m12909c(AbstractC7812a abstractC7812a, boolean z) {
        DownloadMovieDao.m12917A(abstractC7812a, z);
    }

    /* renamed from: d */
    public C3974b m12908d() {
        return new C3974b(this.f30336a, EnumC7625d.Session, this.f30338c);
    }
}
