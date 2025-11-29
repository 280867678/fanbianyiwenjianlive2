package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.lzy.okgo.cache.CacheEntity;

@Entity
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.d */
/* loaded from: classes.dex */
public class Preference {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = CacheEntity.KEY)

    /* renamed from: a */
    public String f9553a;
    @Nullable
    @ColumnInfo(name = "long_value")

    /* renamed from: b */
    public Long f9554b;

    public Preference(@NonNull String str, boolean z) {
        this(str, z ? 1L : 0L);
    }

    public Preference(@NonNull String str, long j) {
        this.f9553a = str;
        this.f9554b = Long.valueOf(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Preference)) {
            return false;
        }
        Preference dVar = (Preference) obj;
        if (!this.f9553a.equals(dVar.f9553a)) {
            return false;
        }
        Long l = this.f9554b;
        return l != null ? l.equals(dVar.f9554b) : dVar.f9554b == null;
    }

    public int hashCode() {
        int hashCode = this.f9553a.hashCode() * 31;
        Long l = this.f9554b;
        return hashCode + (l != null ? l.hashCode() : 0);
    }
}
