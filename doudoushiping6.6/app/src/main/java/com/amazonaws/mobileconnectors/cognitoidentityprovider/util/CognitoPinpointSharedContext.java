package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.UUID;

/* loaded from: classes2.dex */
public class CognitoPinpointSharedContext {

    /* renamed from: a */
    private static final Log f7304a = LogFactory.m65837a(CognitoPinpointSharedContext.class);

    /* renamed from: b */
    private static final String f7305b = "UniqueId";

    /* renamed from: c */
    private static final String f7306c = "515d6767-01b7-49e5-8273-c8d11b0f331d";

    /* renamed from: a */
    public static String m64996a(Context context, String str) {
        return m64995a(context, str, f7305b);
    }

    /* renamed from: a */
    public static String m64995a(Context context, String str, String str2) {
        if (!(context == null || str == null || str2 == null)) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str + f7306c, 0);
                String string = sharedPreferences.getString(str2, null);
                if (string != null) {
                    return string;
                }
                String uuid = UUID.randomUUID().toString();
                sharedPreferences.edit().putString(str2, uuid).apply();
                return uuid;
            } catch (Exception e) {
                f7304a.mo65840e("Error while reading from SharedPreferences", e);
            }
        }
        return null;
    }
}
