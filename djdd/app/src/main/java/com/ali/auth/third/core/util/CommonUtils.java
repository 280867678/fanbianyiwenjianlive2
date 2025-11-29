package com.ali.auth.third.core.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.text.format.Formatter;
import android.util.Log;
import android.widget.Toast;
import com.ali.auth.third.core.broadcast.LoginAction;
import com.ali.auth.third.core.callback.FailureCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.model.ResultCode;
import com.pgl.sys.ces.out.ISdkLite;
import d.g.a.a.a;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.List;

/* loaded from: classes.dex */
public class CommonUtils {

    /* renamed from: a  reason: collision with root package name */
    private static String f1013a;
    public static String mAppLabel;
    public static String mAppVersion;

    public static String getAndroidAppVersion() {
        return m200("瑦꧟狙ﾍ瑨꧘狙ﾠ").intern() + getAppVersion();
    }

    public static String getAndroidId() {
        return Settings.Secure.getString(KernelContext.getApplicationContext().getContentResolver(), m200("瑦꧟狙ﾍ瑨꧘狙ﾠ瑮꧕").intern());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: Exception -> 0x0038
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public static java.lang.String getAppLabel() {
        /*
            java.lang.String r0 = com.ali.auth.third.core.util.CommonUtils.mAppLabel
            if (r0 != 0) goto L_0x0038
            com.ali.auth.third.core.context.KernelContext.getApplicationContext()
            r0 = move-result
            r0.getPackageManager()
            r0 = move-result
            com.ali.auth.third.core.context.KernelContext.getApplicationContext()
            r1 = move-result
            r1.getPackageName()
            r1 = move-result
            r2 = 0
            r0.getPackageInfo(r1, r2)
            r1 = move-result
            if (r1 == 0) goto L_0x0038
            java.lang.String r2 = r1.versionName
            com.ali.auth.third.core.util.CommonUtils.mAppVersion = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ""
            r2.append(r3)
            android.content.pm.ApplicationInfo r1 = r1.applicationInfo
            r0.getApplicationLabel(r1)
            r0 = move-result
            r2.append(r0)
            r2.toString()
            r0 = move-result
            com.ali.auth.third.core.util.CommonUtils.mAppLabel = r0
        L_0x0038:
            java.lang.String r0 = com.ali.auth.third.core.util.CommonUtils.mAppLabel
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.util.CommonUtils.getAppLabel():java.lang.String");
    }

    public static String getAppVersion() {
        if (mAppVersion == null) {
            try {
                PackageManager packageManager = KernelContext.getApplicationContext().getPackageManager();
                PackageInfo packageInfo = packageManager.getPackageInfo(KernelContext.getApplicationContext().getPackageName(), 0);
                if (packageInfo != null) {
                    mAppVersion = packageInfo.versionName;
                    mAppLabel = "" + ((Object) packageManager.getApplicationLabel(packageInfo.applicationInfo));
                }
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return mAppVersion;
    }

    public static String getCurrentProcessName() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (KernelContext.context == null) {
            return null;
        }
        String str = f1013a;
        if (str != null) {
            return str;
        }
        try {
            runningAppProcesses = ((ActivityManager) KernelContext.context.getSystemService(m200("瑦꧒狉ﾖ瑱꧘狉ﾆ").intern())).getRunningAppProcesses();
        } catch (Exception unused) {
        }
        if (runningAppProcesses == null) {
            return null;
        }
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                f1013a = runningAppProcessInfo.processName;
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static String getHashString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append(Integer.toHexString((b2 >> 4) & 15));
            sb.append(Integer.toHexString(b2 & 15));
        }
        return sb.toString();
    }

    public static String getLocalIPAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress().toString();
                    }
                }
            }
            return null;
        } catch (SocketException e2) {
            Log.e(m200("瑂꧃狏ﾐ瑵").intern(), e2.toString());
            return null;
        }
    }

    public static String getSDCardSize() {
        if (!m200("瑪꧞狈ﾑ瑳꧔狙").intern().equals(Environment.getExternalStorageState())) {
            return m200("琷").intern();
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Formatter.formatFileSize(KernelContext.getApplicationContext(), statFs.getBlockSize() * statFs.getBlockCount());
    }

    public static String getSystemSize() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
        return Formatter.formatFileSize(KernelContext.getApplicationContext(), statFs.getBlockSize() * statFs.getBlockCount());
    }

    public static String getTotalMemory() {
        long j2 = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(m200("琨꧁狏ﾐ瑤ꦞ狐ﾚ瑪꧘狓ﾙ瑨").intern()), a.DEFAULT_SOCKET_BUFFER_SIZE);
            String readLine = bufferedReader.readLine();
            String[] split = readLine.split(m200("瑛꧂犖").intern());
            for (String str : split) {
                Log.i(readLine, str + m200("琎").intern());
            }
            j2 = Integer.valueOf(split[1]).intValue();
            bufferedReader.close();
        } catch (IOException unused) {
        }
        return j2 + m200("琧\ua9fa狿").intern();
    }

    public static boolean isNetworkAvailable() {
        if (KernelContext.context == null) {
            return true;
        }
        return isNetworkAvailable(KernelContext.context);
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m200("瑤꧞狓ﾑ瑢꧒狉ﾖ瑱꧘狉ﾆ").intern());
        if (connectivityManager == null || (allNetworkInfo = connectivityManager.getAllNetworkInfo()) == null) {
            return false;
        }
        for (NetworkInfo networkInfo : allNetworkInfo) {
            if (networkInfo != null && (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING)) {
                return true;
            }
        }
        return false;
    }

    public static void onFailure(final FailureCallback failureCallback, final int i2, final String str) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.util.CommonUtils.3
            /* renamed from: ًًٌٌُُُِِِّّْْٟٜٟٟٛٛ٘ٚٝٝٓٙٙٛٓٞٓٗٚٙٞٚٔٛٚٝ  reason: not valid java name and contains not printable characters */
            private static int m206(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-792035103);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٍٍَُِّّْْْْٜٜٕٜٟٖ٘ٗٝٝ٘ٗٚٗٛٔٔٝٓ٘ٛ٘ٞٗٛٞ  reason: not valid java name and contains not printable characters */
            private static String m207(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 50488));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 53496));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 33463));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                FailureCallback failureCallback2 = FailureCallback.this;
                if (failureCallback2 != null) {
                    failureCallback2.onFailure(i2, str);
                }
            }
        });
    }

    public static void onFailure(final FailureCallback failureCallback, final Message message) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.util.CommonUtils.1
            /* renamed from: ًٍٍََُُُِّْْٜٟ٘ٚٚٚٗ٘ٞٚٚٙٓٚٚٞٗٝٚٙٞٚٛٓٝٔٚٞ  reason: not valid java name and contains not printable characters */
            private static int m202(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-627927130);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍَُُِّّّْْٟٖٕٕٜٕٔٓٝٓٙٚٞٓٞٔٗ٘ٛ٘ٓٗٚٙ  reason: not valid java name and contains not printable characters */
            private static String m203(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 37496));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 17696));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13243));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                FailureCallback failureCallback2 = FailureCallback.this;
                if (failureCallback2 != null) {
                    Message message2 = message;
                    failureCallback2.onFailure(message2.code, message2.message);
                }
            }
        });
    }

    public static void onFailure(final FailureCallback failureCallback, final ResultCode resultCode) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.util.CommonUtils.2
            /* renamed from: ًًٌٍٍٍَََُُُّّْْْٕٖٜٟٛٚٔٙٛ٘ٝٙٙٚٓٞٔٔٞٛٔٝٗ  reason: not valid java name and contains not printable characters */
            private static int m204(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-660428186);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍٍٍُُُُِّْْٟٟٖٗٓٚٙٛ٘ٗ٘ٚٞٗٗٗٓٗٝٚٔٗٔٞٙٛ  reason: not valid java name and contains not printable characters */
            private static String m205(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32894));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 23815));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 59746));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                FailureCallback failureCallback2 = FailureCallback.this;
                if (failureCallback2 != null) {
                    ResultCode resultCode2 = resultCode;
                    failureCallback2.onFailure(resultCode2.code, resultCode2.message);
                }
            }
        });
    }

    public static void sendBroadcast(LoginAction loginAction) {
        Intent intent = new Intent();
        intent.setAction(loginAction.name());
        intent.setPackage(KernelContext.getApplicationContext().getPackageName());
        KernelContext.getApplicationContext().sendBroadcast(intent);
    }

    public static String toString(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void toast(final String str) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.core.util.CommonUtils.4
            /* renamed from: ٌٍٍٍٍٍَََُِّّْْٜٖٖٜٕٕٟٜٙ٘ٓٗٛ٘ٚٙٓٔٛ٘ٔٗٚ٘ٓ  reason: not valid java name and contains not printable characters */
            private static int m208(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1117256492;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌََِّّّّّْْْٟٜٖٖٜٕٙٚٚٚٓٙٙ٘ٔٔٚٗ٘ٔٛٝٓٝٔٙ  reason: not valid java name and contains not printable characters */
            private static String m209(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 57959));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 15964));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 38764));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(KernelContext.getApplicationContext(), ResourceUtils.getString(str), 0).show();
            }
        });
    }

    public static void toastSystemException() {
        toast(m200("瑤꧞狐ﾠ瑳꧐狒ﾝ瑦꧞狢ﾋ瑦꧔狢ﾌ瑣\ua9da狢ﾌ瑾꧂狉ﾚ瑪\ua9ee狘ﾇ瑤꧔狍ﾋ瑮꧞狓").intern());
    }

    /* renamed from: ًًًًٌٌٍٍٍُُِِِِِّّّْٕٖٜٖٕٟٕٟٖٟٞٝٞٚٝٗٙٞٔٗ  reason: not valid java name and contains not printable characters */
    private static String m200(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29703));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43441));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29373));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍٍَََََُُُِِّّْٟٜٜٜٖٕٟٖٝٞٓٚٙٛٝٝٛٙٗٓٞٔ  reason: not valid java name and contains not printable characters */
    private static int m201(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 801107242;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
