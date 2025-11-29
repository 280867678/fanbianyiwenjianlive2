package androidx.room.a2;

import androidx.annotation.NonNull;

/* compiled from: Migration.java */
/* loaded from: classes.dex */
public abstract class c {
    public final int endVersion;
    public final int startVersion;

    public c(int i, int i2) {
        this.startVersion = i;
        this.endVersion = i2;
    }

    public abstract void migrate(@NonNull b.k.a.c cVar);
}
