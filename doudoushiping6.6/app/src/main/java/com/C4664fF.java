package com;

import android.os.Build;
import android.util.Log;
import java.io.File;

/* compiled from: ۢۖۖۖۖۖۢۖۖۖۖۖۖۢۖۢۢۖۖۢۢۢۢۢۢۢۢۢۖۖ */
/* renamed from: com.fF */
/* loaded from: classes6.dex */
public final class C4664fF {

    /* renamed from: f */
    public static final File f13560f = new File("/proc/self/fd");

    /* renamed from: g */
    public static volatile C4664fF f13561g;

    /* renamed from: a */
    public final boolean f13562a;

    /* renamed from: b */
    public final int f13563b;

    /* renamed from: c */
    public final int f13564c;

    /* renamed from: d */
    public int f13565d;

    /* renamed from: e */
    public boolean f13566e = true;

    public C4664fF() {
        boolean z = true;
        String str = Build.MODEL;
        if (str != null && str.length() >= 7) {
            String substring = Build.MODEL.substring(0, 7);
            char c = 65535;
            switch (substring.hashCode()) {
                case -1398613787:
                    if (substring.equals("SM-A520")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1398431166:
                    if (substring.equals("SM-G930")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1398431161:
                    if (substring.equals("SM-G935")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1398431073:
                    if (substring.equals("SM-G960")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1398431068:
                    if (substring.equals("SM-G965")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1398343746:
                    if (substring.equals("SM-J720")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1398222624:
                    if (substring.equals("SM-N935")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    if (Build.VERSION.SDK_INT == 26) {
                        z = false;
                        break;
                    }
                    break;
            }
        }
        this.f13562a = z;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f13563b = 20000;
            this.f13564c = 0;
            return;
        }
        this.f13563b = 700;
        this.f13564c = 128;
    }

    /* renamed from: b */
    public static C4664fF m55170b() {
        if (f13561g == null) {
            synchronized (C4664fF.class) {
                if (f13561g == null) {
                    f13561g = new C4664fF();
                }
            }
        }
        return f13561g;
    }

    /* renamed from: a */
    public final synchronized boolean m55172a() {
        boolean z = true;
        int i = this.f13565d + 1;
        this.f13565d = i;
        if (i >= 50) {
            this.f13565d = 0;
            if (f13560f.list().length >= this.f13563b) {
                z = false;
            }
            this.f13566e = z;
            if (!z) {
                Log.isLoggable("Downsampler", 5);
            }
        }
        return this.f13566e;
    }

    /* renamed from: a */
    public boolean m55171a(int i, int i2, boolean z, boolean z2) {
        int i3;
        return z && this.f13562a && Build.VERSION.SDK_INT >= 26 && !z2 && i >= (i3 = this.f13564c) && i2 >= i3 && m55172a();
    }
}
