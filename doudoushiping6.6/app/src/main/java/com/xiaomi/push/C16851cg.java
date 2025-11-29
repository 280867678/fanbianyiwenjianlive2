package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17132ak;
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

/* renamed from: com.xiaomi.push.cg */
/* loaded from: classes5.dex */
class C16851cg {

    /* renamed from: b */
    private static String f52881b = "/MiPushLog";

    /* renamed from: c */
    private String f52883c;

    /* renamed from: d */
    private String f52884d;

    /* renamed from: e */
    private boolean f52885e;

    /* renamed from: f */
    private int f52886f;
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: a */
    private final SimpleDateFormat f52882a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: g */
    private int f52887g = 2097152;

    /* renamed from: h */
    private ArrayList<File> f52888h = new ArrayList<>();

    /* renamed from: a */
    private void m21134a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) {
        char[] cArr = new char[4096];
        int read = bufferedReader.read(cArr);
        boolean z = false;
        while (read != -1 && !z) {
            String str = new String(cArr, 0, read);
            Matcher matcher = pattern.matcher(str);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i >= read || !matcher.find(i)) {
                    break;
                }
                int start = matcher.start();
                String substring = str.substring(start, this.f52883c.length() + start);
                if (this.f52885e) {
                    if (substring.compareTo(this.f52884d) > 0) {
                        read = start;
                        z = true;
                        break;
                    }
                } else if (substring.compareTo(this.f52883c) >= 0) {
                    this.f52885e = true;
                    i2 = start;
                }
                int indexOf = str.indexOf(10, start);
                if (indexOf == -1) {
                    indexOf = this.f52883c.length();
                }
                i = start + indexOf;
            }
            if (this.f52885e) {
                int i3 = read - i2;
                this.f52886f += i3;
                if (z) {
                    bufferedWriter.write(cArr, i2, i3);
                    return;
                }
                bufferedWriter.write(cArr, i2, i3);
                if (this.f52886f > this.f52887g) {
                    return;
                }
            }
            read = bufferedReader.read(cArr);
        }
    }

    /* renamed from: b */
    private void m21131b(File file) {
        Throwable th;
        BufferedWriter bufferedWriter;
        BufferedReader bufferedReader;
        String str;
        FileNotFoundException e;
        IOException e2;
        Pattern compile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedReader2;
            }
            try {
                bufferedWriter.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + C17132ak.m19441e() + "; lng :" + Locale.getDefault().toString() + "; sdk :43; andver :" + Build.VERSION.SDK_INT + "\n");
                this.f52886f = 0;
                Iterator<File> it2 = this.f52888h.iterator();
                while (it2.hasNext()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it2.next())));
                    try {
                        m21134a(bufferedReader, bufferedWriter, compile);
                        bufferedReader.close();
                        bufferedReader2 = bufferedReader;
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        bufferedReader2 = bufferedWriter;
                        str = "LOG: filter error = " + e.getMessage();
                        AbstractC16662c.m22015c(str);
                        C17083jk.m19626a(bufferedReader2);
                        C17083jk.m19626a(bufferedReader);
                        return;
                    } catch (IOException e4) {
                        e2 = e4;
                        bufferedReader2 = bufferedWriter;
                        str = "LOG: filter error = " + e2.getMessage();
                        AbstractC16662c.m22015c(str);
                        C17083jk.m19626a(bufferedReader2);
                        C17083jk.m19626a(bufferedReader);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        C17083jk.m19626a(bufferedWriter);
                        C17083jk.m19626a(bufferedReader2);
                        throw th;
                    }
                }
                bufferedWriter.write(C16838by.m21236a().m21222e());
                C17083jk.m19626a(bufferedWriter);
                C17083jk.m19626a(bufferedReader2);
            } catch (FileNotFoundException e5) {
                e = e5;
                bufferedReader = bufferedReader2;
            } catch (IOException e6) {
                e2 = e6;
                bufferedReader = bufferedReader2;
            } catch (Throwable th4) {
                th = th4;
                C17083jk.m19626a(bufferedWriter);
                C17083jk.m19626a(bufferedReader2);
                throw th;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            bufferedReader = null;
        } catch (IOException e8) {
            e2 = e8;
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedWriter = null;
        }
    }

    /* renamed from: a */
    C16851cg m21133a(File file) {
        if (file.exists()) {
            this.f52888h.add(file);
        }
        return this;
    }

    /* renamed from: a */
    C16851cg m21132a(Date date, Date date2) {
        String str;
        if (date.after(date2)) {
            this.f52883c = this.f52882a.format(date2);
            str = this.f52882a.format(date);
        } else {
            this.f52883c = this.f52882a.format(date);
            str = this.f52882a.format(date2);
        }
        this.f52884d = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m21135a(Context context, Date date, Date date2, File file) {
        File file2;
        File file3;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file3 = new File(context.getExternalFilesDir(null), "dump");
            if (!file3.exists()) {
                file3 = context.getFilesDir();
            }
            m21133a(new File(file3, "xmsf.log.1"));
            file2 = new File(file3, "xmsf.log");
        } else {
            file3 = new File(context.getExternalFilesDir(null) + f52881b);
            m21133a(new File(file3, "log0.txt"));
            file2 = new File(file3, "log1.txt");
        }
        m21133a(file2);
        if (!file3.isDirectory()) {
            return null;
        }
        File file4 = new File(file, date.getTime() + C16737c.f52603s + date2.getTime() + ".zip");
        if (file4.exists()) {
            return null;
        }
        m21132a(date, date2);
        long currentTimeMillis = System.currentTimeMillis();
        File file5 = new File(file, "log.txt");
        m21131b(file5);
        AbstractC16662c.m22015c("LOG: filter cost = " + (System.currentTimeMillis() - currentTimeMillis));
        if (file5.exists()) {
            long currentTimeMillis2 = System.currentTimeMillis();
            C17083jk.m19624a(file4, file5);
            AbstractC16662c.m22015c("LOG: zip cost = " + (System.currentTimeMillis() - currentTimeMillis2));
            file5.delete();
            if (file4.exists()) {
                return file4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21136a(int i) {
        if (i != 0) {
            this.f52887g = i;
        }
    }
}
