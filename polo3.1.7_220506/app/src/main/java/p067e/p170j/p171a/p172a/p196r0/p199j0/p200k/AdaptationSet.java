package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import java.util.Collections;
import java.util.List;

/* renamed from: e.j.a.a.r0.j0.k.a */
/* loaded from: classes.dex */
public class AdaptationSet {

    /* renamed from: a */
    public final int f15190a;

    /* renamed from: b */
    public final int f15191b;

    /* renamed from: c */
    public final List<Representation> f15192c;

    /* renamed from: d */
    public final List<Descriptor> f15193d;

    /* renamed from: e */
    public final List<Descriptor> f15194e;

    public AdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        List<Descriptor> list4;
        List<Descriptor> list5;
        this.f15190a = i;
        this.f15191b = i2;
        this.f15192c = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f15193d = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.f15194e = list5;
    }
}
