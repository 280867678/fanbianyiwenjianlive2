package tencent.p656uc;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* renamed from: tencent.uc.a */
/* loaded from: classes.dex */
public class QKImageUtil {
    /* renamed from: a */
    public static byte[] m3075a(String str) {
        return Base64.decode(str.substring(32).replace((char) 9792, 'A').replace((char) 9794, 'B').replace((char) 9827, 'C').replace((char) 8251, 'D').replace((char) 10027, 'E').replace((char) 10025, 'F').replace((char) 8857, 'G').replace((char) 9787, 'H').replace((char) 946, 'I').replace((char) 952, 'J').replace((char) 951, 'K').replace((char) 969, 'L').replace((char) 948, 'M').replace((char) 1098, 'N').getBytes(StandardCharsets.UTF_8), 16);
    }
}
