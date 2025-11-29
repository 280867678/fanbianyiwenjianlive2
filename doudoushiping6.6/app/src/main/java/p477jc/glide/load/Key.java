package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* renamed from: jc.glide.load.Key */
/* loaded from: classes.dex */
public interface Key {
    public static final Charset CHARSET = Charset.forName("UTF-8");
    public static final String STRING_CHARSET_NAME = "UTF-8";

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(@AbstractC0208af MessageDigest messageDigest);
}
