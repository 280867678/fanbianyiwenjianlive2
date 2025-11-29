package p067e.p068a.p075o;

import android.util.Log;
import com.amazonaws.logging.LogFactory;

/* renamed from: e.a.o.a */
/* loaded from: classes.dex */
public class AndroidLog implements Log {

    /* renamed from: a */
    public final String f11863a;

    /* renamed from: b */
    public LogFactory.Level f11864b = null;

    public AndroidLog(String str) {
        this.f11863a = str;
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public boolean mo10793a() {
        return Log.isLoggable(this.f11863a, 3) && (m10795d() == null || m10795d().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public boolean mo10790b() {
        return Log.isLoggable(this.f11863a, 6) && (m10795d() == null || m10795d().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public boolean mo10787c() {
        return Log.isLoggable(this.f11863a, 4) && (m10795d() == null || m10795d().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: d */
    public void mo10784d(Object obj) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f11863a, obj.toString());
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: e */
    public void mo10783e(Object obj) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.TRACE.getValue()) {
            Log.v(this.f11863a, obj.toString());
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public void mo10792a(Object obj) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f11863a, obj.toString());
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public void mo10789b(Object obj) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.INFO.getValue()) {
            Log.i(this.f11863a, obj.toString());
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public void mo10786c(Object obj) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f11863a, obj.toString());
        }
    }

    /* renamed from: d */
    public final LogFactory.Level m10795d() {
        LogFactory.Level level = this.f11864b;
        return level != null ? level : LogFactory.m21442b();
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public void mo10791a(Object obj, Throwable th) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            Log.d(this.f11863a, obj.toString(), th);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public void mo10788b(Object obj, Throwable th) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.WARN.getValue()) {
            Log.w(this.f11863a, obj.toString(), th);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public void mo10785c(Object obj, Throwable th) {
        if (m10795d() == null || m10795d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            Log.e(this.f11863a, obj.toString(), th);
        }
    }
}
