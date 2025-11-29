package com.amap.api.p213a.p214a;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: com.amap.api.a.a.dn */
/* loaded from: classes.dex */
public class AndroidAssets {

    /* renamed from: b */
    static AndroidAssets f9337b;

    /* renamed from: a */
    Context f9338a;

    /* renamed from: a */
    public static String m15579a(String str) {
        StringBuilder sb = new StringBuilder();
        InputStream b = f9337b.m15578b(str);
        if (b == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(b, "utf-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append('\n');
            }
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m15580a(Context context) {
        f9337b = new AndroidAssets(context);
    }

    private AndroidAssets(Context context) {
        this.f9338a = context;
    }

    /* renamed from: b */
    public InputStream m15578b(String str) {
        try {
            return this.f9338a.getAssets().open(str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
