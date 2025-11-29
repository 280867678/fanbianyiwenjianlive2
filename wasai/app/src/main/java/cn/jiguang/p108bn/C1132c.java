package cn.jiguang.p108bn;

import android.util.SparseArray;
import cn.jiguang.p097bc.C1037c;

/* renamed from: cn.jiguang.bn.c */
/* loaded from: classes.dex */
public class C1132c {

    /* renamed from: a */
    private static final SparseArray<String> f5960a = new SparseArray<>();

    static {
        f5960a.put(0, "OK");
        f5960a.put(-1001, "Exceed buffer size. Please contact support.");
        f5960a.put(-1000, "Connection failed. Please check your connection and retry later!");
        f5960a.put(-998, "Sending failed or timeout. Please Retry later!");
        f5960a.put(-997, "Receiving failed or timeout. Please Retry later!");
        f5960a.put(-996, "Connection is closed. Please Retry later!");
        f5960a.put(-994, "Response timeout. Please Retry later!");
        f5960a.put(-993, "Invalid socket. Please Retry later!");
        f5960a.put(11, "Failed to register!");
        f5960a.put(1005, "Your appKey and android package name are not matched. Please double check them according to Application you created on Portal.");
        f5960a.put(1006, "You android package name is not exist, Please register your pacakge name in Portal.");
        f5960a.put(1007, "Invalid Imei, Register again.");
        f5960a.put(1008, "Invalid appKey, Please get your Appkey from JIGUANG web console!");
        f5960a.put(1009, "Your appKey is related to a non-Android App.Please use your Android App's appKey, or add an Android app for this appKey.");
        f5960a.put(10000, "Receiver data parse error");
        f5960a.put(102, "102 - Incorrect password");
        f5960a.put(108, "108 - Incorrect uid");
        f5960a.put(1012, "Server reject this connection, will clear cache and restart connect.");
    }

    /* renamed from: a */
    public static String m19810a(int i) {
        if (f5960a.get(i) != null) {
            return f5960a.get(i);
        }
        C1037c.m20344c("StatusCode", "Unknown error code - " + i);
        return null;
    }
}
