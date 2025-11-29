package d.b.a.q;

import a.b.a.g0;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: Key.java */
/* loaded from: classes.dex */
public interface h {
    public static final Charset CHARSET = Charset.forName("UTF-8");
    public static final String STRING_CHARSET_NAME = "UTF-8";

    void a(@g0 MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
