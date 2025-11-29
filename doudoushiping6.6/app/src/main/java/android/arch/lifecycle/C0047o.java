package android.arch.lifecycle;

import android.arch.p001a.p004c.AbstractC0016a;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: android.arch.lifecycle.o */
/* loaded from: classes3.dex */
public class C0047o {
    private C0047o() {
    }

    @AbstractC0205ac
    /* renamed from: a */
    public static <X, Y> LiveData<Y> m72495a(@AbstractC0208af LiveData<X> liveData, @AbstractC0208af final AbstractC0016a<X, Y> aVar) {
        final C0040i iVar = new C0040i();
        iVar.m72500a(liveData, new AbstractC0044l<X>() { // from class: android.arch.lifecycle.o.1
            @Override // android.arch.lifecycle.AbstractC0044l
            public void onChanged(@AbstractC0209ag X x) {
                C0040i.this.setValue(aVar.m72567a(x));
            }
        });
        return iVar;
    }

    @AbstractC0205ac
    /* renamed from: b */
    public static <X, Y> LiveData<Y> m72494b(@AbstractC0208af LiveData<X> liveData, @AbstractC0208af final AbstractC0016a<X, LiveData<Y>> aVar) {
        final C0040i iVar = new C0040i();
        iVar.m72500a(liveData, new AbstractC0044l<X>() { // from class: android.arch.lifecycle.o.2

            /* renamed from: a */
            LiveData<Y> f101a;

            @Override // android.arch.lifecycle.AbstractC0044l
            public void onChanged(@AbstractC0209ag X x) {
                LiveData<Y> liveData2 = (LiveData) AbstractC0016a.this.m72567a(x);
                Object obj = this.f101a;
                if (obj != liveData2) {
                    if (obj != null) {
                        iVar.m72501a(obj);
                    }
                    this.f101a = liveData2;
                    Object obj2 = this.f101a;
                    if (obj2 != null) {
                        iVar.m72500a(obj2, new AbstractC0044l<Y>() { // from class: android.arch.lifecycle.o.2.1
                            @Override // android.arch.lifecycle.AbstractC0044l
                            public void onChanged(@AbstractC0209ag Y y) {
                                iVar.setValue(y);
                            }
                        });
                    }
                }
            }
        });
        return iVar;
    }
}
