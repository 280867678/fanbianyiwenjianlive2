package com.leon.channel.helper;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.leon.channel.reader.ChannelReader;
import java.io.File;

/* loaded from: classes2.dex */
public class ChannelReaderUtil {

    /* renamed from: a */
    public static String f32522a;

    /* renamed from: a */
    public static String m8633a(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                return null;
            }
            return applicationInfo.sourceDir;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m8632b(Context context) {
        if (f32522a == null) {
            String d = m8630d(context);
            if (d == null) {
                d = m8631c(context);
            }
            f32522a = d;
        }
        return f32522a;
    }

    /* renamed from: c */
    public static String m8631c(Context context) {
        String a = ChannelReader.m8629a(new File(m8633a(context)));
        Log.i("ChannelReaderUtil", "getChannelByV1 , channel = " + a);
        return a;
    }

    /* renamed from: d */
    public static String m8630d(Context context) {
        String b = ChannelReader.m8628b(new File(m8633a(context)));
        Log.i("ChannelReaderUtil", "getChannelByV2 , channel = " + b);
        return b;
    }
}
