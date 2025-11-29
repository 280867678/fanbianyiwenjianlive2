package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

/* compiled from: SystemIdInfo.java */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = r.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class i {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a  reason: collision with root package name */
    public final String f2287a;
    @ColumnInfo(name = "system_id")

    /* renamed from: b  reason: collision with root package name */
    public final int f2288b;

    public i(@NonNull String str, int i) {
        this.f2287a = str;
        this.f2288b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f2288b != iVar.f2288b) {
            return false;
        }
        return this.f2287a.equals(iVar.f2287a);
    }

    public int hashCode() {
        return (this.f2287a.hashCode() * 31) + this.f2288b;
    }
}
