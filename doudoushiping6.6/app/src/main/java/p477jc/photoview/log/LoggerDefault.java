package p477jc.photoview.log;

import android.util.Log;

/* renamed from: jc.photoview.log.LoggerDefault */
/* loaded from: classes.dex */
public class LoggerDefault implements Logger {
    @Override // p477jc.photoview.log.Logger
    /* renamed from: v */
    public int mo14652v(String str, String str2) {
        return Log.v(str, str2);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: v */
    public int mo14651v(String str, String str2, Throwable th) {
        return Log.v(str, str2, th);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: d */
    public int mo14658d(String str, String str2) {
        return Log.d(str, str2);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: d */
    public int mo14657d(String str, String str2, Throwable th) {
        return Log.d(str, str2, th);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: i */
    public int mo14654i(String str, String str2) {
        return Log.i(str, str2);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: i */
    public int mo14653i(String str, String str2, Throwable th) {
        return Log.i(str, str2, th);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: w */
    public int mo14650w(String str, String str2) {
        return Log.w(str, str2);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: w */
    public int mo14649w(String str, String str2, Throwable th) {
        return Log.w(str, str2, th);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: e */
    public int mo14656e(String str, String str2) {
        return Log.e(str, str2);
    }

    @Override // p477jc.photoview.log.Logger
    /* renamed from: e */
    public int mo14655e(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }
}
