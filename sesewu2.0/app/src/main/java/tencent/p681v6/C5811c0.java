package tencent.p681v6;

import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import tencent.p060b9.Predicate;

/* compiled from: lambda */
/* renamed from: tencent.v6.c0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C5811c0 implements Predicate {

    /* renamed from: a */
    public static final /* synthetic */ C5811c0 f22339a = new C5811c0();

    @Override // tencent.p060b9.Predicate
    public final boolean apply(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }
}
