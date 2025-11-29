package cn.tillusory.tiui.custom;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class FileIOUtils {
    private static final String LINE_SEP = System.getProperty("line.separator");

    private FileIOUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, false);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, boolean z) {
        return writeFileFromIS(FileUtils.getFileByPath(str), inputStream, z);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream) {
        return writeFileFromIS(file, inputStream, false);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!FileUtils.createOrExistsFile(file) || inputStream == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            try {
                inputStream.close();
                bufferedOutputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            try {
                inputStream.close();
                bufferedOutputStream2.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
                bufferedOutputStream2.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            throw th;
        }
    }

    public static boolean writeFileFromString(String str, String str2) {
        return writeFileFromString(FileUtils.getFileByPath(str), str2, false);
    }

    public static boolean writeFileFromString(String str, String str2, boolean z) {
        return writeFileFromString(FileUtils.getFileByPath(str), str2, z);
    }

    public static boolean writeFileFromString(File file, String str) {
        return writeFileFromString(file, str, false);
    }

    public static boolean writeFileFromString(File file, String str, boolean z) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !FileUtils.createOrExistsFile(file)) {
            return false;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file, z));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(str);
            try {
                bufferedWriter.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            bufferedWriter2 = bufferedWriter;
            e.printStackTrace();
            try {
                bufferedWriter2.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            try {
                bufferedWriter2.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            throw th;
        }
    }

    public static String readFile2String(String str) {
        return readFile2String(FileUtils.getFileByPath(str), (String) null);
    }

    public static String readFile2String(String str, String str2) {
        return readFile2String(FileUtils.getFileByPath(str), str2);
    }

    public static String readFile2String(File file) {
        return readFile2String(file, (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String readFile2String(java.io.File r5, java.lang.String r6) {
        /*
            boolean r0 = cn.tillusory.tiui.custom.FileUtils.isFileExists(r5)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0064, IOException -> 0x0066
            r0.<init>()     // Catch: all -> 0x0064, IOException -> 0x0066
            boolean r2 = isSpace(r6)     // Catch: all -> 0x0064, IOException -> 0x0066
            if (r2 == 0) goto L_0x0023
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0064, IOException -> 0x0066
            r3.<init>(r5)     // Catch: all -> 0x0064, IOException -> 0x0066
            r2.<init>(r3)     // Catch: all -> 0x0064, IOException -> 0x0066
            r6.<init>(r2)     // Catch: all -> 0x0064, IOException -> 0x0066
            goto L_0x0033
        L_0x0023:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0064, IOException -> 0x0066
            r4.<init>(r5)     // Catch: all -> 0x0064, IOException -> 0x0066
            r3.<init>(r4, r6)     // Catch: all -> 0x0064, IOException -> 0x0066
            r2.<init>(r3)     // Catch: all -> 0x0064, IOException -> 0x0066
            r6 = r2
        L_0x0033:
            java.lang.String r5 = r6.readLine()     // Catch: IOException -> 0x0062, all -> 0x0074
            if (r5 == 0) goto L_0x0042
            r0.append(r5)     // Catch: IOException -> 0x0062, all -> 0x0074
            java.lang.String r5 = cn.tillusory.tiui.custom.FileIOUtils.LINE_SEP     // Catch: IOException -> 0x0062, all -> 0x0074
            r0.append(r5)     // Catch: IOException -> 0x0062, all -> 0x0074
            goto L_0x0033
        L_0x0042:
            int r5 = r0.length()     // Catch: IOException -> 0x0062, all -> 0x0074
            java.lang.String r2 = cn.tillusory.tiui.custom.FileIOUtils.LINE_SEP     // Catch: IOException -> 0x0062, all -> 0x0074
            int r2 = r2.length()     // Catch: IOException -> 0x0062, all -> 0x0074
            int r5 = r5 - r2
            int r2 = r0.length()     // Catch: IOException -> 0x0062, all -> 0x0074
            java.lang.StringBuilder r5 = r0.delete(r5, r2)     // Catch: IOException -> 0x0062, all -> 0x0074
            java.lang.String r5 = r5.toString()     // Catch: IOException -> 0x0062, all -> 0x0074
            r6.close()     // Catch: IOException -> 0x005d
            goto L_0x0061
        L_0x005d:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0061:
            return r5
        L_0x0062:
            r5 = move-exception
            goto L_0x0068
        L_0x0064:
            r5 = move-exception
            goto L_0x0076
        L_0x0066:
            r5 = move-exception
            r6 = r1
        L_0x0068:
            r5.printStackTrace()     // Catch: all -> 0x0074
            r6.close()     // Catch: IOException -> 0x006f
            goto L_0x0073
        L_0x006f:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0073:
            return r1
        L_0x0074:
            r5 = move-exception
            r1 = r6
        L_0x0076:
            r1.close()     // Catch: IOException -> 0x007a
            goto L_0x007e
        L_0x007a:
            r6 = move-exception
            r6.printStackTrace()
        L_0x007e:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.tillusory.tiui.custom.FileIOUtils.readFile2String(java.io.File, java.lang.String):java.lang.String");
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
