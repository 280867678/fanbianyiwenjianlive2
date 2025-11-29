package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

/* compiled from: WorkName.java */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = r.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"})}, primaryKeys = {"name", "work_spec_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class l {
    @NonNull
    @ColumnInfo(name = "name")

    /* renamed from: a  reason: collision with root package name */
    public final String f2294a;
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: b  reason: collision with root package name */
    public final String f2295b;

    public l(@NonNull String str, @NonNull String str2) {
        this.f2294a = str;
        this.f2295b = str2;
    }
}
