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
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2610b;
import p063c.p120j.p121a.p168b.p182y.C2630h;

/* loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment {

    /* renamed from: e */
    private TimePickerView f19728e;

    /* renamed from: f */
    private LinearLayout f19729f;

    /* renamed from: g */
    private ViewStub f19730g;

    /* renamed from: h */
    private C5134e f19731h;

    /* renamed from: i */
    private C5137h f19732i;

    /* renamed from: j */
    private AbstractC5135f f19733j;

    /* renamed from: k */
    private int f19734k;

    /* renamed from: l */
    private int f19735l;

    /* renamed from: n */
    private String f19737n;

    /* renamed from: o */
    private MaterialButton f19738o;

    /* renamed from: q */
    private C5132d f19740q;

    /* renamed from: a */
    private final Set<View.OnClickListener> f19724a = new LinkedHashSet();

    /* renamed from: b */
    private final Set<View.OnClickListener> f19725b = new LinkedHashSet();

    /* renamed from: c */
    private final Set<DialogInterface.OnCancelListener> f19726c = new LinkedHashSet();

    /* renamed from: d */
    private final Set<DialogInterface.OnDismissListener> f19727d = new LinkedHashSet();

    /* renamed from: m */
    private int f19736m = 0;

    /* renamed from: p */
    private int f19739p = 0;

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$a */
    /* loaded from: classes.dex */
    class C5117a implements TimePickerView.AbstractC5125e {
        C5117a() {
        }

        @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5125e
        /* renamed from: a */
        public void mo9475a() {
            MaterialTimePicker.this.f19739p = 1;
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.m9495X(materialTimePicker.f19738o);
            MaterialTimePicker.this.f19732i.m9434h();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5118b implements View.OnClickListener {
        View$OnClickListenerC5118b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19724a) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5119c implements View.OnClickListener {
        View$OnClickListenerC5119c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19725b) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5120d implements View.OnClickListener {
        View$OnClickListenerC5120d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.f19739p = materialTimePicker.f19739p == 0 ? 1 : 0;
            MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
            materialTimePicker2.m9495X(materialTimePicker2.f19738o);
        }
    }

    /* renamed from: U */
    private Pair<Integer, Integer> m9498U(int i) {
        if (i != 0) {
            if (i == 1) {
                return new Pair<>(Integer.valueOf(this.f19735l), Integer.valueOf(C2581j.f11157o));
            }
            throw new IllegalArgumentException("no icon for mode: " + i);
        }
        return new Pair<>(Integer.valueOf(this.f19734k), Integer.valueOf(C2581j.f11160r));
    }

    /* renamed from: V */
    private AbstractC5135f m9497V(int i) {
        if (i == 0) {
            C5134e c5134e = this.f19731h;
            if (c5134e == null) {
                c5134e = new C5134e(this.f19728e, this.f19740q);
            }
            this.f19731h = c5134e;
            return c5134e;
        }
        if (this.f19732i == null) {
            LinearLayout linearLayout = (LinearLayout) this.f19730g.inflate();
            this.f19729f = linearLayout;
            this.f19732i = new C5137h(linearLayout, this.f19740q);
        }
        this.f19732i.m9438d();
        return this.f19732i;
    }

    /* renamed from: W */
    private void m9496W(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C5132d c5132d = (C5132d) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f19740q = c5132d;
        if (c5132d == null) {
            this.f19740q = new C5132d();
        }
        this.f19739p = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.f19736m = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f19737n = bundle.getString("TIME_PICKER_TITLE_TEXT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m9495X(MaterialButton materialButton) {
        AbstractC5135f abstractC5135f = this.f19733j;
        if (abstractC5135f != null) {
            abstractC5135f.hide();
        }
        AbstractC5135f m9497V = m9497V(this.f19739p);
        this.f19733j = m9497V;
        m9497V.show();
        this.f19733j.mo9440b();
        Pair<Integer, Integer> m9498U = m9498U(this.f19739p);
        materialButton.setIconResource(((Integer) m9498U.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) m9498U.second).intValue()));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        for (DialogInterface.OnCancelListener onCancelListener : this.f19726c) {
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
        m9496W(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        TypedValue m17657a = C2610b.m17657a(requireContext(), C2573b.f10903H);
        Dialog dialog = new Dialog(requireContext(), m17657a == null ? 0 : m17657a.data);
        Context context = dialog.getContext();
        int m17655c = C2610b.m17655c(context, C2573b.f10941s, MaterialTimePicker.class.getCanonicalName());
        int i = C2573b.f10902G;
        int i2 = C2582k.f11177I;
        C2630h c2630h = new C2630h(context, null, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2583l.f11437W4, i, i2);
        this.f19735l = obtainStyledAttributes.getResourceId(C2583l.f11447X4, 0);
        this.f19734k = obtainStyledAttributes.getResourceId(C2583l.f11457Y4, 0);
        obtainStyledAttributes.recycle();
        c2630h.m17603P(context);
        c2630h.m17592a0(ColorStateList.valueOf(m17655c));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(c2630h);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C2579h.f11132u, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(C2577f.f11044A);
        this.f19728e = timePickerView;
        timePickerView.m9484K(new C5117a());
        this.f19730g = (ViewStub) viewGroup2.findViewById(C2577f.f11101w);
        this.f19738o = (MaterialButton) viewGroup2.findViewById(C2577f.f11103y);
        TextView textView = (TextView) viewGroup2.findViewById(C2577f.f11084h);
        if (!TextUtils.isEmpty(this.f19737n)) {
            textView.setText(this.f19737n);
        }
        int i = this.f19736m;
        if (i != 0) {
            textView.setText(i);
        }
        m9495X(this.f19738o);
        ((Button) viewGroup2.findViewById(C2577f.f11104z)).setOnClickListener(new View$OnClickListenerC5118b());
        ((Button) viewGroup2.findViewById(C2577f.f11102x)).setOnClickListener(new View$OnClickListenerC5119c());
        this.f19738o.setOnClickListener(new View$OnClickListenerC5120d());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        for (DialogInterface.OnDismissListener onDismissListener : this.f19727d) {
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
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f19740q);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f19739p);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f19736m);
        bundle.putString("TIME_PICKER_TITLE_TEXT", this.f19737n);
    }
}
