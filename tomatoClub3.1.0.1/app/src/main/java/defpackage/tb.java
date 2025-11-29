package defpackage;

import android.support.annotation.Nullable;

/* compiled from: SeekPoint.java */
/* renamed from: tb  reason: default package */
/* loaded from: classes.dex */
public final class tb {
    public static final tb c = new tb(0, 0);
    public final long a;
    public final long b;

    public tb(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tb.class != obj.getClass()) {
            return false;
        }
        tb tbVar = (tb) obj;
        return this.a == tbVar.a && this.b == tbVar.b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }
}
