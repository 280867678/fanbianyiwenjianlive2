package com.leochuan;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: E */
    public static final int f24785E = 1;

    /* renamed from: F */
    protected static final int f24786F = Integer.MAX_VALUE;

    /* renamed from: a */
    private static final int f24787a = -1;

    /* renamed from: b */
    private static final int f24788b = 0;

    /* renamed from: c */
    private static final int f24789c = 1;

    /* renamed from: h */
    public static final int f24790h = -1;

    /* renamed from: i */
    public static final int f24791i = 0;

    /* renamed from: G */
    protected int f24792G;

    /* renamed from: H */
    protected int f24793H;

    /* renamed from: I */
    int f24794I;

    /* renamed from: J */
    protected int f24795J;

    /* renamed from: K */
    protected int f24796K;

    /* renamed from: L */
    protected float f24797L;

    /* renamed from: M */
    protected AbstractC4358d f24798M;

    /* renamed from: N */
    protected float f24799N;

    /* renamed from: O */
    AbstractC4354a f24800O;

    /* renamed from: P */
    private int f24801P;

    /* renamed from: Q */
    private SavedState f24802Q;

    /* renamed from: R */
    private boolean f24803R;

    /* renamed from: S */
    private boolean f24804S;

    /* renamed from: T */
    private boolean f24805T;

    /* renamed from: U */
    private int f24806U;

    /* renamed from: V */
    private int f24807V;

    /* renamed from: W */
    private int f24808W;

    /* renamed from: X */
    private Interpolator f24809X;

    /* renamed from: Y */
    private int f24810Y;

    /* renamed from: Z */
    private View f24811Z;

    /* renamed from: d */
    private SparseArray<View> f24812d;

    /* renamed from: e */
    private boolean f24813e;

    /* renamed from: f */
    private boolean f24814f;

    /* renamed from: g */
    private boolean f24815g;

    /* renamed from: com.leochuan.ViewPagerLayoutManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC4354a {
        /* renamed from: a */
        void m11842a(int i);

        /* renamed from: b */
        void m11841b(int i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public View mo11906a(View view, int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return null;
    }

    /* renamed from: a */
    protected abstract void mo11907a(View view, float f);

    /* renamed from: ac */
    protected abstract float mo11896ac();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ad */
    public float mo11895ad() {
        return 1.0f;
    }

    /* renamed from: aj */
    protected void mo11891aj() {
    }

    /* renamed from: b */
    protected float mo11876b(View view, float f) {
        return 0.0f;
    }

    public ViewPagerLayoutManager(Context context) {
        this(context, 0, false);
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context);
        this.f24812d = new SparseArray<>();
        this.f24813e = false;
        this.f24814f = false;
        this.f24815g = true;
        this.f24801P = -1;
        this.f24802Q = null;
        this.f24804S = false;
        this.f24808W = -1;
        this.f24810Y = Integer.MAX_VALUE;
        mo11877b(i);
        mo11870c(z);
        m32743e(true);
        m32739f(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: f */
    public boolean mo11861f() {
        return this.f24803R;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: b */
    public void mo11875b(boolean z) {
        this.f24803R = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11901a(RecyclerView recyclerView, RecyclerView.C0822m mVar) {
        super.mo11901a(recyclerView, mVar);
        if (this.f24803R) {
            m32754c(mVar);
            mVar.m32700a();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public Parcelable mo11859g() {
        SavedState savedState = this.f24802Q;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f24816a = this.f24801P;
        savedState2.f24817b = this.f24797L;
        savedState2.f24818c = this.f24814f;
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11908a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f24802Q = new SavedState((SavedState) parcelable);
            m32717y();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public boolean mo11857h() {
        return this.f24794I == 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: i */
    public boolean mo7841i() {
        return this.f24794I == 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: k */
    public int mo11854k() {
        return this.f24794I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: b */
    public void mo11877b(int i) {
        if (i == 0 || i == 1) {
            mo32535a((String) null);
            if (i != this.f24794I) {
                this.f24794I = i;
                this.f24798M = null;
                this.f24810Y = Integer.MAX_VALUE;
                m32827E();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: an */
    public int m11888an() {
        return this.f24808W;
    }

    /* renamed from: s */
    public void m11849s(int i) {
        mo32535a((String) null);
        if (this.f24808W != i) {
            this.f24808W = i;
            m32827E();
        }
    }

    /* renamed from: b */
    private void m11878b() {
        if (this.f24794I == 1 || !m33046m()) {
            this.f24814f = this.f24813e;
        } else {
            this.f24814f = !this.f24813e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: l */
    public boolean mo11852l() {
        return this.f24813e;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: c */
    public void mo11870c(boolean z) {
        mo32535a((String) null);
        if (z != this.f24813e) {
            this.f24813e = z;
            m32827E();
        }
    }

    /* renamed from: a */
    public void m11905a(Interpolator interpolator) {
        this.f24809X = interpolator;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11900a(RecyclerView recyclerView, RecyclerView.C0829r rVar, int i) {
        int i2;
        int i3;
        if (this.f24804S) {
            int aq = m11885aq();
            int U = mo28462U();
            if (i < aq) {
                int i4 = aq - i;
                int i5 = (U - aq) + i;
                i3 = i4 < i5 ? aq - i4 : aq + i5;
            } else {
                int i6 = i - aq;
                int i7 = (U + aq) - i;
                i3 = i6 < i7 ? aq + i6 : aq - i7;
            }
            i2 = m11848t(i3);
        } else {
            i2 = m11848t(i);
        }
        if (this.f24794I == 1) {
            recyclerView.m32989a(0, i2, this.f24809X);
        } else {
            recyclerView.m32989a(i2, 0, this.f24809X);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        float f;
        float f2;
        if (rVar.m32613i() == 0) {
            m32754c(mVar);
            this.f24797L = 0.0f;
            return;
        }
        m11851n();
        m11878b();
        View a = m11903a(mVar, rVar, 0);
        if (a == null) {
            m32754c(mVar);
            this.f24797L = 0.0f;
            return;
        }
        m32768b(a, 0, 0);
        this.f24792G = this.f24798M.mo11812e(a);
        this.f24793H = this.f24798M.mo11810f(a);
        this.f24795J = (this.f24798M.mo11811f() - this.f24792G) / 2;
        if (this.f24810Y == Integer.MAX_VALUE) {
            this.f24796K = (this.f24798M.mo11809g() - this.f24793H) / 2;
        } else {
            this.f24796K = (this.f24798M.mo11809g() - this.f24793H) - this.f24810Y;
        }
        this.f24799N = mo11896ac();
        mo11891aj();
        if (this.f24799N == 0.0f) {
            this.f24806U = 1;
            this.f24807V = 1;
        } else {
            this.f24806U = ((int) Math.abs(mo11889al() / this.f24799N)) + 1;
            this.f24807V = ((int) Math.abs(mo11890ak() / this.f24799N)) + 1;
        }
        SavedState savedState = this.f24802Q;
        if (savedState != null) {
            this.f24814f = savedState.f24818c;
            this.f24801P = this.f24802Q.f24816a;
            this.f24797L = this.f24802Q.f24817b;
        }
        int i = this.f24801P;
        if (i != -1) {
            if (this.f24814f) {
                f = i;
                f2 = -this.f24799N;
            } else {
                f = i;
                f2 = this.f24799N;
            }
            this.f24797L = f * f2;
        }
        m11867d(mVar);
    }

    /* renamed from: a */
    private View m11903a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i) {
        if (i >= rVar.m32613i() || i < 0) {
            return null;
        }
        try {
            return mVar.m32677c(i);
        } catch (Exception unused) {
            return m11903a(mVar, rVar, i + 1);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11902a(RecyclerView.C0829r rVar) {
        super.mo11902a(rVar);
        this.f24802Q = null;
        this.f24801P = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public boolean mo11899a(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
        int aq = m11885aq();
        View c = mo11873c(aq);
        if (c == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int a = m11909a(i);
            if (a != -1) {
                ScrollHelper.m11803a(recyclerView, this, a == 1 ? aq - 1 : aq + 1);
            }
        } else {
            c.addFocusables(arrayList, i, i2);
        }
        return true;
    }

    /* renamed from: a */
    private int m11909a(int i) {
        if (this.f24794I == 1) {
            if (i == 33) {
                return !this.f24814f ? 1 : 0;
            }
            if (i == 130) {
                return this.f24814f ? 1 : 0;
            }
            return -1;
        } else if (i == 17) {
            return !this.f24814f ? 1 : 0;
        } else {
            if (i == 66) {
                return this.f24814f ? 1 : 0;
            }
            return -1;
        }
    }

    /* renamed from: n */
    void m11851n() {
        if (this.f24798M == null) {
            this.f24798M = AbstractC4358d.m11822a(this, this.f24794I);
        }
    }

    /* renamed from: n */
    private float m11850n(int i) {
        float f;
        float f2;
        if (this.f24814f) {
            f = i;
            f2 = -this.f24799N;
        } else {
            f = i;
            f2 = this.f24799N;
        }
        return f * f2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11904a(RecyclerView.AbstractC0805a aVar, RecyclerView.AbstractC0805a aVar2) {
        m32827E();
        this.f24797L = 0.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public void mo11864e(int i) {
        float f;
        float f2;
        if (this.f24804S || (i >= 0 && i < mo28462U())) {
            this.f24801P = i;
            if (this.f24814f) {
                f = i;
                f2 = -this.f24799N;
            } else {
                f = i;
                f2 = this.f24799N;
            }
            this.f24797L = f * f2;
            m32717y();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public int mo11871c(RecyclerView.C0829r rVar) {
        return m11874c();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public int mo11866d(RecyclerView.C0829r rVar) {
        return m11874c();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public int mo11862e(RecyclerView.C0829r rVar) {
        return m11897ab();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: f */
    public int mo11860f(RecyclerView.C0829r rVar) {
        return m11897ab();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public int mo11858g(RecyclerView.C0829r rVar) {
        return m11894ae();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public int mo11856h(RecyclerView.C0829r rVar) {
        return m11894ae();
    }

    /* renamed from: c */
    private int m11874c() {
        if (m32825G() == 0) {
            return 0;
        }
        if (!this.f24815g) {
            return !this.f24814f ? m11885aq() : (mo28462U() - m11885aq()) - 1;
        }
        float ag = m11892ag();
        return !this.f24814f ? (int) ag : (int) (((mo28462U() - 1) * this.f24799N) + ag);
    }

    /* renamed from: ab */
    private int m11897ab() {
        if (m32825G() == 0) {
            return 0;
        }
        if (!this.f24815g) {
            return 1;
        }
        return (int) this.f24799N;
    }

    /* renamed from: ae */
    private int m11894ae() {
        if (m32825G() == 0) {
            return 0;
        }
        if (!this.f24815g) {
            return mo28462U();
        }
        return (int) (mo28462U() * this.f24799N);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f24794I == 1) {
            return 0;
        }
        return m11869d(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f24794I == 0) {
            return 0;
        }
        return m11869d(i, mVar, rVar);
    }

    /* renamed from: d */
    private int m11869d(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (m32825G() == 0 || i == 0) {
            return 0;
        }
        m11851n();
        float f = i;
        float ad = f / mo11895ad();
        if (Math.abs(ad) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.f24797L + ad;
        if (!this.f24804S && f2 < m11886ap()) {
            i = (int) (f - ((f2 - m11886ap()) * mo11895ad()));
        } else if (!this.f24804S && f2 > m11887ao()) {
            i = (int) ((m11887ao() - this.f24797L) * mo11895ad());
        }
        this.f24797L += i / mo11895ad();
        m11867d(mVar);
        return i;
    }

    /* renamed from: d */
    private void m11867d(RecyclerView.C0822m mVar) {
        int i;
        mo28459a(mVar);
        this.f24812d.clear();
        int U = mo28462U();
        if (U != 0) {
            int ar = this.f24814f ? -m11884ar() : m11884ar();
            int i2 = ar - this.f24806U;
            int i3 = this.f24807V + ar;
            if (m11893af()) {
                if (this.f24808W % 2 == 0) {
                    int i4 = this.f24808W / 2;
                    i2 = (ar - i4) + 1;
                    i3 = i4 + ar + 1;
                } else {
                    int i5 = (this.f24808W - 1) / 2;
                    i2 = ar - i5;
                    i3 = i5 + ar + 1;
                }
            }
            if (!this.f24804S) {
                if (i2 < 0) {
                    if (m11893af()) {
                        i3 = this.f24808W;
                    }
                    i2 = 0;
                }
                if (i3 > U) {
                    i3 = U;
                }
            }
            float f = Float.MIN_VALUE;
            while (i2 < i3) {
                if (m11893af() || !m11910a(m11850n(i2) - this.f24797L)) {
                    if (i2 >= U) {
                        i = i2 % U;
                    } else if (i2 < 0) {
                        int i6 = (-i2) % U;
                        if (i6 == 0) {
                            i6 = U;
                        }
                        i = U - i6;
                    } else {
                        i = i2;
                    }
                    View c = mVar.m32677c(i);
                    m32768b(c, 0, 0);
                    m11845x(c);
                    float n = m11850n(i2) - this.f24797L;
                    m11863e(c, n);
                    float b = this.f24805T ? mo11876b(c, n) : i;
                    if (b > f) {
                        m32756c(c);
                    } else {
                        m32769b(c, 0);
                    }
                    if (i2 == ar) {
                        this.f24811Z = c;
                    }
                    this.f24812d.put(i2, c);
                    f = b;
                }
                i2++;
            }
            this.f24811Z.requestFocus();
        }
    }

    /* renamed from: af */
    private boolean m11893af() {
        return this.f24808W != -1;
    }

    /* renamed from: a */
    private boolean m11910a(float f) {
        return f > mo11890ak() || f < mo11889al();
    }

    /* renamed from: x */
    private void m11845x(View view) {
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ao */
    public float m11887ao() {
        if (!this.f24814f) {
            return (mo28462U() - 1) * this.f24799N;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ap */
    public float m11886ap() {
        if (!this.f24814f) {
            return 0.0f;
        }
        return (-(mo28462U() - 1)) * this.f24799N;
    }

    /* renamed from: e */
    private void m11863e(View view, float f) {
        int c = mo11872c(view, f);
        int d = mo11868d(view, f);
        if (this.f24794I == 1) {
            int i = this.f24796K;
            int i2 = this.f24795J;
            m32795a(view, i + c, i2 + d, i + c + this.f24793H, i2 + d + this.f24792G);
        } else {
            int i3 = this.f24795J;
            int i4 = this.f24796K;
            m32795a(view, i3 + c, i4 + d, i3 + c + this.f24792G, i4 + d + this.f24793H);
        }
        mo11907a(view, f);
    }

    /* renamed from: c */
    protected int mo11872c(View view, float f) {
        if (this.f24794I == 1) {
            return 0;
        }
        return (int) f;
    }

    /* renamed from: d */
    protected int mo11868d(View view, float f) {
        if (this.f24794I == 1) {
            return (int) f;
        }
        return 0;
    }

    /* renamed from: ak */
    protected float mo11890ak() {
        return this.f24798M.mo11811f() - this.f24795J;
    }

    /* renamed from: al */
    protected float mo11889al() {
        return ((-this.f24792G) - this.f24798M.mo11817c()) - this.f24795J;
    }

    /* renamed from: aq */
    public int m11885aq() {
        int i;
        if (mo28462U() == 0) {
            return 0;
        }
        int ar = m11884ar();
        if (!this.f24804S) {
            return Math.abs(ar);
        }
        if (!this.f24814f) {
            if (ar >= 0) {
                i = ar % mo28462U();
            } else {
                i = mo28462U() + (ar % mo28462U());
            }
        } else if (ar > 0) {
            i = mo28462U() - (ar % mo28462U());
        } else {
            i = (-ar) % mo28462U();
        }
        if (i == mo28462U()) {
            return 0;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public View mo11873c(int i) {
        int U = mo28462U();
        if (U == 0) {
            return null;
        }
        for (int i2 = 0; i2 < this.f24812d.size(); i2++) {
            int keyAt = this.f24812d.keyAt(i2);
            if (keyAt < 0) {
                int i3 = keyAt % U;
                if (i3 == 0) {
                    i3 = -U;
                }
                if (i3 + U == i) {
                    return this.f24812d.valueAt(i2);
                }
            } else if (i == keyAt % U) {
                return this.f24812d.valueAt(i2);
            }
        }
        return null;
    }

    /* renamed from: w */
    public int m11846w(View view) {
        for (int i = 0; i < this.f24812d.size(); i++) {
            int keyAt = this.f24812d.keyAt(i);
            if (this.f24812d.get(keyAt) == view) {
                return keyAt;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ar */
    public int m11884ar() {
        float f = this.f24799N;
        if (f == 0.0f) {
            return 0;
        }
        return Math.round(this.f24797L / f);
    }

    /* renamed from: ag */
    private float m11892ag() {
        if (this.f24814f) {
            if (!this.f24804S) {
                return this.f24797L;
            }
            float f = this.f24797L;
            if (f <= 0.0f) {
                return f % (this.f24799N * mo28462U());
            }
            float f2 = this.f24799N;
            return (mo28462U() * (-f2)) + (this.f24797L % (f2 * mo28462U()));
        } else if (!this.f24804S) {
            return this.f24797L;
        } else {
            float f3 = this.f24797L;
            if (f3 >= 0.0f) {
                return f3 % (this.f24799N * mo28462U());
            }
            float f4 = this.f24799N;
            return (mo28462U() * f4) + (this.f24797L % (f4 * mo28462U()));
        }
    }

    /* renamed from: as */
    public int m11883as() {
        if (this.f24804S) {
            return (int) (((m11884ar() * this.f24799N) - this.f24797L) * mo11895ad());
        }
        return (int) (((m11885aq() * (!this.f24814f ? this.f24799N : -this.f24799N)) - this.f24797L) * mo11895ad());
    }

    /* renamed from: t */
    public int m11848t(int i) {
        if (this.f24804S) {
            return (int) ((((m11884ar() + (!this.f24814f ? i - m11884ar() : (-m11884ar()) - i)) * this.f24799N) - this.f24797L) * mo11895ad());
        }
        return (int) (((i * (!this.f24814f ? this.f24799N : -this.f24799N)) - this.f24797L) * mo11895ad());
    }

    /* renamed from: a */
    public void m11898a(AbstractC4354a aVar) {
        this.f24800O = aVar;
    }

    /* renamed from: j */
    public void m11855j(boolean z) {
        mo32535a((String) null);
        if (z != this.f24804S) {
            this.f24804S = z;
            m32717y();
        }
    }

    /* renamed from: at */
    public boolean m11882at() {
        return this.f24804S;
    }

    /* renamed from: au */
    public int m11881au() {
        int i = this.f24810Y;
        return i == Integer.MAX_VALUE ? (this.f24798M.mo11809g() - this.f24793H) / 2 : i;
    }

    /* renamed from: u */
    public void m11847u(int i) {
        mo32535a((String) null);
        if (this.f24810Y != i) {
            this.f24810Y = i;
            m32827E();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: d */
    public void mo11865d(boolean z) {
        this.f24815g = z;
    }

    /* renamed from: k */
    public void m11853k(boolean z) {
        mo32535a((String) null);
        if (this.f24805T != z) {
            this.f24805T = z;
            m32717y();
        }
    }

    /* renamed from: av */
    public boolean m11880av() {
        return this.f24805T;
    }

    /* renamed from: aw */
    public boolean m11879aw() {
        return this.f24815g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.leochuan.ViewPagerLayoutManager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f24816a;

        /* renamed from: b */
        float f24817b;

        /* renamed from: c */
        boolean f24818c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f24816a = parcel.readInt();
            this.f24817b = parcel.readFloat();
            this.f24818c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f24816a = savedState.f24816a;
            this.f24817b = savedState.f24817b;
            this.f24818c = savedState.f24818c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f24816a);
            parcel.writeFloat(this.f24817b);
            parcel.writeInt(this.f24818c ? 1 : 0);
        }
    }
}
