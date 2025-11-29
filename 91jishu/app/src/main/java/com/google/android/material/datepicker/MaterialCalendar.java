package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.C0767p;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p006b.p028g.p037k.C1077d;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2554g;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends AbstractC4796m<S> {

    /* renamed from: b */
    static final Object f18493b = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: c */
    static final Object f18494c = "NAVIGATION_PREV_TAG";

    /* renamed from: d */
    static final Object f18495d = "NAVIGATION_NEXT_TAG";

    /* renamed from: e */
    static final Object f18496e = "SELECTOR_TOGGLE_TAG";

    /* renamed from: f */
    private int f18497f;

    /* renamed from: g */
    private AbstractC4783d<S> f18498g;

    /* renamed from: h */
    private C4777a f18499h;

    /* renamed from: i */
    private C4789i f18500i;

    /* renamed from: j */
    private EnumC4769k f18501j;

    /* renamed from: k */
    private C4782c f18502k;

    /* renamed from: l */
    private RecyclerView f18503l;

    /* renamed from: m */
    private RecyclerView f18504m;

    /* renamed from: n */
    private View f18505n;

    /* renamed from: o */
    private View f18506o;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$a */
    /* loaded from: classes.dex */
    public class RunnableC4759a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f18507a;

        RunnableC4759a(int i) {
            MaterialCalendar.this = r1;
            this.f18507a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f18504m.m23695t1(this.f18507a);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$b */
    /* loaded from: classes.dex */
    class C4760b extends C1083a {
        C4760b() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21711e0(null);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$c */
    /* loaded from: classes.dex */
    class C4761c extends C4797n {

        /* renamed from: K */
        final /* synthetic */ int f18510K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4761c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            MaterialCalendar.this = r1;
            this.f18510K = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo9788X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
            if (this.f18510K == 0) {
                iArr[0] = MaterialCalendar.this.f18504m.getWidth();
                iArr[1] = MaterialCalendar.this.f18504m.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.f18504m.getHeight();
            iArr[1] = MaterialCalendar.this.f18504m.getHeight();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$d */
    /* loaded from: classes.dex */
    class C4762d implements AbstractC4770l {
        C4762d() {
            MaterialCalendar.this = r1;
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.AbstractC4770l
        /* renamed from: a */
        public void mo9786a(long j) {
            if (MaterialCalendar.this.f18499h.m9755G().mo9726q(j)) {
                MaterialCalendar.this.f18498g.m9740A(j);
                Iterator<AbstractC4795l<S>> it = MaterialCalendar.this.f18609a.iterator();
                while (it.hasNext()) {
                    it.next().mo9687a((S) MaterialCalendar.this.f18498g.m9733v());
                }
                MaterialCalendar.this.f18504m.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.f18503l == null) {
                    return;
                }
                MaterialCalendar.this.f18503l.getAdapter().notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$e */
    /* loaded from: classes.dex */
    public class C4763e extends RecyclerView.AbstractC0690o {

        /* renamed from: a */
        private final Calendar f18513a = C4800p.m9670k();

        /* renamed from: b */
        private final Calendar f18514b = C4800p.m9670k();

        C4763e() {
            MaterialCalendar.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
        /* renamed from: f */
        public void mo9787f(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
            if (!(recyclerView.getAdapter() instanceof C4801q) || !(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                return;
            }
            C4801q c4801q = (C4801q) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (C1077d<Long, Long> c1077d : MaterialCalendar.this.f18498g.m9738c()) {
                Long l = c1077d.f5640a;
                if (l != null && c1077d.f5641b != null) {
                    this.f18513a.setTimeInMillis(l.longValue());
                    this.f18514b.setTimeInMillis(c1077d.f5641b.longValue());
                    int m9665c = c4801q.m9665c(this.f18513a.get(1));
                    int m9665c2 = c4801q.m9665c(this.f18514b.get(1));
                    View mo23649N = gridLayoutManager.mo23649N(m9665c);
                    View mo23649N2 = gridLayoutManager.mo23649N(m9665c2);
                    int m23885h3 = m9665c / gridLayoutManager.m23885h3();
                    int m23885h32 = m9665c2 / gridLayoutManager.m23885h3();
                    int i = m23885h3;
                    while (i <= m23885h32) {
                        View mo23649N3 = gridLayoutManager.mo23649N(gridLayoutManager.m23885h3() * i);
                        if (mo23649N3 != null) {
                            canvas.drawRect(i == m23885h3 ? mo23649N.getLeft() + (mo23649N.getWidth() / 2) : 0, mo23649N3.getTop() + MaterialCalendar.this.f18502k.f18577d.m9742c(), i == m23885h32 ? mo23649N2.getLeft() + (mo23649N2.getWidth() / 2) : recyclerView.getWidth(), mo23649N3.getBottom() - MaterialCalendar.this.f18502k.f18577d.m9743b(), MaterialCalendar.this.f18502k.f18581h);
                        }
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$f */
    /* loaded from: classes.dex */
    public class C4764f extends C1083a {
        C4764f() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            MaterialCalendar materialCalendar;
            int i;
            super.mo8564g(view, c1116c);
            if (MaterialCalendar.this.f18506o.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i = C2557j.f11113C;
            } else {
                materialCalendar = MaterialCalendar.this;
                i = C2557j.f11111A;
            }
            c1116c.m21693n0(materialCalendar.getString(i));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$g */
    /* loaded from: classes.dex */
    public class C4765g extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        final /* synthetic */ C4792k f18517a;

        /* renamed from: b */
        final /* synthetic */ MaterialButton f18518b;

        C4765g(C4792k c4792k, MaterialButton materialButton) {
            MaterialCalendar.this = r1;
            this.f18517a = c4792k;
            this.f18518b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8020a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f18518b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6483b(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager m9794Y = MaterialCalendar.this.m9794Y();
            int m23837k2 = i < 0 ? m9794Y.m23837k2() : m9794Y.m23834n2();
            MaterialCalendar.this.f18500i = this.f18517a.m9692b(m23837k2);
            this.f18518b.setText(this.f18517a.m9691c(m23837k2));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$h */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4766h implements View.OnClickListener {
        View$OnClickListenerC4766h() {
            MaterialCalendar.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.m9789d0();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$i */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4767i implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4792k f18521a;

        View$OnClickListenerC4767i(C4792k c4792k) {
            MaterialCalendar.this = r1;
            this.f18521a = c4792k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m23837k2 = MaterialCalendar.this.m9794Y().m23837k2() + 1;
            if (m23837k2 < MaterialCalendar.this.f18504m.getAdapter().getItemCount()) {
                MaterialCalendar.this.m9791b0(this.f18521a.m9692b(m23837k2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$j */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4768j implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4792k f18523a;

        View$OnClickListenerC4768j(C4792k c4792k) {
            MaterialCalendar.this = r1;
            this.f18523a = c4792k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m23834n2 = MaterialCalendar.this.m9794Y().m23834n2() - 1;
            if (m23834n2 >= 0) {
                MaterialCalendar.this.m9791b0(this.f18523a.m9692b(m23834n2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$k */
    /* loaded from: classes.dex */
    public enum EnumC4769k {
        DAY,
        YEAR
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$l */
    /* loaded from: classes.dex */
    public interface AbstractC4770l {
        /* renamed from: a */
        void mo9786a(long j);
    }

    /* renamed from: R */
    private void m9801R(View view, C4792k c4792k) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C2553f.f11019D);
        materialButton.setTag(f18496e);
        C1150w.m21529n0(materialButton, new C4764f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C2553f.f11021F);
        materialButton2.setTag(f18494c);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(C2553f.f11020E);
        materialButton3.setTag(f18495d);
        this.f18505n = view.findViewById(C2553f.f11029N);
        this.f18506o = view.findViewById(C2553f.f11024I);
        m9790c0(EnumC4769k.DAY);
        materialButton.setText(this.f18500i.m9714I(view.getContext()));
        this.f18504m.m23721l(new C4765g(c4792k, materialButton));
        materialButton.setOnClickListener(new View$OnClickListenerC4766h());
        materialButton3.setOnClickListener(new View$OnClickListenerC4767i(c4792k));
        materialButton2.setOnClickListener(new View$OnClickListenerC4768j(c4792k));
    }

    /* renamed from: S */
    private RecyclerView.AbstractC0690o m9800S() {
        return new C4763e();
    }

    /* renamed from: X */
    public static int m9795X(Context context) {
        return context.getResources().getDimensionPixelSize(C2551d.f10952P);
    }

    /* renamed from: Z */
    public static <T> MaterialCalendar<T> m9793Z(AbstractC4783d<T> abstractC4783d, int i, C4777a c4777a) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", abstractC4783d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4777a);
        bundle.putParcelable("CURRENT_MONTH_KEY", c4777a.m9752J());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    /* renamed from: a0 */
    private void m9792a0(int i) {
        this.f18504m.post(new RunnableC4759a(i));
    }

    @Override // com.google.android.material.datepicker.AbstractC4796m
    /* renamed from: I */
    public boolean mo9686I(AbstractC4795l<S> abstractC4795l) {
        return super.mo9686I(abstractC4795l);
    }

    /* renamed from: T */
    public C4777a m9799T() {
        return this.f18499h;
    }

    /* renamed from: U */
    public C4782c m9798U() {
        return this.f18502k;
    }

    /* renamed from: V */
    public C4789i m9797V() {
        return this.f18500i;
    }

    /* renamed from: W */
    public AbstractC4783d<S> m9796W() {
        return this.f18498g;
    }

    /* renamed from: Y */
    LinearLayoutManager m9794Y() {
        return (LinearLayoutManager) this.f18504m.getLayoutManager();
    }

    /* renamed from: b0 */
    public void m9791b0(C4789i c4789i) {
        RecyclerView recyclerView;
        int i;
        C4792k c4792k = (C4792k) this.f18504m.getAdapter();
        int m9690d = c4792k.m9690d(c4789i);
        int m9690d2 = m9690d - c4792k.m9690d(this.f18500i);
        boolean z = true;
        boolean z2 = Math.abs(m9690d2) > 3;
        if (m9690d2 <= 0) {
            z = false;
        }
        this.f18500i = c4789i;
        if (!z2 || !z) {
            if (z2) {
                recyclerView = this.f18504m;
                i = m9690d + 3;
            }
            m9792a0(m9690d);
        }
        recyclerView = this.f18504m;
        i = m9690d - 3;
        recyclerView.m23719l1(i);
        m9792a0(m9690d);
    }

    /* renamed from: c0 */
    public void m9790c0(EnumC4769k enumC4769k) {
        this.f18501j = enumC4769k;
        if (enumC4769k == EnumC4769k.YEAR) {
            this.f18503l.getLayoutManager().mo5319H1(((C4801q) this.f18503l.getAdapter()).m9665c(this.f18500i.f18589c));
            this.f18505n.setVisibility(0);
            this.f18506o.setVisibility(8);
        } else if (enumC4769k != EnumC4769k.DAY) {
        } else {
            this.f18505n.setVisibility(8);
            this.f18506o.setVisibility(0);
            m9791b0(this.f18500i);
        }
    }

    /* renamed from: d0 */
    void m9789d0() {
        EnumC4769k enumC4769k = this.f18501j;
        EnumC4769k enumC4769k2 = EnumC4769k.YEAR;
        if (enumC4769k == enumC4769k2) {
            m9790c0(EnumC4769k.DAY);
        } else if (enumC4769k != EnumC4769k.DAY) {
        } else {
            m9790c0(enumC4769k2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18497f = bundle.getInt("THEME_RES_ID_KEY");
        this.f18498g = (AbstractC4783d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f18499h = (C4777a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18500i = (C4789i) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f18497f);
        this.f18502k = new C4782c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C4789i m9751K = this.f18499h.m9751K();
        if (MaterialDatePicker.m9766X(contextThemeWrapper)) {
            i = C2555h.f11109z;
            i2 = 1;
        } else {
            i = C2555h.f11107x;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(C2553f.f11025J);
        C1150w.m21529n0(gridView, new C4760b());
        gridView.setAdapter((ListAdapter) new C4787g());
        gridView.setNumColumns(m9751K.f18590d);
        gridView.setEnabled(false);
        this.f18504m = (RecyclerView) inflate.findViewById(C2553f.f11028M);
        this.f18504m.setLayoutManager(new C4761c(getContext(), i2, false, i2));
        this.f18504m.setTag(f18493b);
        C4792k c4792k = new C4792k(contextThemeWrapper, this.f18498g, this.f18499h, new C4762d());
        this.f18504m.setAdapter(c4792k);
        int integer = contextThemeWrapper.getResources().getInteger(C2554g.f11078b);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C2553f.f11029N);
        this.f18503l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f18503l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f18503l.setAdapter(new C4801q(this));
            this.f18503l.m23733h(m9800S());
        }
        if (inflate.findViewById(C2553f.f11019D) != null) {
            m9801R(inflate, c4792k);
        }
        if (!MaterialDatePicker.m9766X(contextThemeWrapper)) {
            new C0767p().m23091b(this.f18504m);
        }
        this.f18504m.m23719l1(c4792k.m9690d(this.f18500i));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18497f);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f18498g);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18499h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f18500i);
    }
}
