package com.one.cucumber.p280d;

import android.bluetooth.BluetoothAdapter;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.support.p019v4.content.FileProvider;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Base64;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10651az;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.one.cucumber.d.a */
/* loaded from: classes4.dex */
public class C8928a {

    /* renamed from: b */
    public static final int f29433b = -2147012867;

    /* renamed from: d */
    private static Context f29435d = BaseApplication.application();

    /* renamed from: a */
    public static Map<Integer, Long> f29432a = new HashMap();

    /* renamed from: c */
    public static final String[] f29434c = {C8915i.f29215be, C8915i.f29362h, C8915i.f29363i};

    /* renamed from: a */
    public static boolean m41402a(char c) {
        return c == 0 || c == '\t' || c == '\n' || c == '\r' || (c >= ' ' && c <= 55295) || ((c >= 57344 && c <= 65533) || (c >= 0 && c <= 65535));
    }

    /* renamed from: a */
    public static Resources m41403a() {
        return f29435d.getResources();
    }

    /* renamed from: b */
    public static boolean m41388b() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: c */
    public static boolean m41383c() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: d */
    public static boolean m41381d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: e */
    public static String m41379e() {
        return Build.MODEL;
    }

    /* renamed from: f */
    public static String m41377f() {
        return Build.BRAND;
    }

    /* renamed from: g */
    public static String m41375g() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: h */
    public static String m41373h() {
        return BluetoothAdapter.getDefaultAdapter().getName();
    }

    /* renamed from: i */
    public static int m41371i() {
        try {
            return f29435d.getPackageManager().getPackageInfo(f29435d.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: j */
    public static String m41369j() {
        try {
            return f29435d.getPackageManager().getPackageInfo(f29435d.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: k */
    public static String m41367k() {
        try {
            return f29435d.getPackageManager().getPackageInfo(f29435d.getPackageName(), 0).packageName;
        } catch (Exception e) {
            e.printStackTrace();
            return "com.tape.melbourne";
        }
    }

    /* renamed from: l */
    public static String m41365l() {
        try {
            Bundle bundle = f29435d.getPackageManager().getApplicationInfo(f29435d.getPackageName(), 128).metaData;
            if (bundle == null) {
                return "tomato_android";
            }
            String string = bundle.getString("CHANNEL");
            return TextUtils.isEmpty(string) ? "tomato_android" : string;
        } catch (Exception e) {
            e.printStackTrace();
            return "tomato_android";
        }
    }

    /* renamed from: m */
    public static String m41363m() {
        try {
            WifiManager wifiManager = (WifiManager) f29435d.getSystemService(AopConstants.WIFI);
            WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
            if (connectionInfo == null || TextUtils.isEmpty(connectionInfo.getMacAddress())) {
                return "00:00:00:00:00:00";
            }
            return connectionInfo.getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "00:00:00:00:00:00";
        }
    }

    /* renamed from: a */
    public static String m41392a(String str) {
        try {
            return f29435d.getPackageManager().getPackageArchiveInfo(str, 1).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: b */
    public static void m41385b(String str) {
        Uri uri;
        File file = new File(str);
        if (file.exists()) {
            Intent intent = new Intent();
            intent.setFlags(C16398a.f51297ad);
            intent.setAction("android.intent.action.VIEW");
            if (m41383c()) {
                intent.addFlags(1);
                Context context = f29435d;
                uri = FileProvider.getUriForFile(context, m41367k() + ".apkProvider", file);
            } else {
                uri = Uri.fromFile(file);
            }
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            f29435d.startActivity(intent);
            return;
        }
        C10650ay.m36467a("文件不存在");
    }

    /* renamed from: a */
    public static boolean m41390a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int length = split.length;
            int length2 = split2.length;
            if (length2 > length) {
                String[] strArr = new String[length2];
                for (int i = 0; i < length; i++) {
                    strArr[i] = split[i];
                }
                for (int i2 = length; i2 < length2; i2++) {
                    strArr[i2] = "0";
                }
                split = strArr;
            } else if (length2 < length) {
                String[] strArr2 = new String[length];
                for (int i3 = 0; i3 < length2; i3++) {
                    strArr2[i3] = split2[i3];
                }
                while (length2 < length) {
                    strArr2[length2] = "0";
                    length2++;
                }
                split2 = strArr2;
            }
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    int parseInt = Integer.parseInt(split2[i4]);
                    int parseInt2 = Integer.parseInt(split[i4]);
                    if (parseInt < parseInt2) {
                        return false;
                    }
                    if (parseInt > parseInt2) {
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public static List<String> m41361n() {
        ArrayList arrayList = new ArrayList();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        List<ResolveInfo> queryIntentActivities = f29435d.getPackageManager().queryIntentActivities(intent, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            String str = queryIntentActivities.get(i).activityInfo.packageName;
            C10624ag.m36657b("UpdateManager", "应用市场包名：" + str);
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: o */
    public static void m41359o() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        intent.addFlags(C16398a.f51297ad);
        f29435d.startActivity(intent);
    }

    /* renamed from: p */
    public static void m41357p() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + m41367k()));
        f29435d.startActivity(intent);
    }

    /* renamed from: c */
    public static void m41382c(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(C16398a.f51297ad);
            f29435d.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public static void m41356q() {
        f29435d.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + m41367k())));
    }

    /* renamed from: r */
    public static void m41355r() {
        C10651az.m36458a().m36441b();
        System.gc();
        Process.killProcess(Process.myPid());
        System.exit(0);
        f29435d = null;
    }

    /* renamed from: d */
    public static boolean m41380d(String str) {
        try {
            return Pattern.compile("1\\d{10}").matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static String m41378e(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 6) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (i < 3 || i > 6) {
                sb.append(charAt);
            } else {
                sb.append('*');
            }
        }
        return sb.toString();
    }

    /* renamed from: f */
    public static String m41376f(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (i < 0 || i > 3) {
                sb.append(charAt);
            } else {
                sb.append('*');
            }
        }
        return sb.toString();
    }

    /* renamed from: s */
    public static boolean m41354s() {
        Resources a = m41403a();
        int identifier = a.getIdentifier("config_showNavigationBar", "bool", "android");
        boolean z = identifier > 0 ? a.getBoolean(identifier) : false;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                return false;
            }
            if ("0".equals(str)) {
                return true;
            }
            return z;
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: a */
    public static String m41399a(int i, Object... objArr) {
        Resources resources = f29435d.getResources();
        return resources != null ? resources.getString(i, objArr) : "";
    }

    /* renamed from: a */
    public static String m41401a(int i) {
        Resources a = m41403a();
        return a != null ? a.getString(i) : "";
    }

    /* renamed from: g */
    public static String m41374g(String str) {
        char[] charArray;
        StringBuilder sb = new StringBuilder(str.length() * 3);
        for (char c : str.toCharArray()) {
            if (c < 256) {
                sb.append(c);
            } else {
                sb.append("\\u");
                sb.append(Character.forDigit((c >>> '\f') & 15, 16));
                sb.append(Character.forDigit((c >>> '\b') & 15, 16));
                sb.append(Character.forDigit((c >>> 4) & 15, 16));
                sb.append(Character.forDigit(c & 15, 16));
            }
        }
        return sb.toString();
    }

    /* renamed from: h */
    public static String m41372h(String str) {
        Matcher matcher = Pattern.compile("\\\\u([0-9a-zA-Z]{4})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer(str.length());
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, Character.toString((char) Integer.parseInt(matcher.group(1), 16)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static void m41384b(String str, String str2) {
        ((ClipboardManager) f29435d.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", str));
        C10650ay.m36467a(str2);
    }

    /* renamed from: t */
    public static String m41353t() {
        ClipData primaryClip;
        ClipData.Item itemAt;
        ClipboardManager clipboardManager = (ClipboardManager) f29435d.getSystemService("clipboard");
        if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || (itemAt = primaryClip.getItemAt(0)) == null || TextUtils.isEmpty(itemAt.getText())) {
            return "";
        }
        String charSequence = itemAt.getText().toString();
        return TextUtils.isEmpty(charSequence) ? "" : charSequence;
    }

    /* renamed from: a */
    public static void m41397a(final RecyclerView recyclerView, final int i, final int i2, int i3) {
        recyclerView.postDelayed(new Runnable() { // from class: com.one.cucumber.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                ((LinearLayoutManager) RecyclerView.this.getLayoutManager()).scrollToPositionWithOffset(i, i2);
            }
        }, i3);
    }

    /* renamed from: a */
    public static boolean m41391a(String str, int i) {
        String trim = str.trim();
        if (i == 1) {
            if (trim.length() < 2002) {
                return false;
            }
            C10650ay.m36467a("超过最大字数限制");
            return true;
        } else if (trim.length() < 272) {
            return false;
        } else {
            C10650ay.m36467a("内容过长，最多可输入270字");
            return true;
        }
    }

    /* renamed from: i */
    public static boolean m41370i(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!m41402a(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static Boolean m41368j(String str) {
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            boolean matches = Pattern.matches("[一-龥]", str.substring(i, i2));
            if (!matches) {
                return Boolean.valueOf(matches);
            }
            i = i2;
        }
        return true;
    }

    /* renamed from: k */
    public static String m41366k(String str) {
        return str != null ? new String(Base64.encode(str.getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8) : System.currentTimeMillis() + "";
    }

    /* renamed from: l */
    public static String m41364l(String str) {
        return str != null ? new String(Base64.decode(str, 2), StandardCharsets.UTF_8) : System.currentTimeMillis() + "";
    }

    /* renamed from: o */
    private static String m41358o(String str) {
        int length = str.length() * 2;
        StringBuffer stringBuffer = new StringBuffer();
        Random random = new Random();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 % 2 != 0) {
                i++;
                stringBuffer.append(str.charAt(i));
            } else {
                stringBuffer.append(String.valueOf(random.nextInt(9)));
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m41400a(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - (f29432a.containsKey(Integer.valueOf(i)) ? f29432a.get(Integer.valueOf(i)).longValue() : 0L) <= ((long) i2);
        f29432a.put(Integer.valueOf(i), Long.valueOf(currentTimeMillis));
        return z;
    }

    /* renamed from: m */
    public static String m41362m(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ 12029);
        }
        return String.valueOf(charArray);
    }

    /* renamed from: n */
    public static boolean m41360n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : f29434c) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m41396a(java.io.File r10) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L58
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            r2 = 5000(0x1388, float:7.006E-42)
            r10.<init>(r2)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            int r3 = r1.available()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r4 = 0
            r5 = 0
        L17:
            int r6 = r1.read(r2)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r7 = -1
            if (r6 == r7) goto L32
            r7 = r2[r4]     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r8 = 1
            r9 = r2[r8]     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r2[r4] = r9     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r2[r8] = r7     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r10.write(r2, r4, r6)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            java.lang.System.arraycopy(r2, r4, r3, r5, r6)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            int r5 = r5 + r6
            r10.reset()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            goto L17
        L32:
            r1.close()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r10.close()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            int r2 = r3.length     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r3, r4, r2)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L75
            r1.close()     // Catch: java.lang.Exception -> L41
            goto L45
        L41:
            r1 = move-exception
            r1.printStackTrace()
        L45:
            r10.close()     // Catch: java.lang.Exception -> L49
            goto L4d
        L49:
            r10 = move-exception
            r10.printStackTrace()
        L4d:
            return r0
        L4e:
            r2 = move-exception
            goto L5b
        L50:
            r10 = r0
            goto L76
        L52:
            r2 = move-exception
            r10 = r0
            goto L5b
        L55:
            r10 = r0
            r1 = r10
            goto L76
        L58:
            r2 = move-exception
            r10 = r0
            r1 = r10
        L5b:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L68
            r1.close()     // Catch: java.lang.Exception -> L64
            goto L68
        L64:
            r1 = move-exception
            r1.printStackTrace()
        L68:
            if (r10 == 0) goto L74
            if (r10 == 0) goto L74
            r10.close()     // Catch: java.lang.Exception -> L70
            goto L74
        L70:
            r10 = move-exception
            r10.printStackTrace()
        L74:
            return r0
        L75:
        L76:
            if (r1 == 0) goto L80
            r1.close()     // Catch: java.lang.Exception -> L7c
            goto L80
        L7c:
            r1 = move-exception
            r1.printStackTrace()
        L80:
            if (r10 == 0) goto L8c
            if (r10 == 0) goto L8c
            r10.close()     // Catch: java.lang.Exception -> L88
            goto L8c
        L88:
            r10 = move-exception
            r10.printStackTrace()
        L8c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p280d.C8928a.m41396a(java.io.File):android.graphics.Bitmap");
    }

    /* renamed from: a */
    public static void m41389a(byte[] bArr, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(bArr);
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    /* renamed from: a */
    public static byte[] m41393a(File file, File file2, byte[] bArr) {
        int i;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            fileInputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr3 = new byte[byteArray.length];
            for (i = 0; i < byteArray.length; i++) {
                bArr3[i] = (byte) (byteArray[i] ^ bArr[i % 4]);
            }
            m41389a(bArr3, file2);
            return bArr3;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0080 -> B:54:0x0083). Please submit an issue!!! */
    /* renamed from: a */
    public static void m41395a(File file, File file2) {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e;
        Exception e2;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream((File) file);
                    try {
                        file = new FileOutputStream(file2);
                    } catch (IOException e3) {
                        e = e3;
                        file = 0;
                    } catch (Exception e4) {
                        e2 = e4;
                        file = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        file = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                }
            } catch (IOException e5) {
                e = e5;
                file = 0;
            } catch (Exception e6) {
                e2 = e6;
                file = 0;
            } catch (Throwable th4) {
                th = th4;
                file = 0;
                fileInputStream = null;
            }
            try {
                byte[] bArr = new byte[1];
                byte b = -1;
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    if (b == -1) {
                        b = bArr[0];
                        bArr = new byte[4096];
                    } else {
                        byte[] bArr2 = new byte[read];
                        for (int i = 0; i < read; i++) {
                            bArr2[i] = (byte) (bArr[i] ^ b);
                        }
                        file.write(bArr2);
                    }
                }
                file.flush();
                try {
                    fileInputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                file.close();
            } catch (IOException e8) {
                e = e8;
                fileInputStream2 = fileInputStream;
                file = file;
                e.printStackTrace();
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                if (file != 0) {
                    file.close();
                }
            } catch (Exception e10) {
                e2 = e10;
                fileInputStream2 = fileInputStream;
                file = file;
                e2.printStackTrace();
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                if (file != 0) {
                    file.close();
                }
            } catch (Throwable th5) {
                th = th5;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                if (file != 0) {
                    try {
                        file.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }

    /* renamed from: b */
    public static byte[] m41386b(File file, File file2, byte[] bArr) {
        int read;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            PrintStream printStream = System.out;
            printStream.println("Available bytes:" + fileInputStream.available());
            byte[] bArr2 = new byte[1024];
            while (true) {
                read = fileInputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr2, 0, read);
            }
            fileInputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            PrintStream printStream2 = System.out;
            printStream2.println("Readed bytes count:" + byteArray.length);
            byte[] bArr3 = new byte[byteArray.length];
            for (int i = 0; i < byteArray.length; i++) {
                bArr3[i] = (byte) (byteArray[i] ^ bArr[i % 4]);
                fileOutputStream.write(new byte[]{bArr3[i]}, 0, read);
            }
            return bArr3;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0064 -> B:55:0x0067). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m41387b(java.io.File r5, java.io.File r6) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4b
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4b
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L43
            r6 = 5000(0x1388, float:7.006E-42)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
        Lf:
            int r0 = r1.read(r6)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r2 = -1
            if (r0 == r2) goto L24
            r0 = 0
            r2 = r6[r0]     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r3 = 1
            r4 = r6[r3]     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r6[r0] = r4     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r6[r3] = r2     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.write(r6)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            goto Lf
        L24:
            r1.close()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.flush()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r5.close()     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3e
            r1.close()     // Catch: java.lang.Exception -> L31
            goto L35
        L31:
            r6 = move-exception
            r6.printStackTrace()
        L35:
            r5.flush()     // Catch: java.lang.Exception -> L63
            r5.close()     // Catch: java.lang.Exception -> L63
            goto L67
        L3c:
            r6 = move-exception
            goto L6a
        L3e:
            r6 = move-exception
            goto L45
        L40:
            r6 = move-exception
            r5 = r0
            goto L6a
        L43:
            r6 = move-exception
            r5 = r0
        L45:
            r0 = r1
            goto L4d
        L47:
            r6 = move-exception
            r5 = r0
            r1 = r5
            goto L6a
        L4b:
            r6 = move-exception
            r5 = r0
        L4d:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L5a
            r0.close()     // Catch: java.lang.Exception -> L56
            goto L5a
        L56:
            r6 = move-exception
            r6.printStackTrace()
        L5a:
            if (r5 == 0) goto L67
            r5.flush()     // Catch: java.lang.Exception -> L63
            r5.close()     // Catch: java.lang.Exception -> L63
            goto L67
        L63:
            r5 = move-exception
            r5.printStackTrace()
        L67:
            return
        L68:
            r6 = move-exception
            r1 = r0
        L6a:
            if (r1 == 0) goto L74
            r1.close()     // Catch: java.lang.Exception -> L70
            goto L74
        L70:
            r0 = move-exception
            r0.printStackTrace()
        L74:
            if (r5 == 0) goto L81
            r5.flush()     // Catch: java.lang.Exception -> L7d
            r5.close()     // Catch: java.lang.Exception -> L7d
            goto L81
        L7d:
            r5 = move-exception
            r5.printStackTrace()
        L81:
            goto L83
        L82:
            throw r6
        L83:
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p280d.C8928a.m41387b(java.io.File, java.io.File):void");
    }

    /* renamed from: a */
    public static void m41394a(File file, File file2, String str) {
        if (!file2.exists()) {
            try {
                long parseLong = Long.parseLong(str);
                byte[] bArr = {(byte) ((parseLong / 16777216) % 256), (byte) ((parseLong / 65536) % 256), (byte) ((parseLong / 256) % 256), (byte) (parseLong % 256)};
                FileInputStream fileInputStream = new FileInputStream(file);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr2 = new byte[5000];
                while (true) {
                    int read = fileInputStream.read(bArr2);
                    if (read != -1) {
                        for (int i = 0; i < bArr2.length; i++) {
                            bArr2[i] = (byte) (bArr2[i] ^ bArr[i % 4]);
                        }
                        fileOutputStream.write(bArr2, 0, read);
                    } else {
                        fileInputStream.close();
                        fileOutputStream.close();
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static boolean m41398a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            context.getPackageManager().getApplicationInfo(str, 8192);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
