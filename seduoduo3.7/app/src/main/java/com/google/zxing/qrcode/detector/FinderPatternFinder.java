package com.google.zxing.qrcode.detector;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class FinderPatternFinder {

    /* loaded from: classes2.dex */
    private static final class CenterComparator implements Comparator<FinderPattern>, Serializable {

        /* renamed from: a */
        public final float f28490a;

        /* renamed from: a */
        public int compare(FinderPattern finderPattern, FinderPattern finderPattern2) {
            if (finderPattern2.m15056a() != finderPattern.m15056a()) {
                return finderPattern2.m15056a() - finderPattern.m15056a();
            }
            float abs = Math.abs(finderPattern2.m15055b() - this.f28490a);
            float abs2 = Math.abs(finderPattern.m15055b() - this.f28490a);
            if (abs < abs2) {
                return 1;
            }
            return abs == abs2 ? 0 : -1;
        }
    }

    /* loaded from: classes2.dex */
    private static final class FurthestFromAverageComparator implements Comparator<FinderPattern>, Serializable {

        /* renamed from: a */
        public final float f28491a;

        /* renamed from: a */
        public int compare(FinderPattern finderPattern, FinderPattern finderPattern2) {
            float abs = Math.abs(finderPattern2.m15055b() - this.f28491a);
            float abs2 = Math.abs(finderPattern.m15055b() - this.f28491a);
            if (abs < abs2) {
                return -1;
            }
            return abs == abs2 ? 0 : 1;
        }
    }
}
