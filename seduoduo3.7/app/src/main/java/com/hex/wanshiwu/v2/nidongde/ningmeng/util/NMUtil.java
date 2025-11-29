package com.hex.wanshiwu.v2.nidongde.ningmeng.util;

import java.util.regex.Pattern;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMUtil */
/* loaded from: classes2.dex */
public class NMUtil {
    /* renamed from: a */
    public static String m11717a(String str) {
        return str != null ? Pattern.compile("\\s*|\t|\r|\n").matcher(str).replaceAll("") : "";
    }
}
