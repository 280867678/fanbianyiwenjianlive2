package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import com.lzy.okgo.model.Progress;

/* compiled from: WorkTag.java */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = r.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"})}, primaryKeys = {Progress.TAG, "work_spec_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class u {
    @NonNull
    @ColumnInfo(name = Progress.TAG)

    /* renamed from: a  reason: collision with root package name */
    public final String f2337a;
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: b  reason: collision with root package name */
    public final String f2338b;

    public u(@NonNull String str, @NonNull String str2) {
        this.f2337a = str;
        this.f2338b = str2;
    }
}
