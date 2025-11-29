package p067e.p157g.p158a;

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

/* renamed from: e.g.a.n */
/* loaded from: classes.dex */
public class ProxyCacheUtils {
    /* renamed from: a */
    public static void m8882a(byte[] bArr, long j, int i) {
        Preconditions.m8904a(bArr, "Buffer must be not null!");
        boolean z = true;
        Preconditions.m8902a(j >= 0, "Data offset must be positive!");
        if (i < 0 || i > bArr.length) {
            z = false;
        }
        Preconditions.m8902a(z, "Length must be in range [0..buffer.length]");
    }

    /* renamed from: b */
    public static String m8881b(String str) {
        try {
            return URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }

    /* renamed from: c */
    public static String m8880c(String str) {
        try {
            return URLEncoder.encode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }

    /* renamed from: d */
    public static String m8879d(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    /* renamed from: a */
    public static void m8885a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                HttpProxyCacheDebuger.m8960a("Error closing resource", e);
            }
        }
    }

    /* renamed from: a */
    public static String m8884a(String str) {
        try {
            return m8883a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static String m8883a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString();
    }
}
