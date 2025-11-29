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
import androidx.fragment.app.AbstractC0568r;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.datepicker.C4754a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.p172q.View$OnTouchListenerC2560a;
import p063c.p118i.p119a.p166b.p177v.C2568b;
import p063c.p118i.p119a.p166b.p180y.C2588h;

/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* renamed from: a */
    static final Object f18515a = "CONFIRM_BUTTON_TAG";

    /* renamed from: b */
    static final Object f18516b = "CANCEL_BUTTON_TAG";

    /* renamed from: c */
    static final Object f18517c = "TOGGLE_BUTTON_TAG";

    /* renamed from: d */
    private final LinkedHashSet<AbstractC4765h<? super S>> f18518d = new LinkedHashSet<>();

    /* renamed from: e */
    private final LinkedHashSet<View.OnClickListener> f18519e = new LinkedHashSet<>();

    /* renamed from: f */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f18520f = new LinkedHashSet<>();

    /* renamed from: g */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f18521g = new LinkedHashSet<>();

    /* renamed from: h */
    private int f18522h;

    /* renamed from: i */
    private AbstractC4760d<S> f18523i;

    /* renamed from: j */
    private AbstractC4773m<S> f18524j;

    /* renamed from: k */
    private C4754a f18525k;

    /* renamed from: l */
    private MaterialCalendar<S> f18526l;

    /* renamed from: m */
    private int f18527m;

    /* renamed from: n */
    private CharSequence f18528n;

    /* renamed from: o */
    private boolean f18529o;

    /* renamed from: p */
    private int f18530p;

    /* renamed from: q */
    private TextView f18531q;

    /* renamed from: r */
    private CheckableImageButton f18532r;

    /* renamed from: s */
    private C2588h f18533s;

    /* renamed from: t */
    private Button f18534t;

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4749a implements View.OnClickListener {
        View$OnClickListenerC4749a() {
            MaterialDatePicker.this = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18518d.iterator();
            while (it.hasNext()) {
                ((AbstractC4765h) it.next()).mo17116a(MaterialDatePicker.this.mo17069U());
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4750b implements View.OnClickListener {
        View$OnClickListenerC4750b() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18519e.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$c */
    /* loaded from: classes.dex */
    public class C4751c extends AbstractC4772l<S> {
        C4751c() {
            MaterialDatePicker.this = r1;
        }

        @Override // com.google.android.material.datepicker.AbstractC4772l
        /* renamed from: a */
        public void mo17072a(S s) {
            MaterialDatePicker.this.m21193b0();
            MaterialDatePicker.this.f18534t.setEnabled(MaterialDatePicker.this.f18523i.mo17100s());
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4752d implements View.OnClickListener {
        View$OnClickListenerC4752d() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker.this.f18534t.setEnabled(MaterialDatePicker.this.f18523i.mo17100s());
            MaterialDatePicker.this.f18532r.toggle();
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.m21194c0(materialDatePicker.f18532r);
            MaterialDatePicker.this.m21192a0();
        }
    }

    /* renamed from: Q */
    private static Drawable m21184Q(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, C0855a.m4860d(context, C2534e.f11004c));
        stateListDrawable.addState(new int[0], C0855a.m4860d(context, C2534e.f11005d));
        return stateListDrawable;
    }

    /* renamed from: R */
    private static int m21185R(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C2533d.f10953W) + resources.getDimensionPixelOffset(C2533d.f10954X) + resources.getDimensionPixelOffset(C2533d.f10952V);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C2533d.f10948R);
        int i = C4768j.f18581a;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C2533d.f10946P) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2533d.f10951U)) + resources.getDimensionPixelOffset(C2533d.f10944N);
    }

    /* renamed from: T */
    private static int m21186T(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2533d.f10945O);
        int i = C4766i.m21242E().f18577d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C2533d.f10947Q) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2533d.f10950T));
    }

    /* renamed from: V */
    private int m21187V(Context context) {
        int i = this.f18522h;
        return i != 0 ? i : this.f18523i.mo17099p(context);
    }

    /* renamed from: W */
    private void m21188W(Context context) {
        this.f18532r.setTag(f18517c);
        this.f18532r.setImageDrawable(m21184Q(context));
        this.f18532r.setChecked(this.f18530p != 0);
        C1132w.m6319n0(this.f18532r, null);
        m21194c0(this.f18532r);
        this.f18532r.setOnClickListener(new View$OnClickListenerC4752d());
    }

    /* renamed from: X */
    public static boolean m21189X(Context context) {
        return m21191Z(context, 16843277);
    }

    /* renamed from: Y */
    public static boolean m21190Y(Context context) {
        return m21191Z(context, C2531b.f10871J);
    }

    /* renamed from: Z */
    static boolean m21191Z(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2568b.m12771c(context, C2531b.f10864C, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* renamed from: a0 */
    public void m21192a0() {
        int m21187V = m21187V(requireContext());
        this.f18526l = MaterialCalendar.m21152Z(this.f18523i, m21187V, this.f18525k);
        this.f18524j = this.f18532r.isChecked() ? MaterialTextInputPicker.m21198K(this.f18523i, m21187V, this.f18525k) : this.f18526l;
        m21193b0();
        AbstractC0568r mo3359i = getChildFragmentManager().mo3359i();
        mo3359i.mo3476q(C2535f.f11020K, this.f18524j);
        mo3359i.mo3235j();
        this.f18524j.mo17044I(new C4751c());
    }

    /* renamed from: b0 */
    public void m21193b0() {
        String mo17068S = mo17068S();
        this.f18531q.setContentDescription(String.format(getString(C2539j.f11131w), mo17068S));
        this.f18531q.setText(mo17068S);
    }

    /* renamed from: c0 */
    public void m21194c0(CheckableImageButton checkableImageButton) {
        this.f18532r.setContentDescription(checkableImageButton.getContext().getString(this.f18532r.isChecked() ? C2539j.f11134z : C2539j.f11106B));
    }

    /* renamed from: S */
    public String mo17068S() {
        return this.f18523i.mo17096b(getContext());
    }

    /* renamed from: U */
    public final S mo17069U() {
        return this.f18523i.mo17102v();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f18520f.iterator();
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
        this.f18522h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f18523i = (AbstractC4760d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18525k = (C4754a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18527m = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f18528n = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f18530p = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m21187V(requireContext()));
        Context context = dialog.getContext();
        this.f18529o = m21189X(context);
        int m12771c = C2568b.m12771c(context, C2531b.f10907s, MaterialDatePicker.class.getCanonicalName());
        C2588h c2588h = new C2588h(context, null, C2531b.f10864C, C2540k.f11139E);
        this.f18533s = c2588h;
        c2588h.mo9296P(context);
        this.f18533s.mo9303a0(ColorStateList.valueOf(m12771c));
        this.f18533s.mo9302Z(C1132w.m6336w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f18529o ? C2537h.f11077E : C2537h.f11076D, viewGroup);
        Context context = inflate.getContext();
        if (this.f18529o) {
            inflate.findViewById(C2535f.f11020K).setLayoutParams(new LinearLayout.LayoutParams(m21186T(context), -2));
        } else {
            View findViewById = inflate.findViewById(C2535f.f11021L);
            View findViewById2 = inflate.findViewById(C2535f.f11020K);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(m21186T(context), -1));
            findViewById2.setMinimumHeight(m21185R(requireContext()));
        }
        TextView textView = (TextView) inflate.findViewById(C2535f.f11027R);
        this.f18531q = textView;
        C1132w.m6323p0(textView, 1);
        this.f18532r = (CheckableImageButton) inflate.findViewById(C2535f.f11028S);
        TextView textView2 = (TextView) inflate.findViewById(C2535f.f11029T);
        CharSequence charSequence = this.f18528n;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f18527m);
        }
        m21188W(context);
        this.f18534t = (Button) inflate.findViewById(C2535f.f11040c);
        if (this.f18523i.mo17100s()) {
            this.f18534t.setEnabled(true);
        } else {
            this.f18534t.setEnabled(false);
        }
        this.f18534t.setTag(f18515a);
        this.f18534t.setOnClickListener(new View$OnClickListenerC4749a());
        Button button = (Button) inflate.findViewById(C2535f.f11036a);
        button.setTag(f18516b);
        button.setOnClickListener(new View$OnClickListenerC4750b());
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f18521g.iterator();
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
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f18522h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18523i);
        C4754a.C4756b c4756b = new C4754a.C4756b(this.f18525k);
        if (this.f18526l.mo17047V() != null) {
            c4756b.mo17090b(this.f18526l.mo17047V().f18579f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4756b.mo17089a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f18527m);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f18528n);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f18529o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f18533s);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C2533d.f10949S);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f18533s, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new View$OnTouchListenerC2560a(requireDialog(), rect));
        }
        m21192a0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.f18524j.mo17155J();
        super.onStop();
    }
}
