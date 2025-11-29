package com.coloros.ocs.base.common.p130a;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.p130a.C4060a;
import com.coloros.ocs.base.internal.C4098a;
import com.coloros.ocs.base.p128a.C4014b;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.coloros.ocs.base.common.a.l */
/* loaded from: classes2.dex */
public class C4092l implements AbstractC4078d {

    /* renamed from: a */
    private static final String f11871a = "l";

    /* renamed from: b */
    private Lock f11872b = new ReentrantLock();

    /* renamed from: c */
    private C4060a f11873c;

    /* renamed from: d */
    private C4060a.AbstractC4070f f11874d;

    public C4092l(Context context, C4060a aVar, C4060a.AbstractC4064d dVar, C4098a aVar2) {
        C4014b.m57130d(f11871a, "init color client impl");
        this.f11873c = aVar;
        this.f11874d = this.f11873c.m57028b().mo57025a(context, Looper.getMainLooper(), aVar2, dVar);
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: a */
    public C4060a mo56933a() {
        return this.f11873c;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: b */
    public void mo56928b() {
        C4014b.m57133a(f11871a, "connect()");
        this.f11872b.lock();
        try {
            try {
                if (this.f11874d != null) {
                    this.f11874d.mo57017a();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f11872b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: c */
    public void mo56927c() {
        this.f11872b.lock();
        try {
            try {
                if (this.f11874d != null && this.f11874d.mo57002c()) {
                    this.f11874d.mo57006b();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f11872b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: d */
    public Looper mo56926d() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo57000d();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: e */
    public boolean mo56925e() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo57002c();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: f */
    public boolean mo56924f() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo56998e();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: g */
    public IBinder mo56923g() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo56992i();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: a */
    public <T> void mo56930a(C4083h<T> hVar) {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            fVar.mo57010a(hVar);
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: h */
    public int mo56922h() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo56993h();
        }
        return 0;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: i */
    public AuthResult mo56921i() {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            return fVar.mo56991j();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: a */
    public void mo56931a(AbstractC4082g gVar, @Nullable Handler handler) {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            fVar.mo57011a(gVar, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: a */
    public void mo56932a(AbstractC4081f fVar, @Nullable Handler handler) {
        C4060a.AbstractC4070f fVar2 = this.f11874d;
        if (fVar2 != null) {
            fVar2.mo57012a(fVar, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4078d
    /* renamed from: a */
    public void mo56929a(AbstractC4093m mVar) {
        C4060a.AbstractC4070f fVar = this.f11874d;
        if (fVar != null) {
            fVar.mo57008a(mVar);
        }
    }
}
