package com.one.cucumber.utils;

import android.media.MediaPlayer;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.SplitFileInfo;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;

/* renamed from: com.one.cucumber.utils.v */
/* loaded from: classes3.dex */
public class C10722v {
    /* renamed from: a */
    public static void m36055a(Object... objArr) {
    }

    /* renamed from: a */
    public static SplitFileInfo m36058a(String str, String str2, int i) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        IOException e;
        Throwable th2;
        int i2;
        SplitFileInfo splitFileInfo = new SplitFileInfo();
        splitFileInfo.setBlockDir(str2);
        File file = new File(str);
        if (i <= 1) {
            splitFileInfo.setOriFilePath(str);
            splitFileInfo.setOriFileSize(file.length());
            ArrayList<SplitFileInfo.Block> arrayList = new ArrayList<>();
            SplitFileInfo.Block block = new SplitFileInfo.Block();
            block.setBlockPath(file.getAbsolutePath());
            block.setLast(true);
            block.setFirst(true);
            block.setSize(file.length());
            block.setStart(0L);
            block.setEnd(file.length());
            block.setIndex(0);
            block.setOriFilePath(str);
            arrayList.add(block);
            splitFileInfo.setBlockPathList(arrayList);
            return splitFileInfo;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    splitFileInfo.setOriFileSize(file.length());
                    splitFileInfo.setOriFilePath(file.getAbsolutePath());
                    ArrayList<SplitFileInfo.Block> arrayList2 = new ArrayList<>();
                    RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "r");
                    try {
                        long length = randomAccessFile3.length();
                        long j = length / i;
                        long j2 = 0;
                        int i3 = 0;
                        while (true) {
                            i2 = i - 1;
                            if (i3 >= i2) {
                                break;
                            }
                            int i4 = i3 + 1;
                            long j3 = i4 * j;
                            long j4 = j2;
                            length = length;
                            randomAccessFile = randomAccessFile3;
                            int i5 = i3;
                            try {
                                j2 = m36057a(str, str2, i3, j4, j3);
                                SplitFileInfo.Block block2 = new SplitFileInfo.Block();
                                File file2 = new File(m36053b(str, str2, i5));
                                block2.setBlockPath(file2.getAbsolutePath());
                                block2.setLast(false);
                                block2.setFirst(i5 == 0);
                                block2.setSize(file2.length());
                                block2.setStart(j4);
                                block2.setEnd(j3);
                                block2.setIndex(i5);
                                block2.setCount(i);
                                block2.setOriFilePath(str);
                                arrayList2.add(block2);
                                i3 = i4;
                                randomAccessFile3 = randomAccessFile;
                            } catch (IOException e2) {
                                e = e2;
                                randomAccessFile2 = randomAccessFile;
                                e.printStackTrace();
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                return splitFileInfo;
                            } catch (Throwable th3) {
                                th2 = th3;
                                th = th2;
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        long j5 = length;
                        randomAccessFile = randomAccessFile3;
                        long j6 = j2;
                        if (j5 - j6 > 0) {
                            m36057a(str, str2, i2, j6, j5);
                            SplitFileInfo.Block block3 = new SplitFileInfo.Block();
                            File file3 = new File(m36053b(str, str2, i2));
                            block3.setBlockPath(file3.getAbsolutePath());
                            block3.setLast(true);
                            block3.setFirst(false);
                            block3.setSize(file3.length());
                            block3.setStart(j6);
                            block3.setEnd(j5);
                            block3.setIndex(i2);
                            block3.setOriFilePath(str);
                            block3.setCount(i);
                            arrayList2.add(block3);
                        }
                        splitFileInfo.setBlockPathList(arrayList2);
                        randomAccessFile.close();
                    } catch (IOException e4) {
                        e = e4;
                        randomAccessFile = randomAccessFile3;
                    } catch (Throwable th4) {
                        th2 = th4;
                        randomAccessFile = randomAccessFile3;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = randomAccessFile2;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        return splitFileInfo;
    }

    /* renamed from: a */
    private static long m36057a(String str, String str2, int i, long j, long j2) {
        int read;
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        long j3 = 0;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(m36053b(str, str2, i)), "rw");
            byte[] bArr = new byte[1024];
            randomAccessFile.seek(j);
            while (randomAccessFile.getFilePointer() <= j2 && (read = randomAccessFile.read(bArr)) != -1) {
                randomAccessFile2.write(bArr, 0, read);
            }
            j3 = randomAccessFile.getFilePointer();
            randomAccessFile.close();
            randomAccessFile2.close();
            return j3;
        } catch (Exception e) {
            e.printStackTrace();
            return j3;
        }
    }

    /* renamed from: a */
    public static String m36061a(File file) {
        if (!file.exists()) {
            return "";
        }
        String name = file.getName();
        return name.split(name.substring(name.lastIndexOf(".")))[0];
    }

    /* renamed from: b */
    private static String m36053b(String str, String str2, int i) {
        String a = m36061a(new File(str));
        return str2 + a + AbstractC17582d.f55805a + i;
    }

    /* renamed from: a */
    public static float m36060a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return 0.0f;
        }
        return ((((float) file.length()) * 1.0f) / 1024.0f) / 1024.0f;
    }

    /* renamed from: b */
    private static String m36052b(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return "空数据";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        for (Object obj : objArr) {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                sb.append(th.getMessage());
                sb.append("\n");
                sb.append(m36056a(th));
                sb.append("\n");
            } else {
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static int m36054b(String str) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepare();
        } catch (IOException e) {
            e.printStackTrace();
        }
        int duration = mediaPlayer.getDuration();
        mediaPlayer.release();
        return duration;
    }

    /* renamed from: a */
    public static String m36056a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: a */
    private static void m36059a(String str, Object obj) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String fileName = stackTrace[4].getFileName();
        String methodName = stackTrace[4].getMethodName();
        int lineNumber = stackTrace[4].getLineNumber();
        if (str == null) {
            str = fileName + "-VIDEO_UPLOAD";
        }
        String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
        StringBuilder sb = new StringBuilder();
        String obj2 = obj == null ? "LogUtil with null Object" : obj.toString();
        if (obj2 != null) {
            sb.append("(");
            sb.append(fileName);
            sb.append(C16737c.f52579I);
            sb.append(lineNumber);
            sb.append(")  #");
            sb.append(str2);
            sb.append("\n");
            sb.append(obj2);
        }
        String sb2 = sb.toString();
        if (sb2.contains("Exception")) {
            C10624ag.m36653d(str, sb2);
        } else {
            C10624ag.m36660a(str, sb2);
        }
        int i = C8915i.f29184b;
    }

    /* renamed from: c */
    private static void m36051c(String str) {
        String absolutePath = BaseApplication.application().getExternalFilesDir(null).getAbsolutePath();
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(absolutePath + "/VideoUpload/", "upload.txt").getAbsoluteFile(), true), "GBK");
            outputStreamWriter.write("\n\r");
            outputStreamWriter.write("时间：" + new Date() + "\n");
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
