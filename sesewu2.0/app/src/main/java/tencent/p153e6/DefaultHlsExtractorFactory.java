package tencent.p153e6;

import java.util.List;

/* renamed from: tencent.e6.g */
/* loaded from: classes.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* renamed from: b */
    public static final int[] f8270b = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: a */
    public static void m8935a(int i, List<Integer> list) {
        int[] iArr = f8270b;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (iArr[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && !list.contains(Integer.valueOf(i))) {
            list.add(Integer.valueOf(i));
        }
    }
}
