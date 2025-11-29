package e.a.o;

import android.util.Log;
import com.amazonaws.logging.LogFactory;

/* compiled from: AndroidLog.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f7643a;

    /* renamed from: b  reason: collision with root package name */
    public LogFactory.Level f7644b = null;

    public a(String str) {
        this.f7643a = str;
    }

    @Override // e.a.o.c
    public boolean a() {
        return Log.isLoggable(this.f7643a, 3) && (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // e.a.o.c
    public boolean b() {
        return Log.isLoggable(this.f7643a, 6) && (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // e.a.o.c
    public boolean c() {
        return Log.isLoggable(this.f7643a, 4) && (d() == null || d().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // e.a.o.c
    public void d(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f7643a, obj.toString());
        }
    }

    @Override // e.a.o.c
    public void e(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.TRACE.getValue()) {
            Log.v(this.f7643a, obj.toString());
        }
    }

    @Override // e.a.o.c
    public void a(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f7643a, obj.toString());
        }
    }

    @Override // e.a.o.c
    public void b(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.INFO.getValue()) {
            Log.i(this.f7643a, obj.toString());
        }
    }

    @Override // e.a.o.c
    public void c(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f7643a, obj.toString());
        }
    }

    public final LogFactory.Level d() {
        LogFactory.Level level = this.f7644b;
        return level != null ? level : LogFactory.b();
    }

    @Override // e.a.o.c
    public void a(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f7643a, obj.toString(), th);
        }
    }

    @Override // e.a.o.c
    public void b(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f7643a, obj.toString(), th);
        }
    }

    @Override // e.a.o.c
    public void c(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f7643a, obj.toString(), th);
        }
    }
}
