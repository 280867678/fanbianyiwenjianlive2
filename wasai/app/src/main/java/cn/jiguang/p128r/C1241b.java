package cn.jiguang.p128r;

import android.annotation.TargetApi;
import android.os.ParcelUuid;

@TargetApi(19)
/* renamed from: cn.jiguang.r.b */
/* loaded from: classes.dex */
public class C1241b {
    /* renamed from: a */
    public static String m19042a(Object[] objArr) {
        int length;
        if (objArr == null || objArr.length - 1 == -1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        int i = 0;
        while (true) {
            sb.append(String.valueOf(objArr[i]));
            if (i == length) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            i++;
        }
    }

    /* renamed from: a */
    public static String[] m19043a(ParcelUuid[] parcelUuidArr) {
        if (parcelUuidArr == null || parcelUuidArr.length == 0) {
            return null;
        }
        int length = parcelUuidArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = parcelUuidArr[i].toString();
        }
        return strArr;
    }
}
