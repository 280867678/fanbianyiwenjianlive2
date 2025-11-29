package p067e.p170j.p171a.p172a.p194p0;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.amazonaws.services.p010s3.model.InstructionFileId;

/* renamed from: e.j.a.a.p0.d */
/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey> {

    /* renamed from: b */
    public final int f14844b;

    /* renamed from: c */
    public final int f14845c;

    /* renamed from: d */
    public final int f14846d;

    public StreamKey(int i, int i2, int i3) {
        this.f14844b = i;
        this.f14845c = i2;
        this.f14846d = i3;
    }

    /* renamed from: a */
    public int compareTo(@NonNull StreamKey dVar) {
        int i = this.f14844b - dVar.f14844b;
        if (i != 0) {
            return i;
        }
        int i2 = this.f14845c - dVar.f14845c;
        return i2 == 0 ? this.f14846d - dVar.f14846d : i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey dVar = (StreamKey) obj;
        return this.f14844b == dVar.f14844b && this.f14845c == dVar.f14845c && this.f14846d == dVar.f14846d;
    }

    public int hashCode() {
        return (((this.f14844b * 31) + this.f14845c) * 31) + this.f14846d;
    }

    public String toString() {
        return this.f14844b + InstructionFileId.DOT + this.f14845c + InstructionFileId.DOT + this.f14846d;
    }
}
