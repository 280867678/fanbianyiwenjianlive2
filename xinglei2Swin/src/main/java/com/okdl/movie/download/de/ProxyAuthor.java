package com.okdl.movie.download.de;

import android.text.TextUtils;
import com.common.use.util.EncryptUtils;
import com.okdl.movie.download.domain.UrlParse;
import java.net.URL;
import org.apache.commons.cli.HelpFormatter;

public class ProxyAuthor {
    String chars = "0123456789QWERTYUIOPASDFGHJKLZXCVBNMabcdefghijklmnopqrstuvwxyz";

    private int uid(int i) {
        return i;
    }

    private String rand() {
        StringBuffer stringBuffer = new StringBuffer();
        int random = ((int) (Math.random() * 90.0d)) + 10;
        for (int i = 0; i < random; i++) {
            double random2 = Math.random();
            double length = (double) this.chars.length();
            Double.isNaN(length);
            stringBuffer.append(this.chars.charAt((int) (random2 * length)));
        }
        return stringBuffer.toString();
    }

    private long timestamp(long j) {
        if (j == 0) {
            return System.currentTimeMillis() / 1000;
        }
        return (System.currentTimeMillis() / 1000) + j;
    }

    private String videoUrlSign(String str, long j, String str2, int i, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        str = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuffer.append(str);
        stringBuffer.append(j);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(i);
        stringBuffer.append(str);
        stringBuffer.append(str3);
        return EncryptUtils.encryptMD5ToString(stringBuffer.toString()).toLowerCase();
    }

    private String videoUrlParam(String str, int i, long j, String str2) {
        String urlPath = getUrlPath(str);
        j = timestamp(j);
        str = rand();
        str2 = videoUrlSign(urlPath, j, str, uid(i), str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("s");
        stringBuffer.append("=");
        stringBuffer.append(j);
        j = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuffer.append(j);
        stringBuffer.append(str);
        stringBuffer.append(j);
        stringBuffer.append(i);
        stringBuffer.append(j);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public String videoUrlAddParam(String str, int i, long j, String str2) {
        str = UrlParse.fetchUrlNoParam(str);
        i = videoUrlParam(str, i, j, str2);
        j = new StringBuilder();
        j.append(str);
        j.append("?");
        j.append(i);
        return j.toString();
    }

    private String getUrlPath(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        try {
            str2 = new URL(str).getPath();
        } catch (String str3) {
            str3.printStackTrace();
        }
        return str2;
    }
}
