package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzik {
    /* renamed from: a */
    public static String m22265a(Context context, String str) {
        try {
            return new StringResourceValueReader(context).m24847a(str);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m22264a(String str, String[] strArr, String[] strArr2) {
        boolean z;
        Preconditions.m24858a(strArr);
        Preconditions.m24858a(strArr2);
        int min = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < min; i++) {
            String str2 = strArr[i];
            if (str == null && str2 == null) {
                z = true;
            } else {
                z = str == null ? false : str.equals(str2);
            }
            if (z) {
                return strArr2[i];
            }
        }
        return null;
    }
}
