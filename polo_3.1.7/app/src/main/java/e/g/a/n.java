package e.g.a;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: ProxyCacheUtils.java */
/* loaded from: classes.dex */
public class n {
    public static void a(byte[] bArr, long j, int i2) {
        l.a(bArr, "Buffer must be not null!");
        boolean z = true;
        l.a(j >= 0, "Data offset must be positive!");
        if (i2 < 0 || i2 > bArr.length) {
            z = false;
        }
        l.a(z, "Length must be in range [0..buffer.length]");
    }

    public static String b(String str) {
        try {
            return URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Error decoding url", e2);
        }
    }

    public static String c(String str) {
        try {
            return URLEncoder.encode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Error encoding url", e2);
        }
    }

    public static String d(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                f.a("Error closing resource", e2);
            }
        }
    }

    public static String a(String str) {
        try {
            return a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i2])));
        }
        return stringBuffer.toString();
    }
}
