package tencent.p774y6;

import java.util.Comparator;
import tencent.p774y6.SlidingPercentile;

/* compiled from: lambda */
/* renamed from: tencent.y6.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C6944e implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C6944e f26293a = new C6944e();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = SlidingPercentile.f26296h;
        return Float.compare(((SlidingPercentile.C6947b) obj).f26306c, ((SlidingPercentile.C6947b) obj2).f26306c);
    }
}
