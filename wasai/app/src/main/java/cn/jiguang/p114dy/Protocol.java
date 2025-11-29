package cn.jiguang.p114dy;

import cn.jiguang.p097bc.C1037c;

/* renamed from: cn.jiguang.dy.Protocol */
/* loaded from: classes.dex */
public class Protocol {
    private static final String TAG = "Protocol";
    public static final String soName = "jcore278";

    static {
        try {
            System.loadLibrary("jcore278");
        } catch (Throwable th) {
            C1037c.m20335i("PushProtocol", "System.loadLibrary::jcore278" + th);
        }
    }

    public native int getVersion(int i);
}
