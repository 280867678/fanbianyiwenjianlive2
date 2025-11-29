package p013c.p017b.p018a.p019a.p056p;

import com.google.android.exoplayer2.util.SlidingPercentile;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.p.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1007c implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C1007c f6938a = new C1007c();

    private /* synthetic */ C1007c() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return SlidingPercentile.m25450a((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
    }
}
