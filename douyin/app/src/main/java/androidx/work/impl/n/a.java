package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

/* compiled from: Dependency.java */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = r.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"prerequisite_id"}, entity = r.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"}), @Index({"prerequisite_id"})}, primaryKeys = {"work_spec_id", "prerequisite_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a  reason: collision with root package name */
    public final String f2272a;
    @NonNull
    @ColumnInfo(name = "prerequisite_id")

    /* renamed from: b  reason: collision with root package name */
    public final String f2273b;

    public a(@NonNull String str, @NonNull String str2) {
        this.f2272a = str;
        this.f2273b = str2;
    }
}
