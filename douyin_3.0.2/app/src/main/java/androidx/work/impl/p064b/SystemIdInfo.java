package androidx.work.impl.p064b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.d */
/* loaded from: classes.dex */
public class SystemIdInfo {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a */
    public final String f8157a;
    @ColumnInfo(name = "system_id")

    /* renamed from: b */
    public final int f8158b;

    public SystemIdInfo(@NonNull String str, int i) {
        this.f8157a = str;
        this.f8158b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SystemIdInfo dVar = (SystemIdInfo) obj;
        if (this.f8158b != dVar.f8158b) {
            return false;
        }
        return this.f8157a.equals(dVar.f8157a);
    }

    public int hashCode() {
        return (this.f8157a.hashCode() * 31) + this.f8158b;
    }
}
