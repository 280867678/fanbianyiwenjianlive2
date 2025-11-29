package androidx.room;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SupportSQLiteOpenHelper;
import androidx.room.RoomDatabase;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.room.a */
/* loaded from: classes.dex */
public class DatabaseConfiguration {
    @NonNull

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.AbstractC0648c f6824a;
    @NonNull

    /* renamed from: b */
    public final Context f6825b;
    @Nullable

    /* renamed from: c */
    public final String f6826c;
    @NonNull

    /* renamed from: d */
    public final RoomDatabase.C0916c f6827d;
    @Nullable

    /* renamed from: e */
    public final List<RoomDatabase.AbstractC0915b> f6828e;

    /* renamed from: f */
    public final boolean f6829f;

    /* renamed from: g */
    public final RoomDatabase.JournalMode f6830g;
    @NonNull

    /* renamed from: h */
    public final Executor f6831h;

    /* renamed from: i */
    public final boolean f6832i;

    /* renamed from: j */
    private final Set<Integer> f6833j;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public DatabaseConfiguration(@NonNull Context context, @Nullable String str, @NonNull SupportSQLiteOpenHelper.AbstractC0648c cVar, @NonNull RoomDatabase.C0916c cVar2, @Nullable List<RoomDatabase.AbstractC0915b> list, boolean z, RoomDatabase.JournalMode journalMode, @NonNull Executor executor, boolean z2, @Nullable Set<Integer> set) {
        this.f6824a = cVar;
        this.f6825b = context;
        this.f6826c = str;
        this.f6827d = cVar2;
        this.f6828e = list;
        this.f6829f = z;
        this.f6830g = journalMode;
        this.f6831h = executor;
        this.f6832i = z2;
        this.f6833j = set;
    }

    /* renamed from: a */
    public boolean m31937a(int i) {
        Set<Integer> set;
        return this.f6832i && ((set = this.f6833j) == null || !set.contains(Integer.valueOf(i)));
    }
}
