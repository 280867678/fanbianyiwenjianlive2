package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.qrcode.detector.FinderPattern;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import com.google.zxing.qrcode.detector.FinderPatternInfo;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class MultiFinderPatternFinder extends FinderPatternFinder {

    /* renamed from: a */
    public static final FinderPatternInfo[] f28294a = new FinderPatternInfo[0];

    /* loaded from: classes2.dex */
    private static final class ModuleSizeComparator implements Comparator<FinderPattern>, Serializable {
        /* renamed from: a */
        public int compare(FinderPattern finderPattern, FinderPattern finderPattern2) {
            double b = finderPattern2.m15055b() - finderPattern.m15055b();
            if (b < 0.0d) {
                return -1;
            }
            return b > 0.0d ? 1 : 0;
        }
    }
}
