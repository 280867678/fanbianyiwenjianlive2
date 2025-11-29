package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.xiaomi.p442a.p443a.p444a.AbstractC16660a;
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

/* renamed from: com.xiaomi.push.cl */
/* loaded from: classes3.dex */
public class C16859cl implements AbstractC16660a {

    /* renamed from: c */
    private String f52917c;

    /* renamed from: d */
    private Context f52918d;

    /* renamed from: e */
    private String f52919e = "";

    /* renamed from: g */
    private Handler f52920g;

    /* renamed from: b */
    private static final SimpleDateFormat f52915b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: a */
    public static String f52914a = "/MiPushLog";

    /* renamed from: f */
    private static List<Pair<String, Throwable>> f52916f = Collections.synchronizedList(new ArrayList());

    public C16859cl(Context context) {
        this.f52918d = context;
        if (context.getApplicationContext() != null) {
            this.f52918d = context.getApplicationContext();
        }
        this.f52917c = this.f52918d.getPackageName();
        HandlerThread handlerThread = new HandlerThread("Log2FileHandlerThread");
        handlerThread.start();
        this.f52920g = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x017a -> B:98:0x017f). Please submit an issue!!! */
    /* renamed from: c */
    public void m21109c() {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Exception e;
        File file;
        File externalFilesDir;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    if (TextUtils.isEmpty(this.f52919e) && (externalFilesDir = this.f52918d.getExternalFilesDir(null)) != null) {
                        this.f52919e = externalFilesDir.getAbsolutePath() + "";
                    }
                    file = new File(this.f52919e + f52914a);
                } catch (IOException e2) {
                    Log.e(this.f52917c, "", e2);
                }
            } catch (Exception e3) {
                e = e3;
                fileLock = null;
                randomAccessFile = null;
            } catch (Throwable th) {
                th = th;
                fileLock = null;
                randomAccessFile = null;
            }
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                Log.w(this.f52917c, "Create mipushlog directory fail.");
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
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(file, "log1.txt"), true)));
                    while (!f52916f.isEmpty()) {
                        try {
                            Pair<String, Throwable> remove = f52916f.remove(0);
                            String str = (String) remove.first;
                            if (remove.second != null) {
                                str = (str + "\n") + Log.getStackTraceString((Throwable) remove.second);
                            }
                            bufferedWriter2.write(str + "\n");
                        } catch (Exception e4) {
                            e = e4;
                            bufferedWriter = bufferedWriter2;
                            Log.e(this.f52917c, "", e);
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e5) {
                                    Log.e(this.f52917c, "", e5);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e6) {
                                    Log.e(this.f52917c, "", e6);
                                }
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e7) {
                                    Log.e(this.f52917c, "", e7);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e8) {
                                    Log.e(this.f52917c, "", e8);
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e9) {
                                    Log.e(this.f52917c, "", e9);
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    File file3 = new File(file, "log1.txt");
                    if (file3.length() >= 1048576) {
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
                            Log.e(this.f52917c, "", e10);
                        }
                    }
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e11) {
                            Log.e(this.f52917c, "", e11);
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Exception e13) {
                e = e13;
                fileLock = null;
            } catch (Throwable th3) {
                th = th3;
                fileLock = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: a */
    public final void mo21114a(String str) {
        this.f52917c = str;
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: a */
    public final void mo21113a(String str, Throwable th) {
        this.f52920g.post(new RunnableC16860cm(this, str, th));
    }

    @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
    /* renamed from: b */
    public final void mo21110b(String str) {
        mo21113a(str, null);
    }
}
