package com.gg.ssp.video.videoview.b;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;

/* compiled from: DataSource */
public class a implements Serializable {
    private String a;
    private Uri b;
    private HashMap<String, String> c;
    private c d;
    private String e;
    private int f = -1;
    private int g;
    private boolean h;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public Uri b() {
        return this.b;
    }

    public HashMap<String, String> c() {
        return this.c;
    }

    public c d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public int f() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }

    public boolean g() {
        return this.h;
    }

    public int h() {
        return this.f;
    }

    public static Uri a(String str, int i) {
        return Uri.parse("android.resource://" + str + "/" + i);
    }

    public static AssetFileDescriptor a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return context.getAssets().openFd(str);
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
