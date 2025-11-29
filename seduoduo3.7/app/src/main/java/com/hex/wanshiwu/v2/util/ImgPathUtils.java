package com.hex.wanshiwu.v2.util;

import android.net.Uri;
import com.hex.wanshiwu.v2.repository.SPRepo;

/* renamed from: com.hex.wanshiwu.v2.util.ImgPathUtils */
/* loaded from: classes2.dex */
public class ImgPathUtils {
    /* renamed from: a */
    public static String m8924a(String str) {
        if (Uri.parse(str).getScheme() != null) {
            return str;
        }
        return SPRepo.m9034S().m9013e() + str;
    }
}
