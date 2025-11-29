package com.google.zxing.oned.rss.expanded;

import com.amazonaws.services.p092s3.internal.Constants;
import com.google.zxing.oned.rss.C7137b;
import com.google.zxing.oned.rss.C7138c;
import java.util.Objects;

/* renamed from: com.google.zxing.oned.rss.expanded.b */
/* loaded from: classes4.dex */
final class C7142b {

    /* renamed from: a */
    private final C7137b f23523a;

    /* renamed from: b */
    private final C7137b f23524b;

    /* renamed from: c */
    private final C7138c f23525c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7142b(C7137b bVar, C7137b bVar2, C7138c cVar) {
        this.f23523a = bVar;
        this.f23524b = bVar2;
        this.f23525c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7137b m46460a() {
        return this.f23523a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7137b m46459b() {
        return this.f23524b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C7138c m46458c() {
        return this.f23525c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m46457d() {
        return this.f23524b == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f23523a);
        sb.append(" , ");
        sb.append(this.f23524b);
        sb.append(" : ");
        C7138c cVar = this.f23525c;
        sb.append(cVar == null ? Constants.f8361n : Integer.valueOf(cVar.m46475a()));
        sb.append(" ]");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7142b)) {
            return false;
        }
        C7142b bVar = (C7142b) obj;
        return Objects.equals(this.f23523a, bVar.f23523a) && Objects.equals(this.f23524b, bVar.f23524b) && Objects.equals(this.f23525c, bVar.f23525c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f23523a) ^ Objects.hashCode(this.f23524b)) ^ Objects.hashCode(this.f23525c);
    }
}
