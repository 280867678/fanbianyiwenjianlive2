package com.blankj.utilcode.util;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes6.dex */
public final class FileIOUtils {
    private static int sBufferSize = 524288;

    /* loaded from: classes6.dex */
    public interface OnProgressUpdateListener {
        void onProgressUpdate(double d);
    }

    private FileIOUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream) {
        return writeFileFromIS(getFileByPath(str), inputStream, false, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, boolean z) {
        return writeFileFromIS(getFileByPath(str), inputStream, z, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream) {
        return writeFileFromIS(file, inputStream, false, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z) {
        return writeFileFromIS(file, inputStream, z, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromIS(getFileByPath(str), inputStream, false, onProgressUpdateListener);
    }

    public static boolean writeFileFromIS(String str, InputStream inputStream, boolean z, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromIS(getFileByPath(str), inputStream, z, onProgressUpdateListener);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromIS(file, inputStream, false, onProgressUpdateListener);
    }

    public static boolean writeFileFromIS(File file, InputStream inputStream, boolean z, OnProgressUpdateListener onProgressUpdateListener) {
        Throwable th;
        IOException e;
        if (inputStream == null || !createOrExistsFile(file)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z), sBufferSize);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (onProgressUpdateListener != null) {
                double available = inputStream.available();
                onProgressUpdateListener.onProgressUpdate(0.0d);
                byte[] bArr = new byte[sBufferSize];
                int i = 0;
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, read);
                    i += read;
                    double d = i;
                    Double.isNaN(d);
                    Double.isNaN(available);
                    onProgressUpdateListener.onProgressUpdate(d / available);
                }
            } else {
                byte[] bArr2 = new byte[sBufferSize];
                while (true) {
                    int read2 = inputStream.read(bArr2);
                    if (read2 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr2, 0, read2);
                }
            }
            try {
                inputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e = e5;
            bufferedOutputStream = bufferedOutputStream;
            e.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            try {
                inputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr) {
        return writeFileFromBytesByStream(getFileByPath(str), bArr, false, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, boolean z) {
        return writeFileFromBytesByStream(getFileByPath(str), bArr, z, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr) {
        return writeFileFromBytesByStream(file, bArr, false, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, boolean z) {
        return writeFileFromBytesByStream(file, bArr, z, (OnProgressUpdateListener) null);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromBytesByStream(getFileByPath(str), bArr, false, onProgressUpdateListener);
    }

    public static boolean writeFileFromBytesByStream(String str, byte[] bArr, boolean z, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromBytesByStream(getFileByPath(str), bArr, z, onProgressUpdateListener);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, OnProgressUpdateListener onProgressUpdateListener) {
        return writeFileFromBytesByStream(file, bArr, false, onProgressUpdateListener);
    }

    public static boolean writeFileFromBytesByStream(File file, byte[] bArr, boolean z, OnProgressUpdateListener onProgressUpdateListener) {
        if (bArr == null) {
            return false;
        }
        return writeFileFromIS(file, new ByteArrayInputStream(bArr), z, onProgressUpdateListener);
    }

    public static boolean writeFileFromBytesByChannel(String str, byte[] bArr, boolean z) {
        return writeFileFromBytesByChannel(getFileByPath(str), bArr, false, z);
    }

    public static boolean writeFileFromBytesByChannel(String str, byte[] bArr, boolean z, boolean z2) {
        return writeFileFromBytesByChannel(getFileByPath(str), bArr, z, z2);
    }

    public static boolean writeFileFromBytesByChannel(File file, byte[] bArr, boolean z) {
        return writeFileFromBytesByChannel(file, bArr, false, z);
    }

    public static boolean writeFileFromBytesByChannel(File file, byte[] bArr, boolean z, boolean z2) {
        if (bArr == null || !createOrExistsFile(file)) {
            return false;
        }
        FileChannel fileChannel = null;
        try {
            try {
                fileChannel = new FileOutputStream(file, z).getChannel();
                fileChannel.position(fileChannel.size());
                fileChannel.write(ByteBuffer.wrap(bArr));
                if (z2) {
                    fileChannel.force(true);
                }
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean writeFileFromBytesByMap(String str, byte[] bArr, boolean z) {
        return writeFileFromBytesByMap(str, bArr, false, z);
    }

    public static boolean writeFileFromBytesByMap(String str, byte[] bArr, boolean z, boolean z2) {
        return writeFileFromBytesByMap(getFileByPath(str), bArr, z, z2);
    }

    public static boolean writeFileFromBytesByMap(File file, byte[] bArr, boolean z) {
        return writeFileFromBytesByMap(file, bArr, false, z);
    }

    public static boolean writeFileFromBytesByMap(File file, byte[] bArr, boolean z, boolean z2) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        if (bArr == null || !createOrExistsFile(file)) {
            return false;
        }
        FileChannel fileChannel2 = null;
        try {
            try {
                fileChannel = new FileOutputStream(file, z).getChannel();
            } catch (Throwable th2) {
                th = th2;
                fileChannel = null;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, fileChannel.size(), bArr.length);
            map.put(bArr);
            if (z2) {
                map.force();
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            fileChannel2 = fileChannel;
            e.printStackTrace();
            if (fileChannel2 != null) {
                try {
                    fileChannel2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean writeFileFromString(String str, String str2) {
        return writeFileFromString(getFileByPath(str), str2, false);
    }

    public static boolean writeFileFromString(String str, String str2, boolean z) {
        return writeFileFromString(getFileByPath(str), str2, z);
    }

    public static boolean writeFileFromString(File file, String str) {
        return writeFileFromString(file, str, false);
    }

    public static boolean writeFileFromString(File file, String str, boolean z) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !createOrExistsFile(file)) {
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
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static List<String> readFile2List(String str) {
        return readFile2List(getFileByPath(str), (String) null);
    }

    public static List<String> readFile2List(String str, String str2) {
        return readFile2List(getFileByPath(str), str2);
    }

    public static List<String> readFile2List(File file) {
        return readFile2List(file, 0, Integer.MAX_VALUE, (String) null);
    }

    public static List<String> readFile2List(File file, String str) {
        return readFile2List(file, 0, Integer.MAX_VALUE, str);
    }

    public static List<String> readFile2List(String str, int i, int i2) {
        return readFile2List(getFileByPath(str), i, i2, (String) null);
    }

    public static List<String> readFile2List(String str, int i, int i2, String str2) {
        return readFile2List(getFileByPath(str), i, i2, str2);
    }

    public static List<String> readFile2List(File file, int i, int i2) {
        return readFile2List(file, i, i2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> readFile2List(java.io.File r6, int r7, int r8, java.lang.String r9) {
        /*
            boolean r0 = isFileExists(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            if (r7 <= r8) goto L_0x000b
            return r1
        L_0x000b:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x0055, IOException -> 0x0057
            r0.<init>()     // Catch: all -> 0x0055, IOException -> 0x0057
            boolean r2 = isSpace(r9)     // Catch: all -> 0x0055, IOException -> 0x0057
            r3 = 1
            if (r2 == 0) goto L_0x0027
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0055, IOException -> 0x0057
            r4.<init>(r6)     // Catch: all -> 0x0055, IOException -> 0x0057
            r2.<init>(r4)     // Catch: all -> 0x0055, IOException -> 0x0057
            r9.<init>(r2)     // Catch: all -> 0x0055, IOException -> 0x0057
            goto L_0x0037
        L_0x0027:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0055, IOException -> 0x0057
            r5.<init>(r6)     // Catch: all -> 0x0055, IOException -> 0x0057
            r4.<init>(r5, r9)     // Catch: all -> 0x0055, IOException -> 0x0057
            r2.<init>(r4)     // Catch: all -> 0x0055, IOException -> 0x0057
            r9 = r2
        L_0x0037:
            java.lang.String r6 = r9.readLine()     // Catch: IOException -> 0x0053, all -> 0x0067
            if (r6 == 0) goto L_0x004a
            if (r3 <= r8) goto L_0x0040
            goto L_0x004a
        L_0x0040:
            if (r7 > r3) goto L_0x0047
            if (r3 > r8) goto L_0x0047
            r0.add(r6)     // Catch: IOException -> 0x0053, all -> 0x0067
        L_0x0047:
            int r3 = r3 + 1
            goto L_0x0037
        L_0x004a:
            r9.close()     // Catch: IOException -> 0x004e
            goto L_0x0052
        L_0x004e:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0052:
            return r0
        L_0x0053:
            r6 = move-exception
            goto L_0x0059
        L_0x0055:
            r6 = move-exception
            goto L_0x0069
        L_0x0057:
            r6 = move-exception
            r9 = r1
        L_0x0059:
            r6.printStackTrace()     // Catch: all -> 0x0067
            if (r9 == 0) goto L_0x0066
            r9.close()     // Catch: IOException -> 0x0062
            goto L_0x0066
        L_0x0062:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0066:
            return r1
        L_0x0067:
            r6 = move-exception
            r1 = r9
        L_0x0069:
            if (r1 == 0) goto L_0x0073
            r1.close()     // Catch: IOException -> 0x006f
            goto L_0x0073
        L_0x006f:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0073:
            goto L_0x0075
        L_0x0074:
            throw r6
        L_0x0075:
            goto L_0x0074
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileIOUtils.readFile2List(java.io.File, int, int, java.lang.String):java.util.List");
    }

    public static String readFile2String(String str) {
        return readFile2String(getFileByPath(str), (String) null);
    }

    public static String readFile2String(String str, String str2) {
        return readFile2String(getFileByPath(str), str2);
    }

    public static String readFile2String(File file) {
        return readFile2String(file, (String) null);
    }

    public static String readFile2String(File file, String str) {
        byte[] readFile2BytesByStream = readFile2BytesByStream(file);
        if (readFile2BytesByStream == null) {
            return null;
        }
        if (isSpace(str)) {
            return new String(readFile2BytesByStream);
        }
        try {
            return new String(readFile2BytesByStream, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static byte[] readFile2BytesByStream(String str) {
        return readFile2BytesByStream(getFileByPath(str), (OnProgressUpdateListener) null);
    }

    public static byte[] readFile2BytesByStream(File file) {
        return readFile2BytesByStream(file, (OnProgressUpdateListener) null);
    }

    public static byte[] readFile2BytesByStream(String str, OnProgressUpdateListener onProgressUpdateListener) {
        return readFile2BytesByStream(getFileByPath(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] readFile2BytesByStream(java.io.File r10, com.blankj.utilcode.util.FileIOUtils.OnProgressUpdateListener r11) {
        /*
            boolean r0 = isFileExists(r10)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: FileNotFoundException -> 0x0096
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: FileNotFoundException -> 0x0096
            r2.<init>(r10)     // Catch: FileNotFoundException -> 0x0096
            int r10 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: FileNotFoundException -> 0x0096
            r0.<init>(r2, r10)     // Catch: FileNotFoundException -> 0x0096
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0067, IOException -> 0x006a
            r10.<init>()     // Catch: all -> 0x0067, IOException -> 0x006a
            int r2 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: IOException -> 0x0065, all -> 0x0082
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0065, all -> 0x0082
            r3 = -1
            r4 = 0
            if (r11 != 0) goto L_0x002d
        L_0x0021:
            int r11 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: IOException -> 0x0065, all -> 0x0082
            int r11 = r0.read(r2, r4, r11)     // Catch: IOException -> 0x0065, all -> 0x0082
            if (r11 == r3) goto L_0x0050
            r10.write(r2, r4, r11)     // Catch: IOException -> 0x0065, all -> 0x0082
            goto L_0x0021
        L_0x002d:
            int r5 = r0.available()     // Catch: IOException -> 0x0065, all -> 0x0082
            double r5 = (double) r5     // Catch: IOException -> 0x0065, all -> 0x0082
            r7 = 0
            r11.onProgressUpdate(r7)     // Catch: IOException -> 0x0065, all -> 0x0082
            r7 = 0
        L_0x0038:
            int r8 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: IOException -> 0x0065, all -> 0x0082
            int r8 = r0.read(r2, r4, r8)     // Catch: IOException -> 0x0065, all -> 0x0082
            if (r8 == r3) goto L_0x0050
            r10.write(r2, r4, r8)     // Catch: IOException -> 0x0065, all -> 0x0082
            int r7 = r7 + r8
            double r8 = (double) r7
            java.lang.Double.isNaN(r8)
            java.lang.Double.isNaN(r5)
            double r8 = r8 / r5
            r11.onProgressUpdate(r8)     // Catch: IOException -> 0x0065, all -> 0x0082
            goto L_0x0038
        L_0x0050:
            byte[] r11 = r10.toByteArray()     // Catch: IOException -> 0x0065, all -> 0x0082
            r0.close()     // Catch: IOException -> 0x0058
            goto L_0x005c
        L_0x0058:
            r0 = move-exception
            r0.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x005c:
            r10.close()     // Catch: IOException -> 0x0060
            goto L_0x0064
        L_0x0060:
            r10 = move-exception
            r10.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x0064:
            return r11
        L_0x0065:
            r11 = move-exception
            goto L_0x006c
        L_0x0067:
            r11 = move-exception
            r10 = r1
            goto L_0x0083
        L_0x006a:
            r11 = move-exception
            r10 = r1
        L_0x006c:
            r11.printStackTrace()     // Catch: all -> 0x0082
            r0.close()     // Catch: IOException -> 0x0073
            goto L_0x0077
        L_0x0073:
            r11 = move-exception
            r11.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x0077:
            if (r10 == 0) goto L_0x0081
            r10.close()     // Catch: IOException -> 0x007d
            goto L_0x0081
        L_0x007d:
            r10 = move-exception
            r10.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x0081:
            return r1
        L_0x0082:
            r11 = move-exception
        L_0x0083:
            r0.close()     // Catch: IOException -> 0x0087
            goto L_0x008b
        L_0x0087:
            r0 = move-exception
            r0.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x008b:
            if (r10 == 0) goto L_0x0095
            r10.close()     // Catch: IOException -> 0x0091
            goto L_0x0095
        L_0x0091:
            r10 = move-exception
            r10.printStackTrace()     // Catch: FileNotFoundException -> 0x0096
        L_0x0095:
            throw r11     // Catch: FileNotFoundException -> 0x0096
        L_0x0096:
            r10 = move-exception
            r10.printStackTrace()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileIOUtils.readFile2BytesByStream(java.io.File, com.blankj.utilcode.util.FileIOUtils$OnProgressUpdateListener):byte[]");
    }

    public static byte[] readFile2BytesByChannel(String str) {
        return readFile2BytesByChannel(getFileByPath(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static byte[] readFile2BytesByChannel(File file) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        try {
            if (!isFileExists(file)) {
                return null;
            }
            try {
                fileChannel = new RandomAccessFile(file, "r").getChannel();
                try {
                    ByteBuffer allocate = ByteBuffer.allocate((int) fileChannel.size());
                    do {
                    } while (fileChannel.read(allocate) > 0);
                    byte[] array = allocate.array();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return array;
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e5) {
                e = e5;
                fileChannel = null;
            } catch (Throwable th2) {
                th = th2;
                file = 0;
                if (file != 0) {
                    try {
                        file.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static byte[] readFile2BytesByMap(String str) {
        return readFile2BytesByMap(getFileByPath(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] readFile2BytesByMap(java.io.File r9) {
        /*
            boolean r0 = isFileExists(r9)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: all -> 0x0039, IOException -> 0x003c
            java.lang.String r2 = "r"
            r0.<init>(r9, r2)     // Catch: all -> 0x0039, IOException -> 0x003c
            java.nio.channels.FileChannel r9 = r0.getChannel()     // Catch: all -> 0x0039, IOException -> 0x003c
            long r2 = r9.size()     // Catch: IOException -> 0x0037, all -> 0x004c
            int r0 = (int) r2     // Catch: IOException -> 0x0037, all -> 0x004c
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: IOException -> 0x0037, all -> 0x004c
            r5 = 0
            long r7 = (long) r0     // Catch: IOException -> 0x0037, all -> 0x004c
            r3 = r9
            java.nio.MappedByteBuffer r2 = r3.map(r4, r5, r7)     // Catch: IOException -> 0x0037, all -> 0x004c
            java.nio.MappedByteBuffer r2 = r2.load()     // Catch: IOException -> 0x0037, all -> 0x004c
            byte[] r3 = new byte[r0]     // Catch: IOException -> 0x0037, all -> 0x004c
            r4 = 0
            r2.get(r3, r4, r0)     // Catch: IOException -> 0x0037, all -> 0x004c
            if (r9 == 0) goto L_0x0036
            r9.close()     // Catch: IOException -> 0x0032
            goto L_0x0036
        L_0x0032:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0036:
            return r3
        L_0x0037:
            r0 = move-exception
            goto L_0x003e
        L_0x0039:
            r0 = move-exception
            r9 = r1
            goto L_0x004d
        L_0x003c:
            r0 = move-exception
            r9 = r1
        L_0x003e:
            r0.printStackTrace()     // Catch: all -> 0x004c
            if (r9 == 0) goto L_0x004b
            r9.close()     // Catch: IOException -> 0x0047
            goto L_0x004b
        L_0x0047:
            r9 = move-exception
            r9.printStackTrace()
        L_0x004b:
            return r1
        L_0x004c:
            r0 = move-exception
        L_0x004d:
            if (r9 == 0) goto L_0x0057
            r9.close()     // Catch: IOException -> 0x0053
            goto L_0x0057
        L_0x0053:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0057:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileIOUtils.readFile2BytesByMap(java.io.File):byte[]");
    }

    public static void setBufferSize(int i) {
        sBufferSize = i;
    }

    private static File getFileByPath(String str) {
        if (isSpace(str)) {
            return null;
        }
        return new File(str);
    }

    private static boolean createOrExistsFile(String str) {
        return createOrExistsFile(getFileByPath(str));
    }

    private static boolean createOrExistsFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static boolean createOrExistsDir(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    private static boolean isFileExists(File file) {
        return file != null && file.exists();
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] is2Bytes(java.io.InputStream r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0032, IOException -> 0x0037
            r1.<init>()     // Catch: all -> 0x0032, IOException -> 0x0037
            int r2 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: IOException -> 0x0030, all -> 0x004f
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x004f
        L_0x000d:
            int r3 = com.blankj.utilcode.util.FileIOUtils.sBufferSize     // Catch: IOException -> 0x0030, all -> 0x004f
            r4 = 0
            int r3 = r7.read(r2, r4, r3)     // Catch: IOException -> 0x0030, all -> 0x004f
            r5 = -1
            if (r3 == r5) goto L_0x001b
            r1.write(r2, r4, r3)     // Catch: IOException -> 0x0030, all -> 0x004f
            goto L_0x000d
        L_0x001b:
            byte[] r0 = r1.toByteArray()     // Catch: IOException -> 0x0030, all -> 0x004f
            r7.close()     // Catch: IOException -> 0x0023
            goto L_0x0027
        L_0x0023:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0027:
            r1.close()     // Catch: IOException -> 0x002b
            goto L_0x002f
        L_0x002b:
            r7 = move-exception
            r7.printStackTrace()
        L_0x002f:
            return r0
        L_0x0030:
            r2 = move-exception
            goto L_0x0039
        L_0x0032:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x0050
        L_0x0037:
            r2 = move-exception
            r1 = r0
        L_0x0039:
            r2.printStackTrace()     // Catch: all -> 0x004f
            r7.close()     // Catch: IOException -> 0x0040
            goto L_0x0044
        L_0x0040:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0044:
            if (r1 == 0) goto L_0x004e
            r1.close()     // Catch: IOException -> 0x004a
            goto L_0x004e
        L_0x004a:
            r7 = move-exception
            r7.printStackTrace()
        L_0x004e:
            return r0
        L_0x004f:
            r0 = move-exception
        L_0x0050:
            r7.close()     // Catch: IOException -> 0x0054
            goto L_0x0058
        L_0x0054:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0058:
            if (r1 == 0) goto L_0x0062
            r1.close()     // Catch: IOException -> 0x005e
            goto L_0x0062
        L_0x005e:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0062:
            goto L_0x0064
        L_0x0063:
            throw r0
        L_0x0064:
            goto L_0x0063
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileIOUtils.is2Bytes(java.io.InputStream):byte[]");
    }
}
