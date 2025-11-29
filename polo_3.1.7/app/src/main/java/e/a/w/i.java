package e.a.w;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import e.a.o.c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: Md5Utils.java */
/* loaded from: classes.dex */
public class i {
    public static byte[] a(InputStream inputStream) throws IOException {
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
                } catch (Exception e2) {
                    c a2 = LogFactory.a(i.class);
                    a2.a("Unable to close input stream of hash candidate: " + e2);
                }
                return digest;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e3) {
                    c a3 = LogFactory.a(i.class);
                    a3.a("Unable to close input stream of hash candidate: " + e3);
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static String b(byte[] bArr) {
        return Base64.encodeAsString(a(bArr));
    }

    public static String b(File file) throws IOException {
        return Base64.encodeAsString(a(file));
    }

    public static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance(LitePalSupport.MD5).digest(bArr);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static byte[] a(File file) throws IOException {
        return a(new FileInputStream(file));
    }
}
