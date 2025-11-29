package androidx.work.impl.p064b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"prerequisite_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"}), @Index({"prerequisite_id"})}, primaryKeys = {"work_spec_id", "prerequisite_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.a */
/* loaded from: classes.dex */
public class Dependency {
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a */
    public final String f8152a;
    @NonNull
    @ColumnInfo(name = "prerequisite_id")

    /* renamed from: b */
    public final String f8153b;

    public Dependency(@NonNull String str, @NonNull String str2) {
        this.f8152a = str;
        this.f8153b = str2;
    }
}
