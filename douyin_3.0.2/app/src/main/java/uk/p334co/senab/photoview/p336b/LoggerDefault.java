package uk.p334co.senab.photoview.p336b;

import android.util.Log;

/* renamed from: uk.co.senab.photoview.b.c */
/* loaded from: classes2.dex */
public class LoggerDefault implements AbstractC6618b {
    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: a */
    public int mo82a(String str, String str2) {
        return Log.v(str, str2);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: a */
    public int mo81a(String str, String str2, Throwable th) {
        return Log.v(str, str2, th);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: b */
    public int mo80b(String str, String str2) {
        return Log.d(str, str2);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: b */
    public int mo79b(String str, String str2, Throwable th) {
        return Log.d(str, str2, th);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: c */
    public int mo78c(String str, String str2) {
        return Log.i(str, str2);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: c */
    public int mo77c(String str, String str2, Throwable th) {
        return Log.i(str, str2, th);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: d */
    public int mo76d(String str, String str2) {
        return Log.w(str, str2);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: d */
    public int mo75d(String str, String str2, Throwable th) {
        return Log.w(str, str2, th);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: e */
    public int mo74e(String str, String str2) {
        return Log.e(str, str2);
    }

    @Override // uk.p334co.senab.photoview.p336b.AbstractC6618b
    /* renamed from: e */
    public int mo73e(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }
}
