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
import androidx.recyclerview.widget.C0750p;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p006b.p028g.p037k.C1059d;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2536g;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends AbstractC4773m<S> {

    /* renamed from: b */
    static final Object f18480b = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: c */
    static final Object f18481c = "NAVIGATION_PREV_TAG";

    /* renamed from: d */
    static final Object f18482d = "NAVIGATION_NEXT_TAG";

    /* renamed from: e */
    static final Object f18483e = "SELECTOR_TOGGLE_TAG";

    /* renamed from: f */
    private int f18484f;

    /* renamed from: g */
    private AbstractC4760d<S> f18485g;

    /* renamed from: h */
    private C4754a f18486h;

    /* renamed from: i */
    private C4766i f18487i;

    /* renamed from: j */
    private EnumC4746k f18488j;

    /* renamed from: k */
    private C4759c f18489k;

    /* renamed from: l */
    private RecyclerView f18490l;

    /* renamed from: m */
    private RecyclerView f18491m;

    /* renamed from: n */
    private View f18492n;

    /* renamed from: o */
    private View f18493o;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$a */
    /* loaded from: classes.dex */
    public class RunnableC4736a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f18494a;

        RunnableC4736a(int i) {
            MaterialCalendar.this = r1;
            this.f18494a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f18491m.mo3905t1(this.f18494a);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$b */
    /* loaded from: classes.dex */
    class C4737b extends C1065a {
        C4737b() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6021e0(null);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$c */
    /* loaded from: classes.dex */
    class C4738c extends C4774n {

        /* renamed from: K */
        final /* synthetic */ int f18497K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4738c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            MaterialCalendar.this = r1;
            this.f18497K = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo3703X1(RecyclerView.C0652a0 c0652a0, int[] iArr) {
            if (this.f18497K == 0) {
                iArr[0] = MaterialCalendar.this.f18491m.getWidth();
                iArr[1] = MaterialCalendar.this.f18491m.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.f18491m.getHeight();
            iArr[1] = MaterialCalendar.this.f18491m.getHeight();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$d */
    /* loaded from: classes.dex */
    class C4739d implements AbstractC4747l {
        C4739d() {
            MaterialCalendar.this = r1;
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.AbstractC4747l
        /* renamed from: a */
        public void mo17054a(long j) {
            if (MaterialCalendar.this.f18486h.mo17075G().mo17091q(j)) {
                MaterialCalendar.this.f18485g.mo17095A(j);
                Iterator<AbstractC4772l<S>> it = MaterialCalendar.this.f18596a.iterator();
                while (it.hasNext()) {
                    it.next().mo17072a((S) MaterialCalendar.this.f18485g.mo17102v());
                }
                MaterialCalendar.this.f18491m.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.f18490l == null) {
                    return;
                }
                MaterialCalendar.this.f18490l.getAdapter().notifyDataSetChanged();
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$e */
    /* loaded from: classes.dex */
    public class C4740e extends RecyclerView.AbstractC0673o {

        /* renamed from: a */
        private final Calendar f18500a = C4777p.m21291k();

        /* renamed from: b */
        private final Calendar f18501b = C4777p.m21291k();

        C4740e() {
            MaterialCalendar.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
        /* renamed from: f */
        public void mo4186f(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
            if (!(recyclerView.getAdapter() instanceof C4778q) || !(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                return;
            }
            C4778q c4778q = (C4778q) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (C1059d<Long, Long> c1059d : MaterialCalendar.this.f18485g.mo17097c()) {
                Long l = c1059d.f5634a;
                if (l != null && c1059d.f5635b != null) {
                    this.f18500a.setTimeInMillis(l.longValue());
                    this.f18501b.setTimeInMillis(c1059d.f5635b.longValue());
                    int mo17158c = c4778q.mo17158c(this.f18500a.get(1));
                    int mo17158c2 = c4778q.mo17158c(this.f18501b.get(1));
                    View mo3697N = gridLayoutManager.mo3697N(mo17158c);
                    View mo3697N2 = gridLayoutManager.mo3697N(mo17158c2);
                    int mo3668h3 = mo17158c / gridLayoutManager.mo3668h3();
                    int mo3668h32 = mo17158c2 / gridLayoutManager.mo3668h3();
                    int i = mo3668h3;
                    while (i <= mo3668h32) {
                        View mo3697N3 = gridLayoutManager.mo3697N(gridLayoutManager.mo3668h3() * i);
                        if (mo3697N3 != null) {
                            canvas.drawRect(i == mo3668h3 ? mo3697N.getLeft() + (mo3697N.getWidth() / 2) : 0, mo3697N3.getTop() + MaterialCalendar.this.f18489k.f18564d.mo17093c(), i == mo3668h32 ? mo3697N2.getLeft() + (mo3697N2.getWidth() / 2) : recyclerView.getWidth(), mo3697N3.getBottom() - MaterialCalendar.this.f18489k.f18564d.mo17092b(), MaterialCalendar.this.f18489k.f18568h);
                        }
                        i++;
                    }
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$f */
    /* loaded from: classes.dex */
    public class C4741f extends C1065a {
        C4741f() {
            MaterialCalendar.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            MaterialCalendar materialCalendar;
            int i;
            super.mo2823g(view, c1098c);
            if (MaterialCalendar.this.f18493o.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i = C2539j.f11107C;
            } else {
                materialCalendar = MaterialCalendar.this;
                i = C2539j.f11105A;
            }
            c1098c.mo6037n0(materialCalendar.getString(i));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$g */
    /* loaded from: classes.dex */
    public class C4742g extends RecyclerView.AbstractC0678t {

        /* renamed from: a */
        final /* synthetic */ C4769k f18504a;

        /* renamed from: b */
        final /* synthetic */ MaterialButton f18505b;

        C4742g(C4769k c4769k, MaterialButton materialButton) {
            MaterialCalendar.this = r1;
            this.f18504a = c4769k;
            this.f18505b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: a */
        public void mo4199a(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f18505b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager mo17049Y = MaterialCalendar.this.mo17049Y();
            int mo3713k2 = i < 0 ? mo17049Y.mo3713k2() : mo17049Y.mo3717n2();
            MaterialCalendar.this.f18487i = this.f18504a.mo17149b(mo3713k2);
            this.f18505b.setText(this.f18504a.mo17150c(mo3713k2));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$h */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4743h implements View.OnClickListener {
        View$OnClickListenerC4743h() {
            MaterialCalendar.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.mo17052d0();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$i */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4744i implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4769k f18508a;

        View$OnClickListenerC4744i(C4769k c4769k) {
            MaterialCalendar.this = r1;
            this.f18508a = c4769k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int mo3713k2 = MaterialCalendar.this.mo17049Y().mo3713k2() + 1;
            if (mo3713k2 < MaterialCalendar.this.f18491m.getAdapter().getItemCount()) {
                MaterialCalendar.this.mo17050b0(this.f18508a.mo17149b(mo3713k2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$j */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4745j implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C4769k f18510a;

        View$OnClickListenerC4745j(C4769k c4769k) {
            MaterialCalendar.this = r1;
            this.f18510a = c4769k;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int mo3717n2 = MaterialCalendar.this.mo17049Y().mo3717n2() - 1;
            if (mo3717n2 >= 0) {
                MaterialCalendar.this.mo17050b0(this.f18510a.mo17149b(mo3717n2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$k */
    /* loaded from: classes.dex */
    public enum EnumC4746k {
        DAY,
        YEAR
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$l */
    /* loaded from: classes.dex */
    public interface AbstractC4747l {
        /* renamed from: a */
        void mo17054a(long j);
    }

    /* renamed from: R */
    private void m21149R(View view, C4769k c4769k) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C2535f.f11013D);
        materialButton.setTag(f18483e);
        C1132w.m6319n0(materialButton, new C4741f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C2535f.f11015F);
        materialButton2.setTag(f18481c);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(C2535f.f11014E);
        materialButton3.setTag(f18482d);
        this.f18492n = view.findViewById(C2535f.f11023N);
        this.f18493o = view.findViewById(C2535f.f11018I);
        mo17051c0(EnumC4746k.DAY);
        materialButton.setText(this.f18487i.mo17120I(view.getContext()));
        this.f18491m.mo3847l(new C4742g(c4769k, materialButton));
        materialButton.setOnClickListener(new View$OnClickListenerC4743h());
        materialButton3.setOnClickListener(new View$OnClickListenerC4744i(c4769k));
        materialButton2.setOnClickListener(new View$OnClickListenerC4745j(c4769k));
    }

    /* renamed from: S */
    private RecyclerView.AbstractC0673o m21150S() {
        return new C4740e();
    }

    /* renamed from: X */
    public static int m21151X(Context context) {
        return context.getResources().getDimensionPixelSize(C2533d.f10946P);
    }

    /* renamed from: Z */
    public static <T> MaterialCalendar<T> m21152Z(AbstractC4760d<T> abstractC4760d, int i, C4754a c4754a) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", abstractC4760d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4754a);
        bundle.putParcelable("CURRENT_MONTH_KEY", c4754a.mo17078J());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    /* renamed from: a0 */
    private void m21153a0(int i) {
        this.f18491m.post(new RunnableC4736a(i));
    }

    @Override // com.google.android.material.datepicker.AbstractC4773m
    /* renamed from: I */
    public boolean mo17044I(AbstractC4772l<S> abstractC4772l) {
        return super.mo17044I(abstractC4772l);
    }

    /* renamed from: T */
    public C4754a mo17045T() {
        return this.f18486h;
    }

    /* renamed from: U */
    public C4759c mo17046U() {
        return this.f18489k;
    }

    /* renamed from: V */
    public C4766i mo17047V() {
        return this.f18487i;
    }

    /* renamed from: W */
    public AbstractC4760d<S> mo17048W() {
        return this.f18485g;
    }

    /* renamed from: Y */
    LinearLayoutManager mo17049Y() {
        return (LinearLayoutManager) this.f18491m.getLayoutManager();
    }

    /* renamed from: b0 */
    public void mo17050b0(C4766i c4766i) {
        RecyclerView recyclerView;
        int i;
        C4769k c4769k = (C4769k) this.f18491m.getAdapter();
        int mo17151d = c4769k.mo17151d(c4766i);
        int mo17151d2 = mo17151d - c4769k.mo17151d(this.f18487i);
        boolean z = true;
        boolean z2 = Math.abs(mo17151d2) > 3;
        if (mo17151d2 <= 0) {
            z = false;
        }
        this.f18487i = c4766i;
        if (!z2 || !z) {
            if (z2) {
                recyclerView = this.f18491m;
                i = mo17151d + 3;
            }
            m21153a0(mo17151d);
        }
        recyclerView = this.f18491m;
        i = mo17151d - 3;
        recyclerView.mo3848l1(i);
        m21153a0(mo17151d);
    }

    /* renamed from: c0 */
    public void mo17051c0(EnumC4746k enumC4746k) {
        this.f18488j = enumC4746k;
        if (enumC4746k == EnumC4746k.YEAR) {
            this.f18490l.getLayoutManager().mo3692H1(((C4778q) this.f18490l.getAdapter()).mo17158c(this.f18487i.f18576c));
            this.f18492n.setVisibility(0);
            this.f18493o.setVisibility(8);
        } else if (enumC4746k != EnumC4746k.DAY) {
        } else {
            this.f18492n.setVisibility(8);
            this.f18493o.setVisibility(0);
            mo17050b0(this.f18487i);
        }
    }

    /* renamed from: d0 */
    void mo17052d0() {
        EnumC4746k enumC4746k = this.f18488j;
        EnumC4746k enumC4746k2 = EnumC4746k.YEAR;
        if (enumC4746k == enumC4746k2) {
            mo17051c0(EnumC4746k.DAY);
        } else if (enumC4746k != EnumC4746k.DAY) {
        } else {
            mo17051c0(enumC4746k2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18484f = bundle.getInt("THEME_RES_ID_KEY");
        this.f18485g = (AbstractC4760d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f18486h = (C4754a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18487i = (C4766i) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f18484f);
        this.f18489k = new C4759c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C4766i mo17079K = this.f18486h.mo17079K();
        if (MaterialDatePicker.m21189X(contextThemeWrapper)) {
            i = C2537h.f11103z;
            i2 = 1;
        } else {
            i = C2537h.f11101x;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(C2535f.f11019J);
        C1132w.m6319n0(gridView, new C4737b());
        gridView.setAdapter((ListAdapter) new C4764g());
        gridView.setNumColumns(mo17079K.f18577d);
        gridView.setEnabled(false);
        this.f18491m = (RecyclerView) inflate.findViewById(C2535f.f11022M);
        this.f18491m.setLayoutManager(new C4738c(getContext(), i2, false, i2));
        this.f18491m.setTag(f18480b);
        C4769k c4769k = new C4769k(contextThemeWrapper, this.f18485g, this.f18486h, new C4739d());
        this.f18491m.setAdapter(c4769k);
        int integer = contextThemeWrapper.getResources().getInteger(C2536g.f11072b);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C2535f.f11023N);
        this.f18490l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f18490l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f18490l.setAdapter(new C4778q(this));
            this.f18490l.mo3835h(m21150S());
        }
        if (inflate.findViewById(C2535f.f11013D) != null) {
            m21149R(inflate, c4769k);
        }
        if (!MaterialDatePicker.m21189X(contextThemeWrapper)) {
            new C0750p().mo4577b(this.f18491m);
        }
        this.f18491m.mo3848l1(c4769k.mo17151d(this.f18487i));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18484f);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f18485g);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18486h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f18487i);
    }
}
