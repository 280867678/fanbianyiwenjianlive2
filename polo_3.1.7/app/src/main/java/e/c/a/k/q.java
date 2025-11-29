package e.c.a.k;

import android.text.TextUtils;
import e.f.a.d.b;
import e.f.a.d.h0;
import e.f.a.d.w;
import java.io.PrintStream;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* compiled from: EncryptManager.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8590a = "q";

    /* renamed from: b  reason: collision with root package name */
    public static volatile q f8591b;

    public q() {
        try {
            Cipher.getInstance("AES/CFB/NoPadding");
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        } catch (NoSuchPaddingException e3) {
            e3.printStackTrace();
        }
    }

    public static q a() {
        if (f8591b == null) {
            synchronized (q.class) {
                if (f8591b == null) {
                    f8591b = new q();
                }
            }
        }
        return f8591b;
    }

    public final void b(String str) {
        PrintStream printStream = System.out;
        printStream.print(f8590a + " log=" + str);
    }

    public String c(String str) {
        return TextUtils.isEmpty(str) ? "" : a(b.a(str));
    }

    public String a(String str) {
        if (h0.a(str)) {
            return null;
        }
        b(str);
        return w.a(str);
    }
}
