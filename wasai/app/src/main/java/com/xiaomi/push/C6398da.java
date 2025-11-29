package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.tencent.qcloud.core.util.IOUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6693bi;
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
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.xiaomi.push.da */
/* loaded from: classes2.dex */
class C6398da {

    /* renamed from: a */
    private static String f24220a = "/MiPushLog";

    /* renamed from: a */
    private int f24221a;

    /* renamed from: a */
    private boolean f24224a;

    /* renamed from: b */
    private String f24226b;

    /* renamed from: c */
    private String f24227c;
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: a */
    private final SimpleDateFormat f24222a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: b */
    private int f24225b = NTLMConstants.FLAG_UNIDENTIFIED_5;

    /* renamed from: a */
    private ArrayList<File> f24223a = new ArrayList<>();

    /* renamed from: a */
    private void m2299a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) {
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
                String substring = str.substring(start, this.f24226b.length() + start);
                if (this.f24224a) {
                    if (substring.compareTo(this.f24227c) > 0) {
                        read = start;
                        z = true;
                        break;
                    }
                } else if (substring.compareTo(this.f24226b) >= 0) {
                    this.f24224a = true;
                    i2 = start;
                }
                int indexOf = str.indexOf(10, start);
                if (indexOf == -1) {
                    indexOf = this.f24226b.length();
                }
                i = start + indexOf;
            }
            if (this.f24224a) {
                int i3 = read - i2;
                this.f24221a += i3;
                if (z) {
                    bufferedWriter.write(cArr, i2, i3);
                    return;
                }
                bufferedWriter.write(cArr, i2, i3);
                if (this.f24221a > this.f24225b) {
                    return;
                }
            }
            read = bufferedReader.read(cArr);
        }
    }

    /* renamed from: a */
    private void m2297a(File file) {
        Throwable th;
        String str;
        FileNotFoundException e;
        IOException e2;
        Pattern compile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedWriter bufferedWriter = null;
        r1 = null;
        r1 = null;
        r1 = null;
        r1 = null;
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
                bufferedWriter.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + C6693bi.m595a() + "; lng :" + Locale.getDefault().toString() + "; sdk :43; andver :" + Build.VERSION.SDK_INT + IOUtils.LINE_SEPARATOR_UNIX);
                this.f24221a = 0;
                Iterator<File> it2 = this.f24223a.iterator();
                while (it2.hasNext()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it2.next())));
                    try {
                        m2299a(bufferedReader, bufferedWriter, compile);
                        bufferedReader.close();
                        bufferedReader = bufferedReader;
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        bufferedWriter = bufferedWriter;
                        str = "LOG: filter error = " + e.getMessage();
                        AbstractC6188c.m3165c(str);
                        C6754y.m407a(bufferedWriter);
                        C6754y.m407a(bufferedReader);
                        return;
                    } catch (IOException e4) {
                        e2 = e4;
                        bufferedWriter = bufferedWriter;
                        str = "LOG: filter error = " + e2.getMessage();
                        AbstractC6188c.m3165c(str);
                        C6754y.m407a(bufferedWriter);
                        C6754y.m407a(bufferedReader);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        C6754y.m407a(bufferedWriter);
                        C6754y.m407a(bufferedReader);
                        throw th;
                    }
                }
                bufferedWriter.write(C6386cs.m2360a().m2342c());
                C6754y.m407a(bufferedWriter);
                C6754y.m407a(bufferedReader);
            } catch (FileNotFoundException e5) {
                e = e5;
            } catch (IOException e6) {
                e2 = e6;
            } catch (Throwable th4) {
                th = th4;
                C6754y.m407a(bufferedWriter);
                C6754y.m407a(bufferedReader);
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
    C6398da m2298a(File file) {
        if (file.exists()) {
            this.f24223a.add(file);
        }
        return this;
    }

    /* renamed from: a */
    C6398da m2296a(Date date, Date date2) {
        String str;
        if (date.after(date2)) {
            this.f24226b = this.f24222a.format(date2);
            str = this.f24222a.format(date);
        } else {
            this.f24226b = this.f24222a.format(date);
            str = this.f24222a.format(date2);
        }
        this.f24227c = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m2300a(Context context, Date date, Date date2, File file) {
        File file2;
        File file3;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file3 = new File(context.getExternalFilesDir(null), "dump");
            if (!file3.exists()) {
                file3 = context.getFilesDir();
            }
            m2298a(new File(file3, "xmsf.log.1"));
            file2 = new File(file3, "xmsf.log");
        } else {
            file3 = new File(context.getExternalFilesDir(null) + f24220a);
            m2298a(new File(file3, "log0.txt"));
            file2 = new File(file3, "log1.txt");
        }
        m2298a(file2);
        if (!file3.isDirectory()) {
            return null;
        }
        File file4 = new File(file, date.getTime() + "-" + date2.getTime() + ".zip");
        if (file4.exists()) {
            return null;
        }
        m2296a(date, date2);
        long currentTimeMillis = System.currentTimeMillis();
        File file5 = new File(file, "log.txt");
        m2297a(file5);
        AbstractC6188c.m3165c("LOG: filter cost = " + (System.currentTimeMillis() - currentTimeMillis));
        if (file5.exists()) {
            long currentTimeMillis2 = System.currentTimeMillis();
            C6754y.m403a(file4, file5);
            AbstractC6188c.m3165c("LOG: zip cost = " + (System.currentTimeMillis() - currentTimeMillis2));
            file5.delete();
            if (file4.exists()) {
                return file4;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2301a(int i) {
        if (i != 0) {
            this.f24225b = i;
        }
    }
}
