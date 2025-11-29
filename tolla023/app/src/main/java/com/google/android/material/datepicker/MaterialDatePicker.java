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
import com.google.android.material.datepicker.C4850a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.p174q.View$OnTouchListenerC2602a;
import p063c.p120j.p121a.p168b.p179v.C2610b;
import p063c.p120j.p121a.p168b.p182y.C2630h;

/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {

    /* renamed from: a */
    static final Object f18701a = "CONFIRM_BUTTON_TAG";

    /* renamed from: b */
    static final Object f18702b = "CANCEL_BUTTON_TAG";

    /* renamed from: c */
    static final Object f18703c = "TOGGLE_BUTTON_TAG";

    /* renamed from: d */
    private final LinkedHashSet<AbstractC4861h<? super S>> f18704d = new LinkedHashSet<>();

    /* renamed from: e */
    private final LinkedHashSet<View.OnClickListener> f18705e = new LinkedHashSet<>();

    /* renamed from: f */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f18706f = new LinkedHashSet<>();

    /* renamed from: g */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f18707g = new LinkedHashSet<>();

    /* renamed from: h */
    private int f18708h;

    /* renamed from: i */
    private AbstractC4856d<S> f18709i;

    /* renamed from: j */
    private AbstractC4869m<S> f18710j;

    /* renamed from: k */
    private C4850a f18711k;

    /* renamed from: l */
    private MaterialCalendar<S> f18712l;

    /* renamed from: m */
    private int f18713m;

    /* renamed from: n */
    private CharSequence f18714n;

    /* renamed from: o */
    private boolean f18715o;

    /* renamed from: p */
    private int f18716p;

    /* renamed from: q */
    private TextView f18717q;

    /* renamed from: r */
    private CheckableImageButton f18718r;

    /* renamed from: s */
    private C2630h f18719s;

    /* renamed from: t */
    private Button f18720t;

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4845a implements View.OnClickListener {
        View$OnClickListenerC4845a() {
            MaterialDatePicker.this = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18704d.iterator();
            while (it.hasNext()) {
                ((AbstractC4861h) it.next()).m10631a(MaterialDatePicker.this.m10679Z());
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4846b implements View.OnClickListener {
        View$OnClickListenerC4846b() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f18705e.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$c */
    /* loaded from: classes.dex */
    public class C4847c extends AbstractC4868l<S> {
        C4847c() {
            MaterialDatePicker.this = r1;
        }

        @Override // com.google.android.material.datepicker.AbstractC4868l
        /* renamed from: a */
        public void mo10597a(S s) {
            MaterialDatePicker.this.m10672g0();
            MaterialDatePicker.this.f18720t.setEnabled(MaterialDatePicker.this.f18709i.m10645s());
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4848d implements View.OnClickListener {
        View$OnClickListenerC4848d() {
            MaterialDatePicker.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker.this.f18720t.setEnabled(MaterialDatePicker.this.f18709i.m10645s());
            MaterialDatePicker.this.f18718r.toggle();
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.m10671h0(materialDatePicker.f18718r);
            MaterialDatePicker.this.m10673f0();
        }
    }

    /* renamed from: V */
    private static Drawable m10683V(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, C0881a.m23785d(context, C2576e.f11038c));
        stateListDrawable.addState(new int[0], C0881a.m23785d(context, C2576e.f11039d));
        return stateListDrawable;
    }

    /* renamed from: W */
    private static int m10682W(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C2575d.f10987W) + resources.getDimensionPixelOffset(C2575d.f10988X) + resources.getDimensionPixelOffset(C2575d.f10986V);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C2575d.f10982R);
        int i = C4864j.f18767a;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C2575d.f10980P) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2575d.f10985U)) + resources.getDimensionPixelOffset(C2575d.f10978N);
    }

    /* renamed from: Y */
    private static int m10680Y(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2575d.f10979O);
        int i = C4862i.m10628E().f18763d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C2575d.f10981Q) * i) + ((i - 1) * resources.getDimensionPixelOffset(C2575d.f10984T));
    }

    /* renamed from: a0 */
    private int m10678a0(Context context) {
        int i = this.f18708h;
        return i != 0 ? i : this.f18709i.m10646p(context);
    }

    /* renamed from: b0 */
    private void m10677b0(Context context) {
        this.f18718r.setTag(f18703c);
        this.f18718r.setImageDrawable(m10683V(context));
        this.f18718r.setChecked(this.f18716p != 0);
        C1158w.m22574n0(this.f18718r, null);
        m10671h0(this.f18718r);
        this.f18718r.setOnClickListener(new View$OnClickListenerC4848d());
    }

    /* renamed from: c0 */
    public static boolean m10676c0(Context context) {
        return m10674e0(context, 16843277);
    }

    /* renamed from: d0 */
    public static boolean m10675d0(Context context) {
        return m10674e0(context, C2573b.f10905J);
    }

    /* renamed from: e0 */
    static boolean m10674e0(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2610b.m17655c(context, C2573b.f10898C, MaterialCalendar.class.getCanonicalName()), new int[]{i});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* renamed from: f0 */
    public void m10673f0() {
        int m10678a0 = m10678a0(requireContext());
        this.f18712l = MaterialCalendar.m10703e0(this.f18709i, m10678a0, this.f18711k);
        this.f18710j = this.f18718r.isChecked() ? MaterialTextInputPicker.m10670O(this.f18709i, m10678a0, this.f18711k) : this.f18712l;
        m10672g0();
        AbstractC0579r m25198i = getChildFragmentManager().m25198i();
        m25198i.m25084q(C2577f.f11054K, this.f18710j);
        m25198i.mo25091j();
        this.f18710j.mo10596L(new C4847c());
    }

    /* renamed from: g0 */
    public void m10672g0() {
        String m10681X = m10681X();
        this.f18717q.setContentDescription(String.format(getString(C2581j.f11165w), m10681X));
        this.f18717q.setText(m10681X);
    }

    /* renamed from: h0 */
    public void m10671h0(CheckableImageButton checkableImageButton) {
        this.f18718r.setContentDescription(checkableImageButton.getContext().getString(this.f18718r.isChecked() ? C2581j.f11168z : C2581j.f11140B));
    }

    /* renamed from: X */
    public String m10681X() {
        return this.f18709i.m10649b(getContext());
    }

    /* renamed from: Z */
    public final S m10679Z() {
        return this.f18709i.m10643v();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f18706f.iterator();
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
        this.f18708h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f18709i = (AbstractC4856d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18711k = (C4850a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f18713m = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f18714n = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f18716p = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m10678a0(requireContext()));
        Context context = dialog.getContext();
        this.f18715o = m10676c0(context);
        int m17655c = C2610b.m17655c(context, C2573b.f10941s, MaterialDatePicker.class.getCanonicalName());
        C2630h c2630h = new C2630h(context, null, C2573b.f10898C, C2582k.f11173E);
        this.f18719s = c2630h;
        c2630h.m17603P(context);
        this.f18719s.m17592a0(ColorStateList.valueOf(m17655c));
        this.f18719s.m17593Z(C1158w.m22557w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f18715o ? C2579h.f11111E : C2579h.f11110D, viewGroup);
        Context context = inflate.getContext();
        if (this.f18715o) {
            inflate.findViewById(C2577f.f11054K).setLayoutParams(new LinearLayout.LayoutParams(m10680Y(context), -2));
        } else {
            View findViewById = inflate.findViewById(C2577f.f11055L);
            View findViewById2 = inflate.findViewById(C2577f.f11054K);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(m10680Y(context), -1));
            findViewById2.setMinimumHeight(m10682W(requireContext()));
        }
        TextView textView = (TextView) inflate.findViewById(C2577f.f11061R);
        this.f18717q = textView;
        C1158w.m22570p0(textView, 1);
        this.f18718r = (CheckableImageButton) inflate.findViewById(C2577f.f11062S);
        TextView textView2 = (TextView) inflate.findViewById(C2577f.f11063T);
        CharSequence charSequence = this.f18714n;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f18713m);
        }
        m10677b0(context);
        this.f18720t = (Button) inflate.findViewById(C2577f.f11074c);
        if (this.f18709i.m10645s()) {
            this.f18720t.setEnabled(true);
        } else {
            this.f18720t.setEnabled(false);
        }
        this.f18720t.setTag(f18701a);
        this.f18720t.setOnClickListener(new View$OnClickListenerC4845a());
        Button button = (Button) inflate.findViewById(C2577f.f11070a);
        button.setTag(f18702b);
        button.setOnClickListener(new View$OnClickListenerC4846b());
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f18707g.iterator();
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
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f18708h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18709i);
        C4850a.C4852b c4852b = new C4850a.C4852b(this.f18711k);
        if (this.f18712l.m10707a0() != null) {
            c4852b.m10655b(this.f18712l.m10707a0().f18765f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4852b.m10656a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f18713m);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f18714n);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f18715o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f18719s);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C2575d.f10983S);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f18719s, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new View$OnTouchListenerC2602a(requireDialog(), rect));
        }
        m10673f0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.f18710j.m10595M();
        super.onStop();
    }
}
