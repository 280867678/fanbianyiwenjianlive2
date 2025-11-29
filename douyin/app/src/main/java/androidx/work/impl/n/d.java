package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.lzy.okgo.cache.CacheEntity;

/* compiled from: Preference.java */
@Entity
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = CacheEntity.KEY)

    /* renamed from: a  reason: collision with root package name */
    public String f2277a;
    @Nullable
    @ColumnInfo(name = "long_value")

    /* renamed from: b  reason: collision with root package name */
    public Long f2278b;

    public d(@NonNull String str, boolean z) {
        this(str, z ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f2277a.equals(dVar.f2277a)) {
            return false;
        }
        Long l = this.f2278b;
        Long l2 = dVar.f2278b;
        return l != null ? l.equals(l2) : l2 == null;
    }

    public int hashCode() {
        int hashCode = this.f2277a.hashCode() * 31;
        Long l = this.f2278b;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    public d(@NonNull String str, long j) {
        this.f2277a = str;
        this.f2278b = Long.valueOf(j);
    }
}
