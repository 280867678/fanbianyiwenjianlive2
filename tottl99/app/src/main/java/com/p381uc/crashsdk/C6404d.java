package com.p381uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p381uc.crashsdk.export.ICrashClient;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6399g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.uc.crashsdk.d */
/* loaded from: classes.dex */
public final class C6404d {

    /* renamed from: a */
    private static ICrashClient f23745a = null;

    /* renamed from: b */
    private static int f23746b = 3;

    /* renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f23747c;

    /* renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f23748d;

    /* renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f23749e;

    /* renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f23750f;

    /* renamed from: g */
    private static final Object f23751g = new Object();

    /* renamed from: a */
    public static File m27767a(File file) {
        ICrashClient iCrashClient = f23745a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }
        return file;
    }

    /* renamed from: a */
    public static String m27768a(String str, boolean z) {
        ICrashClient iCrashClient = f23745a;
        return iCrashClient != null ? iCrashClient.onGetCallbackInfo(str, z) : "";
    }

    /* renamed from: a */
    public static void m27769a(ICrashClient iCrashClient) {
        f23745a = iCrashClient;
    }

    /* renamed from: a */
    public static void m27770a(String str, int i, int i2) {
        ICrashClient iCrashClient = f23745a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i, i2);
        }
        if (f23750f != null) {
            synchronized (f23750f) {
                for (ValueCallback<Bundle> valueCallback : f23750f) {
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
    public static void m27771a(String str, String str2, String str3) {
        if (C6399g.m27621a(str)) {
            C6393a.m27564a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean equals = C6405e.m27879h().equals(str2);
        if (f23745a != null) {
            File file = new File(str);
            try {
                if (equals) {
                    f23745a.onLogGenerated(file, str3);
                } else {
                    f23745a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }
        List<ValueCallback<Bundle>> list = f23747c;
        if (!equals) {
            list = f23748d;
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
    public static void m27772a(boolean z) {
        ICrashClient iCrashClient = f23745a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z);
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }
        if (f23749e != null) {
            synchronized (f23749e) {
                for (ValueCallback<Bundle> valueCallback : f23749e) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isJava", z);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m27773a(ValueCallback<Bundle> valueCallback) {
        if (f23747c == null) {
            synchronized (f23751g) {
                if (f23747c == null) {
                    f23747c = new ArrayList();
                }
            }
        }
        synchronized (f23747c) {
            if (f23747c.size() >= f23746b) {
                return false;
            }
            f23747c.add(valueCallback);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m27774b(ValueCallback<Bundle> valueCallback) {
        if (f23748d == null) {
            synchronized (f23751g) {
                if (f23748d == null) {
                    f23748d = new ArrayList();
                }
            }
        }
        synchronized (f23748d) {
            if (f23748d.size() >= f23746b) {
                return false;
            }
            f23748d.add(valueCallback);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m27775c(ValueCallback<Bundle> valueCallback) {
        if (f23749e == null) {
            synchronized (f23751g) {
                if (f23749e == null) {
                    f23749e = new ArrayList();
                }
            }
        }
        synchronized (f23749e) {
            if (f23749e.size() >= f23746b) {
                return false;
            }
            f23749e.add(valueCallback);
            return true;
        }
    }

    /* renamed from: d */
    public static boolean m27776d(ValueCallback<Bundle> valueCallback) {
        if (f23750f == null) {
            synchronized (f23751g) {
                if (f23750f == null) {
                    f23750f = new ArrayList();
                }
            }
        }
        synchronized (f23750f) {
            if (f23750f.size() >= f23746b) {
                return false;
            }
            f23750f.add(valueCallback);
            return true;
        }
    }
}
