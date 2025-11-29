package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

/* compiled from: Dependency.java */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"prerequisite_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"}), @Index({"prerequisite_id"})}, primaryKeys = {"work_spec_id", "prerequisite_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.a */
/* loaded from: classes.dex */
public class C1313a {
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a */
    public final String f9548a;
    @NonNull
    @ColumnInfo(name = "prerequisite_id")

    /* renamed from: b */
    public final String f9549b;

    public C1313a(@NonNull String str, @NonNull String str2) {
        this.f9548a = str;
        this.f9549b = str2;
    }
}
