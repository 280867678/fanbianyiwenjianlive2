package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"})}, primaryKeys = {"name", "work_spec_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.l */
/* loaded from: classes.dex */
public class WorkName {
    @NonNull
    @ColumnInfo(name = "name")

    /* renamed from: a */
    public final String f9570a;
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: b */
    public final String f9571b;

    public WorkName(@NonNull String str, @NonNull String str2) {
        this.f9570a = str;
        this.f9571b = str2;
    }
}
