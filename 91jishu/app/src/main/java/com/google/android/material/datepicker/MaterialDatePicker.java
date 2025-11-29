package com.google.android.material.datepicker;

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
import androidx.fragment.app.AbstractC0579r;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.datepicker.C4777a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.p172q.View$OnTouchListenerC2578a;
import p063c.p118i.p119a.p166b.p177v.C2586b;
import p063c.p118i.p119a.p166b.p180y.C2606h;

/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* renamed from: a */
    static final Object f18528a = "CONFIRM_BUTTON_TAG";

    /* renamed from: b */
    static final Object f18529b = "CANCEL_BUTTON_TAG";

    /* renamed from: c */
    static final Object f18530c = "TOGGLE_BUTTON_TAG";

    /* renamed from: d */
    private final LinkedHashSet<AbstractC4788h<? super S>> f18531d = new LinkedHashSet<>();

    /* renamed from: e */
    private final LinkedHashSet<View.OnClickListener> f18532e = new LinkedHashSet<>();

    /* renamed from: f */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f18533f = new LinkedHashSet<>();

    /* renamed from: g */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f18534g = new LinkedHashSet<>();

    /* renamed from: h */
    private int f18535h;

    /* renamed from: i */
    private AbstractC4783d<S> f18536i;

    /* renamed from: j */
    private AbstractC4796m<S> f18537j;

    /* renamed from: k */
    private C4777a f18538k;

    /* renamed from: l */
    private MaterialCalendar<S> f18539l;

    /* renamed from: m */
    private int f18540m;

    /* renamed from: n */
    private CharSequence f18541n;

    /* renamed from: o */
    private boolean f18542o;

    /* renamed from: p */
    private int f18543p;

    /* renamed from: q */
    private TextView f18544q;

    /* renamed from: r */
    private CheckableImageButton f18545r;

    /* renamed from: s */
    private C2606h f18546s;

    /* renamed from: t */
    private Button f18547t;

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4772a implements View.OnClickListener {
        View$OnClickListenerC4772a() {
            MaterialDatePicker.this = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18531d.iterator();
            while (it.hasNext()) {
                ((AbstractC4788h) it.next()).m9721a(MaterialDatePicker.this.m9769U());
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4773b implements View.OnClickListener {
        View$OnClickListenerC4773b() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18532e.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$c */
    /* loaded from: classes.dex */
    public class C4774c extends AbstractC4795l<S> {
        C4774c() {
            MaterialDatePicker.this = r1;
        }

        @Override // com.google.android.material.datepicker.AbstractC4795l
        /* renamed from: a */
        public void mo9687a(S s) {
            MaterialDatePicker.this.m9762b0();
            MaterialDatePicker.this.f18547t.setEnabled(MaterialDatePicker.this.f18536i.m9735s());
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4775d implements View.OnClickListener {
        View$OnClickListenerC4775d() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker.this.f18547t.setEnabled(MaterialDatePicker.this.f18536i.m9735s());
            MaterialDatePicker.this.f18545r.toggle();
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.m9761c0(materialDatePicker.f18545r);
            MaterialDatePicker.this.m9763a0();
        }
    }

    /* renamed from: Q */
    private static Drawable m9773Q(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, C0873a.m22740d(context, C2552e.f11010c));
        stateListDrawable.addState(new int[0], C0873a.m22740d(context, C2552e.f11011d));
        return stateListDrawable;
    }

    /* renamed from: R */
    private static int m9772R(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C2551d.f10959W) + resources.getDimensionPixelOffset(C2551d.f10960X) + resources.getDimensionPixelOffset(C2551d.f10958V);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C2551d.f10954R);
        int i = C4791j.f18594a;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C2551d.f10952P) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2551d.f10957U)) + resources.getDimensionPixelOffset(C2551d.f10950N);
    }

    /* renamed from: T */
    private static int m9770T(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2551d.f10951O);
        int i = C4789i.m9718E().f18590d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C2551d.f10953Q) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2551d.f10956T));
    }

    /* renamed from: V */
    private int m9768V(Context context) {
        int i = this.f18535h;
        return i != 0 ? i : this.f18536i.m9736p(context);
    }

    /* renamed from: W */
    private void m9767W(Context context) {
        this.f18545r.setTag(f18530c);
        this.f18545r.setImageDrawable(m9773Q(context));
        this.f18545r.setChecked(this.f18543p != 0);
        C1150w.m21529n0(this.f18545r, null);
        m9761c0(this.f18545r);
        this.f18545r.setOnClickListener(new View$OnClickListenerC4775d());
    }

    /* renamed from: X */
    public static boolean m9766X(Context context) {
        return m9764Z(context, 16843277);
    }

    /* renamed from: Y */
    public static boolean m9765Y(Context context) {
        return m9764Z(context, C2549b.f10877J);
    }

    /* renamed from: Z */
    static boolean m9764Z(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2586b.m16648c(context, C2549b.f10870C, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* renamed from: a0 */
    public void m9763a0() {
        int m9768V = m9768V(requireContext());
        this.f18539l = MaterialCalendar.m9793Z(this.f18536i, m9768V, this.f18538k);
        this.f18537j = this.f18545r.isChecked() ? MaterialTextInputPicker.m9760K(this.f18536i, m9768V, this.f18538k) : this.f18539l;
        m9762b0();
        AbstractC0579r m24163i = getChildFragmentManager().m24163i();
        m24163i.m24049q(C2553f.f11026K, this.f18537j);
        m24163i.mo24056j();
        this.f18537j.mo9686I(new C4774c());
    }

    /* renamed from: b0 */
    public void m9762b0() {
        String m9771S = m9771S();
        this.f18544q.setContentDescription(String.format(getString(C2557j.f11137w), m9771S));
        this.f18544q.setText(m9771S);
    }

    /* renamed from: c0 */
    public void m9761c0(CheckableImageButton checkableImageButton) {
        this.f18545r.setContentDescription(checkableImageButton.getContext().getString(this.f18545r.isChecked() ? C2557j.f11140z : C2557j.f11112B));
    }

    /* renamed from: S */
    public String m9771S() {
        return this.f18536i.m9739b(getContext());
    }

    /* renamed from: U */
    public final S m9769U() {
        return this.f18536i.m9733v();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f18533f.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18535h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f18536i = (AbstractC4783d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18538k = (C4777a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18540m = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f18541n = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f18543p = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m9768V(requireContext()));
        Context context = dialog.getContext();
        this.f18542o = m9766X(context);
        int m16648c = C2586b.m16648c(context, C2549b.f10913s, MaterialDatePicker.class.getCanonicalName());
        C2606h c2606h = new C2606h(context, null, C2549b.f10870C, C2558k.f11145E);
        this.f18546s = c2606h;
        c2606h.m16596P(context);
        this.f18546s.m16585a0(ColorStateList.valueOf(m16648c));
        this.f18546s.m16586Z(C1150w.m21512w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f18542o ? C2555h.f11083E : C2555h.f11082D, viewGroup);
        Context context = inflate.getContext();
        if (this.f18542o) {
            inflate.findViewById(C2553f.f11026K).setLayoutParams(new LinearLayout.LayoutParams(m9770T(context), -2));
        } else {
            View findViewById = inflate.findViewById(C2553f.f11027L);
            View findViewById2 = inflate.findViewById(C2553f.f11026K);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(m9770T(context), -1));
            findViewById2.setMinimumHeight(m9772R(requireContext()));
        }
        TextView textView = (TextView) inflate.findViewById(C2553f.f11033R);
        this.f18544q = textView;
        C1150w.m21525p0(textView, 1);
        this.f18545r = (CheckableImageButton) inflate.findViewById(C2553f.f11034S);
        TextView textView2 = (TextView) inflate.findViewById(C2553f.f11035T);
        CharSequence charSequence = this.f18541n;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f18540m);
        }
        m9767W(context);
        this.f18547t = (Button) inflate.findViewById(C2553f.f11046c);
        if (this.f18536i.m9735s()) {
            this.f18547t.setEnabled(true);
        } else {
            this.f18547t.setEnabled(false);
        }
        this.f18547t.setTag(f18528a);
        this.f18547t.setOnClickListener(new View$OnClickListenerC4772a());
        Button button = (Button) inflate.findViewById(C2553f.f11042a);
        button.setTag(f18529b);
        button.setOnClickListener(new View$OnClickListenerC4773b());
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f18534g.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f18535h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18536i);
        C4777a.C4779b c4779b = new C4777a.C4779b(this.f18538k);
        if (this.f18539l.m9797V() != null) {
            c4779b.m9745b(this.f18539l.m9797V().f18592f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4779b.m9746a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f18540m);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f18541n);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f18542o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f18546s);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C2551d.f10955S);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f18546s, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new View$OnTouchListenerC2578a(requireDialog(), rect));
        }
        m9763a0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.f18537j.m9685J();
        super.onStop();
    }
}
