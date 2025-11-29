package d.e.d.f1;

import a.b.a.h0;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.k;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.shoujiduoduo.dj.R;

/* compiled from: EqualizerNameDialog.java */
/* loaded from: classes.dex */
public class d extends k implements DialogInterface.OnKeyListener {
    protected TextView s0;
    protected TextView t0;
    protected EditText u0;
    protected e v0;

    /* compiled from: EqualizerNameDialog.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.D0();
        }
    }

    /* compiled from: EqualizerNameDialog.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.D0();
        }
    }

    /* compiled from: EqualizerNameDialog.java */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            e eVar = dVar.v0;
            if (eVar != null) {
                eVar.a(dVar.u0.getText().toString());
            }
        }
    }

    /* compiled from: EqualizerNameDialog.java */
    /* renamed from: d.e.d.f1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0229d implements TextWatcher {
        C0229d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().trim().length() > 0) {
                d dVar = d.this;
                dVar.t0.setTextColor(dVar.x().getColor(R.color.edit_dialog_ok));
                d.this.t0.setClickable(true);
                return;
            }
            d dVar2 = d.this;
            dVar2.t0.setTextColor(dVar2.x().getColor(R.color.lrc_normal_text_color));
            d.this.t0.setClickable(false);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: EqualizerNameDialog.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(String str);
    }

    protected void D0() {
        E0();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public void E0() {
        InputMethodManager inputMethodManager = (InputMethodManager) App.d().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
        x0();
    }

    public void a(e eVar) {
        this.v0 = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public void f0() {
        d.super.f0();
        InputMethodManager inputMethodManager = (InputMethodManager) App.d().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    public void g0() {
        d.super.g0();
        z0().setOnKeyListener(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (i2 != 0) {
            return false;
        }
        E0();
        return true;
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        d.super.c(bundle);
        return layoutInflater.inflate(R.layout.edit_dialog_layout, viewGroup, false);
    }

    public void a(View view, @h0 Bundle bundle) {
        d.super.a(view, bundle);
        view.setOnClickListener(new a());
        this.s0 = (TextView) view.findViewById(R.id.editDialog_cancel_tv);
        this.s0.setOnClickListener(new b());
        this.t0 = (TextView) view.findViewById(R.id.editDialog_ok_tv);
        this.t0.setOnClickListener(new c());
        this.t0.setClickable(false);
        this.u0 = (EditText) view.findViewById(R.id.editDialog_name);
        this.u0.addTextChangedListener(new C0229d());
    }
}
