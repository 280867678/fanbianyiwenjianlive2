package com.bytedance.sdk.openadsdk.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* compiled from: ProcessUtils.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private static String f3545a;

    public static String a(Context context) {
        String str = f3545a;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(m2532("筡說ગﾖ筶誠ગﾆ").intern())).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == myPid) {
                    if (s.a()) {
                        String intern = m2532("筐誻ઌﾜ筥誺ઐ").intern();
                        s.b(intern, m2532("筰誻ઌﾜ筥誺ઐﾱ筡誤આ\uffdf笽諩").intern() + runningAppProcessInfo.processName);
                    }
                    f3545a = runningAppProcessInfo.processName;
                    return f3545a;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f3545a = a();
        return f3545a;
    }

    /* renamed from: ًًٌٌٌٍَََِّّّْْٕٕٕٜٖٕٞٔٔٙٗٛٛٓٗٞٗٗٛٝٛٝٞٓٛ  reason: not valid java name and contains not printable characters */
    private static int m2531(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1351778142);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍِّْْٕٖٖٕٟٕٖٞٔٞٞٓٚٝٙٞٚٗٚٝٔٙٙٓٛٛٛٚ٘ٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2532(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31488));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35529));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2787));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static String a() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(m2532("笯誹ઑﾐ筣諦").intern() + Process.myPid() + m2532("笯說\u0a8eﾛ筬誠ઍﾚ").intern()), m2532("筩誺ઌￒ笸諱\u0ad6ￆ笭諸").intern()));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader.read();
                    if (read <= 0) {
                        break;
                    }
                    sb.append((char) read);
                }
                if (s.a()) {
                    s.b(m2532("筐誻ઌﾜ筥誺ઐ").intern(), m2532("筧説ગ\uffdf筰誻ઌﾜ筥誺ઐﾱ筡誤આ\uffdf笽諩").intern() + sb.toString());
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                return sb2;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
    }
}
