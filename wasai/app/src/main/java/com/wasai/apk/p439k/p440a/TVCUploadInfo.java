package com.wasai.apk.p439k.p440a;

import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Pattern;

/* renamed from: com.wasai.apk.k.a.e */
/* loaded from: classes2.dex */
public class TVCUploadInfo {

    /* renamed from: a */
    private String f23168a;

    /* renamed from: b */
    private String f23169b;

    /* renamed from: c */
    private long f23170c;

    /* renamed from: d */
    private String f23171d;

    /* renamed from: e */
    private String f23172e;

    /* renamed from: f */
    private String f23173f;

    /* renamed from: g */
    private long f23174g = 0;

    /* renamed from: h */
    private long f23175h = 0;

    /* renamed from: i */
    private String f23176i;

    public TVCUploadInfo(String str, String str2, String str3, String str4, String str5) {
        this.f23173f = null;
        this.f23168a = str;
        this.f23169b = str2;
        this.f23171d = str3;
        this.f23172e = str4;
        this.f23173f = str5;
    }

    /* renamed from: a */
    public String m3729a() {
        return this.f23168a;
    }

    /* renamed from: b */
    public String m3727b() {
        return this.f23169b;
    }

    /* renamed from: c */
    public String m3726c() {
        return this.f23171d;
    }

    /* renamed from: d */
    public String m3725d() {
        return this.f23172e;
    }

    /* renamed from: e */
    public boolean m3724e() {
        return !TextUtils.isEmpty(this.f23171d) && !TextUtils.isEmpty(this.f23172e);
    }

    /* renamed from: f */
    public String m3723f() {
        if (this.f23173f == null) {
            int lastIndexOf = this.f23169b.lastIndexOf(47);
            this.f23173f = this.f23169b.substring(-1 == lastIndexOf ? 0 : lastIndexOf + 1);
        }
        return this.f23173f;
    }

    /* renamed from: g */
    public String m3722g() {
        if (this.f23176i == null) {
            int lastIndexOf = this.f23172e.lastIndexOf(47);
            this.f23176i = this.f23172e.substring(-1 == lastIndexOf ? 0 : lastIndexOf + 1);
        }
        return this.f23176i;
    }

    /* renamed from: h */
    public long m3721h() {
        if (0 == this.f23174g) {
            Log.i("getFileSize", "getFileSize: " + this.f23169b);
            File file = new File(this.f23169b);
            try {
                if (file.exists()) {
                    this.f23174g = new FileInputStream(file).available();
                }
            } catch (Exception e) {
                Log.e("getFileSize", "getFileSize: " + e);
            }
        }
        return this.f23174g;
    }

    /* renamed from: i */
    public long m3720i() {
        if (0 == this.f23175h) {
            Log.i("getCoverFileSize", "getCoverFileSize: " + this.f23172e);
            File file = new File(this.f23172e);
            try {
                if (file.exists()) {
                    this.f23175h = new FileInputStream(file).available();
                }
            } catch (Exception e) {
                Log.e("getCoverFileSize", "getCoverFileSize: " + e);
            }
        }
        return this.f23175h;
    }

    /* renamed from: j */
    public long m3719j() {
        if (0 == this.f23170c) {
            this.f23170c = new File(this.f23169b).lastModified();
        }
        return this.f23170c;
    }

    /* renamed from: a */
    public boolean m3728a(String str) {
        return Pattern.compile("[/ : * ? \" < >]").matcher(str).find();
    }
}
