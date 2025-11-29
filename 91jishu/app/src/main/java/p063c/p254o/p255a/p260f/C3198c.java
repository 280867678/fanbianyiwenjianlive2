package p063c.p254o.p255a.p260f;

import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;

/* renamed from: c.o.a.f.c */
/* loaded from: classes.dex */
public class C3198c {
    /* renamed from: a */
    public static boolean m14842a(String str, String str2) {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(new File(str));
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            fileWriter = null;
        } catch (Throwable th2) {
            th = th2;
            fileWriter = null;
        }
        try {
            bufferedWriter.write(str2);
            bufferedWriter.flush();
            try {
                bufferedWriter.close();
            } catch (Exception e3) {
                C3205h.m14820f("FileUtils", e3, new Object[0]);
            }
            try {
                fileWriter.close();
            } catch (Exception e4) {
                C3205h.m14820f("FileUtils", e4, new Object[0]);
            }
            return true;
        } catch (Exception e5) {
            e = e5;
            bufferedWriter2 = bufferedWriter;
            C3205h.m14820f("FileUtils", e, new Object[0]);
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (Exception e6) {
                    C3205h.m14820f("FileUtils", e6, new Object[0]);
                }
            }
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (Exception e7) {
                    C3205h.m14820f("FileUtils", e7, new Object[0]);
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (Exception e8) {
                    C3205h.m14820f("FileUtils", e8, new Object[0]);
                }
            }
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (Exception e9) {
                    C3205h.m14820f("FileUtils", e9, new Object[0]);
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static String m14841b(String str) {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(str));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            char[] cArr = new char[100];
            StringBuilder sb = new StringBuilder("");
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                sb.append(cArr, 0, read);
            }
            String sb2 = sb.toString();
            try {
                inputStreamReader.close();
            } catch (Exception e2) {
                C3205h.m14820f("FileUtils", e2, new Object[0]);
            }
            return sb2;
        } catch (Exception e3) {
            e = e3;
            inputStreamReader2 = inputStreamReader;
            C3205h.m14820f("FileUtils", e, new Object[0]);
            if (inputStreamReader2 != null) {
                try {
                    inputStreamReader2.close();
                } catch (Exception e4) {
                    C3205h.m14820f("FileUtils", e4, new Object[0]);
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader2 = inputStreamReader;
            if (inputStreamReader2 != null) {
                try {
                    inputStreamReader2.close();
                } catch (Exception e5) {
                    C3205h.m14820f("FileUtils", e5, new Object[0]);
                }
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static void m14840c(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (!file.exists()) {
                    C3205h.m14819g("FileUtils", "mkdirs path", str, "created", Boolean.valueOf(file.mkdirs()));
                } else {
                    C3205h.m14819g("FileUtils", "path exists", str);
                }
            }
        } catch (Exception e) {
            C3205h.m14820f("FileUtils", e, new Object[0]);
        }
    }
}
