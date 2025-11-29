package e.j.a.a.p0;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.amazonaws.services.s3.model.InstructionFileId;

/* compiled from: StreamKey.java */
/* loaded from: classes.dex */
public final class d implements Comparable<d> {

    /* renamed from: b  reason: collision with root package name */
    public final int f9813b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9814c;

    /* renamed from: d  reason: collision with root package name */
    public final int f9815d;

    public d(int i2, int i3, int i4) {
        this.f9813b = i2;
        this.f9814c = i3;
        this.f9815d = i4;
    }

    /* renamed from: a */
    public int compareTo(@NonNull d dVar) {
        int i2 = this.f9813b - dVar.f9813b;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.f9814c - dVar.f9814c;
        return i3 == 0 ? this.f9815d - dVar.f9815d : i3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9813b == dVar.f9813b && this.f9814c == dVar.f9814c && this.f9815d == dVar.f9815d;
    }

    public int hashCode() {
        return (((this.f9813b * 31) + this.f9814c) * 31) + this.f9815d;
    }

    public String toString() {
        return this.f9813b + InstructionFileId.DOT + this.f9814c + InstructionFileId.DOT + this.f9815d;
    }
}
