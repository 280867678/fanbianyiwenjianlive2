package com;

import java.util.Comparator;

/* compiled from: ۢۖۢۢۢۖۖۢۢۖۢۖۖۢۖۢۢۢۢۖۖۢۢۖۖۢۢۖۢۢ */
/* renamed from: com.od */
/* loaded from: classes6.dex */
public class C8596od implements Comparator<String> {
    @Override // java.util.Comparator
    public int compare(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        int min = Math.min(str3.length(), str4.length());
        int i = 4;
        while (true) {
            if (i < min) {
                char charAt = str3.charAt(i);
                char charAt2 = str4.charAt(i);
                if (charAt == charAt2) {
                    i++;
                } else if (charAt < charAt2) {
                    return -1;
                }
            } else {
                int length = str3.length();
                int length2 = str4.length();
                if (length == length2) {
                    return 0;
                }
                if (length < length2) {
                    return -1;
                }
            }
        }
        return 1;
    }
}
