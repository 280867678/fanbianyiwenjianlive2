package com.hex.wanshiwu.v2.core.glide.p351qk;

import android.util.Base64;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* renamed from: com.hex.wanshiwu.v2.core.glide.qk.QKImageUtil */
/* loaded from: classes2.dex */
public class QKImageUtil {

    /* renamed from: a */
    public static final int f29135a = 11;

    /* renamed from: a */
    public static byte[] m14550a(String str) throws IOException {
        return Base64.decode(str.substring(32).replace((char) 9792, 'A').replace((char) 9794, 'B').replace((char) 9827, 'C').replace((char) 8251, 'D').replace((char) 10027, 'E').replace((char) 10025, 'F').replace((char) 8857, 'G').replace((char) 9787, 'H').replace((char) 946, 'I').replace((char) 952, 'J').replace((char) 951, 'K').replace((char) 969, 'L').replace((char) 948, 'M').replace((char) 1098, 'N').getBytes(StandardCharsets.UTF_8), 16);
    }

    /* renamed from: b */
    public static String m14549b(String str) {
        return "QK20210831:" + str;
    }

    /* renamed from: c */
    public static String m14548c(String str) {
        return str.substring(f29135a);
    }
}
