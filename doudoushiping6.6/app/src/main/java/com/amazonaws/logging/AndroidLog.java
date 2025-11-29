package com.amazonaws.logging;

import android.util.Log;
import com.amazonaws.logging.LogFactory;

/* loaded from: classes2.dex */
public class AndroidLog implements Log {

    /* renamed from: a */
    private final String f6416a;

    /* renamed from: b */
    private LogFactory.Level f6417b = null;

    public AndroidLog(String str) {
        this.f6416a = str;
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public boolean mo65855a() {
        return Log.isLoggable(this.f6416a, 3) && (m65857f() == null || m65857f().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public boolean mo65851b() {
        return Log.isLoggable(this.f6416a, 6) && (m65857f() == null || m65857f().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public boolean mo65848c() {
        return Log.isLoggable(this.f6416a, 4) && (m65857f() == null || m65857f().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public boolean mo65845d() {
        return Log.isLoggable(this.f6416a, 2) && (m65857f() == null || m65857f().getValue() <= LogFactory.Level.TRACE.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public boolean mo65842e() {
        return Log.isLoggable(this.f6416a, 5) && (m65857f() == null || m65857f().getValue() <= LogFactory.Level.WARN.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65853a(Object obj) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.TRACE.getValue()) {
            Log.v(this.f6416a, obj.toString());
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65852a(Object obj, Throwable th) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.TRACE.getValue()) {
            Log.v(this.f6416a, obj.toString(), th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public void mo65850b(Object obj) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f6416a, obj.toString());
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public void mo65849b(Object obj, Throwable th) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f6416a, obj.toString(), th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public void mo65847c(Object obj) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.INFO.getValue()) {
            Log.i(this.f6416a, obj.toString());
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public void mo65846c(Object obj, Throwable th) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.INFO.getValue()) {
            Log.i(this.f6416a, obj.toString(), th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public void mo65844d(Object obj) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f6416a, obj.toString());
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public void mo65843d(Object obj, Throwable th) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f6416a, obj.toString(), th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public void mo65841e(Object obj) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f6416a, obj.toString());
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public void mo65840e(Object obj, Throwable th) {
        if (m65857f() == null || m65857f().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f6416a, obj.toString(), th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65854a(LogFactory.Level level) {
        this.f6417b = level;
    }

    /* renamed from: f */
    private LogFactory.Level m65857f() {
        LogFactory.Level level = this.f6417b;
        return level != null ? level : LogFactory.m65839a();
    }
}
