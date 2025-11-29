package com.asha.vrlib.common;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.fasterxml.jackson.core.C4781d;

/* renamed from: com.asha.vrlib.common.e */
/* loaded from: classes2.dex */
public class C3326e {
    /* renamed from: a */
    public static Uri m60870a(Context context, int i) {
        Resources resources = context.getResources();
        return Uri.parse("android.resource://" + resources.getResourcePackageName(i) + C4781d.f14060a + resources.getResourceTypeName(i) + C4781d.f14060a + resources.getResourceEntryName(i));
    }
}
