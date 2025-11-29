package tencent.p211g1;

import android.annotation.SuppressLint;
import android.content.Context;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import tencent.p211g1.RoomDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.g1.b */
/* loaded from: classes.dex */
public class DatabaseConfiguration {

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.AbstractC2814c f9503a;

    /* renamed from: b */
    public final Context f9504b;

    /* renamed from: c */
    public final String f9505c;

    /* renamed from: d */
    public final RoomDatabase.C2082d f9506d;

    /* renamed from: e */
    public final List<Object> f9507e = Collections.emptyList();

    /* renamed from: f */
    public final RoomDatabase.EnumC2081c f9508f;

    /* renamed from: g */
    public final Executor f9509g;

    /* renamed from: h */
    public final Executor f9510h;

    /* renamed from: i */
    public final boolean f9511i;

    /* renamed from: j */
    public final boolean f9512j;

    /* renamed from: k */
    public final Callable<InputStream> f9513k;

    @SuppressLint({"LambdaLast"})
    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.AbstractC2814c cVar, RoomDatabase.C2082d dVar, List list, boolean z, RoomDatabase.EnumC2081c cVar2, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set set, String str2, File file, Callable callable, List list2) {
        this.f9503a = cVar;
        this.f9504b = context;
        this.f9505c = str;
        this.f9506d = dVar;
        this.f9508f = cVar2;
        this.f9509g = executor;
        this.f9510h = executor2;
        this.f9511i = z3;
        this.f9512j = z4;
        this.f9513k = callable;
    }

    /* renamed from: a */
    public boolean m8518a(int i, int i2) {
        return (!(i > i2) || !this.f9512j) && this.f9511i;
    }
}
