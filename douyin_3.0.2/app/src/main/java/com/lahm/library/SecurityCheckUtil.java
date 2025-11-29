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
/* loaded from: classes.dex */
public class SecurityCheckUtil {

    /* renamed from: a */
    private static final String f24634a = "de.robv.android.xposed.XposedHelpers";

    /* renamed from: b */
    private static final String f24635b = "de.robv.android.xposed.XposedBridge";

    /* compiled from: SecurityCheckUtil.java */
    /* renamed from: com.lahm.library.i$a */
    /* loaded from: classes.dex */
    private static class C4340a {

        /* renamed from: a */
        private static final SecurityCheckUtil f24636a = new SecurityCheckUtil();

        private C4340a() {
        }
    }

    private SecurityCheckUtil() {
    }

    /* renamed from: a */
    public static final SecurityCheckUtil m12159a() {
        return C4340a.f24636a;
    }

    /* renamed from: a */
    public String m12157a(Context context) {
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
    public boolean m12152b(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: b */
    public boolean m12153b() {
        return Debug.isDebuggerConnected();
    }

    /* renamed from: c */
    public boolean m12150c(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return registerReceiver != null && registerReceiver.getIntExtra("plugged", -1) == 2;
    }

    /* renamed from: a */
    public String m12156a(Context context, String str) {
        return context.getApplicationInfo().metaData.getString(str);
    }

    /* renamed from: a */
    public boolean m12158a(int i) {
        try {
            return m12154a("127.0.0.1", i);
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: a */
    public boolean m12154a(String str, int i) throws UnknownHostException {
        try {
            new Socket(InetAddress.getByName(str), i);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public boolean m12151c() {
        if (m12145h() == 0) {
            return true;
        }
        return m12143j();
    }

    /* renamed from: h */
    private int m12145h() {
        String a = CommandUtil.m12186a().m12184a("ro.secure");
        return (a != null && "0".equals(a)) ? 0 : 1;
    }

    /* renamed from: i */
    private int m12144i() {
        String a = CommandUtil.m12186a().m12184a("ro.debuggable");
        return (a != null && "0".equals(a)) ? 0 : 1;
    }

    /* renamed from: j */
    private boolean m12143j() {
        for (String str : new String[]{"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"}) {
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    /* renamed from: d */
    public boolean m12149d() {
        try {
            ClassLoader.getSystemClassLoader().loadClass(f24634a).newInstance();
            try {
                ClassLoader.getSystemClassLoader().loadClass(f24635b).newInstance();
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
    public boolean m12148e() {
        try {
            throw new Exception("gg");
        } catch (Exception e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(f24635b)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: f */
    public boolean m12147f() {
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(f24635b).getDeclaredField("disableHooks");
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
    public boolean m12155a(String str) {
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
    public boolean m12146g() {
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
