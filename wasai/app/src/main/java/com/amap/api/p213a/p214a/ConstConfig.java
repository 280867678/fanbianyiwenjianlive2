package com.amap.api.p213a.p214a;

import com.amap.api.p213a.p214a.SDKInfo;
import com.tencent.imsdk.TIMImageElem;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.amap.api.a.a.gu */
/* loaded from: classes.dex */
public class ConstConfig {

    /* renamed from: a */
    static String f9979a = "CUlNBL0VDQi9QS0NTMVBhZGRpbmc";

    /* renamed from: b */
    public static String f9980b = "9aj&#k81";

    /* renamed from: c */
    public static String f9981c = "IaHR0cDovL2xvZ3MuYW1hcC5jb20vd3MvbG9nL3VwbG9hZD9wcm9kdWN0PSVzJnR5cGU9JXMmcGxhdGZvcm09JXMmY2hhbm5lbD0lcyZzaWduPSVz";

    /* renamed from: d */
    static byte[] f9982d = null;

    /* renamed from: e */
    private static String f9983e = "ADgAIwBbAA8AagAIAHIAEwCFAD8AxABDAQcAIQEoADgBYAA8AZwAnwI7APADKwAHAzIADAM+AA9LWVc1a2NtOXBaQzV2Y3k1VFpYSjJhV05sVFdGdVlXZGxjZ1FaMlYwVTJWeWRtbGpaUUljR2h2Ym1VVWFYQm9iMjVsYzNWaWFXNW1id01ZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsVVpXeGxjR2h2Ym5ra1UzUjFZZ1FZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOGtVM1IxWWdHVkZKQlRsTkJRMVJKVDA1ZloyVjBSR1YyYVdObFNXUT1FWTI5dExtRnVaSEp2YVdRdWFXNTBaWEp1WVd3dWRHVnNaWEJvYjI1NUxrbFVaV3hsY0dodmJua0lZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOEVJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSndhMmNpT2lJbGN5SXNJbTF2WkdWc0lqb2lKWE1pTENKaGNIQnVZVzFsSWpvaUpYTWlMQ0poY0hCMlpYSnphVzl1SWpvaUpYTWlMQ0p6ZVhOMlpYSnphVzl1SWpvaUpYTWlMQUdJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSnRZV01pT2lJbGN5SXNJblJwWkNJNklpVnpJaXdpZFcxcFpIUWlPaUlsY3lJc0ltMWhiblZtWVdOMGRYSmxJam9pSlhNaUxDSmtaWFpwWTJVaU9pSWxjeUlzSW5OcGJTSTZJaVZ6SWl3aWNHdG5Jam9pSlhNaUxDSnRiMlJsYkNJNklpVnpJaXdpWVhCd2RtVnljMmx2YmlJNklpVnpJaXdpWVhCd2JtRnRaU0k2SWlWeklnPUlZV2xrUFFNZkhObGNtbGhiRDBRWVc1a2NtOXBaRjlwWkE=";

    /* renamed from: a */
    public static byte[] m14851a(int i) {
        if (f9982d == null) {
            f9982d = Encrypt.m14971b(f9983e);
        }
        byte[] bArr = new byte[4];
        System.arraycopy(f9982d, i * 4, bArr, 0, 4);
        int i2 = ((bArr[0] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) * 256) + (bArr[1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        int i3 = ((bArr[2] & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) * 256) + (bArr[3] & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(f9982d, i2, bArr2, 0, i3);
        return bArr2;
    }

    /* renamed from: a */
    public static SDKInfo m14852a() {
        try {
            return new SDKInfo.C2108a("aiu", "1.0.0", "aiu").m14898a(new String[0]).m14901a();
        } catch (AMapCoreException e) {
            e.printStackTrace();
            return null;
        }
    }
}
