package androidx.room.p057a;

import androidx.annotation.NonNull;
import androidx.p046h.p047a.SupportSQLiteDatabase;

/* renamed from: androidx.room.a.a */
/* loaded from: classes.dex */
public abstract class Migration {
    public final int endVersion;
    public final int startVersion;

    public abstract void migrate(@NonNull SupportSQLiteDatabase cVar);

    public Migration(int i, int i2) {
        this.startVersion = i;
        this.endVersion = i2;
    }
}
