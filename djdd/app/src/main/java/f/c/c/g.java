package f.c.c;

import e.a.a.c.b;
import f.c.d.i;

/* compiled from: MtopFinishEvent.java */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: a  reason: collision with root package name */
    public i f11488a;

    /* renamed from: b  reason: collision with root package name */
    public String f11489b;

    public g(i iVar) {
        this.f11488a = iVar;
    }

    public i a() {
        return this.f11488a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("MtopFinishEvent [seqNo=");
        sb.append(this.f11489b);
        sb.append(", mtopResponse");
        sb.append(this.f11488a);
        sb.append("]");
        return sb.toString();
    }
}
