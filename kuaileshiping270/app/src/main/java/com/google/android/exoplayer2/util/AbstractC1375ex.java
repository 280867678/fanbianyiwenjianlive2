package com.google.android.exoplayer2.util;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.Comparable;

/* renamed from: com.google.android.exoplayer2.util.ex */
/* loaded from: classes5.dex */
public interface AbstractC1375ex<T extends Comparable<? super T>> {

    /* renamed from: com.google.android.exoplayer2.util.ex$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public static <T extends Comparable<? super T>> boolean OooO00o(AbstractC1375ex<T> exVar, T t) {
            C1907tw.OooO0o0(t, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return t.compareTo(exVar.getStart()) >= 0 && t.compareTo(exVar.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean OooO0O0(AbstractC1375ex<T> exVar) {
            return exVar.getStart().compareTo(exVar.getEndInclusive()) > 0;
        }
    }

    T getEndInclusive();

    T getStart();
}
