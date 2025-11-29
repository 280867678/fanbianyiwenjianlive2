package f.c.c;

import e.a.a.c.b;
import java.util.List;
import java.util.Map;

/* compiled from: MtopHeaderEvent.java */
/* loaded from: classes.dex */
public class h extends f {

    /* renamed from: a  reason: collision with root package name */
    private int f11490a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, List<String>> f11491b;

    /* renamed from: c  reason: collision with root package name */
    public String f11492c;

    public h(int i2, Map<String, List<String>> map) {
        this.f11490a = i2;
        this.f11491b = map;
    }

    public int a() {
        return this.f11490a;
    }

    public Map<String, List<String>> b() {
        return this.f11491b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("MtopHeaderEvent [seqNo=");
        sb.append(this.f11492c);
        sb.append(", code=");
        sb.append(this.f11490a);
        sb.append(", headers=");
        sb.append(this.f11491b);
        sb.append("]");
        return sb.toString();
    }
}
