package com.liulishuo.filedownloader.model;

import com.liulishuo.filedownloader.a;

/* compiled from: FileDownloadStatus.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final byte f7958a = 10;

    /* renamed from: b  reason: collision with root package name */
    public static final byte f7959b = 11;

    /* renamed from: c  reason: collision with root package name */
    public static final byte f7960c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final byte f7961d = 6;
    public static final byte e = 2;
    public static final byte f = 3;
    public static final byte g = 4;
    public static final byte h = 5;
    public static final byte i = -1;
    public static final byte j = -2;
    public static final byte k = -3;
    public static final byte l = -4;
    public static final byte m = 0;

    public static boolean a(int i2) {
        return i2 > 0;
    }

    public static boolean a(int i2, int i3) {
        if ((i2 != 3 && i2 != 5 && i2 == i3) || b(i2)) {
            return false;
        }
        if (i2 >= 1 && i2 <= 6 && i3 >= 10 && i3 <= 11) {
            return false;
        }
        if (i2 == 1) {
            return i3 != 0;
        }
        if (i2 == 2) {
            return (i3 == 0 || i3 == 1 || i3 == 6) ? false : true;
        }
        if (i2 == 3) {
            return (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 6) ? false : true;
        }
        if (i2 == 5) {
            return (i3 == 1 || i3 == 6) ? false : true;
        }
        if (i2 != 6) {
            return true;
        }
        return (i3 == 0 || i3 == 1) ? false : true;
    }

    public static boolean b(int i2) {
        return i2 < 0;
    }

    public static boolean b(int i2, int i3) {
        if ((i2 != 3 && i2 != 5 && i2 == i3) || b(i2)) {
            return false;
        }
        if (i3 == -2 || i3 == -1) {
            return true;
        }
        if (i2 == 0) {
            return i3 == 10;
        }
        if (i2 == 1) {
            return i3 == 6;
        }
        if (i2 == 2 || i2 == 3) {
            return i3 == -3 || i3 == 3 || i3 == 5;
        }
        if (i2 == 5 || i2 == 6) {
            return i3 == 2 || i3 == 5;
        }
        if (i2 == 10) {
            return i3 == 11;
        }
        if (i2 != 11) {
            return false;
        }
        return i3 == -4 || i3 == -3 || i3 == 1;
    }

    public static boolean a(a aVar) {
        return aVar.U() == 0 || aVar.U() == 3;
    }
}
