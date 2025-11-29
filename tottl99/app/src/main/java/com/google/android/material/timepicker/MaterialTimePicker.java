package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.timepicker.TimePickerView;
import java.util.LinkedHashSet;
import java.util.Set;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2568b;
import p063c.p118i.p119a.p166b.p180y.C2588h;

/* loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment {

    /* renamed from: e */
    private TimePickerView f19542e;

    /* renamed from: f */
    private LinearLayout f19543f;

    /* renamed from: g */
    private ViewStub f19544g;

    /* renamed from: h */
    private C5037e f19545h;

    /* renamed from: i */
    private C5040h f19546i;

    /* renamed from: j */
    private AbstractC5038f f19547j;

    /* renamed from: k */
    private int f19548k;

    /* renamed from: l */
    private int f19549l;

    /* renamed from: n */
    private String f19551n;

    /* renamed from: o */
    private MaterialButton f19552o;

    /* renamed from: q */
    private C5035d f19554q;

    /* renamed from: a */
    private final Set<View.OnClickListener> f19538a = new LinkedHashSet();

    /* renamed from: b */
    private final Set<View.OnClickListener> f19539b = new LinkedHashSet();

    /* renamed from: c */
    private final Set<DialogInterface.OnCancelListener> f19540c = new LinkedHashSet();

    /* renamed from: d */
    private final Set<DialogInterface.OnDismissListener> f19541d = new LinkedHashSet();

    /* renamed from: m */
    private int f19550m = 0;

    /* renamed from: p */
    private int f19553p = 0;

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$a */
    /* loaded from: classes.dex */
    class C5020a implements TimePickerView.AbstractC5028e {
        C5020a() {
        }

        @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5028e
        /* renamed from: a */
        public void mo18330a() {
            MaterialTimePicker.this.f19553p = 1;
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.m22506S(materialTimePicker.f19552o);
            MaterialTimePicker.this.f19546i.mo18384h();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5021b implements View.OnClickListener {
        View$OnClickListenerC5021b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19538a) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5022c implements View.OnClickListener {
        View$OnClickListenerC5022c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19539b) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5023d implements View.OnClickListener {
        View$OnClickListenerC5023d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.f19553p = materialTimePicker.f19553p == 0 ? 1 : 0;
            MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
            materialTimePicker2.m22506S(materialTimePicker2.f19552o);
        }
    }

    /* renamed from: P */
    private Pair<Integer, Integer> m22503P(int i) {
        if (i != 0) {
            if (i == 1) {
                return new Pair<>(Integer.valueOf(this.f19549l), Integer.valueOf(C2539j.f11123o));
            }
            throw new IllegalArgumentException("no icon for mode: " + i);
        }
        return new Pair<>(Integer.valueOf(this.f19548k), Integer.valueOf(C2539j.f11126r));
    }

    /* renamed from: Q */
    private AbstractC5038f m22504Q(int i) {
        if (i == 0) {
            C5037e c5037e = this.f19545h;
            if (c5037e == null) {
                c5037e = new C5037e(this.f19542e, this.f19554q);
            }
            this.f19545h = c5037e;
            return c5037e;
        }
        if (this.f19546i == null) {
            LinearLayout linearLayout = (LinearLayout) this.f19544g.inflate();
            this.f19543f = linearLayout;
            this.f19546i = new C5040h(linearLayout, this.f19554q);
        }
        this.f19546i.mo18382d();
        return this.f19546i;
    }

    /* renamed from: R */
    private void m22505R(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C5035d c5035d = (C5035d) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f19554q = c5035d;
        if (c5035d == null) {
            this.f19554q = new C5035d();
        }
        this.f19553p = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.f19550m = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f19551n = bundle.getString("TIME_PICKER_TITLE_TEXT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m22506S(MaterialButton materialButton) {
        AbstractC5038f abstractC5038f = this.f19547j;
        if (abstractC5038f != null) {
            abstractC5038f.hide();
        }
        AbstractC5038f m22504Q = m22504Q(this.f19553p);
        this.f19547j = m22504Q;
        m22504Q.show();
        this.f19547j.mo18374b();
        Pair<Integer, Integer> m22503P = m22503P(this.f19553p);
        materialButton.setIconResource(((Integer) m22503P.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) m22503P.second).intValue()));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        for (DialogInterface.OnCancelListener onCancelListener : this.f19540c) {
            onCancelListener.onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        m22505R(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        TypedValue m12769a = C2568b.m12769a(requireContext(), C2531b.f10869H);
        Dialog dialog = new Dialog(requireContext(), m12769a == null ? 0 : m12769a.data);
        Context context = dialog.getContext();
        int m12771c = C2568b.m12771c(context, C2531b.f10907s, MaterialTimePicker.class.getCanonicalName());
        int i = C2531b.f10868G;
        int i2 = C2540k.f11143I;
        C2588h c2588h = new C2588h(context, null, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2541l.f11403W4, i, i2);
        this.f19549l = obtainStyledAttributes.getResourceId(C2541l.f11413X4, 0);
        this.f19548k = obtainStyledAttributes.getResourceId(C2541l.f11423Y4, 0);
        obtainStyledAttributes.recycle();
        c2588h.mo9296P(context);
        c2588h.mo9303a0(ColorStateList.valueOf(m12771c));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(c2588h);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C2537h.f11098u, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(C2535f.f11010A);
        this.f19542e = timePickerView;
        timePickerView.mo18341K(new C5020a());
        this.f19544g = (ViewStub) viewGroup2.findViewById(C2535f.f11067w);
        this.f19552o = (MaterialButton) viewGroup2.findViewById(C2535f.f11069y);
        TextView textView = (TextView) viewGroup2.findViewById(C2535f.f11050h);
        if (!TextUtils.isEmpty(this.f19551n)) {
            textView.setText(this.f19551n);
        }
        int i = this.f19550m;
        if (i != 0) {
            textView.setText(i);
        }
        m22506S(this.f19552o);
        ((Button) viewGroup2.findViewById(C2535f.f11070z)).setOnClickListener(new View$OnClickListenerC5021b());
        ((Button) viewGroup2.findViewById(C2535f.f11068x)).setOnClickListener(new View$OnClickListenerC5022c());
        this.f19552o.setOnClickListener(new View$OnClickListenerC5023d());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        for (DialogInterface.OnDismissListener onDismissListener : this.f19541d) {
            onDismissListener.onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f19554q);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f19553p);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f19550m);
        bundle.putString("TIME_PICKER_TITLE_TEXT", this.f19551n);
    }
}
