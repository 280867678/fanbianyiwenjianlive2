package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class TbsLog {
    public static final int TBSLOG_CODE_SDK_BASE = 1000;
    public static final int TBSLOG_CODE_SDK_CONFLICT_X5CORE = 993;
    public static final int TBSLOG_CODE_SDK_INIT = 999;
    public static final int TBSLOG_CODE_SDK_INVOKE_ERROR = 997;
    public static final int TBSLOG_CODE_SDK_LOAD_ERROR = 998;
    public static final int TBSLOG_CODE_SDK_NO_SHARE_X5CORE = 994;
    public static final int TBSLOG_CODE_SDK_SELF_MODE = 996;
    public static final int TBSLOG_CODE_SDK_THIRD_MODE = 995;
    public static final int TBSLOG_CODE_SDK_UNAVAIL_X5CORE = 992;
    public static final String X5LOGTAG = "x5logtag";

    /* renamed from: a */
    public static boolean f33745a = false;

    /* renamed from: b */
    public static boolean f33746b = true;

    /* renamed from: c */
    public static TbsLogClient f33747c;
    public static List<String> sTbsLogList = new LinkedList();
    public static int sLogMaxCount = 10;

    public static void addLog(int i, String str, Object... objArr) {
        synchronized (sTbsLogList) {
            try {
                if (sTbsLogList.size() > sLogMaxCount) {
                    int size = sTbsLogList.size() - sLogMaxCount;
                    while (true) {
                        size--;
                        if (size <= 0 || sTbsLogList.size() <= 0) {
                            break;
                        }
                        sTbsLogList.remove(0);
                    }
                }
                String str2 = null;
                if (str != null) {
                    try {
                        str2 = String.format(str, objArr);
                    } catch (Exception unused) {
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                sTbsLogList.add(String.format("[%d][%d][%c][%d]%s", Long.valueOf(System.currentTimeMillis()), 1, '0', Integer.valueOf(i), str2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void app_extra(String str, Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            String[] strArr = {TbsConfig.APP_DEMO, TbsConfig.APP_QB, TbsConfig.APP_WX, TbsConfig.APP_QQ, TbsConfig.APP_DEMO_TEST, TbsConfig.APP_QZONE};
            String[] strArr2 = {"DEMO", "QB", "WX", "QQ", "TEST", "QZ"};
            int i = 0;
            while (true) {
                if (i >= strArr.length) {
                    break;
                } else if (applicationContext.getPackageName().contains(strArr[i])) {
                    m7612i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:" + strArr2[i] + "!");
                    break;
                } else {
                    i++;
                }
            }
            if (i == strArr.length) {
                m7612i(str, "app_extra pid:" + Process.myPid() + "; APP_TAG:OTHER!");
            }
        } catch (Throwable th) {
            m7608w(str, "app_extra exception:" + Log.getStackTraceString(th));
        }
    }

    /* renamed from: d */
    public static void m7616d(String str, String str2) {
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null) {
            tbsLogClient.m7605d(str, "TBS:" + str2);
        }
    }

    /* renamed from: d */
    public static void m7615d(String str, String str2, boolean z) {
        m7616d(str, str2);
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null && f33745a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: e */
    public static void m7614e(String str, String str2) {
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null) {
            tbsLogClient.m7604e(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f33747c;
            tbsLogClient2.writeLog("(E)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: e */
    public static void m7613e(String str, String str2, boolean z) {
        m7614e(str, str2);
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null && f33745a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static String getTbsLogFilePath() {
        File file = TbsLogClient.f33749c;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: i */
    public static void m7612i(String str, String str2) {
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null) {
            tbsLogClient.m7603i(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f33747c;
            tbsLogClient2.writeLog("(I)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: i */
    public static void m7611i(String str, String str2, boolean z) {
        m7612i(str, str2);
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null && f33745a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static synchronized void initIfNeed(Context context) {
        synchronized (TbsLog.class) {
            if (f33747c == null) {
                setTbsLogClient(new TbsLogClient(context));
            }
        }
    }

    public static void setLogView(TextView textView) {
        TbsLogClient tbsLogClient;
        if (textView != null && (tbsLogClient = f33747c) != null) {
            tbsLogClient.setLogView(textView);
        }
    }

    public static boolean setTbsLogClient(TbsLogClient tbsLogClient) {
        if (tbsLogClient == null) {
            return false;
        }
        f33747c = tbsLogClient;
        TbsLogClient tbsLogClient2 = f33747c;
        TbsLogClient.setWriteLogJIT(f33746b);
        return true;
    }

    public static void setWriteLogJIT(boolean z) {
        f33746b = z;
        if (f33747c != null) {
            TbsLogClient.setWriteLogJIT(z);
        }
    }

    /* renamed from: v */
    public static void m7610v(String str, String str2) {
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null) {
            tbsLogClient.m7602v(str, "TBS:" + str2);
        }
    }

    /* renamed from: v */
    public static void m7609v(String str, String str2, boolean z) {
        m7610v(str, str2);
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null && f33745a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    /* renamed from: w */
    public static void m7608w(String str, String str2) {
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null) {
            tbsLogClient.m7601w(str, "TBS:" + str2);
            TbsLogClient tbsLogClient2 = f33747c;
            tbsLogClient2.writeLog("(W)-" + str + "-TBS:" + str2);
        }
    }

    /* renamed from: w */
    public static void m7607w(String str, String str2, boolean z) {
        m7608w(str, str2);
        TbsLogClient tbsLogClient = f33747c;
        if (tbsLogClient != null && f33745a && z) {
            tbsLogClient.showLog(str + ": " + str2);
        }
    }

    public static synchronized void writeLogToDisk() {
        synchronized (TbsLog.class) {
            if (f33747c != null) {
                f33747c.writeLogToDisk();
            }
        }
    }
}
