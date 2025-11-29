package com;

import arm.d2;
import arm.e;
import arm.e2;
import arm.f2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: ۢۢۢۖۢۢۖۖۖۢۖۢۢۢۖۢۢۢۖۢۖۢۖۢۢۢۖۢۖۖ */
/* renamed from: com.ee */
/* loaded from: classes6.dex */
public class C4587ee extends AbstractC4316cv {

    /* renamed from: c */
    public final WeakReference<e2> f13317c;

    /* renamed from: a */
    public e<Object, f2.a> f13315a = new C4539dt();

    /* renamed from: d */
    public int f13318d = 0;

    /* renamed from: e */
    public boolean f13319e = false;

    /* renamed from: f */
    public boolean f13320f = false;

    /* renamed from: g */
    public ArrayList<d2.b> f13321g = new ArrayList<>();

    /* renamed from: b */
    public EnumC4315cu f13316b = EnumC4315cu.INITIALIZED;

    public C4587ee(AbstractC4529dj djVar) {
        this.f13317c = new WeakReference<>(djVar);
    }

    /* renamed from: a */
    public static EnumC4315cu m55372a(EnumC4315cu cuVar, EnumC4315cu cuVar2) {
        return (cuVar2 == null || cuVar2.compareTo(cuVar) >= 0) ? cuVar : cuVar2;
    }

    /* renamed from: b */
    public static EnumC4314ct m55369b(EnumC4315cu cuVar) {
        int ordinal = cuVar.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return EnumC4314ct.ON_CREATE;
        }
        if (ordinal == 2) {
            return EnumC4314ct.ON_START;
        }
        if (ordinal == 3) {
            return EnumC4314ct.ON_RESUME;
        }
        if (ordinal != 4) {
            throw new IllegalArgumentException("Unexpected state value " + cuVar);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public static EnumC4315cu m55370b(EnumC4314ct ctVar) {
        int ordinal = ctVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return EnumC4315cu.RESUMED;
                }
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return EnumC4315cu.DESTROYED;
                        }
                        throw new IllegalArgumentException("Unexpected event value " + ctVar);
                    }
                }
            }
            return EnumC4315cu.STARTED;
        }
        return EnumC4315cu.CREATED;
    }

    /* renamed from: a */
    public final void m55375a() {
        ArrayList<d2.b> arrayList = this.f13321g;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: a */
    public void m55374a(EnumC4314ct ctVar) {
        m55373a(m55370b(ctVar));
    }

    /* renamed from: a */
    public final void m55373a(EnumC4315cu cuVar) {
        if (this.f13316b != cuVar) {
            this.f13316b = cuVar;
            if (this.f13319e || this.f13318d != 0) {
                this.f13320f = true;
                return;
            }
            this.f13319e = true;
            m55371b();
            this.f13319e = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014f A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m55371b() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4587ee.m55371b():void");
    }
}
