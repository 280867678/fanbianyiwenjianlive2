package com.hex.wanshiwu.v2.nidongde.tom.util;

import android.util.Base64;
import java.io.UnsupportedEncodingException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.util.TomBase64Util */
/* loaded from: classes2.dex */
public class TomBase64Util {
    /* renamed from: a */
    public static byte[] m10816a(String str) throws UnsupportedEncodingException {
        return Base64.decode(str, 0);
    }
}
