package uk.co.senab.photoview.g;

import android.util.Log;

/* compiled from: LoggerDefault.java */
/* loaded from: classes2.dex */
public class c implements b {
    @Override // uk.co.senab.photoview.g.b
    public int a(String str, String str2) {
        return Log.w(str, str2);
    }

    @Override // uk.co.senab.photoview.g.b
    public int b(String str, String str2) {
        return Log.e(str, str2);
    }

    @Override // uk.co.senab.photoview.g.b
    public int c(String str, String str2) {
        return Log.v(str, str2);
    }

    @Override // uk.co.senab.photoview.g.b
    public int d(String str, String str2) {
        return Log.d(str, str2);
    }

    @Override // uk.co.senab.photoview.g.b
    public int e(String str, String str2) {
        return Log.i(str, str2);
    }

    @Override // uk.co.senab.photoview.g.b
    public int a(String str, String str2, Throwable th) {
        return Log.w(str, str2, th);
    }

    @Override // uk.co.senab.photoview.g.b
    public int b(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }

    @Override // uk.co.senab.photoview.g.b
    public int c(String str, String str2, Throwable th) {
        return Log.v(str, str2, th);
    }

    @Override // uk.co.senab.photoview.g.b
    public int d(String str, String str2, Throwable th) {
        return Log.d(str, str2, th);
    }

    @Override // uk.co.senab.photoview.g.b
    public int e(String str, String str2, Throwable th) {
        return Log.i(str, str2, th);
    }
}
