package defpackage;

import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import com.one.tomato.thirdpart.m3u8.download.entity.M3U8;
import com.one.tomato.thirdpart.m3u8.download.entity.M3U8Ts;
import com.one.tomato.utils.m;
import com.one.tomato.utils.p;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

/* compiled from: MUtils.java */
/* renamed from: gl  reason: default package */
/* loaded from: classes.dex */
public class gl {
    public static boolean a(String str) {
        String d = d(str);
        File file = new File(d, c(str));
        if (file.exists() && file.length() != 0) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        bufferedReader.close();
                        return true;
                    } else if (!readLine.startsWith("#") && !new File(d, readLine).exists()) {
                        return false;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private static String b(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    private static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains(HttpUtils.URL_AND_PARA_SEPARATOR)) {
            str = str.substring(0, str.lastIndexOf(63));
        }
        return str.substring(str.lastIndexOf(47) + 1, str.length());
    }

    public static String d(String str) {
        return m.i().getPath() + File.separator + rl.a(e(str));
    }

    public static String e(String str) {
        if (!str.contains("_s3")) {
            return f(str);
        }
        List asList = Arrays.asList(str.split(HttpUtils.PATHS_SEPARATOR));
        int indexOf = asList.indexOf("_s3");
        return "_s3" + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 1)) + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 2)) + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 3));
    }

    private static String f(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public static M3U8 g(String str) throws Exception {
        BufferedReader bufferedReader;
        BufferedWriter bufferedWriter;
        String readLine;
        M3U8 m3u8 = new M3U8();
        m3u8.setUrl(str);
        m3u8.setBaseUrl(b(str));
        String d = d(str);
        File file = new File(d);
        if (!file.exists()) {
            file.mkdirs();
        }
        m3u8.setDirFilePath(d);
        String c = c(str);
        File file2 = new File(d, c);
        boolean z = file2.exists() && file2.length() > 0;
        File file3 = null;
        if (z) {
            p.b("Download", "本地已存在m3u8文件");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
            bufferedWriter = null;
        } else {
            p.a("Download", "本地没有m3u8文件，网络读流");
            file3 = new File(d, c + ".download");
            bufferedWriter = new BufferedWriter(new FileWriter(file3));
            bufferedReader = new BufferedReader(new InputStreamReader(new URL(str).openStream()));
        }
        loop0: while (true) {
            float f = 0.0f;
            while (true) {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                if (!z) {
                    bufferedWriter.write(readLine);
                    bufferedWriter.write(System.getProperty("line.separator"));
                }
                if (readLine.startsWith("#")) {
                    if (readLine.startsWith("#EXTINF:")) {
                        String substring = readLine.substring(8);
                        if (substring.endsWith(",")) {
                            substring = substring.substring(0, substring.length() - 1);
                        }
                        f = Float.parseFloat(substring);
                    }
                }
            }
            m3u8.addTs(new M3U8Ts(readLine, f));
        }
        if (!z) {
            if (file3.renameTo(file2)) {
                p.a("Download", "网络下载m3u8文件到本地成功");
                bufferedWriter.flush();
                bufferedWriter.close();
            } else {
                throw new Exception("替换m3u8文件失败");
            }
        }
        bufferedReader.close();
        return m3u8;
    }
}
