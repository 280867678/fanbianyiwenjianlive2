package tencent.p187f8;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.qq.ssw6.R;
import tencent.p180f1.PagerSnapHelper;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* renamed from: tencent.f8.g */
/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends PickerFragment<S> {

    /* renamed from: p0 */
    public static final /* synthetic */ int f9073p0 = 0;

    /* renamed from: f0 */
    public int f9074f0;

    /* renamed from: g0 */
    public DateSelector<S> f9075g0;

    /* renamed from: h0 */
    public CalendarConstraints f9076h0;

    /* renamed from: i0 */
    public Month f9077i0;

    /* renamed from: j0 */
    public EnumC1913e f9078j0;

    /* renamed from: k0 */
    public CalendarStyle f9079k0;

    /* renamed from: l0 */
    public RecyclerView f9080l0;

    /* renamed from: m0 */
    public RecyclerView f9081m0;

    /* renamed from: n0 */
    public View f9082n0;

    /* renamed from: o0 */
    public View f9083o0;

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$a */
    /* loaded from: classes.dex */
    public class RunnableC1909a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f9084a;

        public RunnableC1909a(int i) {
            this.f9084a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f9081m0.smoothScrollToPosition(this.f9084a);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$b */
    /* loaded from: classes.dex */
    public class C1910b extends AccessibilityDelegateCompat {
        public C1910b(MaterialCalendar gVar) {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            bVar.m5041s(null);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$c */
    /* loaded from: classes.dex */
    public class C1911c extends SmoothCalendarLayoutManager {

        /* renamed from: a */
        public final /* synthetic */ int f9085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1911c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.f9085a = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.C0149a0 a0Var, int[] iArr) {
            if (this.f9085a == 0) {
                iArr[0] = MaterialCalendar.this.f9081m0.getWidth();
                iArr[1] = MaterialCalendar.this.f9081m0.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.f9081m0.getHeight();
            iArr[1] = MaterialCalendar.this.f9081m0.getHeight();
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$d */
    /* loaded from: classes.dex */
    public class C1912d implements AbstractC1914f {
        public C1912d() {
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$e */
    /* loaded from: classes.dex */
    public enum EnumC1913e {
        DAY,
        YEAR
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: tencent.f8.g$f */
    /* loaded from: classes.dex */
    public interface AbstractC1914f {
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: A0 */
    public void mo969A0(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f9074f0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f9075g0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9076h0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f9077i0);
    }

    @Override // tencent.p187f8.PickerFragment
    /* renamed from: Y0 */
    public boolean mo8609Y0(OnSelectionChangedListener<S> wVar) {
        return this.f9137e0.add(wVar);
    }

    /* renamed from: Z0 */
    public LinearLayoutManager m8636Z0() {
        return (LinearLayoutManager) this.f9081m0.getLayoutManager();
    }

    /* renamed from: a1 */
    public final void m8635a1(int i) {
        this.f9081m0.post(new RunnableC1909a(i));
    }

    /* renamed from: b1 */
    public void m8634b1(Month sVar) {
        C1927v vVar = (C1927v) this.f9081m0.getAdapter();
        int x = vVar.f9131b.f9039a.m8619x(sVar);
        int b = x - vVar.m8611b(this.f9077i0);
        boolean z = true;
        boolean z2 = Math.abs(b) > 3;
        if (b <= 0) {
            z = false;
        }
        this.f9077i0 = sVar;
        if (z2 && z) {
            this.f9081m0.scrollToPosition(x - 3);
            m8635a1(x);
        } else if (z2) {
            this.f9081m0.scrollToPosition(x + 3);
            m8635a1(x);
        } else {
            m8635a1(x);
        }
    }

    /* renamed from: c1 */
    public void m8633c1(EnumC1913e eVar) {
        this.f9078j0 = eVar;
        if (eVar == EnumC1913e.YEAR) {
            this.f9080l0.getLayoutManager().scrollToPosition(((C1906c0) this.f9080l0.getAdapter()).m8646a(this.f9077i0.f9118c));
            this.f9082n0.setVisibility(0);
            this.f9083o0.setVisibility(8);
        } else if (eVar == EnumC1913e.DAY) {
            this.f9082n0.setVisibility(8);
            this.f9083o0.setVisibility(0);
            m8634b1(this.f9077i0);
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        if (bundle == null) {
            bundle = this.f26013f;
        }
        this.f9074f0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f9075g0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f9076h0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9077i0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m968B(), this.f9074f0);
        this.f9079k0 = new CalendarStyle(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month sVar = this.f9076h0.f9039a;
        if (MaterialDatePicker.m8631f1(contextThemeWrapper)) {
            i2 = R.layout.mtrl_calendar_vertical;
            i = 1;
        } else {
            i2 = R.layout.mtrl_calendar_horizontal;
            i = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        ViewCompat.m6522q(gridView, new C1910b(this));
        gridView.setAdapter((ListAdapter) new DaysOfWeekAdapter());
        gridView.setNumColumns(sVar.f9119d);
        gridView.setEnabled(false);
        this.f9081m0 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        this.f9081m0.setLayoutManager(new C1911c(m968B(), i, false, i));
        this.f9081m0.setTag("MONTHS_VIEW_GROUP_TAG");
        C1927v vVar = new C1927v(contextThemeWrapper, this.f9075g0, this.f9076h0, new C1912d());
        this.f9081m0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f9080l0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f9080l0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f9080l0.setAdapter(new C1906c0(this));
            this.f9080l0.addItemDecoration(new C1915h(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.m6522q(materialButton, new C1916i(this));
            MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) inflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f9082n0 = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f9083o0 = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            m8633c1(EnumC1913e.DAY);
            materialButton.setText(this.f9077i0.m8621t(inflate.getContext()));
            this.f9081m0.addOnScrollListener(new C1917j(this, vVar, materialButton));
            materialButton.setOnClickListener(new View$OnClickListenerC1918k(this));
            materialButton3.setOnClickListener(new View$OnClickListenerC1919l(this, vVar));
            materialButton2.setOnClickListener(new View$OnClickListenerC1920m(this, vVar));
        }
        if (!MaterialDatePicker.m8631f1(contextThemeWrapper)) {
            new PagerSnapHelper().attachToRecyclerView(this.f9081m0);
        }
        this.f9081m0.scrollToPosition(vVar.m8611b(this.f9077i0));
        return inflate;
    }
}
