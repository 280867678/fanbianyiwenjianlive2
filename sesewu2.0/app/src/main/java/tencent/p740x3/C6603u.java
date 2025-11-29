package tencent.p740x3;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.u */
/* loaded from: classes.dex */
public final class C6603u extends C6423g7<C6594t> {

    /* renamed from: j */
    public boolean f24659j = true;

    /* renamed from: k */
    public boolean f24660k = false;

    /* renamed from: l */
    public boolean f24661l = false;

    /* renamed from: m */
    public Location f24662m;

    /* renamed from: n */
    public C6499m7 f24663n;

    /* renamed from: o */
    public AbstractC6480k7<C6519n7> f24664o;

    /* renamed from: tencent.x3.u$a */
    /* loaded from: classes.dex */
    public class C6604a implements AbstractC6480k7<C6519n7> {
        public C6604a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6519n7 n7Var) {
            C6603u uVar = C6603u.this;
            boolean z = n7Var.f24475b == EnumC6489l7.FOREGROUND;
            uVar.f24661l = z;
            if (z) {
                Location k = uVar.m1513k();
                if (k != null) {
                    uVar.f24662m = k;
                }
                uVar.mo1542e(new C6452i7(uVar, new C6594t(uVar.f24659j, uVar.f24660k, uVar.f24662m)));
            }
        }
    }

    /* renamed from: tencent.x3.u$b */
    /* loaded from: classes.dex */
    public class C6605b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6480k7 f24666a;

        public C6605b(AbstractC6480k7 k7Var) {
            this.f24666a = k7Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            Location k = C6603u.this.m1513k();
            if (k != null) {
                C6603u.this.f24662m = k;
            }
            AbstractC6480k7 k7Var = this.f24666a;
            C6603u uVar = C6603u.this;
            k7Var.mo1472a(new C6594t(uVar.f24659j, uVar.f24660k, uVar.f24662m));
        }
    }

    public C6603u(C6499m7 m7Var) {
        super("LocationProvider");
        C6604a aVar = new C6604a();
        this.f24664o = aVar;
        this.f24663n = m7Var;
        m7Var.mo1506j(aVar);
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public final void mo1506j(AbstractC6480k7<C6594t> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6605b(k7Var));
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: k */
    public final Location m1513k() {
        if (this.f24659j && this.f24661l) {
            if (C5708a.m2879o("android.permission.ACCESS_FINE_LOCATION") || C5708a.m2879o("android.permission.ACCESS_COARSE_LOCATION")) {
                String str = C5708a.m2879o("android.permission.ACCESS_FINE_LOCATION") ? "passive" : "network";
                this.f24660k = true;
                LocationManager locationManager = (LocationManager) C6431h0.f24264a.getSystemService("location");
                if (locationManager != null) {
                    return locationManager.getLastKnownLocation(str);
                }
            } else {
                this.f24660k = false;
                return null;
            }
        }
        return null;
    }
}
