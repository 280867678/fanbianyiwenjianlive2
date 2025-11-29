package tencent.p180f1;

import android.view.View;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* renamed from: tencent.f1.u */
/* loaded from: classes.dex */
public class ViewBoundsCheck {

    /* renamed from: a */
    public final AbstractC1824b f8728a;

    /* renamed from: b */
    public C1823a f8729b = new C1823a();

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: tencent.f1.u$a */
    /* loaded from: classes.dex */
    public static class C1823a {

        /* renamed from: a */
        public int f8730a = 0;

        /* renamed from: b */
        public int f8731b;

        /* renamed from: c */
        public int f8732c;

        /* renamed from: d */
        public int f8733d;

        /* renamed from: e */
        public int f8734e;

        /* renamed from: a */
        public boolean m8765a() {
            int i = this.f8730a;
            if ((i & 7) != 0 && (i & (m8764b(this.f8733d, this.f8731b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f8730a;
            if ((i2 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != 0 && (i2 & (m8764b(this.f8733d, this.f8732c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f8730a;
            if ((i3 & 1792) != 0 && (i3 & (m8764b(this.f8734e, this.f8731b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f8730a;
            return (i4 & 28672) == 0 || (i4 & (m8764b(this.f8734e, this.f8732c) << 12)) != 0;
        }

        /* renamed from: b */
        public int m8764b(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }
    }

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: tencent.f1.u$b */
    /* loaded from: classes.dex */
    public interface AbstractC1824b {
        /* renamed from: a */
        int mo8763a();

        /* renamed from: b */
        int mo8762b(View view);

        /* renamed from: c */
        View mo8761c(int i);

        /* renamed from: d */
        int mo8760d();

        /* renamed from: e */
        int mo8759e(View view);
    }

    public ViewBoundsCheck(AbstractC1824b bVar) {
        this.f8728a = bVar;
    }

    /* renamed from: a */
    public View m8767a(int i, int i2, int i3, int i4) {
        int d = this.f8728a.mo8760d();
        int a = this.f8728a.mo8763a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View c = this.f8728a.mo8761c(i);
            int b = this.f8728a.mo8762b(c);
            int e = this.f8728a.mo8759e(c);
            C1823a aVar = this.f8729b;
            aVar.f8731b = d;
            aVar.f8732c = a;
            aVar.f8733d = b;
            aVar.f8734e = e;
            if (i3 != 0) {
                aVar.f8730a = 0;
                aVar.f8730a = i3 | 0;
                if (aVar.m8765a()) {
                    return c;
                }
            }
            if (i4 != 0) {
                C1823a aVar2 = this.f8729b;
                aVar2.f8730a = 0;
                aVar2.f8730a = i4 | 0;
                if (aVar2.m8765a()) {
                    view = c;
                }
            }
            i += i5;
        }
        return view;
    }

    /* renamed from: b */
    public boolean m8766b(View view, int i) {
        C1823a aVar = this.f8729b;
        int d = this.f8728a.mo8760d();
        int a = this.f8728a.mo8763a();
        int b = this.f8728a.mo8762b(view);
        int e = this.f8728a.mo8759e(view);
        aVar.f8731b = d;
        aVar.f8732c = a;
        aVar.f8733d = b;
        aVar.f8734e = e;
        if (i == 0) {
            return false;
        }
        C1823a aVar2 = this.f8729b;
        aVar2.f8730a = 0;
        aVar2.f8730a = 0 | i;
        return aVar2.m8765a();
    }
}
