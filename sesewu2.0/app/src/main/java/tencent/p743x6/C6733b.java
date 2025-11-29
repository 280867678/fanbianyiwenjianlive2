package tencent.p743x6;

import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: tencent.x6.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C6733b implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C6733b f25223a = new C6733b();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        CacheSpan jVar = (CacheSpan) obj;
        CacheSpan jVar2 = (CacheSpan) obj2;
        long j = jVar.f25271f;
        long j2 = jVar2.f25271f;
        if (j - j2 == 0) {
            return jVar.compareTo(jVar2);
        }
        return j < j2 ? -1 : 1;
    }
}
