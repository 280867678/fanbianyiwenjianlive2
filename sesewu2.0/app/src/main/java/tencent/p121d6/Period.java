package tencent.p121d6;

import java.util.Collections;
import java.util.List;

/* renamed from: tencent.d6.f */
/* loaded from: classes.dex */
public class Period {

    /* renamed from: a */
    public final String f7352a;

    /* renamed from: b */
    public final long f7353b;

    /* renamed from: c */
    public final List<AdaptationSet> f7354c;

    /* renamed from: d */
    public final List<EventStream> f7355d;

    public Period(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this.f7352a = str;
        this.f7353b = j;
        this.f7354c = Collections.unmodifiableList(list);
        this.f7355d = Collections.unmodifiableList(list2);
    }

    public Period(String str, long j, List<AdaptationSet> list, List<EventStream> list2, Descriptor dVar) {
        this.f7352a = str;
        this.f7353b = j;
        this.f7354c = Collections.unmodifiableList(list);
        this.f7355d = Collections.unmodifiableList(list2);
    }
}
