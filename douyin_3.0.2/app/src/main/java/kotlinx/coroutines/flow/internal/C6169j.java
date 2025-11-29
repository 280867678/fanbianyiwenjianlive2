package kotlinx.coroutines.flow.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.PublishedApi;

/* compiled from: FlowExceptions.common.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\b¨\u0006\u0003"}, m3936d2 = {"checkIndexOverflow", "", FirebaseAnalytics.C4012b.f22911Y, "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.flow.internal.j */
/* loaded from: classes2.dex */
public final class C6169j {
    @PublishedApi
    /* renamed from: a */
    public static final int m2699a(int i) {
        if (i >= 0) {
            return i;
        }
        throw new ArithmeticException("Index overflow has happened");
    }
}
