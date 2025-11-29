package androidx.room;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.RoomDatabase;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.room.a */
/* loaded from: classes.dex */
public class DatabaseConfiguration {
    @NonNull

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.AbstractC0783c f8129a;
    @NonNull

    /* renamed from: b */
    public final Context f8130b;
    @Nullable

    /* renamed from: c */
    public final String f8131c;
    @NonNull

    /* renamed from: d */
    public final RoomDatabase.C1060c f8132d;
    @Nullable

    /* renamed from: e */
    public final List<RoomDatabase.AbstractC1059b> f8133e;

    /* renamed from: f */
    public final boolean f8134f;

    /* renamed from: g */
    public final RoomDatabase.JournalMode f8135g;
    @NonNull

    /* renamed from: h */
    public final Executor f8136h;
    @NonNull

    /* renamed from: i */
    public final Executor f8137i;

    /* renamed from: j */
    public final boolean f8138j;

    /* renamed from: k */
    public final boolean f8139k;

    /* renamed from: l */
    public final boolean f8140l;
    @Nullable

    /* renamed from: m */
    public final String f8141m;
    @Nullable

    /* renamed from: n */
    public final File f8142n;

    /* renamed from: o */
    private final Set<Integer> f8143o;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public DatabaseConfiguration(@NonNull Context context, @Nullable String str, @NonNull SupportSQLiteOpenHelper.AbstractC0783c cVar, @NonNull RoomDatabase.C1060c cVar2, @Nullable List<RoomDatabase.AbstractC1059b> list, boolean z, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, boolean z2, @Nullable Set<Integer> set) {
        this(context, str, cVar, cVar2, list, z, journalMode, executor, executor, false, z2, false, set, null, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public DatabaseConfiguration(@NonNull Context context, @Nullable String str, @NonNull SupportSQLiteOpenHelper.AbstractC0783c cVar, @NonNull RoomDatabase.C1060c cVar2, @Nullable List<RoomDatabase.AbstractC1059b> list, boolean z, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z2, boolean z3, boolean z4, @Nullable Set<Integer> set) {
        this(context, str, cVar, cVar2, list, z, journalMode, executor, executor2, z2, z3, z4, set, null, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NonNull Context context, @Nullable String str, @NonNull SupportSQLiteOpenHelper.AbstractC0783c cVar, @NonNull RoomDatabase.C1060c cVar2, @Nullable List<RoomDatabase.AbstractC1059b> list, boolean z, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z2, boolean z3, boolean z4, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file) {
        this.f8129a = cVar;
        this.f8130b = context;
        this.f8131c = str;
        this.f8132d = cVar2;
        this.f8133e = list;
        this.f8134f = z;
        this.f8135g = journalMode;
        this.f8136h = executor;
        this.f8137i = executor2;
        this.f8138j = z2;
        this.f8139k = z3;
        this.f8140l = z4;
        this.f8143o = set;
        this.f8141m = str2;
        this.f8142n = file;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m35976a(int i) {
        return m35975a(i, i + 1);
    }

    /* renamed from: a */
    public boolean m35975a(int i, int i2) {
        Set<Integer> set;
        return (!(i > i2) || !this.f8140l) && this.f8139k && ((set = this.f8143o) == null || !set.contains(Integer.valueOf(i)));
    }
}
