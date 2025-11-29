package e.j.a.a.r0.j0.k;

import java.util.Collections;
import java.util.List;

/* compiled from: AdaptationSet.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f10052a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10053b;

    /* renamed from: c  reason: collision with root package name */
    public final List<i> f10054c;

    /* renamed from: d  reason: collision with root package name */
    public final List<d> f10055d;

    /* renamed from: e  reason: collision with root package name */
    public final List<d> f10056e;

    public a(int i2, int i3, List<i> list, List<d> list2, List<d> list3) {
        List<d> list4;
        List<d> list5;
        this.f10052a = i2;
        this.f10053b = i3;
        this.f10054c = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f10055d = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.f10056e = list5;
    }
}
