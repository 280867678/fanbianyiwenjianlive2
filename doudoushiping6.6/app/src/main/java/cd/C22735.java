package cd;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: cd.̗̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22735 {

    /* renamed from: ̙̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68830 = 2;

    /* renamed from: ̙̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    public static final int f68831 = 1;

    /* renamed from: ̙̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68832 = 0;

    /* renamed from: ̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    HashSet<C22735> f68833 = new HashSet<>(2);
    public int state = 0;

    /* renamed from: ̖̙̖̗ */
    public void mo73114() {
    }

    /* renamed from: ̗ */
    public void mo69136(C22739 r1) {
    }

    /* renamed from: ̗ */
    public void m69137(C22735 r2) {
        this.f68833.add(r2);
    }

    public void reset() {
        this.state = 0;
        this.f68833.clear();
    }

    public void invalidate() {
        this.state = 0;
        Iterator<C22735> it2 = this.f68833.iterator();
        while (it2.hasNext()) {
            it2.next().invalidate();
        }
    }

    /* renamed from: ̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    public void m73137() {
        if (this instanceof C22718) {
            this.state = 0;
        }
        Iterator<C22735> it2 = this.f68833.iterator();
        while (it2.hasNext()) {
            it2.next().m73137();
        }
    }

    /* renamed from: ̗̗̗̗̖  reason: not valid java name and contains not printable characters */
    public void m73136() {
        this.state = 1;
        Iterator<C22735> it2 = this.f68833.iterator();
        while (it2.hasNext()) {
            it2.next().mo73114();
        }
    }

    /* renamed from: ̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73135() {
        return this.state == 1;
    }
}
