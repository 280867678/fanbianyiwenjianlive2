package com.p380uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p380uc.crashsdk.export.ICrashClient;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6426g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.uc.crashsdk.d */
/* loaded from: classes.dex */
public final class C6431d {

    /* renamed from: a */
    private static ICrashClient f25902a = null;

    /* renamed from: b */
    private static int f25903b = 3;

    /* renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f25904c;

    /* renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f25905d;

    /* renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f25906e;

    /* renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f25907f;

    /* renamed from: g */
    private static final Object f25908g = new Object();

    /* renamed from: a */
    public static File m4335a(File file) {
        ICrashClient iCrashClient = f25902a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th) {
                C6426g.m4484a(th);
            }
        }
        return file;
    }

    /* renamed from: a */
    public static String m4332a(String str, boolean z) {
        ICrashClient iCrashClient = f25902a;
        return iCrashClient != null ? iCrashClient.onGetCallbackInfo(str, z) : "";
    }

    /* renamed from: a */
    public static void m4336a(ICrashClient iCrashClient) {
        f25902a = iCrashClient;
    }

    /* renamed from: a */
    public static void m4334a(String str, int i, int i2) {
        ICrashClient iCrashClient = f25902a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i, i2);
        }
        if (f25907f != null) {
            synchronized (f25907f) {
                for (ValueCallback<Bundle> valueCallback : f25907f) {
                    Bundle bundle = new Bundle();
                    bundle.putString("processName", str);
                    bundle.putInt("key", i);
                    bundle.putInt("count", i2);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m4333a(String str, String str2, String str3) {
        if (C6426g.m4488a(str)) {
            C6420a.m4540a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean equals = C6432e.m4226h().equals(str2);
        if (f25902a != null) {
            File file = new File(str);
            try {
                if (equals) {
                    f25902a.onLogGenerated(file, str3);
                } else {
                    f25902a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th) {
                C6426g.m4484a(th);
            }
        }
        List<ValueCallback<Bundle>> list = f25904c;
        if (!equals) {
            list = f25905d;
        }
        if (list == null) {
            return;
        }
        synchronized (list) {
            for (ValueCallback<Bundle> valueCallback : list) {
                Bundle bundle = new Bundle();
                bundle.putString("filePathName", str);
                if (!equals) {
                    bundle.putString("processName", str2);
                }
                bundle.putString("logType", str3);
                valueCallback.onReceiveValue(bundle);
            }
        }
    }

    /* renamed from: a */
    public static void m4331a(boolean z) {
        ICrashClient iCrashClient = f25902a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z);
            } catch (Throwable th) {
                C6426g.m4484a(th);
            }
        }
        if (f25906e != null) {
            synchronized (f25906e) {
                for (ValueCallback<Bundle> valueCallback : f25906e) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isJava", z);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m4337a(ValueCallback<Bundle> valueCallback) {
        if (f25904c == null) {
            synchronized (f25908g) {
                if (f25904c == null) {
                    f25904c = new ArrayList();
                }
            }
        }
        synchronized (f25904c) {
            if (f25904c.size() >= f25903b) {
                return false;
            }
            f25904c.add(valueCallback);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m4330b(ValueCallback<Bundle> valueCallback) {
        if (f25905d == null) {
            synchronized (f25908g) {
                if (f25905d == null) {
                    f25905d = new ArrayList();
                }
            }
        }
        synchronized (f25905d) {
            if (f25905d.size() >= f25903b) {
                return false;
            }
            f25905d.add(valueCallback);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m4329c(ValueCallback<Bundle> valueCallback) {
        if (f25906e == null) {
            synchronized (f25908g) {
                if (f25906e == null) {
                    f25906e = new ArrayList();
                }
            }
        }
        synchronized (f25906e) {
            if (f25906e.size() >= f25903b) {
                return false;
            }
            f25906e.add(valueCallback);
            return true;
        }
    }

    /* renamed from: d */
    public static boolean m4328d(ValueCallback<Bundle> valueCallback) {
        if (f25907f == null) {
            synchronized (f25908g) {
                if (f25907f == null) {
                    f25907f = new ArrayList();
                }
            }
        }
        synchronized (f25907f) {
            if (f25907f.size() >= f25903b) {
                return false;
            }
            f25907f.add(valueCallback);
            return true;
        }
    }
}
