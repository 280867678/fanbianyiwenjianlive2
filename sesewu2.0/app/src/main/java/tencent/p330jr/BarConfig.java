package tencent.p330jr;

import java.util.Objects;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jr.b */
/* loaded from: classes.dex */
public final class BarConfig {

    /* renamed from: a */
    public boolean f12017a;

    /* renamed from: b */
    public BarBackground f12018b;

    /* renamed from: c */
    public boolean f12019c;

    /* renamed from: d */
    public BarBackground f12020d;

    public BarConfig() {
        BarBackground aVar = new BarBackground();
        aVar.m7692a();
        C5964j.m2156b(aVar, "BarBackground.newInstance()");
        this.f12018b = aVar;
        BarBackground aVar2 = new BarBackground();
        aVar2.m7692a();
        C5964j.m2156b(aVar2, "BarBackground.newInstance()");
        this.f12020d = aVar2;
    }

    /* renamed from: a */
    public final BarConfig m7691a() {
        this.f12017a = false;
        BarBackground aVar = this.f12018b;
        aVar.f12014a = 0;
        aVar.f12015b = -1;
        aVar.f12016c = -1;
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BarConfig)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        BarConfig bVar = (BarConfig) obj;
        return this.f12019c == bVar.f12019c && C5964j.m2157a(this.f12018b, bVar.f12018b) && C5964j.m2157a(this.f12020d, bVar.f12020d) && this.f12017a == bVar.f12017a;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f12019c), Boolean.valueOf(this.f12017a), this.f12018b, this.f12020d);
    }
}
