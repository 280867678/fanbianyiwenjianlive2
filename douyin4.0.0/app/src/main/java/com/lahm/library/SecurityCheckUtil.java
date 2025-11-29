package com.lahm.library;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Debug;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.HashSet;

/* renamed from: com.lahm.library.i */
/* loaded from: classes2.dex */
public class SecurityCheckUtil {

    /* renamed from: a */
    private static final String f26818a = "de.robv.android.xposed.XposedHelpers";

    /* renamed from: b */
    private static final String f26819b = "de.robv.android.xposed.XposedBridge";

    /* compiled from: SecurityCheckUtil.java */
    /* renamed from: com.lahm.library.i$a */
    /* loaded from: classes2.dex */
    private static class C4729a {

        /* renamed from: a */
        private static final SecurityCheckUtil f26820a = new SecurityCheckUtil();

        private C4729a() {
        }
    }

    private SecurityCheckUtil() {
    }

    /* renamed from: a */
    public static final SecurityCheckUtil m14535a() {
        return C4729a.f26820a;
    }

    /* renamed from: a */
    public String m14533a(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            StringBuilder sb = new StringBuilder();
            for (Signature signature : signatureArr) {
                sb.append(signature.toCharsString());
            }
            return sb.toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public boolean m14528b(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: b */
    public boolean m14529b() {
        return Debug.isDebuggerConnected();
    }

    /* renamed from: c */
    public boolean m14526c(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return registerReceiver != null && registerReceiver.getIntExtra("plugged", -1) == 2;
    }

    /* renamed from: a */
    public String m14532a(Context context, String str) {
        return context.getApplicationInfo().metaData.getString(str);
    }

    /* renamed from: a */
    public boolean m14534a(int i) {
        try {
            return m14530a("127.0.0.1", i);
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: a */
    public boolean m14530a(String str, int i) throws UnknownHostException {
        try {
            new Socket(InetAddress.getByName(str), i);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public boolean m14527c() {
        if (m14521h() == 0) {
            return true;
        }
        return m14519j();
    }

    /* renamed from: h */
    private int m14521h() {
        String a = CommandUtil.m14562a().m14560a("ro.secure");
        return (a != null && "0".equals(a)) ? 0 : 1;
    }

    /* renamed from: i */
    private int m14520i() {
        String a = CommandUtil.m14562a().m14560a("ro.debuggable");
        return (a != null && "0".equals(a)) ? 0 : 1;
    }

    /* renamed from: j */
    private boolean m14519j() {
        for (String str : new String[]{"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    /* renamed from: d */
    public boolean m14525d() {
        try {
            ClassLoader.getSystemClassLoader().loadClass(f26818a).newInstance();
            try {
                ClassLoader.getSystemClassLoader().loadClass(f26819b).newInstance();
                return true;
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                return false;
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return true;
            } catch (InstantiationException e3) {
                e3.printStackTrace();
                return true;
            }
        } catch (ClassNotFoundException e4) {
            e4.printStackTrace();
            return false;
        } catch (IllegalAccessException e5) {
            e5.printStackTrace();
            return true;
        } catch (InstantiationException e6) {
            e6.printStackTrace();
            return true;
        }
    }

    /* renamed from: e */
    public boolean m14524e() {
        try {
            throw new Exception("gg");
        } catch (Exception e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(f26819b)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: f */
    public boolean m14523f() {
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(f26819b).getDeclaredField("disableHooks");
            declaredField.setAccessible(true);
            declaredField.set(null, Boolean.TRUE);
            return true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public boolean m14531a(String str) {
        try {
            HashSet<String> hashSet = new HashSet();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                    hashSet.add(readLine.substring(readLine.lastIndexOf(" ") + 1));
                }
            }
            bufferedReader.close();
            for (String str2 : hashSet) {
                if (str2.contains(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: g */
    public boolean m14522g() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/status"));
            String str = "";
            while (true) {
                String readLine = bufferedReader.readLine();
                if (!readLine.contains("TracerPid")) {
                    if (readLine == null) {
                        break;
                    }
                } else {
                    str = readLine.substring(readLine.indexOf(":") + 1, readLine.length()).trim();
                    break;
                }
            }
            bufferedReader.close();
            return !"0".equals(str);
        } catch (Exception unused) {
            return false;
        }
    }
}
