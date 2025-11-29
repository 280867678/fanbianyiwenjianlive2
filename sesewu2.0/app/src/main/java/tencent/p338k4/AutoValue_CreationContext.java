package tencent.p338k4;

import android.content.Context;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p617t4.Clock;

/* renamed from: tencent.k4.c */
/* loaded from: classes.dex */
public final class AutoValue_CreationContext extends CreationContext {

    /* renamed from: a */
    public final Context f12386a;

    /* renamed from: b */
    public final Clock f12387b;

    /* renamed from: c */
    public final Clock f12388c;

    /* renamed from: d */
    public final String f12389d;

    public AutoValue_CreationContext(Context context, Clock aVar, Clock aVar2, String str) {
        Objects.requireNonNull(context, "Null applicationContext");
        this.f12386a = context;
        Objects.requireNonNull(aVar, "Null wallClock");
        this.f12387b = aVar;
        Objects.requireNonNull(aVar2, "Null monotonicClock");
        this.f12388c = aVar2;
        Objects.requireNonNull(str, "Null backendName");
        this.f12389d = str;
    }

    @Override // tencent.p338k4.CreationContext
    /* renamed from: a */
    public Context mo7500a() {
        return this.f12386a;
    }

    @Override // tencent.p338k4.CreationContext
    /* renamed from: b */
    public String mo7499b() {
        return this.f12389d;
    }

    @Override // tencent.p338k4.CreationContext
    /* renamed from: c */
    public Clock mo7498c() {
        return this.f12388c;
    }

    @Override // tencent.p338k4.CreationContext
    /* renamed from: d */
    public Clock mo7497d() {
        return this.f12387b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreationContext)) {
            return false;
        }
        CreationContext hVar = (CreationContext) obj;
        return this.f12386a.equals(hVar.mo7500a()) && this.f12387b.equals(hVar.mo7497d()) && this.f12388c.equals(hVar.mo7498c()) && this.f12389d.equals(hVar.mo7499b());
    }

    public int hashCode() {
        return ((((((this.f12386a.hashCode() ^ 1000003) * 1000003) ^ this.f12387b.hashCode()) * 1000003) ^ this.f12388c.hashCode()) * 1000003) ^ this.f12389d.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("CreationContext{applicationContext=");
        T.append(this.f12386a);
        T.append(", wallClock=");
        T.append(this.f12387b);
        T.append(", monotonicClock=");
        T.append(this.f12388c);
        T.append(", backendName=");
        return outline.m3653M(T, this.f12389d, "}");
    }
}
