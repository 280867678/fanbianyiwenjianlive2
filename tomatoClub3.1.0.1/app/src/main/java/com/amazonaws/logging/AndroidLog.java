package com.amazonaws.logging;

import android.util.Log;

/* loaded from: classes.dex */
public class AndroidLog implements Log {
    private final String a;

    public AndroidLog(String str) {
        this.a = str;
    }

    @Override // com.amazonaws.logging.Log
    public void a(Object obj) {
        Log.d(this.a, obj.toString());
    }

    @Override // com.amazonaws.logging.Log
    public void b(Object obj) {
        Log.i(this.a, obj.toString());
    }

    @Override // com.amazonaws.logging.Log
    public void c(Object obj) {
        Log.w(this.a, obj.toString());
    }

    @Override // com.amazonaws.logging.Log
    public void d(Object obj) {
        Log.e(this.a, obj.toString());
    }

    @Override // com.amazonaws.logging.Log
    public void e(Object obj) {
        Log.v(this.a, obj.toString());
    }

    @Override // com.amazonaws.logging.Log
    public boolean isDebugEnabled() {
        return Log.isLoggable(this.a, 3);
    }

    @Override // com.amazonaws.logging.Log
    public boolean isErrorEnabled() {
        return Log.isLoggable(this.a, 6);
    }

    @Override // com.amazonaws.logging.Log
    public boolean isInfoEnabled() {
        return Log.isLoggable(this.a, 4);
    }

    @Override // com.amazonaws.logging.Log
    public void a(Object obj, Throwable th) {
        Log.d(this.a, obj.toString(), th);
    }

    @Override // com.amazonaws.logging.Log
    public void b(Object obj, Throwable th) {
        Log.w(this.a, obj.toString(), th);
    }

    @Override // com.amazonaws.logging.Log
    public void c(Object obj, Throwable th) {
        Log.e(this.a, obj.toString(), th);
    }
}
