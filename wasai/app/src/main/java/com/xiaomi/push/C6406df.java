package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.tencent.imsdk.BaseConstants;
import com.tencent.qcloud.core.util.IOUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6186a;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.df */
/* loaded from: classes2.dex */
public class C6406df implements AbstractC6186a {

    /* renamed from: a */
    private Context f24256a;

    /* renamed from: a */
    private Handler f24257a;

    /* renamed from: b */
    private String f24258b;

    /* renamed from: c */
    private String f24259c = "";

    /* renamed from: a */
    private static final SimpleDateFormat f24254a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: a */
    public static String f24253a = "/MiPushLog";

    /* renamed from: a */
    private static List<Pair<String, Throwable>> f24255a = Collections.synchronizedList(new ArrayList());

    public C6406df(Context context) {
        this.f24256a = context;
        if (context.getApplicationContext() != null) {
            this.f24256a = context.getApplicationContext();
        }
        this.f24258b = this.f24256a.getPackageName();
        HandlerThread handlerThread = new HandlerThread("Log2FileHandlerThread");
        handlerThread.start();
        this.f24257a = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0188 -> B:108:0x018f). Please submit an issue!!! */
    /* renamed from: a */
    public void m2280a() {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Throwable th;
        Exception e;
        File file;
        File externalFilesDir;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                if (TextUtils.isEmpty(this.f24259c) && (externalFilesDir = this.f24256a.getExternalFilesDir(null)) != null) {
                    this.f24259c = externalFilesDir.getAbsolutePath() + "";
                }
                file = new File(this.f24259c + f24253a);
            } catch (IOException e2) {
                Log.e(this.f24258b, "", e2);
            }
        } catch (Exception e3) {
            e = e3;
            fileLock = null;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            fileLock = null;
            randomAccessFile = null;
        }
        if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
            Log.w(this.f24258b, "Create mipushlog directory fail.");
            return;
        }
        File file2 = new File(file, "log.lock");
        if (!file2.exists() || file2.isDirectory()) {
            file2.createNewFile();
        }
        randomAccessFile = new RandomAccessFile(file2, "rw");
        try {
            fileLock = randomAccessFile.getChannel().lock();
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(file, "log1.txt"), true)));
                    while (!f24255a.isEmpty()) {
                        try {
                            Pair<String, Throwable> remove = f24255a.remove(0);
                            String str = (String) remove.first;
                            if (remove.second != null) {
                                str = (str + IOUtils.LINE_SEPARATOR_UNIX) + Log.getStackTraceString((Throwable) remove.second);
                            }
                            bufferedWriter2.write(str + IOUtils.LINE_SEPARATOR_UNIX);
                        } catch (Exception e4) {
                            e = e4;
                            bufferedWriter = bufferedWriter2;
                            Log.e(this.f24258b, "", e);
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e5) {
                                    Log.e(this.f24258b, "", e5);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e6) {
                                    Log.e(this.f24258b, "", e6);
                                }
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e7) {
                                    Log.e(this.f24258b, "", e7);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e8) {
                                    Log.e(this.f24258b, "", e8);
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e9) {
                                    Log.e(this.f24258b, "", e9);
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    File file3 = new File(file, "log1.txt");
                    if (file3.length() >= BaseConstants.MEGA) {
                        File file4 = new File(file, "log0.txt");
                        if (file4.exists() && file4.isFile()) {
                            file4.delete();
                        }
                        file3.renameTo(file4);
                    }
                    if (0 != 0) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e10) {
                            Log.e(this.f24258b, "", e10);
                        }
                    }
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e11) {
                            Log.e(this.f24258b, "", e11);
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e13) {
            e = e13;
            fileLock = null;
        } catch (Throwable th5) {
            th = th5;
            fileLock = null;
        }
    }

    @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
    public final void log(String str) {
        log(str, null);
    }

    @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
    public final void log(String str, Throwable th) {
        this.f24257a.post(new RunnableC6407dg(this, str, th));
    }

    public final void setTag(String str) {
        this.f24258b = str;
    }
}
