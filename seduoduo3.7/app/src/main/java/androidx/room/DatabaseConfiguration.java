package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.RoomDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class DatabaseConfiguration {
    @NonNull

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.Factory f5541a;
    @NonNull

    /* renamed from: b */
    public final Context f5542b;
    @Nullable

    /* renamed from: c */
    public final String f5543c;
    @NonNull

    /* renamed from: d */
    public final RoomDatabase.MigrationContainer f5544d;
    @Nullable

    /* renamed from: e */
    public final List<RoomDatabase.Callback> f5545e;
    @Nullable

    /* renamed from: f */
    public final RoomDatabase.PrepackagedDatabaseCallback f5546f;
    @NonNull

    /* renamed from: g */
    public final List<Object> f5547g;

    /* renamed from: h */
    public final boolean f5548h;

    /* renamed from: i */
    public final RoomDatabase.JournalMode f5549i;
    @NonNull

    /* renamed from: j */
    public final Executor f5550j;
    @NonNull

    /* renamed from: k */
    public final Executor f5551k;

    /* renamed from: l */
    public final boolean f5552l;

    /* renamed from: m */
    public final boolean f5553m;

    /* renamed from: n */
    public final boolean f5554n;

    /* renamed from: o */
    public final Set<Integer> f5555o;
    @Nullable

    /* renamed from: p */
    public final String f5556p;
    @Nullable

    /* renamed from: q */
    public final File f5557q;
    @Nullable

    /* renamed from: r */
    public final Callable<InputStream> f5558r;

    @SuppressLint({"LambdaLast"})
    public DatabaseConfiguration(@NonNull Context context, @Nullable String str, @NonNull SupportSQLiteOpenHelper.Factory factory, @NonNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<RoomDatabase.Callback> list, boolean z, @NonNull RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z2, boolean z3, boolean z4, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @Nullable List<Object> list2) {
        this.f5541a = factory;
        this.f5542b = context;
        this.f5543c = str;
        this.f5544d = migrationContainer;
        this.f5545e = list;
        this.f5548h = z;
        this.f5549i = journalMode;
        this.f5550j = executor;
        this.f5551k = executor2;
        this.f5552l = z2;
        this.f5553m = z3;
        this.f5554n = z4;
        this.f5555o = set;
        this.f5556p = str2;
        this.f5557q = file;
        this.f5558r = callable;
        this.f5546f = prepackagedDatabaseCallback;
        this.f5547g = list2 == null ? Collections.emptyList() : list2;
    }

    /* renamed from: a */
    public boolean m36932a(int i, int i2) {
        Set<Integer> set;
        return (!(i > i2) || !this.f5554n) && this.f5553m && ((set = this.f5555o) == null || !set.contains(Integer.valueOf(i)));
    }
}
