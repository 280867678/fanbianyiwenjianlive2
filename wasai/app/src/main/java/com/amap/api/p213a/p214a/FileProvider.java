package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.NativeConfigInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: com.amap.api.a.a.hz */
/* loaded from: classes.dex */
public class FileProvider {

    /* renamed from: a */
    private Context f10136a;

    /* renamed from: b */
    private String f10137b;

    public FileProvider(Context context) {
        this.f10136a = context;
        if (TextUtils.isEmpty(this.f10137b)) {
            this.f10137b = "d";
        }
    }

    /* renamed from: c */
    private String m14593c() {
        Context context = this.f10136a;
        return context == null ? "" : context.getFilesDir().getAbsolutePath();
    }

    /* renamed from: a */
    public final String m14600a(String str) {
        if (this.f10136a == null || TextUtils.isEmpty(this.f10137b)) {
            return "";
        }
        return m14593c() + File.separator + this.f10137b + File.separator + MD5.m14931b(str) + File.separator + "i";
    }

    /* renamed from: b */
    public final String m14595b(String str) {
        if (this.f10136a == null) {
            return "";
        }
        return m14600a(str) + File.separator + m14589d();
    }

    /* renamed from: d */
    private String m14589d() {
        Context context = this.f10136a;
        return context == null ? "" : m14597b(context, "");
    }

    /* renamed from: a */
    public static String m14604a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            str = "emptyfilename";
        }
        return m14597b(context, str);
    }

    /* renamed from: a */
    public final String m14605a() {
        if (this.f10136a == null || TextUtils.isEmpty(this.f10137b)) {
            return "";
        }
        return m14593c() + File.separator + this.f10137b + File.separator + "j";
    }

    /* renamed from: b */
    public final String m14598b() {
        if (this.f10136a == null || TextUtils.isEmpty(this.f10137b)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m14593c() + File.separator + this.f10137b);
        sb.append(File.separator);
        sb.append(File.separator);
        sb.append("m");
        return sb.toString();
    }

    /* renamed from: c */
    public final String m14591c(String str) {
        if (this.f10136a == null || TextUtils.isEmpty(this.f10137b)) {
            return "";
        }
        return m14598b() + File.separator + m14589d();
    }

    /* renamed from: d */
    public static void m14588d(String str) {
        if (!TextUtils.isEmpty(str)) {
        }
    }

    /* renamed from: a */
    public static void m14602a(Context context, List<String> list) {
        String str;
        if (context != null) {
            String a = Log.m14830a(context);
            if (!TextUtils.isEmpty(a)) {
                if (list == null || list.size() == 0) {
                    str = "";
                } else {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i = 0; i < list.size(); i++) {
                        if (!TextUtils.isEmpty(list.get(i))) {
                            String str2 = list.get(i);
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "";
                            } else {
                                if (!str2.startsWith("lib")) {
                                    str2 = "lib" + str2;
                                }
                                if (!str2.endsWith(".so")) {
                                    str2 = str2 + ".so";
                                }
                            }
                            stringBuffer.append(str2);
                            stringBuffer.append(",");
                            stringBuffer.append(m14604a(context, str2));
                            if (i < list.size() - 1) {
                                stringBuffer.append(",");
                            }
                        }
                    }
                    str = stringBuffer.toString();
                }
                if (!TextUtils.isEmpty(str)) {
                    File file = new File(a);
                    if (!file.isDirectory() || !file.exists()) {
                        if (file.isFile() && file.exists()) {
                            file.delete();
                        }
                        file.mkdirs();
                    }
                    NativeConfigInfo.nativeInit(a, "defconfig", str);
                }
            }
        }
    }

    /* renamed from: e */
    public static void m14587e(String str) {
        File file = new File(str);
        if (file.exists()) {
            m14601a(file);
        }
    }

    /* renamed from: a */
    private static void m14601a(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isDirectory()) {
                        m14601a(listFiles[i]);
                    } else {
                        listFiles[i].delete();
                    }
                }
                return;
            }
            return;
        }
        file.delete();
    }

    /* renamed from: f */
    public static void m14586f(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: h */
    private static void m14584h(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                return;
            }
            if (!file.exists()) {
                file.mkdirs();
            } else if (file.exists() && !file.isDirectory()) {
                file.delete();
                file.mkdirs();
            }
        }
    }

    /* renamed from: b */
    private static void m14596b(File file) throws IOException {
        if (file.exists() && file.isFile()) {
            return;
        }
        if (!file.exists()) {
            file.createNewFile();
        } else if (file.exists() && !file.isFile()) {
            file.delete();
            file.createNewFile();
        }
    }

    /* renamed from: i */
    private static void m14583i(String str) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            m14584h(file.getParentFile().getAbsolutePath());
            m14596b(file);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:19:0x0041
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static void m14599a(java.lang.String r3, java.lang.String r4) {
        /*
            boolean r0 = m14585g(r3)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x0057
            r1.<init>(r3)     // Catch: Throwable -> 0x0057
            java.io.File r3 = new java.io.File     // Catch: Throwable -> 0x0057
            r3.<init>(r4)     // Catch: Throwable -> 0x0057
            java.lang.String r4 = r3.getAbsolutePath()     // Catch: Throwable -> 0x0057
            m14583i(r4)     // Catch: Throwable -> 0x0057
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: Throwable -> 0x0057
            r4.<init>(r1)     // Catch: Throwable -> 0x0057
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: Throwable -> 0x0058
            r1.<init>(r3)     // Catch: Throwable -> 0x0058
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: Throwable -> 0x0043
        L_0x0027:
            int r0 = r4.read(r3)     // Catch: Throwable -> 0x0043
            if (r0 <= 0) goto L_0x0032
            r2 = 0
            r1.write(r3, r2, r0)     // Catch: Throwable -> 0x0043
            goto L_0x0027
        L_0x0032:
            r1.flush()     // Catch: Throwable -> 0x0043
            r4.close()     // Catch: IOException -> 0x003c
            r1.close()     // Catch: IOException -> 0x003c
            return
        L_0x003c:
            r3 = move-exception
            r3.printStackTrace()
            return
        L_0x0041:
            r3 = move-exception
            goto L_0x0047
        L_0x0043:
            r0 = r1
            goto L_0x0058
        L_0x0045:
            r3 = move-exception
            r1 = r0
        L_0x0047:
            r0 = r4
            goto L_0x004b
        L_0x0049:
            r3 = move-exception
            r1 = r0
        L_0x004b:
            r0.close()     // Catch: IOException -> 0x0052
            r1.close()     // Catch: IOException -> 0x0052
            goto L_0x0056
        L_0x0052:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0056:
            throw r3
        L_0x0057:
            r4 = r0
        L_0x0058:
            r4.close()     // Catch: IOException -> 0x005f
            r0.close()     // Catch: IOException -> 0x005f
            return
        L_0x005f:
            r3 = move-exception
            r3.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.FileProvider.m14599a(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:20:0x0063
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public static void m14594b(java.lang.String r4, java.lang.String r5) {
        /*
            boolean r0 = m14585g(r4)
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x0079
            r1.<init>(r4)     // Catch: Throwable -> 0x0079
            java.io.File r4 = new java.io.File     // Catch: Throwable -> 0x0079
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0079
            r2.<init>()     // Catch: Throwable -> 0x0079
            r2.append(r5)     // Catch: Throwable -> 0x0079
            java.lang.String r3 = java.io.File.separator     // Catch: Throwable -> 0x0079
            r2.append(r3)     // Catch: Throwable -> 0x0079
            java.lang.String r3 = r1.getName()     // Catch: Throwable -> 0x0079
            r2.append(r3)     // Catch: Throwable -> 0x0079
            java.lang.String r2 = r2.toString()     // Catch: Throwable -> 0x0079
            r4.<init>(r2)     // Catch: Throwable -> 0x0079
            m14584h(r5)     // Catch: Throwable -> 0x0079
            java.lang.String r5 = r4.getAbsolutePath()     // Catch: Throwable -> 0x0079
            m14583i(r5)     // Catch: Throwable -> 0x0079
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: Throwable -> 0x0079
            r5.<init>(r1)     // Catch: Throwable -> 0x0079
            r1 = 32
            byte[] r1 = new byte[r1]     // Catch: Throwable -> 0x007a
            r5.read(r1)     // Catch: Throwable -> 0x007a
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: Throwable -> 0x007a
            r1.<init>(r4)     // Catch: Throwable -> 0x007a
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: Throwable -> 0x0065
        L_0x0049:
            int r0 = r5.read(r4)     // Catch: Throwable -> 0x0065
            if (r0 <= 0) goto L_0x0054
            r2 = 0
            r1.write(r4, r2, r0)     // Catch: Throwable -> 0x0065
            goto L_0x0049
        L_0x0054:
            r1.flush()     // Catch: Throwable -> 0x0065
            r5.close()     // Catch: IOException -> 0x005e
            r1.close()     // Catch: IOException -> 0x005e
            return
        L_0x005e:
            r4 = move-exception
            r4.printStackTrace()
            return
        L_0x0063:
            r4 = move-exception
            goto L_0x0069
        L_0x0065:
            r0 = r1
            goto L_0x007a
        L_0x0067:
            r4 = move-exception
            r1 = r0
        L_0x0069:
            r0 = r5
            goto L_0x006d
        L_0x006b:
            r4 = move-exception
            r1 = r0
        L_0x006d:
            r0.close()     // Catch: IOException -> 0x0074
            r1.close()     // Catch: IOException -> 0x0074
            goto L_0x0078
        L_0x0074:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0078:
            throw r4
        L_0x0079:
            r5 = r0
        L_0x007a:
            r5.close()     // Catch: IOException -> 0x0081
            r0.close()     // Catch: IOException -> 0x0081
            return
        L_0x0081:
            r4 = move-exception
            r4.printStackTrace()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.FileProvider.m14594b(java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public static void m14603a(Context context, String str, String str2) {
        if (m14592c(new File(str))) {
            byte[] bArr = new byte[1024];
            try {
                FileInputStream fileInputStream = new FileInputStream(str);
                ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    String name = nextEntry.getName();
                    if (name != null && name.endsWith(".so")) {
                        String a = m14604a(context, name);
                        File file = new File(str2 + File.separator + a);
                        m14596b(file);
                        new File(file.getParent()).mkdirs();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.close();
                    }
                    zipInputStream.closeEntry();
                }
                zipInputStream.closeEntry();
                zipInputStream.close();
                fileInputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static boolean m14585g(String str) {
        return m14592c(new File(str));
    }

    /* renamed from: c */
    private static boolean m14592c(File file) {
        return file.exists();
    }

    /* renamed from: c */
    public static boolean m14590c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.equals(MD5.m14934a(str2));
    }

    /* renamed from: b */
    private static String m14597b(Context context, String str) {
        if (context == null) {
            return MD5.m14931b(str);
        }
        return MD5.m14931b(DeviceInfo.m14981v(context) + str);
    }
}
