package p013c.p017b.p018a.p019a.p056p;

import com.google.android.exoplayer2.util.SlidingPercentile;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.p.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1008d implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C1008d f6939a = new C1008d();

    private /* synthetic */ C1008d() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = Float.compare(((SlidingPercentile.Sample) obj).f19553c, ((SlidingPercentile.Sample) obj2).f19553c);
        return compare;
    }
}
