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
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2586b;
import p063c.p118i.p119a.p166b.p180y.C2606h;

/* loaded from: classes.dex */
public final class MaterialTimePicker extends DialogFragment {

    /* renamed from: e */
    private TimePickerView f19555e;

    /* renamed from: f */
    private LinearLayout f19556f;

    /* renamed from: g */
    private ViewStub f19557g;

    /* renamed from: h */
    private C5061e f19558h;

    /* renamed from: i */
    private C5064h f19559i;

    /* renamed from: j */
    private AbstractC5062f f19560j;

    /* renamed from: k */
    private int f19561k;

    /* renamed from: l */
    private int f19562l;

    /* renamed from: n */
    private String f19564n;

    /* renamed from: o */
    private MaterialButton f19565o;

    /* renamed from: q */
    private C5059d f19567q;

    /* renamed from: a */
    private final Set<View.OnClickListener> f19551a = new LinkedHashSet();

    /* renamed from: b */
    private final Set<View.OnClickListener> f19552b = new LinkedHashSet();

    /* renamed from: c */
    private final Set<DialogInterface.OnCancelListener> f19553c = new LinkedHashSet();

    /* renamed from: d */
    private final Set<DialogInterface.OnDismissListener> f19554d = new LinkedHashSet();

    /* renamed from: m */
    private int f19563m = 0;

    /* renamed from: p */
    private int f19566p = 0;

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$a */
    /* loaded from: classes.dex */
    class C5044a implements TimePickerView.AbstractC5052e {
        C5044a() {
        }

        @Override // com.google.android.material.timepicker.TimePickerView.AbstractC5052e
        /* renamed from: a */
        public void mo8565a() {
            MaterialTimePicker.this.f19566p = 1;
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.m8585S(materialTimePicker.f19565o);
            MaterialTimePicker.this.f19559i.m8524h();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5045b implements View.OnClickListener {
        View$OnClickListenerC5045b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19551a) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5046c implements View.OnClickListener {
        View$OnClickListenerC5046c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (View.OnClickListener onClickListener : MaterialTimePicker.this.f19552b) {
                onClickListener.onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    /* renamed from: com.google.android.material.timepicker.MaterialTimePicker$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5047d implements View.OnClickListener {
        View$OnClickListenerC5047d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.f19566p = materialTimePicker.f19566p == 0 ? 1 : 0;
            MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
            materialTimePicker2.m8585S(materialTimePicker2.f19565o);
        }
    }

    /* renamed from: P */
    private Pair<Integer, Integer> m8588P(int i) {
        if (i != 0) {
            if (i == 1) {
                return new Pair<>(Integer.valueOf(this.f19562l), Integer.valueOf(C2557j.f11129o));
            }
            throw new IllegalArgumentException("no icon for mode: " + i);
        }
        return new Pair<>(Integer.valueOf(this.f19561k), Integer.valueOf(C2557j.f11132r));
    }

    /* renamed from: Q */
    private AbstractC5062f m8587Q(int i) {
        if (i == 0) {
            C5061e c5061e = this.f19558h;
            if (c5061e == null) {
                c5061e = new C5061e(this.f19555e, this.f19567q);
            }
            this.f19558h = c5061e;
            return c5061e;
        }
        if (this.f19559i == null) {
            LinearLayout linearLayout = (LinearLayout) this.f19557g.inflate();
            this.f19556f = linearLayout;
            this.f19559i = new C5064h(linearLayout, this.f19567q);
        }
        this.f19559i.m8528d();
        return this.f19559i;
    }

    /* renamed from: R */
    private void m8586R(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C5059d c5059d = (C5059d) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f19567q = c5059d;
        if (c5059d == null) {
            this.f19567q = new C5059d();
        }
        this.f19566p = bundle.getInt("TIME_PICKER_INPUT_MODE", 0);
        this.f19563m = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f19564n = bundle.getString("TIME_PICKER_TITLE_TEXT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m8585S(MaterialButton materialButton) {
        AbstractC5062f abstractC5062f = this.f19560j;
        if (abstractC5062f != null) {
            abstractC5062f.hide();
        }
        AbstractC5062f m8587Q = m8587Q(this.f19566p);
        this.f19560j = m8587Q;
        m8587Q.show();
        this.f19560j.mo8530b();
        Pair<Integer, Integer> m8588P = m8588P(this.f19566p);
        materialButton.setIconResource(((Integer) m8588P.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) m8588P.second).intValue()));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        for (DialogInterface.OnCancelListener onCancelListener : this.f19553c) {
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
        m8586R(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        TypedValue m16650a = C2586b.m16650a(requireContext(), C2549b.f10875H);
        Dialog dialog = new Dialog(requireContext(), m16650a == null ? 0 : m16650a.data);
        Context context = dialog.getContext();
        int m16648c = C2586b.m16648c(context, C2549b.f10913s, MaterialTimePicker.class.getCanonicalName());
        int i = C2549b.f10874G;
        int i2 = C2558k.f11149I;
        C2606h c2606h = new C2606h(context, null, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, C2559l.f11409W4, i, i2);
        this.f19562l = obtainStyledAttributes.getResourceId(C2559l.f11419X4, 0);
        this.f19561k = obtainStyledAttributes.getResourceId(C2559l.f11429Y4, 0);
        obtainStyledAttributes.recycle();
        c2606h.m16596P(context);
        c2606h.m16585a0(ColorStateList.valueOf(m16648c));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(c2606h);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C2555h.f11104u, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(C2553f.f11016A);
        this.f19555e = timePickerView;
        timePickerView.m8574K(new C5044a());
        this.f19557g = (ViewStub) viewGroup2.findViewById(C2553f.f11073w);
        this.f19565o = (MaterialButton) viewGroup2.findViewById(C2553f.f11075y);
        TextView textView = (TextView) viewGroup2.findViewById(C2553f.f11056h);
        if (!TextUtils.isEmpty(this.f19564n)) {
            textView.setText(this.f19564n);
        }
        int i = this.f19563m;
        if (i != 0) {
            textView.setText(i);
        }
        m8585S(this.f19565o);
        ((Button) viewGroup2.findViewById(C2553f.f11076z)).setOnClickListener(new View$OnClickListenerC5045b());
        ((Button) viewGroup2.findViewById(C2553f.f11074x)).setOnClickListener(new View$OnClickListenerC5046c());
        this.f19565o.setOnClickListener(new View$OnClickListenerC5047d());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        for (DialogInterface.OnDismissListener onDismissListener : this.f19554d) {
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
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f19567q);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f19566p);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f19563m);
        bundle.putString("TIME_PICKER_TITLE_TEXT", this.f19564n);
    }
}
