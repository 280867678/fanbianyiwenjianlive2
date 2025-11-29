package com.google.zxing.datamatrix.detector;

import com.google.zxing.ResultPoint;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class Detector {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ResultPointsAndTransitions {

        /* renamed from: a */
        public final ResultPoint f28263a;

        /* renamed from: b */
        public final ResultPoint f28264b;

        /* renamed from: c */
        public final int f28265c;

        /* renamed from: a */
        public int m15091a() {
            return this.f28265c;
        }

        public String toString() {
            return this.f28263a + "/" + this.f28264b + '/' + this.f28265c;
        }
    }

    /* loaded from: classes2.dex */
    private static final class ResultPointsAndTransitionsComparator implements Comparator<ResultPointsAndTransitions>, Serializable {
        /* renamed from: a */
        public int compare(ResultPointsAndTransitions resultPointsAndTransitions, ResultPointsAndTransitions resultPointsAndTransitions2) {
            return resultPointsAndTransitions.m15091a() - resultPointsAndTransitions2.m15091a();
        }
    }
}
