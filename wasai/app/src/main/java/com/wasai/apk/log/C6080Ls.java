package com.wasai.apk.log;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import nasi.log.C6974L;
import nasi.log.Zip;

/* renamed from: com.wasai.apk.log.Ls */
/* loaded from: classes2.dex */
public class C6080Ls {
    private static Handler mHandler;
    private static String nasiLog;
    private static String nasiLogDir;

    /* renamed from: com.wasai.apk.log.Ls$UploadReportFileWithQQ */
    /* loaded from: classes2.dex */
    public interface UploadReportFileWithQQ {
        void onUload(String str);
    }

    public static void init(Application application) {
        nasiLogDir = application.getExternalFilesDir("NasiLog").getAbsolutePath();
    }

    public static void log(Object... objArr) {
        logStack(1, null, objArr);
    }

    public static void logStack(int i, String str, Object... objArr) {
        if (nasiLog == null) {
            try {
                new File(nasiLogDir + "/log").mkdirs();
            } catch (Exception unused) {
            }
            String format = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
            nasiLog = nasiLogDir + "/log/" + format + ".log";
        }
        final String format2 = new SimpleDateFormat("HH:mm:ss.SSS,").format(Calendar.getInstance().getTime());
        Handler handler = mHandler;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("Nasi-log");
            handlerThread.start();
            Handler handler2 = new Handler(handlerThread.getLooper());
            mHandler = handler2;
            handler = handler2;
        }
        final String logStack = C6974L.logStack(3, i + 1, str, objArr);
        handler.post(new Runnable() { // from class: com.wasai.apk.log.Ls.1
            @Override // java.lang.Runnable
            public void run() {
                String str2 = C6080Ls.nasiLog;
                C6974L.writer(str2, format2 + logStack + IOUtils.LINE_SEPARATOR_UNIX);
            }
        });
    }

    public static void post(Runnable runnable) {
        Handler handler = mHandler;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("Nasi-log");
            handlerThread.start();
            Handler handler2 = new Handler(handlerThread.getLooper());
            mHandler = handler2;
            handler = handler2;
        }
        if (handler.getLooper().getThread().getId() == Thread.currentThread().getId()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static void upLoadLog(final String str, final UploadReportFileWithQQ uploadReportFileWithQQ) {
        Handler handler = mHandler;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("Nasi-log");
            handlerThread.start();
            Handler handler2 = new Handler(handlerThread.getLooper());
            mHandler = handler2;
            handler = handler2;
        }
        handler.post(new Runnable() { // from class: com.wasai.apk.log.-$$Lambda$Ls$BxBf79WaAV2Ij3TEoTm1-0m47Ec
            @Override // java.lang.Runnable
            public final void run() {
                C6080Ls.lambda$upLoadLog$0(str, uploadReportFileWithQQ);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$upLoadLog$0(String str, UploadReportFileWithQQ uploadReportFileWithQQ) {
        C6974L.writer(nasiLog, str);
        String str2 = nasiLogDir + "/" + System.currentTimeMillis() + ".zip";
        try {
            Zip.zipFile(nasiLogDir + "/log", str2);
            if (uploadReportFileWithQQ != null) {
                uploadReportFileWithQQ.onUload(str2);
            }
        } catch (Exception unused) {
        }
    }

    public static void clearFile() {
        Handler handler = mHandler;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("Nasi-log");
            handlerThread.start();
            Handler handler2 = new Handler(handlerThread.getLooper());
            mHandler = handler2;
            handler = handler2;
        }
        handler.post($$Lambda$Ls$2cdN05uy21779U3arddfsTDRw5o.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clear() {
        try {
            File[] listFiles = new File(nasiLogDir + "/log").listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file : listFiles) {
                    if (file.exists() && !file.isDirectory()) {
                        try {
                            if (((((System.currentTimeMillis() / 1000) / 60) / 60) / 24) - ((((new SimpleDateFormat("yyyy-MM-dd").parse(file.getAbsolutePath().split("/log/")[1].replace(".log", "")).getTime() / 1000) / 60) / 60) / 24) > 3) {
                                file.delete();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        try {
            File[] listFiles2 = new File(nasiLogDir).listFiles();
            if (listFiles2 != null && listFiles2.length > 1) {
                for (File file2 : listFiles2) {
                    if (file2.exists() && !file2.isDirectory() && file2.getName().endsWith("zip")) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused3) {
        }
    }

    public static void saveBitmapToSD(final String str, final Bitmap bitmap) {
        if (bitmap != null) {
            post(new Runnable() { // from class: com.wasai.apk.log.Ls.2
                @Override // java.lang.Runnable
                public void run() {
                    Throwable th;
                    Exception e;
                    FileOutputStream fileOutputStream;
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        try {
                            try {
                                fileOutputStream = new FileOutputStream(new File(C6080Ls.nasiLogDir + "/log/" + str));
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream2 = fileOutputStream;
                            e.printStackTrace();
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                    }
                }
            });
        }
    }

    private static void deleteFile(String str) {
        try {
            new File(str).delete();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean createOrExistsDir(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }
}
