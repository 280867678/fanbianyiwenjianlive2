package com.coloros.ocs.base.common.p130a;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.p130a.AbstractC4077c;
import com.coloros.ocs.base.common.p130a.C4060a;
import com.coloros.ocs.base.common.p130a.C4060a.AbstractC4064d;
import com.coloros.ocs.base.common.p130a.C4083h;
import com.coloros.ocs.base.internal.C4098a;
import com.coloros.ocs.base.p128a.C4014b;
import com.coloros.ocs.base.p128a.C4015c;
import com.coloros.ocs.base.p128a.C4016d;
import com.coloros.ocs.base.p129b.AbstractC4032g;
import com.coloros.ocs.base.p129b.C4036j;

/* renamed from: com.coloros.ocs.base.common.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC4077c<O extends C4060a.AbstractC4064d, R extends AbstractC4077c> {

    /* renamed from: a */
    O f11832a;

    /* renamed from: b */
    private Context f11833b;

    /* renamed from: c */
    private C4060a<O> f11834c;

    /* renamed from: d */
    private C4089k f11835d;

    /* renamed from: e */
    private C4098a f11836e;

    /* renamed from: a */
    public abstract boolean mo56973a(String str);

    /* renamed from: i */
    public abstract int mo56965i();

    /* renamed from: k */
    protected abstract void mo56963k();

    protected AbstractC4077c(@NonNull Context context, C4060a<O> aVar, C4098a aVar2) {
        C4015c.m57128a(context, "Null context is not permitted.");
        C4015c.m57128a(aVar, "Api must not be null.");
        this.f11833b = context.getApplicationContext();
        C4014b.m57137a(this.f11833b);
        this.f11834c = aVar;
        this.f11836e = aVar2;
        this.f11835d = C4089k.m56945a(this.f11833b);
        this.f11835d.m56939a(this, this.f11836e);
    }

    @MainThread
    public AbstractC4077c(@NonNull Activity activity, C4060a<O> aVar, @Nullable O o, C4098a aVar2) {
        C4015c.m57128a(activity, "Null activity is not permitted.");
        C4015c.m57128a(aVar, "Api must not be null.");
        this.f11833b = activity.getApplicationContext();
        C4014b.m57137a(this.f11833b);
        this.f11834c = aVar;
        this.f11832a = o;
        this.f11836e = aVar2;
        this.f11835d = C4089k.m56945a(this.f11833b);
        this.f11835d.m56939a(this, this.f11836e);
    }

    public AbstractC4077c(@NonNull Context context, C4060a<O> aVar, @Nullable O o, C4098a aVar2) {
        C4015c.m57128a(context, "Null context is not permitted.");
        C4015c.m57128a(aVar, "Api must not be null.");
        this.f11833b = context.getApplicationContext();
        C4014b.m57137a(this.f11833b);
        this.f11834c = aVar;
        this.f11832a = o;
        this.f11836e = aVar2;
        this.f11835d = C4089k.m56945a(this.f11833b);
        this.f11835d.m56939a(this, this.f11836e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C4060a<O> m56980a() {
        return this.f11834c;
    }

    /* renamed from: b */
    protected IBinder m56972b() {
        C4014b.m57134a("getRemoteService");
        return C4089k.m56943a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public boolean m56971c() {
        return C4089k.m56934d(this);
    }

    /* renamed from: d */
    protected void m56970d() {
        C4089k.m56944a(this.f11834c.m57027c());
        C4089k.m56937b(this.f11834c.m57027c());
    }

    /* renamed from: e */
    protected int m56969e() {
        return C4089k.m56936b(this);
    }

    /* renamed from: f */
    protected void m56968f() {
        C4014b.m57134a("color api add to cache");
        this.f11835d.m56939a(this, this.f11836e);
    }

    /* renamed from: g */
    protected void m56967g() {
        C4014b.m57134a("color api disconnect");
        C4089k kVar = this.f11835d;
        C4014b.m57132b("ColorApiManager", "handleDisconnect");
        Message obtainMessage = kVar.f11863a.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = this;
        kVar.f11863a.sendMessage(obtainMessage);
    }

    /* renamed from: h */
    protected boolean m56966h() {
        return C4016d.m57124a(this.f11833b, "com.coloros.ocs.opencapabilityservice");
    }

    /* renamed from: j */
    protected AuthResult m56964j() {
        return C4089k.m56935c(this);
    }

    /* renamed from: a */
    public R m56976a(AbstractC4082g gVar) {
        return m56975a(gVar, new Handler(Looper.getMainLooper()));
    }

    /* renamed from: a */
    public R m56978a(AbstractC4081f fVar) {
        return m56977a(fVar, new Handler(Looper.getMainLooper()));
    }

    /* renamed from: a */
    public R m56975a(AbstractC4082g gVar, @Nullable Handler handler) {
        this.f11835d.m56941a(this, gVar, handler);
        return this;
    }

    /* renamed from: a */
    public R m56977a(AbstractC4081f fVar, @Nullable Handler handler) {
        C4089k.m56942a(this, fVar, handler);
        return this;
    }

    /* renamed from: a */
    protected <TResult> AbstractC4032g<TResult> m56974a(C4083h.AbstractC4085b<TResult> bVar, C4083h.AbstractC4084a<TResult> aVar) {
        return m56979a(Looper.getMainLooper(), bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <TResult> AbstractC4032g<TResult> m56979a(Looper looper, C4083h.AbstractC4085b<TResult> bVar, C4083h.AbstractC4084a<TResult> aVar) {
        C4014b.m57134a("color doRegisterListener");
        C4036j jVar = new C4036j();
        C4089k.m56940a(this, new C4083h(looper, jVar, bVar, aVar));
        return jVar;
    }
}
