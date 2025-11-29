package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.i */
/* loaded from: classes.dex */
public class SystemIdInfo {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a */
    public final String f9563a;
    @ColumnInfo(name = "system_id")

    /* renamed from: b */
    public final int f9564b;

    public SystemIdInfo(@NonNull String str, int i) {
        this.f9563a = str;
        this.f9564b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemIdInfo)) {
            return false;
        }
        SystemIdInfo iVar = (SystemIdInfo) obj;
        if (this.f9564b != iVar.f9564b) {
            return false;
        }
        return this.f9563a.equals(iVar.f9563a);
    }

    public int hashCode() {
        return (this.f9563a.hashCode() * 31) + this.f9564b;
    }
}
