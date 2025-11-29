package p013c.p017b.p018a.p019a.p035g.p037b;

import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.collect.ComparisonChain;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.g.b.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0905a implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C0905a f6793a = new C0905a();

    private /* synthetic */ C0905a() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int d;
        d = ComparisonChain.m18597e().mo18594a(r1.f16298b, r2.f16298b).mo18594a(r1.f16299c, r2.f16299c).mo18595a(((SlowMotionData.Segment) obj).f16300d, ((SlowMotionData.Segment) obj2).f16300d).mo18589d();
        return d;
    }
}
