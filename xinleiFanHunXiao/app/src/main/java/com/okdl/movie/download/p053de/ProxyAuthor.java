package com.okdl.movie.download.p053de;

import android.text.TextUtils;
import com.common.use.util.EncryptUtils;
import com.okdl.movie.download.domain.UrlParse;
import java.net.URL;
import org.apache.commons.cli.HelpFormatter;

/* renamed from: com.okdl.movie.download.de.ProxyAuthor */
/* loaded from: classes7.dex */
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
            double length = this.chars.length();
            Double.isNaN(length);
            stringBuffer.append(this.chars.charAt((int) (random2 * length)));
        }
        return stringBuffer.toString();
    }

    private long timestamp(long j) {
        return j == 0 ? System.currentTimeMillis() / 1000 : (System.currentTimeMillis() / 1000) + j;
    }

    private String videoUrlSign(String str, long j, String str2, int i, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(j);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(str2);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(i);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(str3);
        return EncryptUtils.encryptMD5ToString(stringBuffer.toString()).toLowerCase();
    }

    private String videoUrlParam(String str, int i, long j, String str2) {
        String urlPath = getUrlPath(str);
        long timestamp = timestamp(j);
        String rand = rand();
        String videoUrlSign = videoUrlSign(urlPath, timestamp, rand, uid(i), str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("s");
        stringBuffer.append("=");
        stringBuffer.append(timestamp);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(rand);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(i);
        stringBuffer.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuffer.append(videoUrlSign);
        return stringBuffer.toString();
    }

    public String videoUrlAddParam(String str, int i, long j, String str2) {
        String fetchUrlNoParam = UrlParse.fetchUrlNoParam(str);
        String videoUrlParam = videoUrlParam(fetchUrlNoParam, i, j, str2);
        return fetchUrlNoParam + "?" + videoUrlParam;
    }

    private String getUrlPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new URL(str).getPath();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
