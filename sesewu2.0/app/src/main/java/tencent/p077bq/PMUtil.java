package tencent.p077bq;

import java.util.Comparator;

/* renamed from: tencent.bq.c */
/* loaded from: classes.dex */
public class PMUtil implements Comparator<String> {
    @Override // java.util.Comparator
    public int compare(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        if (str3.equals("com.qq.ssw")) {
            return -1;
        }
        if (str4.equals("com.qq.ssw")) {
            return 1;
        }
        if (str3.equals(str4)) {
            return 0;
        }
        return Integer.valueOf(str3.substring(10)).intValue() - Integer.valueOf(str3.substring(10)).intValue();
    }
}
