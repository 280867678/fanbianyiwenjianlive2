package com.danikula.videocache.file;

import android.text.TextUtils;
import com.danikula.videocache.server.HttpProxyCacheServer;
import com.danikula.videocache.server.ProxyCacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes7.dex */
public class FFConcatHelper {
    public static final String FFCONCAT_SUFFIX = ".ffconcat";
    public static final String FFCONCAT_TAG_PATH = "file";
    private String ffconcatUrl;

    public FFConcatHelper(String str) {
        this.ffconcatUrl = str;
    }

    public static boolean isFFConcatFile(String str) {
        return checkUrlRemoveToken(str).trim().toLowerCase().endsWith(FFCONCAT_SUFFIX);
    }

    public static String checkUrlRemoveToken(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public String parseFile(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        File file = new File(str);
        if (!file.exists()) {
            return str2;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            str2 = parseBuf(bufferedReader);
            bufferedReader.close();
            fileInputStream.close();
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public String parseBuf(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        String readLine = bufferedReader.readLine();
        while (readLine != null) {
            if (readLine.startsWith("file")) {
                readLine = convertPath(readLine);
            }
            stringBuffer.append(readLine);
            stringBuffer.append(System.getProperty("line.separator"));
            readLine = bufferedReader.readLine();
        }
        return stringBuffer.toString();
    }

    private String convertPath(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String movieUrlInPath = getMovieUrlInPath(str);
        System.out.println(movieUrlInPath);
        if (movieUrlInPath.startsWith("http") || movieUrlInPath.startsWith("https")) {
            str2 = HttpProxyCacheServer.appendToProxyUrl(movieUrlInPath);
        } else {
            String fetchUriHost = ProxyCacheUtils.fetchUriHost(this.ffconcatUrl);
            if (movieUrlInPath.startsWith("/")) {
                str3 = fetchUriHost + movieUrlInPath;
            } else {
                str3 = fetchUriHost + "/" + movieUrlInPath;
            }
            str2 = HttpProxyCacheServer.appendToProxyUrl(str3);
        }
        return convertFFConcatPath(str2);
    }

    private String convertFFConcatPath(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("file");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    private String getMovieUrlInPath(String str) {
        char[] charArray = str.toCharArray();
        String trim = str.trim();
        int i = 4;
        while (true) {
            if (i >= charArray.length) {
                i = 0;
                break;
            }
            char c = charArray[i];
            if (c != ' ' && c != '\'' && c != '\"') {
                break;
            }
            i++;
        }
        int length = trim.length();
        if (trim.endsWith("'") || trim.endsWith("\"")) {
            length--;
        }
        return trim.substring(i, length).trim();
    }
}
