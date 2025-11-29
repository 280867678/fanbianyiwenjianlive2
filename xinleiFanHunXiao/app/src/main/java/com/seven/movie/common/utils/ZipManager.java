package com.seven.movie.common.utils;

import android.util.Log;
import com.common.use.util.FileUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes9.dex */
public class ZipManager {
    private static final int BUFFER = 102400;
    private static final String TAG = "ZipManager";

    private static byte[] creatBuffBytes() {
        return new byte[4096];
    }

    public static void unzip(String str, String str2) {
        StringBuilder sb;
        ZipInputStream zipInputStream;
        FileInputStream fileInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2;
        System.out.println("unzip -->> zipFile  " + str + "   \n  unZipDir  " + str2);
        deleteDir(str2);
        dirChecker(str2);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                zipInputStream = new ZipInputStream(fileInputStream);
                try {
                    byte[] bArr = new byte[16384];
                    while (true) {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            break;
                        } else if (nextEntry.isDirectory()) {
                            dirChecker(nextEntry.getName());
                        } else {
                            try {
                                File file = new File(str2 + "/" + nextEntry.getName());
                                System.out.println("unzip -->> entry file " + file.getAbsolutePath());
                                if (!file.exists()) {
                                    file.getParentFile().mkdirs();
                                }
                                fileOutputStream2 = new FileOutputStream(file);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                    while (true) {
                                        try {
                                            int read = zipInputStream.read(bArr);
                                            if (read == -1) {
                                                break;
                                            }
                                            bufferedOutputStream.write(bArr, 0, read);
                                        } catch (Exception e2) {
                                            e = e2;
                                            fileOutputStream = fileOutputStream2;
                                            try {
                                                e.printStackTrace();
                                                IOUtils.closeQuietly(zipInputStream, bufferedOutputStream, fileOutputStream);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bufferedOutputStream2 = bufferedOutputStream;
                                                fileOutputStream2 = fileOutputStream;
                                                IOUtils.closeQuietly(zipInputStream, bufferedOutputStream2, fileOutputStream2);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedOutputStream2 = bufferedOutputStream;
                                            IOUtils.closeQuietly(zipInputStream, bufferedOutputStream2, fileOutputStream2);
                                            throw th;
                                        }
                                    }
                                    fileOutputStream2.getFD().sync();
                                    IOUtils.closeQuietly(zipInputStream, bufferedOutputStream, fileOutputStream2);
                                } catch (Exception e3) {
                                    e = e3;
                                    fileOutputStream = fileOutputStream2;
                                    bufferedOutputStream = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                bufferedOutputStream = null;
                                fileOutputStream = null;
                            } catch (Throwable th5) {
                                th = th5;
                                fileOutputStream2 = null;
                            }
                        }
                    }
                    System.out.println("unzip -->> success !!");
                    IOUtils.closeQuietly(zipInputStream, fileInputStream);
                    sb = new StringBuilder();
                } catch (Exception unused) {
                    IOUtils.closeQuietly(zipInputStream, fileInputStream);
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append("/META-INF");
                    deleteDir(sb.toString());
                } catch (Throwable th6) {
                    th = th6;
                    IOUtils.closeQuietly(zipInputStream, fileInputStream);
                    deleteDir(str2 + "/META-INF");
                    throw th;
                }
            } catch (Exception unused2) {
                zipInputStream = null;
            } catch (Throwable th7) {
                th = th7;
                zipInputStream = null;
            }
        } catch (Exception unused3) {
            zipInputStream = null;
            fileInputStream = null;
        } catch (Throwable th8) {
            th = th8;
            fileInputStream = null;
            zipInputStream = null;
        }
        sb.append(str2);
        sb.append("/META-INF");
        deleteDir(sb.toString());
    }

    private static void dirChecker(String str) {
        File file = new File(str);
        if (!file.isDirectory()) {
            file.mkdirs();
        }
    }

    public static void deleteDir(String str) {
        deleteFile(new File(str));
    }

    public static boolean deleteFile(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteFile(file2);
            }
        }
        return delFileInternal(file);
    }

    public static boolean deleteFile(String str) {
        return delFileInternal(new File(str));
    }

    private static boolean delFileInternal(File file) {
        if (file == null || !file.exists() || (file.isDirectory() && file.length() != 0)) {
            return false;
        }
        boolean delete = file.delete();
        for (int i = 3; !delete && i != 0; i--) {
            delete = file.delete();
        }
        return delete;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static void extraZipEntry(File file, String[] strArr, String[] strArr2) throws IOException {
        Throwable th;
        ZipFile zipFile;
        IOException e;
        InputStream inputStream = 0;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (IOException e2) {
                throw e2;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
        try {
            byte[] creatBuffBytes = creatBuffBytes();
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                try {
                    inputStream = zipFile.getInputStream(zipFile.getEntry(strArr[i]));
                } catch (IOException e3) {
                    e = e3;
                    inputStream = 0;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
                try {
                    inputStream = new FileOutputStream(strArr2[i]);
                    while (true) {
                        try {
                            int read = inputStream.read(creatBuffBytes);
                            if (read <= 0) {
                                break;
                            }
                            inputStream.write(creatBuffBytes, 0, read);
                        } catch (IOException e4) {
                            e = e4;
                            inputStream = inputStream;
                            inputStream = inputStream;
                            try {
                                throw e;
                            } catch (Throwable th4) {
                                th = th4;
                                IOUtils.closeQuietly((Closeable[]) new Closeable[]{inputStream, inputStream});
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            IOUtils.closeQuietly((Closeable[]) new Closeable[]{inputStream, inputStream});
                            throw th;
                        }
                    }
                    IOUtils.closeQuietly((Closeable[]) new Closeable[]{inputStream, inputStream});
                } catch (IOException e5) {
                    e = e5;
                    inputStream = 0;
                } catch (Throwable th6) {
                    th = th6;
                    IOUtils.closeQuietly((Closeable[]) new Closeable[]{inputStream, inputStream});
                    throw th;
                }
            }
            IOUtils.closeQuietly(zipFile);
        } catch (IOException e6) {
        } catch (Throwable th7) {
            th = th7;
            IOUtils.closeQuietly(zipFile);
            throw th;
        }
    }

    public static void replaceZipEntry(File file, String[] strArr, String[] strArr2) throws IOException {
        ZipOutputStream zipOutputStream;
        ZipInputStream zipInputStream;
        FileOutputStream fileOutputStream;
        IOException e;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        IOException e2;
        File createTempFile = File.createTempFile(file.getName(), null);
        createTempFile.delete();
        createTempFile.deleteOnExit();
        FileUtils.copyFile(file, createTempFile);
        try {
            fileInputStream = new FileInputStream(createTempFile);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException e3) {
                e = e3;
                fileInputStream = fileInputStream;
                fileOutputStream = null;
                zipInputStream = null;
                zipOutputStream = null;
                try {
                    e.printStackTrace();
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                    createTempFile.delete();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                zipInputStream = null;
                zipOutputStream = null;
                IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                createTempFile.delete();
                throw th;
            }
            try {
                zipInputStream = new ZipInputStream(fileInputStream);
                try {
                    zipOutputStream = new ZipOutputStream(fileOutputStream);
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        int length = strArr == null ? 0 : strArr.length;
                        byte[] creatBuffBytes = creatBuffBytes();
                        int i = 0;
                        while (nextEntry != null) {
                            String name = nextEntry.getName();
                            if (!(length == 0 || i == length)) {
                                int i2 = -1;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        break;
                                    } else if (strArr[i3].equals(name)) {
                                        i2 = i3;
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                                if (i2 >= 0) {
                                    try {
                                        zipOutputStream.putNextEntry(new ZipEntry(name));
                                        fileInputStream2 = new FileInputStream(strArr2[i2]);
                                        while (true) {
                                            try {
                                                try {
                                                    int read = fileInputStream2.read(creatBuffBytes);
                                                    if (read <= 0) {
                                                        break;
                                                    }
                                                    zipOutputStream.write(creatBuffBytes, 0, read);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    IOUtils.closeQuietly((InputStream) fileInputStream2);
                                                    throw th;
                                                }
                                            } catch (IOException e4) {
                                                e2 = e4;
                                                e2.printStackTrace();
                                                throw e2;
                                            }
                                        }
                                        zipOutputStream.closeEntry();
                                        IOUtils.closeQuietly((InputStream) fileInputStream2);
                                        i++;
                                        nextEntry = zipInputStream.getNextEntry();
                                    } catch (IOException e5) {
                                        e2 = e5;
                                        fileInputStream2 = null;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileInputStream2 = null;
                                        IOUtils.closeQuietly((InputStream) fileInputStream2);
                                        throw th;
                                    }
                                }
                            }
                            zipOutputStream.putNextEntry(new ZipEntry(name));
                            while (true) {
                                int read2 = zipInputStream.read(creatBuffBytes);
                                if (read2 <= 0) {
                                    break;
                                }
                                zipOutputStream.write(creatBuffBytes, 0, read2);
                            }
                            zipOutputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        }
                        zipOutputStream.finish();
                        IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                        createTempFile.delete();
                    } catch (IOException e6) {
                        e = e6;
                        fileInputStream = fileInputStream;
                        e.printStackTrace();
                        throw e;
                    } catch (Throwable th6) {
                        th = th6;
                        IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                        createTempFile.delete();
                        throw th;
                    }
                } catch (IOException e7) {
                    e = e7;
                    fileInputStream = fileInputStream;
                    zipOutputStream = null;
                    e.printStackTrace();
                    throw e;
                } catch (Throwable th7) {
                    th = th7;
                    zipOutputStream = null;
                    IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                    createTempFile.delete();
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
                fileInputStream = fileInputStream;
                zipInputStream = null;
                zipOutputStream = null;
                e.printStackTrace();
                throw e;
            } catch (Throwable th8) {
                th = th8;
                zipInputStream = null;
                zipOutputStream = null;
                IOUtils.closeQuietly(zipInputStream, zipOutputStream, fileInputStream, fileOutputStream);
                createTempFile.delete();
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            fileInputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[Catch: all -> 0x0095, IOException -> 0x0098, TryCatch #11 {IOException -> 0x0098, all -> 0x0095, blocks: (B:14:0x0035, B:17:0x003d, B:18:0x003e, B:20:0x0045, B:23:0x004d, B:25:0x0051, B:28:0x005b, B:31:0x0061, B:32:0x0068, B:33:0x0070, B:35:0x0076, B:36:0x007a, B:37:0x0082), top: B:79:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[Catch: all -> 0x0095, IOException -> 0x0098, TryCatch #11 {IOException -> 0x0098, all -> 0x0095, blocks: (B:14:0x0035, B:17:0x003d, B:18:0x003e, B:20:0x0045, B:23:0x004d, B:25:0x0051, B:28:0x005b, B:31:0x0061, B:32:0x0068, B:33:0x0070, B:35:0x0076, B:36:0x007a, B:37:0x0082), top: B:79:0x0035 }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void deleteZipEntry(File file, String[] strArr) {
        File file2;
        ZipOutputStream zipOutputStream;
        OutputStream outputStream;
        FileInputStream fileInputStream;
        IOException e;
        OutputStream outputStream2;
        char c;
        char c2;
        OutputStream outputStream3;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        boolean z;
        Exception e2;
        ZipInputStream zipInputStream2 = null;
        try {
            file2 = File.createTempFile(file.getName(), null);
        } catch (Exception e3) {
            e2 = e3;
            file2 = null;
        }
        try {
            file2.delete();
            file2.deleteOnExit();
            FileUtils.copyFile(file, file2);
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            fileInputStream = new FileInputStream(file2);
            outputStream = new FileOutputStream(file);
            try {
                zipInputStream = new ZipInputStream(fileInputStream);
            } catch (IOException e5) {
                e = e5;
                zipOutputStream = null;
                outputStream = outputStream;
            } catch (Throwable th) {
                th = th;
                zipOutputStream = null;
            }
            try {
                zipOutputStream = new ZipOutputStream(outputStream);
                try {
                    nextEntry = zipInputStream.getNextEntry();
                    if (strArr != null) {
                    }
                    byte[] creatBuffBytes = creatBuffBytes();
                    int i = 0;
                    while (nextEntry != null) {
                    }
                    zipOutputStream.finish();
                    IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, fileInputStream, outputStream});
                } catch (IOException e6) {
                    e = e6;
                    zipInputStream2 = zipInputStream;
                    outputStream = outputStream;
                    try {
                        e.printStackTrace();
                        IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, zipOutputStream, fileInputStream, outputStream});
                        file2.delete();
                    } catch (Throwable th2) {
                        th = th2;
                        c2 = 2;
                        c = 3;
                        outputStream2 = outputStream;
                        Closeable[] closeableArr = new Closeable[4];
                        closeableArr[0] = zipInputStream2;
                        closeableArr[1] = zipOutputStream;
                        closeableArr[c2] = fileInputStream;
                        closeableArr[c] = outputStream2;
                        IOUtils.closeQuietly(closeableArr);
                        file2.delete();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    zipInputStream2 = zipInputStream;
                    c2 = 2;
                    c = 3;
                    outputStream2 = outputStream;
                    Closeable[] closeableArr2 = new Closeable[4];
                    closeableArr2[0] = zipInputStream2;
                    closeableArr2[1] = zipOutputStream;
                    closeableArr2[c2] = fileInputStream;
                    closeableArr2[c] = outputStream2;
                    IOUtils.closeQuietly(closeableArr2);
                    file2.delete();
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
                zipOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                zipOutputStream = null;
                c = 3;
                zipInputStream2 = zipInputStream;
                c2 = 2;
                outputStream2 = outputStream;
                Closeable[] closeableArr22 = new Closeable[4];
                closeableArr22[0] = zipInputStream2;
                closeableArr22[1] = zipOutputStream;
                closeableArr22[c2] = fileInputStream;
                closeableArr22[c] = outputStream2;
                IOUtils.closeQuietly(closeableArr22);
                file2.delete();
                throw th;
            }
            file2.delete();
        }
        try {
            fileInputStream = new FileInputStream(file2);
        } catch (IOException e8) {
            e = e8;
            fileInputStream = null;
            outputStream3 = null;
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
            outputStream = null;
        }
        try {
            outputStream = new FileOutputStream(file);
            zipInputStream = new ZipInputStream(fileInputStream);
            zipOutputStream = new ZipOutputStream(outputStream);
            nextEntry = zipInputStream.getNextEntry();
            int length = strArr != null ? 0 : strArr.length;
            byte[] creatBuffBytes2 = creatBuffBytes();
            int i2 = 0;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!(length == 0 || i2 == length)) {
                    int length2 = strArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            z = false;
                            break;
                        } else if (strArr[i3].equals(name)) {
                            z = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (z) {
                        nextEntry = zipInputStream.getNextEntry();
                        i2++;
                    }
                }
                zipOutputStream.putNextEntry(new ZipEntry(name));
                while (true) {
                    int read = zipInputStream.read(creatBuffBytes2);
                    if (read <= 0) {
                        break;
                    }
                    zipOutputStream.write(creatBuffBytes2, 0, read);
                }
                zipOutputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            zipOutputStream.finish();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, fileInputStream, outputStream});
        } catch (IOException e9) {
            e = e9;
            outputStream3 = null;
            zipOutputStream = outputStream3;
            outputStream = outputStream3;
            e.printStackTrace();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, zipOutputStream, fileInputStream, outputStream});
            file2.delete();
        } catch (Throwable th6) {
            th = th6;
            outputStream = 0;
            zipOutputStream = outputStream;
            c2 = 2;
            c = 3;
            outputStream2 = outputStream;
            Closeable[] closeableArr222 = new Closeable[4];
            closeableArr222[0] = zipInputStream2;
            closeableArr222[1] = zipOutputStream;
            closeableArr222[c2] = fileInputStream;
            closeableArr222[c] = outputStream2;
            IOUtils.closeQuietly(closeableArr222);
            file2.delete();
            throw th;
        }
        file2.delete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void deleteZipEntry2(File file, String[] strArr) {
        IOException e;
        ZipOutputStream zipOutputStream;
        OutputStream outputStream;
        ?? r7;
        File file2;
        ZipInputStream zipInputStream;
        OutputStream outputStream2;
        boolean z;
        ZipInputStream zipInputStream2 = null;
        try {
            file2 = File.createTempFile(file.getName(), null);
            try {
                file2.delete();
                file2.deleteOnExit();
                FileUtils.copyFile(file, file2);
                r7 = new FileInputStream(file2);
            } catch (IOException e2) {
                e = e2;
                r7 = null;
                outputStream2 = r7;
                zipOutputStream = outputStream2;
                outputStream = outputStream2;
                try {
                    e.printStackTrace();
                    IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, zipOutputStream, r7, outputStream});
                    if (file2 == null) {
                        return;
                    }
                    file2.delete();
                } catch (Throwable th) {
                    th = th;
                    zipInputStream = zipInputStream2;
                    IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, r7, outputStream});
                    if (file2 != null) {
                        file2.delete();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                zipInputStream = null;
                r7 = null;
                outputStream = r7;
                zipOutputStream = outputStream;
                IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, r7, outputStream});
                if (file2 != null) {
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            file2 = null;
            r7 = null;
        } catch (Throwable th3) {
            th = th3;
            zipInputStream = null;
            file2 = null;
            r7 = null;
        }
        try {
            outputStream = new FileOutputStream(file);
            try {
                zipInputStream = new ZipInputStream(r7);
                try {
                    zipOutputStream = new ZipOutputStream(outputStream);
                } catch (IOException e4) {
                    e = e4;
                    zipOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    zipOutputStream = null;
                }
            } catch (IOException e5) {
                e = e5;
                zipOutputStream = null;
                outputStream = outputStream;
            } catch (Throwable th5) {
                th = th5;
                zipInputStream = null;
                zipOutputStream = null;
            }
        } catch (IOException e6) {
            e = e6;
            outputStream2 = null;
            zipOutputStream = outputStream2;
            outputStream = outputStream2;
            e.printStackTrace();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, zipOutputStream, r7, outputStream});
            if (file2 == null) {
            }
            file2.delete();
        } catch (Throwable th6) {
            th = th6;
            zipInputStream = null;
            outputStream = 0;
            zipOutputStream = outputStream;
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, r7, outputStream});
            if (file2 != null) {
            }
            throw th;
        }
        try {
            byte[] creatBuffBytes = creatBuffBytes();
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else if (strArr[i].equals(name)) {
                        z = true;
                        break;
                    } else {
                        i++;
                    }
                }
                if (!z) {
                    zipOutputStream.putNextEntry(new ZipEntry(name));
                    while (true) {
                        int read = zipInputStream.read(creatBuffBytes);
                        if (read <= 0) {
                            break;
                        }
                        zipOutputStream.write(creatBuffBytes, 0, read);
                    }
                    zipOutputStream.closeEntry();
                }
            }
            zipOutputStream.finish();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, r7, outputStream});
            if (file2 == null) {
                return;
            }
        } catch (IOException e7) {
            e = e7;
            zipInputStream2 = zipInputStream;
            outputStream = outputStream;
            e.printStackTrace();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, zipOutputStream, r7, outputStream});
            if (file2 == null) {
            }
            file2.delete();
        } catch (Throwable th7) {
            th = th7;
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, zipOutputStream, r7, outputStream});
            if (file2 != null) {
            }
            throw th;
        }
        file2.delete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.zip.ZipOutputStream] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void deleteZipEntry3(File file, String[] strArr) {
        IOException e;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        ?? r7;
        File file2;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4;
        FileOutputStream fileOutputStream5;
        boolean z;
        ZipInputStream zipInputStream = null;
        try {
            file2 = File.createTempFile(file.getName(), null);
        } catch (IOException e2) {
            e = e2;
            file2 = null;
            fileOutputStream4 = null;
        } catch (Throwable th) {
            th = th;
            file2 = null;
            fileOutputStream5 = null;
        }
        try {
            file2.delete();
            file2.deleteOnExit();
            Files.copy(Paths.get(file.getAbsolutePath(), new String[0]), Paths.get(file2.getAbsolutePath(), new String[0]), new CopyOption[0]);
            r7 = new FileInputStream(file2);
            try {
                fileOutputStream2 = new FileOutputStream(file);
                try {
                    ZipInputStream zipInputStream2 = new ZipInputStream(r7);
                    try {
                        fileOutputStream = new ZipOutputStream(fileOutputStream2);
                        try {
                            byte[] creatBuffBytes = creatBuffBytes();
                            for (ZipEntry nextEntry = zipInputStream2.getNextEntry(); nextEntry != null; nextEntry = zipInputStream2.getNextEntry()) {
                                String name = nextEntry.getName();
                                int length = strArr.length;
                                int i = 0;
                                while (true) {
                                    if (i >= length) {
                                        z = false;
                                        break;
                                    } else if (name.endsWith(strArr[i])) {
                                        System.out.println(name);
                                        z = true;
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                                if (!z) {
                                    fileOutputStream.putNextEntry(new ZipEntry(name));
                                    while (true) {
                                        int read = zipInputStream2.read(creatBuffBytes);
                                        if (read <= 0) {
                                            break;
                                        }
                                        fileOutputStream.write(creatBuffBytes, 0, read);
                                    }
                                    fileOutputStream.closeEntry();
                                }
                            }
                            fileOutputStream.finish();
                            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream2, fileOutputStream, r7, fileOutputStream2});
                            if (file2 == null) {
                                return;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            zipInputStream = zipInputStream2;
                            r7 = r7;
                            fileOutputStream = fileOutputStream;
                            try {
                                e.printStackTrace();
                                IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
                                if (file2 == null) {
                                }
                                file2.delete();
                            } catch (Throwable th2) {
                                th = th2;
                                IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
                                if (file2 != null) {
                                    file2.delete();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            zipInputStream = zipInputStream2;
                            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
                            if (file2 != null) {
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        fileOutputStream = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = 0;
                    }
                } catch (IOException e5) {
                    e = e5;
                    fileOutputStream = null;
                    r7 = r7;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                }
            } catch (IOException e6) {
                e = e6;
                fileOutputStream2 = null;
                fileOutputStream3 = r7;
                fileOutputStream = fileOutputStream2;
                r7 = fileOutputStream3;
                e.printStackTrace();
                IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
                if (file2 == null) {
                    return;
                }
                file2.delete();
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream2 = null;
                r7 = r7;
                fileOutputStream = fileOutputStream2;
                IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
                if (file2 != null) {
                }
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            fileOutputStream4 = null;
            fileOutputStream2 = fileOutputStream4;
            fileOutputStream3 = fileOutputStream4;
            fileOutputStream = fileOutputStream2;
            r7 = fileOutputStream3;
            e.printStackTrace();
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
            if (file2 == null) {
            }
            file2.delete();
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream5 = null;
            fileOutputStream2 = fileOutputStream5;
            r7 = fileOutputStream5;
            fileOutputStream = fileOutputStream2;
            IOUtils.closeQuietly((Closeable[]) new Closeable[]{zipInputStream, fileOutputStream, r7, fileOutputStream2});
            if (file2 != null) {
            }
            throw th;
        }
        file2.delete();
    }

    public static void deleteEntryDir(File file, String str) throws IOException {
        IOException e;
        ZipOutputStream zipOutputStream;
        ZipInputStream zipInputStream = null;
        File createTempFile = File.createTempFile(file.getName(), null);
        createTempFile.delete();
        createTempFile.deleteOnExit();
        FileUtils.copyFile(file, createTempFile);
        try {
            zipInputStream = new ZipInputStream(new FileInputStream(createTempFile));
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
            } catch (IOException e2) {
                e = e2;
                zipOutputStream = null;
            } catch (Throwable th) {
                th = th;
                zipOutputStream = null;
            }
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                zipInputStream.close();
                byte[] creatBuffBytes = creatBuffBytes();
                while (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (name.startsWith(str)) {
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        zipOutputStream.putNextEntry(new ZipEntry(name));
                        while (true) {
                            int read = zipInputStream.read(creatBuffBytes);
                            if (read <= 0) {
                                break;
                            }
                            zipOutputStream.write(creatBuffBytes, 0, read);
                        }
                        zipOutputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    }
                }
                zipOutputStream.finish();
                IOUtils.closeQuietly(zipInputStream, zipOutputStream);
                createTempFile.delete();
            } catch (IOException e3) {
                e = e3;
                zipInputStream = zipInputStream;
                try {
                    e.printStackTrace();
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.closeQuietly(zipInputStream, zipOutputStream);
                    createTempFile.delete();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                IOUtils.closeQuietly(zipInputStream, zipOutputStream);
                createTempFile.delete();
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            zipOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            zipInputStream = null;
            zipOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void addEntrys(File file, String[] strArr, String[] strArr2) throws IOException {
        Exception e;
        ZipOutputStream zipOutputStream;
        Throwable th;
        ZipInputStream zipInputStream = null;
        File createTempFile = File.createTempFile(file.getName(), null);
        createTempFile.delete();
        createTempFile.deleteOnExit();
        FileUtils.copyFile(file, createTempFile);
        try {
            zipInputStream = new ZipInputStream(new FileInputStream(createTempFile));
            try {
                zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
            } catch (Exception e2) {
                e = e2;
                zipOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                zipOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            zipOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            zipInputStream = null;
            zipOutputStream = null;
        }
        try {
            int length = strArr == null ? 0 : strArr.length;
            byte[] creatBuffBytes = creatBuffBytes();
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                zipOutputStream.putNextEntry(new ZipEntry(nextEntry.getName()));
                while (true) {
                    int read = zipInputStream.read(creatBuffBytes);
                    if (read > 0) {
                        zipOutputStream.write(creatBuffBytes, 0, read);
                    }
                }
                zipOutputStream.closeEntry();
            }
            if (length > 0) {
                for (int i = 0; i < length; i++) {
                    try {
                        try {
                            Log.i("fis2", "mapFiles:" + strArr2[i]);
                            zipOutputStream.putNextEntry(new ZipEntry(strArr[i]));
                            FileInputStream fileInputStream = new FileInputStream(strArr2[i]);
                            while (true) {
                                try {
                                    int read2 = fileInputStream.read(creatBuffBytes);
                                    if (read2 <= 0) {
                                        break;
                                    }
                                    zipOutputStream.write(creatBuffBytes, 0, read2);
                                } catch (IOException e4) {
                                    throw e4;
                                } catch (Throwable th4) {
                                    th = th4;
                                    zipInputStream = fileInputStream;
                                    zipOutputStream.closeEntry();
                                    IOUtils.closeQuietly((InputStream) zipInputStream);
                                    throw th;
                                }
                            }
                            zipOutputStream.closeEntry();
                            IOUtils.closeQuietly((InputStream) fileInputStream);
                        } catch (IOException e5) {
                            throw e5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            }
            zipOutputStream.finish();
            IOUtils.closeQuietly(zipInputStream, zipOutputStream);
            createTempFile.delete();
        } catch (Exception e6) {
            e = e6;
            zipInputStream = zipInputStream;
            try {
                throw e;
            } catch (Throwable th6) {
                th = th6;
                IOUtils.closeQuietly(zipInputStream, zipOutputStream);
                createTempFile.delete();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            IOUtils.closeQuietly(zipInputStream, zipOutputStream);
            createTempFile.delete();
            throw th;
        }
    }
}
