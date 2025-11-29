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
import androidx.recyclerview.widget.C0774p;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p006b.p028g.p037k.C1085d;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2578g;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends AbstractC4869m<S> {

    /* renamed from: b */
    static final Object f18666b = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: c */
    static final Object f18667c = "NAVIGATION_PREV_TAG";

    /* renamed from: d */
    static final Object f18668d = "NAVIGATION_NEXT_TAG";

    /* renamed from: e */
    static final Object f18669e = "SELECTOR_TOGGLE_TAG";

    /* renamed from: f */
    private int f18670f;

    /* renamed from: g */
    private AbstractC4856d<S> f18671g;

    /* renamed from: h */
    private C4850a f18672h;

    /* renamed from: i */
    private C4862i f18673i;

    /* renamed from: j */
    private EnumC4842k f18674j;

    /* renamed from: k */
    private C4855c f18675k;

    /* renamed from: l */
    private RecyclerView f18676l;

    /* renamed from: m */
    private RecyclerView f18677m;

    /* renamed from: n */
    private View f18678n;

    /* renamed from: o */
    private View f18679o;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$a */
    /* loaded from: classes.dex */
    public class RunnableC4832a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f18680a;

        RunnableC4832a(int i) {
            MaterialCalendar.this = r1;
            this.f18680a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f18677m.m24726u1(this.f18680a);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$b */
    /* loaded from: classes.dex */
    class C4833b extends C1091a {
        C4833b() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22756e0(null);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$c */
    /* loaded from: classes.dex */
    class C4834c extends C4870n {

        /* renamed from: K */
        final /* synthetic */ int f18683K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4834c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            MaterialCalendar.this = r1;
            this.f18683K = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo10698X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
            if (this.f18683K == 0) {
                iArr[0] = MaterialCalendar.this.f18677m.getWidth();
                iArr[1] = MaterialCalendar.this.f18677m.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.f18677m.getHeight();
            iArr[1] = MaterialCalendar.this.f18677m.getHeight();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$d */
    /* loaded from: classes.dex */
    class C4835d implements AbstractC4843l {
        C4835d() {
            MaterialCalendar.this = r1;
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.AbstractC4843l
        /* renamed from: a */
        public void mo10696a(long j) {
            if (MaterialCalendar.this.f18672h.m10665G().mo10636q(j)) {
                MaterialCalendar.this.f18671g.m10650A(j);
                Iterator<AbstractC4868l<S>> it = MaterialCalendar.this.f18782a.iterator();
                while (it.hasNext()) {
                    it.next().mo10597a((S) MaterialCalendar.this.f18671g.m10643v());
                }
                MaterialCalendar.this.f18677m.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.f18676l == null) {
                    return;
                }
                MaterialCalendar.this.f18676l.getAdapter().notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$e */
    /* loaded from: classes.dex */
    public class C4836e extends RecyclerView.AbstractC0690o {

        /* renamed from: a */
        private final Calendar f18686a = C4873p.m10580k();

        /* renamed from: b */
        private final Calendar f18687b = C4873p.m10580k();

        C4836e() {
            MaterialCalendar.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
        /* renamed from: f */
        public void mo10697f(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
            if (!(recyclerView.getAdapter() instanceof C4874q) || !(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                return;
            }
            C4874q c4874q = (C4874q) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (C1085d<Long, Long> c1085d : MaterialCalendar.this.f18671g.m10648c()) {
                Long l = c1085d.f5625a;
                if (l != null && c1085d.f5626b != null) {
                    this.f18686a.setTimeInMillis(l.longValue());
                    this.f18687b.setTimeInMillis(c1085d.f5626b.longValue());
                    int m10575c = c4874q.m10575c(this.f18686a.get(1));
                    int m10575c2 = c4874q.m10575c(this.f18687b.get(1));
                    View mo24683N = gridLayoutManager.mo24683N(m10575c);
                    View mo24683N2 = gridLayoutManager.mo24683N(m10575c2);
                    int m24920h3 = m10575c / gridLayoutManager.m24920h3();
                    int m24920h32 = m10575c2 / gridLayoutManager.m24920h3();
                    int i = m24920h3;
                    while (i <= m24920h32) {
                        View mo24683N3 = gridLayoutManager.mo24683N(gridLayoutManager.m24920h3() * i);
                        if (mo24683N3 != null) {
                            canvas.drawRect(i == m24920h3 ? mo24683N.getLeft() + (mo24683N.getWidth() / 2) : 0, mo24683N3.getTop() + MaterialCalendar.this.f18675k.f18750d.m10652c(), i == m24920h32 ? mo24683N2.getLeft() + (mo24683N2.getWidth() / 2) : recyclerView.getWidth(), mo24683N3.getBottom() - MaterialCalendar.this.f18675k.f18750d.m10653b(), MaterialCalendar.this.f18675k.f18754h);
                        }
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$f */
    /* loaded from: classes.dex */
    public class C4837f extends C1091a {
        C4837f() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            MaterialCalendar materialCalendar;
            int i;
            super.mo9474g(view, c1124c);
            if (MaterialCalendar.this.f18679o.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i = C2581j.f11141C;
            } else {
                materialCalendar = MaterialCalendar.this;
                i = C2581j.f11139A;
            }
            c1124c.m22738n0(materialCalendar.getString(i));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$g */
    /* loaded from: classes.dex */
    public class C4838g extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        final /* synthetic */ C4865k f18690a;

        /* renamed from: b */
        final /* synthetic */ MaterialButton f18691b;

        C4838g(C4865k c4865k, MaterialButton materialButton) {
            MaterialCalendar.this = r1;
            this.f18690a = c4865k;
            this.f18691b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: a */
        public void mo8930a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f18691b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6970b(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager m10704d0 = MaterialCalendar.this.m10704d0();
            int m24872k2 = i < 0 ? m10704d0.m24872k2() : m10704d0.m24869n2();
            MaterialCalendar.this.f18673i = this.f18690a.m10602b(m24872k2);
            this.f18691b.setText(this.f18690a.m10601c(m24872k2));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$h */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4839h implements View.OnClickListener {
        View$OnClickListenerC4839h() {
            MaterialCalendar.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.m10699i0();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$i */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4840i implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4865k f18694a;

        View$OnClickListenerC4840i(C4865k c4865k) {
            MaterialCalendar.this = r1;
            this.f18694a = c4865k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m24872k2 = MaterialCalendar.this.m10704d0().m24872k2() + 1;
            if (m24872k2 < MaterialCalendar.this.f18677m.getAdapter().getItemCount()) {
                MaterialCalendar.this.m10701g0(this.f18694a.m10602b(m24872k2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$j */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4841j implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4865k f18696a;

        View$OnClickListenerC4841j(C4865k c4865k) {
            MaterialCalendar.this = r1;
            this.f18696a = c4865k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m24869n2 = MaterialCalendar.this.m10704d0().m24869n2() - 1;
            if (m24869n2 >= 0) {
                MaterialCalendar.this.m10701g0(this.f18696a.m10602b(m24869n2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$k */
    /* loaded from: classes.dex */
    public enum EnumC4842k {
        DAY,
        YEAR
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$l */
    /* loaded from: classes.dex */
    public interface AbstractC4843l {
        /* renamed from: a */
        void mo10696a(long j);
    }

    /* renamed from: W */
    private void m10711W(View view, C4865k c4865k) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C2577f.f11047D);
        materialButton.setTag(f18669e);
        C1158w.m22574n0(materialButton, new C4837f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C2577f.f11049F);
        materialButton2.setTag(f18667c);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(C2577f.f11048E);
        materialButton3.setTag(f18668d);
        this.f18678n = view.findViewById(C2577f.f11057N);
        this.f18679o = view.findViewById(C2577f.f11052I);
        m10700h0(EnumC4842k.DAY);
        materialButton.setText(this.f18673i.m10624I(view.getContext()));
        this.f18677m.m24755l(new C4838g(c4865k, materialButton));
        materialButton.setOnClickListener(new View$OnClickListenerC4839h());
        materialButton3.setOnClickListener(new View$OnClickListenerC4840i(c4865k));
        materialButton2.setOnClickListener(new View$OnClickListenerC4841j(c4865k));
    }

    /* renamed from: X */
    private RecyclerView.AbstractC0690o m10710X() {
        return new C4836e();
    }

    /* renamed from: c0 */
    public static int m10705c0(Context context) {
        return context.getResources().getDimensionPixelSize(C2575d.f10980P);
    }

    /* renamed from: e0 */
    public static <T> MaterialCalendar<T> m10703e0(AbstractC4856d<T> abstractC4856d, int i, C4850a c4850a) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", abstractC4856d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4850a);
        bundle.putParcelable("CURRENT_MONTH_KEY", c4850a.m10662J());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    /* renamed from: f0 */
    private void m10702f0(int i) {
        this.f18677m.post(new RunnableC4832a(i));
    }

    @Override // com.google.android.material.datepicker.AbstractC4869m
    /* renamed from: L */
    public boolean mo10596L(AbstractC4868l<S> abstractC4868l) {
        return super.mo10596L(abstractC4868l);
    }

    /* renamed from: Y */
    public C4850a m10709Y() {
        return this.f18672h;
    }

    /* renamed from: Z */
    public C4855c m10708Z() {
        return this.f18675k;
    }

    /* renamed from: a0 */
    public C4862i m10707a0() {
        return this.f18673i;
    }

    /* renamed from: b0 */
    public AbstractC4856d<S> m10706b0() {
        return this.f18671g;
    }

    /* renamed from: d0 */
    LinearLayoutManager m10704d0() {
        return (LinearLayoutManager) this.f18677m.getLayoutManager();
    }

    /* renamed from: g0 */
    public void m10701g0(C4862i c4862i) {
        RecyclerView recyclerView;
        int i;
        C4865k c4865k = (C4865k) this.f18677m.getAdapter();
        int m10600d = c4865k.m10600d(c4862i);
        int m10600d2 = m10600d - c4865k.m10600d(this.f18673i);
        boolean z = true;
        boolean z2 = Math.abs(m10600d2) > 3;
        if (m10600d2 <= 0) {
            z = false;
        }
        this.f18673i = c4862i;
        if (!z2 || !z) {
            if (z2) {
                recyclerView = this.f18677m;
                i = m10600d + 3;
            }
            m10702f0(m10600d);
        }
        recyclerView = this.f18677m;
        i = m10600d - 3;
        recyclerView.m24750m1(i);
        m10702f0(m10600d);
    }

    /* renamed from: h0 */
    public void m10700h0(EnumC4842k enumC4842k) {
        this.f18674j = enumC4842k;
        if (enumC4842k == EnumC4842k.YEAR) {
            this.f18676l.getLayoutManager().mo5450H1(((C4874q) this.f18676l.getAdapter()).m10575c(this.f18673i.f18762c));
            this.f18678n.setVisibility(0);
            this.f18679o.setVisibility(8);
        } else if (enumC4842k != EnumC4842k.DAY) {
        } else {
            this.f18678n.setVisibility(8);
            this.f18679o.setVisibility(0);
            m10701g0(this.f18673i);
        }
    }

    /* renamed from: i0 */
    void m10699i0() {
        EnumC4842k enumC4842k = this.f18674j;
        EnumC4842k enumC4842k2 = EnumC4842k.YEAR;
        if (enumC4842k == enumC4842k2) {
            m10700h0(EnumC4842k.DAY);
        } else if (enumC4842k != EnumC4842k.DAY) {
        } else {
            m10700h0(enumC4842k2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18670f = bundle.getInt("THEME_RES_ID_KEY");
        this.f18671g = (AbstractC4856d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f18672h = (C4850a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18673i = (C4862i) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f18670f);
        this.f18675k = new C4855c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C4862i m10661K = this.f18672h.m10661K();
        if (MaterialDatePicker.m10676c0(contextThemeWrapper)) {
            i = C2579h.f11137z;
            i2 = 1;
        } else {
            i = C2579h.f11135x;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(C2577f.f11053J);
        C1158w.m22574n0(gridView, new C4833b());
        gridView.setAdapter((ListAdapter) new C4860g());
        gridView.setNumColumns(m10661K.f18763d);
        gridView.setEnabled(false);
        this.f18677m = (RecyclerView) inflate.findViewById(C2577f.f11056M);
        this.f18677m.setLayoutManager(new C4834c(getContext(), i2, false, i2));
        this.f18677m.setTag(f18666b);
        C4865k c4865k = new C4865k(contextThemeWrapper, this.f18671g, this.f18672h, new C4835d());
        this.f18677m.setAdapter(c4865k);
        int integer = contextThemeWrapper.getResources().getInteger(C2578g.f11106b);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C2577f.f11057N);
        this.f18676l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f18676l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f18676l.setAdapter(new C4874q(this));
            this.f18676l.m24767h(m10710X());
        }
        if (inflate.findViewById(C2577f.f11047D) != null) {
            m10711W(inflate, c4865k);
        }
        if (!MaterialDatePicker.m10676c0(contextThemeWrapper)) {
            new C0774p().m24093b(this.f18677m);
        }
        this.f18677m.m24750m1(c4865k.m10600d(this.f18673i));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18670f);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f18671g);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18672h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f18673i);
    }
}
