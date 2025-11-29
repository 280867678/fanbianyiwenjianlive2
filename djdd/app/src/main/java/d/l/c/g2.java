package d.l.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.heytap.mcssdk.n.d;
import com.xiaomi.push.service.c0;
import d.l.a.a.a.c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
class g2 {

    /* renamed from: h  reason: collision with root package name */
    private static String f10226h = "/MiPushLog";

    /* renamed from: b  reason: collision with root package name */
    private String f10228b;

    /* renamed from: c  reason: collision with root package name */
    private String f10229c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10230d;

    /* renamed from: e  reason: collision with root package name */
    private int f10231e;
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: a  reason: collision with root package name */
    private final SimpleDateFormat f10227a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: f  reason: collision with root package name */
    private int f10232f = 2097152;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<File> f10233g = new ArrayList<>();

    private void a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) {
        char[] cArr = new char[d.MESSAGE_BASE];
        int read = bufferedReader.read(cArr);
        boolean z = false;
        while (read != -1 && !z) {
            String str = new String(cArr, 0, read);
            Matcher matcher = pattern.matcher(str);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= read || !matcher.find(i2)) {
                    break;
                }
                int start = matcher.start();
                String substring = str.substring(start, this.f10228b.length() + start);
                if (this.f10230d) {
                    if (substring.compareTo(this.f10229c) > 0) {
                        read = start;
                        z = true;
                        break;
                    }
                } else if (substring.compareTo(this.f10228b) >= 0) {
                    this.f10230d = true;
                    i3 = start;
                }
                int indexOf = str.indexOf(10, start);
                if (indexOf == -1) {
                    indexOf = this.f10228b.length();
                }
                i2 = start + indexOf;
            }
            if (this.f10230d) {
                int i4 = read - i3;
                this.f10231e += i4;
                bufferedWriter.write(cArr, i3, i4);
                if (z || this.f10231e > this.f10232f) {
                    return;
                }
            }
            read = bufferedReader.read(cArr);
        }
    }

    private void a(File file) {
        Throwable th;
        String str;
        FileNotFoundException e2;
        IOException e3;
        Pattern compile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedWriter bufferedWriter = null;
        r2 = null;
        r2 = null;
        r2 = null;
        r2 = null;
        BufferedReader bufferedReader = null;
        bufferedWriter = null;
        bufferedWriter = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedWriter.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + c0.a() + "; lng :" + Locale.getDefault().toString() + "; sdk :38; andver :" + Build.VERSION.SDK_INT + "\n");
                this.f10231e = 0;
                Iterator<File> it = this.f10233g.iterator();
                while (it.hasNext()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it.next())));
                    try {
                        a(bufferedReader, bufferedWriter, compile);
                        bufferedReader.close();
                        bufferedReader = bufferedReader;
                    } catch (FileNotFoundException e4) {
                        e2 = e4;
                        bufferedWriter = bufferedWriter;
                        str = "LOG: filter error = " + e2.getMessage();
                        c.c(str);
                        m9.a(bufferedWriter);
                        m9.a(bufferedReader);
                        return;
                    } catch (IOException e5) {
                        e3 = e5;
                        bufferedWriter = bufferedWriter;
                        str = "LOG: filter error = " + e3.getMessage();
                        c.c(str);
                        m9.a(bufferedWriter);
                        m9.a(bufferedReader);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        m9.a(bufferedWriter);
                        m9.a(bufferedReader);
                        throw th;
                    }
                }
                bufferedWriter.write(x1.a().c());
                m9.a(bufferedWriter);
                m9.a(bufferedReader);
            } catch (FileNotFoundException e6) {
                e2 = e6;
            } catch (IOException e7) {
                e3 = e7;
            } catch (Throwable th4) {
                th = th4;
                m9.a(bufferedWriter);
                m9.a(bufferedReader);
                throw th;
            }
        } catch (FileNotFoundException e8) {
            e2 = e8;
            bufferedReader = null;
        } catch (IOException e9) {
            e3 = e9;
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedWriter = null;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    g2 m5704a(File file) {
        if (file.exists()) {
            this.f10233g.add(file);
        }
        return this;
    }

    g2 a(Date date, Date date2) {
        String str;
        if (date.after(date2)) {
            this.f10228b = this.f10227a.format(date2);
            str = this.f10227a.format(date);
        } else {
            this.f10228b = this.f10227a.format(date);
            str = this.f10227a.format(date2);
        }
        this.f10229c = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a(Context context, Date date, Date date2, File file) {
        File file2;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file2 = context.getFilesDir();
            m5704a(new File(file2, "xmsf.log.1"));
            m5704a(new File(file2, "xmsf.log"));
        } else {
            File file3 = new File(context.getExternalFilesDir(null) + f10226h);
            m5704a(new File(file3, "log0.txt"));
            m5704a(new File(file3, "log1.txt"));
            file2 = file3;
        }
        if (!file2.isDirectory()) {
            return null;
        }
        File file4 = new File(file, date.getTime() + "-" + date2.getTime() + ".zip");
        if (file4.exists()) {
            return null;
        }
        a(date, date2);
        long currentTimeMillis = System.currentTimeMillis();
        File file5 = new File(file, "log.txt");
        a(file5);
        c.c("LOG: filter cost = " + (System.currentTimeMillis() - currentTimeMillis));
        if (file5.exists()) {
            long currentTimeMillis2 = System.currentTimeMillis();
            m9.a(file4, file5);
            c.c("LOG: zip cost = " + (System.currentTimeMillis() - currentTimeMillis2));
            file5.delete();
            if (file4.exists()) {
                return file4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2) {
        if (i2 != 0) {
            this.f10232f = i2;
        }
    }
}
