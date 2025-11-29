package com.p385uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p385uc.crashsdk.export.ICrashClient;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6768g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.uc.crashsdk.d */
/* loaded from: classes.dex */
public final class C6773d {

    /* renamed from: a */
    private static ICrashClient f26660a = null;

    /* renamed from: b */
    private static int f26661b = 3;

    /* renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f26662c;

    /* renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f26663d;

    /* renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f26664e;

    /* renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f26665f;

    /* renamed from: g */
    private static final Object f26666g = new Object();

    /* renamed from: a */
    public static File m4464a(File file) {
        ICrashClient iCrashClient = f26660a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
        }
        return file;
    }

    /* renamed from: a */
    public static String m4461a(String str, boolean z) {
        ICrashClient iCrashClient = f26660a;
        return iCrashClient != null ? iCrashClient.onGetCallbackInfo(str, z) : "";
    }

    /* renamed from: a */
    public static void m4465a(ICrashClient iCrashClient) {
        f26660a = iCrashClient;
    }

    /* renamed from: a */
    public static void m4463a(String str, int i, int i2) {
        ICrashClient iCrashClient = f26660a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i, i2);
        }
        if (f26665f != null) {
            synchronized (f26665f) {
                for (ValueCallback<Bundle> valueCallback : f26665f) {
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
    public static void m4462a(String str, String str2, String str3) {
        if (C6768g.m4617a(str)) {
            C6762a.m4669a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean equals = C6774e.m4355h().equals(str2);
        if (f26660a != null) {
            File file = new File(str);
            try {
                if (equals) {
                    f26660a.onLogGenerated(file, str3);
                } else {
                    f26660a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
        }
        List<ValueCallback<Bundle>> list = f26662c;
        if (!equals) {
            list = f26663d;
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
    public static void m4460a(boolean z) {
        ICrashClient iCrashClient = f26660a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z);
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
        }
        if (f26664e != null) {
            synchronized (f26664e) {
                for (ValueCallback<Bundle> valueCallback : f26664e) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isJava", z);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m4466a(ValueCallback<Bundle> valueCallback) {
        if (f26662c == null) {
            synchronized (f26666g) {
                if (f26662c == null) {
                    f26662c = new ArrayList();
                }
            }
        }
        synchronized (f26662c) {
            if (f26662c.size() >= f26661b) {
                return false;
            }
            f26662c.add(valueCallback);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m4459b(ValueCallback<Bundle> valueCallback) {
        if (f26663d == null) {
            synchronized (f26666g) {
                if (f26663d == null) {
                    f26663d = new ArrayList();
                }
            }
        }
        synchronized (f26663d) {
            if (f26663d.size() >= f26661b) {
                return false;
            }
            f26663d.add(valueCallback);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m4458c(ValueCallback<Bundle> valueCallback) {
        if (f26664e == null) {
            synchronized (f26666g) {
                if (f26664e == null) {
                    f26664e = new ArrayList();
                }
            }
        }
        synchronized (f26664e) {
            if (f26664e.size() >= f26661b) {
                return false;
            }
            f26664e.add(valueCallback);
            return true;
        }
    }

    /* renamed from: d */
    public static boolean m4457d(ValueCallback<Bundle> valueCallback) {
        if (f26665f == null) {
            synchronized (f26666g) {
                if (f26665f == null) {
                    f26665f = new ArrayList();
                }
            }
        }
        synchronized (f26665f) {
            if (f26665f.size() >= f26661b) {
                return false;
            }
            f26665f.add(valueCallback);
            return true;
        }
    }
}
