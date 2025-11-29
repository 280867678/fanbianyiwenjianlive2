package com.duoduo.util;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStreamReader;

/* compiled from: SystemUtil.java */
/* loaded from: classes.dex */
public class m0 {
    public static final String TAG = "SystemUtil";

    public static boolean a() {
        return a(m3969("댹鲾").intern());
    }

    /* renamed from: ًًًًٌٍَُُِِِّّْْٜٟٛ٘ٔٙٙٚٗٝٝٙ٘ٗٙٛٔٓ٘ٛٙٚٞٛ  reason: not valid java name and contains not printable characters */
    private static String m3969(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45898));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40139));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7267));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍَََُُِِّْْٕٕٜٕٜٟٖٕٟٜٝٛٛٙٞٙٔٙٚٙٞٞٛٚ  reason: not valid java name and contains not printable characters */
    private static int m3970(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1116456838;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a(String str) {
        String[] strArr;
        for (String str2 : new String[]{m3969("덥鲸ᰁﾖ댤鳤").intern(), m3969("덥鲸ᰚﾌ댾鲮ᰎ\uffd0댨鲢ᰍ\uffd0").intern(), m3969("덥鲸ᰚﾌ댾鲮ᰎ\uffd0댲鲩ᰊﾑ덥").intern(), m3969("덥鲯ᰂﾋ댫鳤ᰏﾐ댩鲪ᰏ\uffd0댲鲩ᰊﾑ덥").intern(), m3969("덥鲯ᰂﾋ댫鳤ᰏﾐ댩鲪ᰏ\uffd0댨鲢ᰍ\uffd0").intern(), m3969("덥鲸ᰚﾌ댾鲮ᰎ\uffd0댹鲯\u1c4cﾇ댨鲢ᰍ\uffd0").intern(), m3969("덥鲸ᰚﾌ댾鲮ᰎ\uffd0댨鲢ᰍ\uffd0댬鲪ᰊﾓ댹鲪ᰅﾚ덥").intern(), m3969("덥鲯ᰂﾋ댫鳤ᰏﾐ댩鲪ᰏ\uffd0").intern()}) {
            if (new File(str2 + str).exists()) {
                return true;
            }
        }
        return false;
    }

    public static BufferedReader a(String str, boolean z) {
        return a(new String[]{str}, z);
    }

    public static BufferedReader a(String[] strArr, boolean z) {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e2;
        Process exec;
        DataOutputStream dataOutputStream = null;
        try {
            try {
                try {
                    exec = Runtime.getRuntime().exec(z ? m3969("댹鲾").intern() : m3969("댹鲣").intern());
                    dataOutputStream = new DataOutputStream(exec.getOutputStream());
                } catch (Exception unused) {
                }
                try {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
                    } catch (Exception e3) {
                        e2 = e3;
                        bufferedReader = null;
                    }
                    try {
                        for (String str : strArr) {
                            dataOutputStream.writeBytes(str + m3969("덀").intern());
                            dataOutputStream.flush();
                        }
                        dataOutputStream.writeBytes(m3969("댯鲳ᰊﾋ덀").intern());
                        dataOutputStream.flush();
                        exec.waitFor();
                        dataOutputStream.close();
                    } catch (Exception e4) {
                        e2 = e4;
                        dataOutputStream = dataOutputStream;
                        Log.e(m3969("댙鲲ᰐﾋ댯鲦ᰶﾋ댣鲧").intern(), m3969("댙鲣ᰆﾓ댦鲙ᰌﾐ댾鳨ᰐﾗ댏鲳ᰆﾜ댿鲿ᰆￗ덣鳫ᰅﾖ댤鲢ᰐﾗ댯鲯᱃ﾈ댣鲿ᰋ\uffdf댯鲹ᰑﾐ댸").intern(), e2);
                        if (dataOutputStream != null) {
                            dataOutputStream.close();
                        }
                        return bufferedReader;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e5) {
            e2 = e5;
            bufferedReader = null;
        }
        return bufferedReader;
    }
}
