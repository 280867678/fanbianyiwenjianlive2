package tencent.p121d6;

import java.util.Collections;
import java.util.List;

/* renamed from: tencent.d6.a */
/* loaded from: classes.dex */
public class AdaptationSet {

    /* renamed from: a */
    public final int f7314a;

    /* renamed from: b */
    public final int f7315b;

    /* renamed from: c */
    public final List<Representation> f7316c;

    /* renamed from: d */
    public final List<Descriptor> f7317d;

    /* renamed from: e */
    public final List<Descriptor> f7318e;

    /* renamed from: f */
    public final List<Descriptor> f7319f;

    public AdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        this.f7314a = i;
        this.f7315b = i2;
        this.f7316c = Collections.unmodifiableList(list);
        this.f7317d = Collections.unmodifiableList(list2);
        this.f7318e = Collections.unmodifiableList(list3);
        this.f7319f = Collections.unmodifiableList(list4);
    }
}
