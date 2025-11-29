package cn.jiguang.p097bc;

import android.os.Environment;
import android.util.Log;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1182b;
import cn.jiguang.p116f.C1189g;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: cn.jiguang.bc.b */
/* loaded from: classes.dex */
public final class C1035b {

    /* renamed from: c */
    private static String f5599c;

    /* renamed from: a */
    private static String f5597a = ".jpush";

    /* renamed from: b */
    private static String f5598b = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + f5597a + File.separator;

    /* renamed from: d */
    private static final SimpleDateFormat f5600d = new SimpleDateFormat("MM.dd_HH:mm:ss_SSS", Locale.ENGLISH);

    /* renamed from: e */
    private static ArrayList<String> f5601e = new ArrayList<>();

    /* renamed from: f */
    private static boolean f5602f = false;

    /* renamed from: g */
    private static boolean f5603g = false;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(f5598b);
        sb.append(f5597a);
        f5599c = sb.toString();
    }

    /* renamed from: a */
    private static void m20354a(String str) {
        if (!f5603g) {
            try {
                f5601e.add(str);
                if (f5601e.size() == 500) {
                    ArrayList<String> arrayList = f5601e;
                    f5601e = new ArrayList<>();
                    f5602f = C1180a.m19487c(JConstants.mApplicationContext, "android.permission.WRITE_EXTERNAL_STORAGE");
                    if (f5602f) {
                        C1037c.m20348a("Logger", "have writable external storage, write log file");
                        m20352a(arrayList);
                    } else {
                        C1037c.m20348a("Logger", "no writable external storage");
                    }
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                f5601e = new ArrayList<>();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m20353a(String str, String str2, String str3, Throwable th) {
        if (str2 == null || str2.trim().equals("")) {
            str2 = "Logger";
        }
        if (str3 != null) {
            try {
                String format = f5600d.format(new Date());
                BufferedReader bufferedReader = new BufferedReader(new StringReader(str3), 256);
                String a = C1189g.m19423a("[" + str2 + "]", 24);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        m20354a(((Object) format) + " " + C1189g.m19423a(str, 5) + " " + a + " " + readLine);
                    } catch (IOException e) {
                        C1037c.m20335i("Logger", e.getMessage());
                    }
                }
                if (th != null) {
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    String stringWriter2 = stringWriter.toString();
                    m20354a(((Object) format) + " " + str + stringWriter2);
                }
            } catch (Throwable th2) {
                Log.w("Logger", "logtofile call failed:" + th2.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static void m20352a(final ArrayList<String> arrayList) {
        try {
            if (JConstants.mApplicationContext == null || C1180a.m19487c(JConstants.mApplicationContext, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                C1146d.m19769a("NORMAL_TASK", new AbstractRunnableC1142b("LogToFile#saveLogs") { // from class: cn.jiguang.bc.b.1
                    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                    /* renamed from: a */
                    public void mo19294a() {
                        Throwable th;
                        BufferedWriter bufferedWriter;
                        BufferedWriter bufferedWriter2 = null;
                        try {
                            try {
                                String str = C1035b.f5599c + "-" + C1182b.m19463b() + "_1.txt";
                                File file = new File(str);
                                file.getParentFile().mkdirs();
                                int i = 2;
                                while (true) {
                                    if (!file.exists()) {
                                        break;
                                    }
                                    str = C1035b.f5599c + "-" + C1182b.m19463b() + "_" + i + ".txt";
                                    file = new File(str);
                                    if (i > 10) {
                                        C1037c.m20337g("Logger", "Unexpected error here, so many existed error file.");
                                        break;
                                    }
                                    i++;
                                }
                                C1037c.m20348a("Logger", "Write log file: " + file.getName());
                                if (!file.exists()) {
                                    file.createNewFile();
                                }
                                bufferedWriter = new BufferedWriter(new FileWriter(str));
                            } catch (Throwable th2) {
                                C1037c.m20343c("Logger", "close file stream error", th2);
                            }
                            try {
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    bufferedWriter.write(((String) it2.next()) + IOUtils.LINE_SEPARATOR_UNIX);
                                }
                                C1035b.f5601e.clear();
                                bufferedWriter.close();
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedWriter2 = bufferedWriter;
                                try {
                                    C1037c.m20347a("Logger", "write logs to file error", th);
                                    C1035b.f5601e.clear();
                                    if (bufferedWriter2 != null) {
                                        bufferedWriter2.close();
                                    }
                                    C1035b.m20349d();
                                } catch (Throwable th4) {
                                    try {
                                        C1035b.f5601e.clear();
                                        if (bufferedWriter2 != null) {
                                            bufferedWriter2.close();
                                        }
                                    } catch (Throwable th5) {
                                        C1037c.m20343c("Logger", "close file stream error", th5);
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        C1035b.m20349d();
                    }
                });
            } else {
                C1037c.m20337g("Logger", "WRITE_EXTERNAL_STORAGE not get");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m20349d() {
        File[] listFiles;
        try {
            File file = new File(f5598b);
            if (file.exists()) {
                int length = f5597a.length() + 1;
                int length2 = C1182b.f6121a.length() + length;
                if (file.listFiles() != null) {
                    for (File file2 : file.listFiles()) {
                        if (C1182b.m19464a(C1182b.m19462b(file2.getName().substring(length, length2)), 2)) {
                            file2.delete();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C1037c.m20335i("Logger", th.getMessage());
        }
    }
}
