package com.amap.api.trace;

import android.content.Context;
import com.amap.api.p213a.p214a.C2044en;
import com.amap.api.p213a.p214a.InstanceFactory;
import com.amap.api.p213a.p214a.TraceManager;
import java.util.List;

/* loaded from: classes.dex */
public class LBSTraceClient {
    public static final String LOCATE_TIMEOUT_ERROR = "定位超时";
    public static final String MIN_GRASP_POINT_ERROR = "轨迹点太少或距离太近,轨迹纠偏失败";
    public static final String TRACE_SUCCESS = "纠偏成功";
    public static final int TYPE_AMAP = 1;
    public static final int TYPE_BAIDU = 3;
    public static final int TYPE_GPS = 2;

    /* renamed from: a */
    private static LBSTraceBase f12329a;

    /* renamed from: b */
    private static volatile LBSTraceClient f12330b;

    public LBSTraceClient(Context context) {
        m12655a(context);
    }

    private LBSTraceClient() {
    }

    public static LBSTraceClient getInstance(Context context) {
        if (f12330b == null) {
            synchronized (LBSTraceClient.class) {
                if (f12330b == null) {
                    m12655a(context);
                    f12330b = new LBSTraceClient();
                }
            }
        }
        return f12330b;
    }

    /* renamed from: a */
    private static void m12655a(Context context) {
        if (context != null) {
            try {
                f12329a = (LBSTraceBase) InstanceFactory.m14702a(context.getApplicationContext(), C2044en.m15376e(), "com.amap.api.wrapper.LBSTraceClientWrapper", TraceManager.class, new Class[]{Context.class}, new Object[]{context.getApplicationContext()});
            } catch (Throwable unused) {
                f12329a = new TraceManager(context.getApplicationContext());
            }
        }
    }

    public void queryProcessedTrace(int i, List<TraceLocation> list, int i2, TraceListener traceListener) {
        LBSTraceBase lBSTraceBase = f12329a;
        if (lBSTraceBase != null) {
            lBSTraceBase.queryProcessedTrace(i, list, i2, traceListener);
        }
    }

    public void startTrace(TraceStatusListener traceStatusListener) {
        LBSTraceBase lBSTraceBase = f12329a;
        if (lBSTraceBase != null) {
            lBSTraceBase.startTrace(traceStatusListener);
        }
    }

    public void stopTrace() {
        LBSTraceBase lBSTraceBase = f12329a;
        if (lBSTraceBase != null) {
            lBSTraceBase.stopTrace();
        }
    }

    public void destroy() {
        LBSTraceBase lBSTraceBase = f12329a;
        if (lBSTraceBase != null) {
            lBSTraceBase.destroy();
            m12656a();
        }
    }

    /* renamed from: a */
    private static void m12656a() {
        f12329a = null;
        f12330b = null;
    }
}
