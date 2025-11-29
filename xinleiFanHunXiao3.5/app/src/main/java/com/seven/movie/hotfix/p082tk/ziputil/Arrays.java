package com.seven.movie.hotfix.p082tk.ziputil;

/* renamed from: com.seven.movie.hotfix.tk.ziputil.Arrays */
/* loaded from: classes12.dex */
public class Arrays {
    public static void checkOffsetAndCount(int i, int i2, int i3) {
        if ((i2 | i3) < 0 || i2 > i || i - i2 < i3) {
            throw new ArrayIndexOutOfBoundsException(i2);
        }
    }
}
