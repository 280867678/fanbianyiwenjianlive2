package androidx.work;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class WorkInfo {
    @NonNull

    /* renamed from: a */
    private UUID f9421a;
    @NonNull

    /* renamed from: b */
    private State f9422b;
    @NonNull

    /* renamed from: c */
    private Data f9423c;
    @NonNull

    /* renamed from: d */
    private Set<String> f9424d;
    @NonNull

    /* renamed from: e */
    private Data f9425e;

    /* renamed from: f */
    private int f9426f;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkInfo(@NonNull UUID uuid, @NonNull State state, @NonNull Data dVar, @NonNull List<String> list, @NonNull Data dVar2, int i) {
        this.f9421a = uuid;
        this.f9422b = state;
        this.f9423c = dVar;
        this.f9424d = new HashSet(list);
        this.f9425e = dVar2;
        this.f9426f = i;
    }

    @NonNull
    /* renamed from: a */
    public UUID m34983a() {
        return this.f9421a;
    }

    @NonNull
    /* renamed from: b */
    public State m34982b() {
        return this.f9422b;
    }

    @NonNull
    /* renamed from: c */
    public Data m34981c() {
        return this.f9423c;
    }

    @NonNull
    /* renamed from: d */
    public Set<String> m34980d() {
        return this.f9424d;
    }

    @NonNull
    /* renamed from: e */
    public Data m34979e() {
        return this.f9425e;
    }

    @IntRange(from = 0)
    /* renamed from: f */
    public int m34978f() {
        return this.f9426f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f9426f == workInfo.f9426f && this.f9421a.equals(workInfo.f9421a) && this.f9422b == workInfo.f9422b && this.f9423c.equals(workInfo.f9423c) && this.f9424d.equals(workInfo.f9424d)) {
            return this.f9425e.equals(workInfo.f9425e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f9421a.hashCode() * 31) + this.f9422b.hashCode()) * 31) + this.f9423c.hashCode()) * 31) + this.f9424d.hashCode()) * 31) + this.f9425e.hashCode()) * 31) + this.f9426f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f9421a + "', mState=" + this.f9422b + ", mOutputData=" + this.f9423c + ", mTags=" + this.f9424d + ", mProgress=" + this.f9425e + '}';
    }

    /* loaded from: classes.dex */
    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }
}
