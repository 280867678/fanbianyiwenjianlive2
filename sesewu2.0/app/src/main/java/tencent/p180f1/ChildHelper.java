package tencent.p180f1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.f1.b */
/* loaded from: classes.dex */
public class ChildHelper {

    /* renamed from: a */
    public final AbstractC1799b f8614a;

    /* renamed from: b */
    public final C1798a f8615b = new C1798a();

    /* renamed from: c */
    public final List<View> f8616c = new ArrayList();

    /* compiled from: ChildHelper.java */
    /* renamed from: tencent.f1.b$a */
    /* loaded from: classes.dex */
    public static class C1798a {

        /* renamed from: a */
        public long f8617a = 0;

        /* renamed from: b */
        public C1798a f8618b;

        /* renamed from: a */
        public void m8822a(int i) {
            if (i >= 64) {
                C1798a aVar = this.f8618b;
                if (aVar != null) {
                    aVar.m8822a(i - 64);
                    return;
                }
                return;
            }
            this.f8617a &= ~(1 << i);
        }

        /* renamed from: b */
        public int m8821b(int i) {
            C1798a aVar = this.f8618b;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f8617a);
                }
                return Long.bitCount(this.f8617a & ((1 << i) - 1));
            } else if (i < 64) {
                return Long.bitCount(this.f8617a & ((1 << i) - 1));
            } else {
                return Long.bitCount(this.f8617a) + aVar.m8821b(i - 64);
            }
        }

        /* renamed from: c */
        public final void m8820c() {
            if (this.f8618b == null) {
                this.f8618b = new C1798a();
            }
        }

        /* renamed from: d */
        public boolean m8819d(int i) {
            if (i < 64) {
                return (this.f8617a & (1 << i)) != 0;
            }
            m8820c();
            return this.f8618b.m8819d(i - 64);
        }

        /* renamed from: e */
        public void m8818e(int i, boolean z) {
            if (i >= 64) {
                m8820c();
                this.f8618b.m8818e(i - 64, z);
                return;
            }
            long j = this.f8617a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f8617a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m8815h(i);
            } else {
                m8822a(i);
            }
            if (z2 || this.f8618b != null) {
                m8820c();
                this.f8618b.m8818e(0, z2);
            }
        }

        /* renamed from: f */
        public boolean m8817f(int i) {
            if (i >= 64) {
                m8820c();
                return this.f8618b.m8817f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f8617a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f8617a = j3;
            long j4 = j - 1;
            this.f8617a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            C1798a aVar = this.f8618b;
            if (aVar != null) {
                if (aVar.m8819d(0)) {
                    m8815h(63);
                }
                this.f8618b.m8817f(0);
            }
            return z;
        }

        /* renamed from: g */
        public void m8816g() {
            this.f8617a = 0L;
            C1798a aVar = this.f8618b;
            if (aVar != null) {
                aVar.m8816g();
            }
        }

        /* renamed from: h */
        public void m8815h(int i) {
            if (i >= 64) {
                m8820c();
                this.f8618b.m8815h(i - 64);
                return;
            }
            this.f8617a |= 1 << i;
        }

        public String toString() {
            if (this.f8618b == null) {
                return Long.toBinaryString(this.f8617a);
            }
            return this.f8618b.toString() + "xx" + Long.toBinaryString(this.f8617a);
        }
    }

    /* compiled from: ChildHelper.java */
    /* renamed from: tencent.f1.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1799b {
    }

    public ChildHelper(AbstractC1799b bVar) {
        this.f8614a = bVar;
    }

    /* renamed from: a */
    public void m8835a(View view, int i, boolean z) {
        int i2;
        if (i < 0) {
            i2 = ((RecyclerView.C0156e) this.f8614a).m12241b();
        } else {
            i2 = m8830f(i);
        }
        this.f8615b.m8818e(i2, z);
        if (z) {
            m8827i(view);
        }
        RecyclerView.C0156e eVar = (RecyclerView.C0156e) this.f8614a;
        RecyclerView.this.addView(view, i2);
        RecyclerView.this.dispatchChildAttached(view);
    }

    /* renamed from: b */
    public void m8834b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int i2;
        if (i < 0) {
            i2 = ((RecyclerView.C0156e) this.f8614a).m12241b();
        } else {
            i2 = m8830f(i);
        }
        this.f8615b.m8818e(i2, z);
        if (z) {
            m8827i(view);
        }
        RecyclerView.C0156e eVar = (RecyclerView.C0156e) this.f8614a;
        Objects.requireNonNull(eVar);
        RecyclerView.AbstractC0155d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(outline.m3599u(RecyclerView.this, sb));
            }
        }
        RecyclerView.this.attachViewToParent(view, i2, layoutParams);
    }

    /* renamed from: c */
    public void m8833c(int i) {
        RecyclerView.AbstractC0155d0 childViewHolderInt;
        int f = m8830f(i);
        this.f8615b.m8817f(f);
        RecyclerView.C0156e eVar = (RecyclerView.C0156e) this.f8614a;
        View childAt = RecyclerView.this.getChildAt(f);
        if (!(childAt == null || (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) == null)) {
            if (!childViewHolderInt.isTmpDetached() || childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(256);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(outline.m3599u(RecyclerView.this, sb));
            }
        }
        RecyclerView.this.detachViewFromParent(f);
    }

    /* renamed from: d */
    public View m8832d(int i) {
        return ((RecyclerView.C0156e) this.f8614a).m12242a(m8830f(i));
    }

    /* renamed from: e */
    public int m8831e() {
        return ((RecyclerView.C0156e) this.f8614a).m12241b() - this.f8616c.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r4.f8615b.m8819d(r2) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        return r2;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m8830f(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 >= 0) goto L4
            return r0
        L4:
            tencent.f1.b$b r1 = r4.f8614a
            androidx.recyclerview.widget.RecyclerView$e r1 = (androidx.recyclerview.widget.RecyclerView.C0156e) r1
            int r1 = r1.m12241b()
            r2 = r5
        Ld:
            if (r2 >= r1) goto L29
            tencent.f1.b$a r3 = r4.f8615b
            int r3 = r3.m8821b(r2)
            int r3 = r2 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L27
        L1b:
            tencent.f1.b$a r5 = r4.f8615b
            boolean r5 = r5.m8819d(r2)
            if (r5 == 0) goto L26
            int r2 = r2 + 1
            goto L1b
        L26:
            return r2
        L27:
            int r2 = r2 + r3
            goto Ld
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p180f1.ChildHelper.m8830f(int):int");
    }

    /* renamed from: g */
    public View m8829g(int i) {
        return RecyclerView.this.getChildAt(i);
    }

    /* renamed from: h */
    public int m8828h() {
        return ((RecyclerView.C0156e) this.f8614a).m12241b();
    }

    /* renamed from: i */
    public final void m8827i(View view) {
        this.f8616c.add(view);
        RecyclerView.C0156e eVar = (RecyclerView.C0156e) this.f8614a;
        Objects.requireNonNull(eVar);
        RecyclerView.AbstractC0155d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
        }
    }

    /* renamed from: j */
    public int m8826j(View view) {
        int indexOfChild = RecyclerView.this.indexOfChild(view);
        if (indexOfChild != -1 && !this.f8615b.m8819d(indexOfChild)) {
            return indexOfChild - this.f8615b.m8821b(indexOfChild);
        }
        return -1;
    }

    /* renamed from: k */
    public boolean m8825k(View view) {
        return this.f8616c.contains(view);
    }

    /* renamed from: l */
    public void m8824l(int i) {
        int f = m8830f(i);
        View a = ((RecyclerView.C0156e) this.f8614a).m12242a(f);
        if (a != null) {
            if (this.f8615b.m8817f(f)) {
                m8823m(a);
            }
            ((RecyclerView.C0156e) this.f8614a).m12240c(f);
        }
    }

    /* renamed from: m */
    public final boolean m8823m(View view) {
        if (!this.f8616c.remove(view)) {
            return false;
        }
        RecyclerView.C0156e eVar = (RecyclerView.C0156e) this.f8614a;
        Objects.requireNonNull(eVar);
        RecyclerView.AbstractC0155d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null) {
            return true;
        }
        childViewHolderInt.onLeftHiddenState(RecyclerView.this);
        return true;
    }

    public String toString() {
        return this.f8615b.toString() + ", hidden list:" + this.f8616c.size();
    }
}
