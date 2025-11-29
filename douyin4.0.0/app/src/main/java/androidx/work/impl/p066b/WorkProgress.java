package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.work.Data;

@Entity(foreignKeys = {@ForeignKey(childColumns = {"work_spec_id"}, entity = WorkSpec.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.o */
/* loaded from: classes.dex */
public class WorkProgress {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "work_spec_id")

    /* renamed from: a */
    public final String f9575a;
    @NonNull
    @ColumnInfo(name = NotificationCompat.f4168al)

    /* renamed from: b */
    public final Data f9576b;

    public WorkProgress(@NonNull String str, @NonNull Data dVar) {
        this.f9575a = str;
        this.f9576b = dVar;
    }
}
