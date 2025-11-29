package tencent.p187f8;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.qq.ssw6.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

import tencent.p218g8.InsetDialogOnTouchListener;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p768y0.BackStackRecord;
import tencent.p768y0.DialogFragment;

/* renamed from: tencent.f8.o */
/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* renamed from: L0 */
    public static final /* synthetic */ int f9095L0 = 0;

    /* renamed from: A0 */
    public PickerFragment<S> f9096A0;

    /* renamed from: B0 */
    public CalendarConstraints f9097B0;

    /* renamed from: C0 */
    public MaterialCalendar<S> f9098C0;

    /* renamed from: D0 */
    public int f9099D0;

    /* renamed from: E0 */
    public CharSequence f9100E0;

    /* renamed from: F0 */
    public boolean f9101F0;

    /* renamed from: G0 */
    public int f9102G0;

    /* renamed from: H0 */
    public TextView f9103H0;

    /* renamed from: I0 */
    public CheckableImageButton f9104I0;

    /* renamed from: J0 */
    public MaterialShapeDrawable f9105J0;

    /* renamed from: K0 */
    public Button f9106K0;

    /* renamed from: u0 */
    public final LinkedHashSet<MaterialPickerOnPositiveButtonClickListener<? super S>> f9107u0 = new LinkedHashSet<>();

    /* renamed from: v0 */
    public final LinkedHashSet<View.OnClickListener> f9108v0 = new LinkedHashSet<>();

    /* renamed from: w0 */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f9109w0 = new LinkedHashSet<>();

    /* renamed from: x0 */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f9110x0 = new LinkedHashSet<>();

    /* renamed from: y0 */
    public int f9111y0;

    /* renamed from: z0 */
    public DateSelector<S> f9112z0;

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: tencent.f8.o$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1921a implements View.OnClickListener {
        public View$OnClickListenerC1921a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<MaterialPickerOnPositiveButtonClickListener<? super S>> it = MaterialDatePicker.this.f9107u0.iterator();
            while (it.hasNext()) {
                it.next().m8626a((S) MaterialDatePicker.this.f9112z0.m8640p());
            }
            MaterialDatePicker.this.m974Z0(false, false);
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: tencent.f8.o$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1922b implements View.OnClickListener {
        public View$OnClickListenerC1922b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<View.OnClickListener> it = MaterialDatePicker.this.f9108v0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            MaterialDatePicker.this.m974Z0(false, false);
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: tencent.f8.o$c */
    /* loaded from: classes.dex */
    public class C1923c extends OnSelectionChangedListener<S> {
        public C1923c() {
        }

        @Override // tencent.p187f8.OnSelectionChangedListener
        /* renamed from: a */
        public void mo8610a(S s) {
            MaterialDatePicker oVar = MaterialDatePicker.this;
            int i = MaterialDatePicker.f9095L0;
            oVar.m8628i1();
            MaterialDatePicker oVar2 = MaterialDatePicker.this;
            oVar2.f9106K0.setEnabled(oVar2.f9112z0.m8642l());
        }
    }

    /* renamed from: e1 */
    public static int m8632e1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar d = UtcDates.m8651d();
        d.set(5, 1);
        Calendar b = UtcDates.m8653b(d);
        b.get(2);
        b.get(1);
        int maximum = b.getMaximum(7);
        b.getActualMaximum(5);
        b.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    /* renamed from: f1 */
    public static boolean m8631f1(Context context) {
        return m8630g1(context, 16843277);
    }

    /* renamed from: g1 */
    public static boolean m8630g1(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AnimatorSetCompat.m2325o0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: A0 */
    public final void mo969A0(Bundle bundle) {
        super.mo969A0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f9111y0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9112z0);
        CalendarConstraints.C1904b bVar = new CalendarConstraints.C1904b(this.f9097B0);
        Month sVar = this.f9098C0.f9077i0;
        if (sVar != null) {
            bVar.f9049c = Long.valueOf(sVar.f9121f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f9050d);
        Month k = Month.m8623k(bVar.f9047a);
        Month k2 = Month.m8623k(bVar.f9048b);
        CalendarConstraints.AbstractC1905c cVar = (CalendarConstraints.AbstractC1905c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.f9049c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(k, k2, cVar, l == null ? null : Month.m8623k(l.longValue()), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f9099D0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f9100E0);
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: B0 */
    public void mo967B0() {
        super.mo967B0();
        Window window = m973b1().getWindow();
        if (this.f9101F0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f9105J0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m939Q().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f9105J0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(m973b1(), rect));
        }
        m8629h1();
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: C0 */
    public void mo965C0() {
        this.f9096A0.f9137e0.clear();
        this.f25992D = true;
        Dialog dialog = this.f25981p0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public final Dialog mo493a1(Bundle bundle) {
        Context M0 = m946M0();
        Context M02 = m946M0();
        int i = this.f9111y0;
        if (i == 0) {
            i = this.f9112z0.m8644h(M02);
        }
        Dialog dialog = new Dialog(M0, i);
        Context context = dialog.getContext();
        this.f9101F0 = m8631f1(context);
        int o0 = AnimatorSetCompat.m2325o0(context, R.attr.colorSurface, MaterialDatePicker.class.getCanonicalName());
        MaterialShapeDrawable hVar = new MaterialShapeDrawable(context, null, R.attr.materialCalendarStyle, 2131755778);
        this.f9105J0 = hVar;
        hVar.m3865n(context);
        this.f9105J0.m3862q(ColorStateList.valueOf(o0));
        MaterialShapeDrawable hVar2 = this.f9105J0;
        View decorView = dialog.getWindow().getDecorView();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        hVar2.m3863p(decorView.getElevation());
        return dialog;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public final void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        if (bundle == null) {
            bundle = this.f26013f;
        }
        this.f9111y0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f9112z0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f9097B0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9099D0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f9100E0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f9102G0 = bundle.getInt("INPUT_MODE_KEY");
    }

    /* renamed from: h1 */
    public final void m8629h1() {
        PickerFragment<S> xVar;
        Context M0 = m946M0();
        int i = this.f9111y0;
        if (i == 0) {
            i = this.f9112z0.m8644h(M0);
        }
        DateSelector<S> dVar = this.f9112z0;
        CalendarConstraints aVar = this.f9097B0;
        MaterialCalendar<S> gVar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f9042d);
        gVar.m936R0(bundle);
        this.f9098C0 = gVar;
        if (this.f9104I0.isChecked()) {
            DateSelector<S> dVar2 = this.f9112z0;
            CalendarConstraints aVar2 = this.f9097B0;
            xVar = new MaterialTextInputPicker<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            xVar.m936R0(bundle2);
        } else {
            xVar = this.f9098C0;
        }
        this.f9096A0 = xVar;
        m8628i1();
        BackStackRecord aVar3 = new BackStackRecord(m970A());
        aVar3.m1113g(R.id.mtrl_calendar_frame, this.f9096A0, null, 2);
        aVar3.mo976d();
        this.f9096A0.mo8609Y0(new C1923c());
    }

    /* renamed from: i1 */
    public final void m8628i1() {
        String g = this.f9112z0.m8645g(m968B());
        this.f9103H0.setContentDescription(String.format(m931U(R.string.mtrl_picker_announce_current_selection), g));
        this.f9103H0.setText(g);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public final View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f9101F0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f9101F0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m8632e1(context), -2));
        } else {
            View findViewById = inflate.findViewById(R.id.mtrl_calendar_main_pane);
            View findViewById2 = inflate.findViewById(R.id.mtrl_calendar_frame);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(m8632e1(context), -1));
            Resources resources = m946M0().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
            int i = MonthAdapter.f9123f;
            findViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f9103H0 = textView;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        textView.setAccessibilityLiveRegion(1);
        this.f9104I0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f9100E0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f9099D0);
        }
        this.f9104I0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f9104I0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, AppCompatResources.m7561a(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.m7561a(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f9104I0.setChecked(this.f9102G0 != 0);
        ViewCompat.m6522q(this.f9104I0, null);
        m8627j1(this.f9104I0);
        this.f9104I0.setOnClickListener(new View$OnClickListenerC1924p(this));
        this.f9106K0 = (Button) inflate.findViewById(R.id.confirm_button);
        if (this.f9112z0.m8642l()) {
            this.f9106K0.setEnabled(true);
        } else {
            this.f9106K0.setEnabled(false);
        }
        this.f9106K0.setTag("CONFIRM_BUTTON_TAG");
        this.f9106K0.setOnClickListener(new View$OnClickListenerC1921a());
        Button button = (Button) inflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new View$OnClickListenerC1922b());
        return inflate;
    }

    /* renamed from: j1 */
    public final void m8627j1(CheckableImageButton checkableImageButton) {
        String str;
        if (this.f9104I0.isChecked()) {
            str = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            str = checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f9104I0.setContentDescription(str);
    }

    @Override // tencent.p768y0.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f9109w0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // tencent.p768y0.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f9110x0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f25994P;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
