package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.stub.StubApp;
import d.l.a.a.a.a;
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
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public class l2 implements a {

    /* renamed from: b  reason: collision with root package name */
    private String f10560b;

    /* renamed from: c  reason: collision with root package name */
    private Context f10561c;

    /* renamed from: d  reason: collision with root package name */
    private String f10562d = "";

    /* renamed from: e  reason: collision with root package name */
    private static final SimpleDateFormat f10557e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: f  reason: collision with root package name */
    private static m f10558f = new m(true);

    /* renamed from: a  reason: collision with root package name */
    public static String f10556a = "/MiPushLog";

    /* renamed from: g  reason: collision with root package name */
    private static List<Pair<String, Throwable>> f10559g = Collections.synchronizedList(new ArrayList());

    public l2(Context context) {
        this.f10561c = context;
        if (StubApp.getOrigApplicationContext(context.getApplicationContext()) != null) {
            this.f10561c = StubApp.getOrigApplicationContext(context.getApplicationContext());
        }
        this.f10560b = this.f10561c.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x017a -> B:98:0x017f). Please submit an issue!!! */
    public void a() {
        RandomAccessFile randomAccessFile;
        FileLock fileLock;
        Exception e2;
        File file;
        File externalFilesDir;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    if (TextUtils.isEmpty(this.f10562d) && (externalFilesDir = this.f10561c.getExternalFilesDir(null)) != null) {
                        this.f10562d = externalFilesDir.getAbsolutePath() + "";
                    }
                    file = new File(this.f10562d + f10556a);
                } catch (IOException e3) {
                    Log.e(this.f10560b, "", e3);
                }
            } catch (Exception e4) {
                e2 = e4;
                fileLock = null;
                randomAccessFile = null;
            } catch (Throwable th) {
                th = th;
                fileLock = null;
                randomAccessFile = null;
            }
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                Log.w(this.f10560b, "Create mipushlog directory fail.");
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
                    while (!f10559g.isEmpty()) {
                        try {
                            Pair<String, Throwable> remove = f10559g.remove(0);
                            String str = (String) remove.first;
                            if (remove.second != null) {
                                str = (str + "\n") + Log.getStackTraceString((Throwable) remove.second);
                            }
                            bufferedWriter2.write(str + "\n");
                        } catch (Exception e5) {
                            e2 = e5;
                            bufferedWriter = bufferedWriter2;
                            Log.e(this.f10560b, "", e2);
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException e6) {
                                    Log.e(this.f10560b, "", e6);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e7) {
                                    Log.e(this.f10560b, "", e7);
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
                                } catch (IOException e8) {
                                    Log.e(this.f10560b, "", e8);
                                }
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e9) {
                                    Log.e(this.f10560b, "", e9);
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e10) {
                                    Log.e(this.f10560b, "", e10);
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    File file3 = new File(file, "log1.txt");
                    if (file3.length() >= d.l.b.a.a.DEFAULT_MAX_FILE_LENGTH) {
                        File file4 = new File(file, "log0.txt");
                        if (file4.exists() && file4.isFile()) {
                            file4.delete();
                        }
                        file3.renameTo(file4);
                    }
                    if (0 != 0) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e11) {
                            Log.e(this.f10560b, "", e11);
                        }
                    }
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e12) {
                            Log.e(this.f10560b, "", e12);
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception e13) {
                    e2 = e13;
                }
            } catch (Exception e14) {
                e2 = e14;
                fileLock = null;
            } catch (Throwable th3) {
                th = th3;
                fileLock = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // d.l.a.a.a.a
    public final void a(String str) {
        this.f10560b = str;
    }

    @Override // d.l.a.a.a.a
    public final void a(String str, Throwable th) {
        f10559g.add(new Pair<>(String.format("%1$s %2$s %3$s ", f10557e.format(new Date()), this.f10560b, str), th));
        f10558f.a(new m2(this));
    }

    @Override // d.l.a.a.a.a
    public final void b(String str) {
        a(str, null);
    }
}
