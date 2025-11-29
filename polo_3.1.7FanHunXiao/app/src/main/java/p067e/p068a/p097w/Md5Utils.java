package p067e.p068a.p097w;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.w.i */
/* loaded from: classes.dex */
public class Md5Utils {
    /* renamed from: a */
    public static byte[] m10477a(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            try {
                MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                }
                byte[] digest = instance.digest();
                try {
                    bufferedInputStream.close();
                } catch (Exception e) {
                    Log a = LogFactory.m21444a(Md5Utils.class);
                    a.mo10792a("Unable to close input stream of hash candidate: " + e);
                }
                return digest;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    Log a2 = LogFactory.m21444a(Md5Utils.class);
                    a2.mo10792a("Unable to close input stream of hash candidate: " + e2);
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: b */
    public static String m10474b(byte[] bArr) {
        return Base64.encodeAsString(m10476a(bArr));
    }

    /* renamed from: b */
    public static String m10475b(File file) throws IOException {
        return Base64.encodeAsString(m10478a(file));
    }

    /* renamed from: a */
    public static byte[] m10476a(byte[] bArr) {
        try {
            return MessageDigest.getInstance(LitePalSupport.MD5).digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static byte[] m10478a(File file) throws IOException {
        return m10477a(new FileInputStream(file));
    }
}
