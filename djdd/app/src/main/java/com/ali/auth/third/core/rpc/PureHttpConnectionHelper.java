package com.ali.auth.third.core.rpc;

import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.IOUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class PureHttpConnectionHelper extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f976a = "PureHttpConnectionHelper";

    public static String get(String str) {
        HttpURLConnection httpURLConnection;
        OutputStreamWriter outputStreamWriter;
        Throwable th;
        SDKLogger.d(f976a, m124("䎄ቇ\u31be\uffdf䎖ቐㆦ\uffdf䏞ሂ").intern() + str);
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod(m124("䎤ቧ㆞").intern());
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStreamWriter = null;
            httpURLConnection = null;
        }
        try {
            outputStreamWriter.flush();
            if (httpURLConnection.getResponseCode() == 200) {
                return a.a(httpURLConnection.getInputStream()).toString(a.a(httpURLConnection.getContentType()));
            }
            throw new RuntimeException(m124("䎋ቖ\u31beﾏ䏃ቐㆯﾎ䎖ቇㆹﾋ䏃ቇㆲﾜ䎆ቒ\u31beﾖ䎌ቌ\u31e6\uffdf䎑ቇㆹﾏ䎌ቌㆹﾚ䏃ቁㆥﾛ䎆መ\u31ea").intern() + httpURLConnection.getResponseCode());
        } catch (Throwable th4) {
            th = th4;
            try {
                throw new RuntimeException(th);
            } finally {
                IOUtils.closeQuietly(outputStreamWriter);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* renamed from: ٌٌٌٌٍٍَََُِِِّّْْٜٟٖٖٟٟٚٚ٘ٚٗٚٔٓٔٙٛٞ٘ٙٛٛٗ  reason: not valid java name and contains not printable characters */
    private static String m124(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17379));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4642));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12746));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌُُُِِِّّّْٜٟٟٟٟٗٛٓٓٙٙٔٗ٘ٗٓٗٛٚٚٝ٘ٞٞٓٙ  reason: not valid java name and contains not printable characters */
    private static int m125(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 857547029;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
