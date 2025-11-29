package androidx.work.impl.p064b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import com.lzy.okgo.model.Progress;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@Index({"work_spec_id"})}, primaryKeys = {Progress.TAG, "work_spec_id"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.m */
/* loaded from: classes.dex */
public class WorkTag {
    @NonNull
    @ColumnInfo(name = Progress.TAG)

    /* renamed from: a */
    public final String f8225a;
    @NonNull
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: b */
    public final String f8226b;

    public WorkTag(@NonNull String str, @NonNull String str2) {
        this.f8225a = str;
        this.f8226b = str2;
    }
}
