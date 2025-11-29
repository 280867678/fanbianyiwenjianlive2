package com.huantansheng.easyphotos.models.sticker.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.DialogFragment;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;

/* loaded from: classes.dex */
public class EditFragment extends DialogFragment implements View.OnClickListener {

    /* renamed from: a */
    private TextView f20155a;

    /* renamed from: b */
    private EditText f20156b;

    /* renamed from: c */
    private SeekBar f20157c;

    /* renamed from: d */
    private TextSticker f20158d = null;

    /* renamed from: e */
    private InputMethodManager f20159e;

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.EditFragment$a */
    /* loaded from: classes.dex */
    class C5222a implements SeekBar.OnSeekBarChangeListener {
        C5222a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                EditFragment.this.m9034S(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.EditFragment$b */
    /* loaded from: classes.dex */
    class C5223b implements TextWatcher {
        C5223b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditFragment.this.f20155a.setText(editable.toString());
            if (EditFragment.this.f20158d != null) {
                EditFragment.this.f20158d.m9026F(editable.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: Q */
    private void m9035Q(View view, int... iArr) {
        for (int i : iArr) {
            view.findViewById(i).setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m9034S(int i) {
        this.f20155a.setAlpha(i / 225.0f);
        this.f20158d.setTextAlpha(i);
    }

    /* renamed from: T */
    private void m9033T(int i) {
        this.f20155a.setTextColor(i);
        this.f20158d.setTextColor(i);
    }

    /* renamed from: U */
    public static EditFragment m9032U(AbstractC0557j abstractC0557j, TextSticker textSticker) {
        EditFragment editFragment = new EditFragment();
        editFragment.f20158d = textSticker;
        editFragment.show(abstractC0557j, "edit");
        return editFragment;
    }

    /* renamed from: P */
    public void m9036P() {
        String text = this.f20158d.getText();
        this.f20155a.setText(text);
        this.f20156b.setText(text);
        this.f20156b.setSelection(text.length());
        int textAlpha = this.f20158d.getTextAlpha();
        this.f20157c.setProgress(textAlpha);
        this.f20155a.setTextColor(this.f20158d.getTextColor());
        this.f20155a.setAlpha(textAlpha / 255.0f);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.f20159e = inputMethodManager;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f20156b, 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window = getDialog().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags |= 1024;
            window.setAttributes(attributes);
            window.requestFeature(1);
        }
        super.onActivityCreated(bundle);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setSoftInputMode(16);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        int i;
        int id = view.getId();
        if (C3132f.f12910C == id) {
            context = getContext();
            i = C3129c.f12897m;
        } else if (C3132f.f12978w == id) {
            context = getContext();
            i = C3129c.f12895k;
        } else if (C3132f.f12917J == id) {
            context = getContext();
            i = C3129c.f12899o;
        } else if (C3132f.f12972t == id) {
            context = getContext();
            i = C3129c.f12894j;
        } else if (C3132f.f12964p == id) {
            context = getContext();
            i = C3129c.f12892h;
        } else if (C3132f.f12958m == id) {
            context = getContext();
            i = C3129c.f12891g;
        } else if (C3132f.f12909B == id) {
            context = getContext();
            i = C3129c.f12896l;
        } else if (C3132f.f12956l == id) {
            context = getContext();
            i = C3129c.f12890f;
        } else if (C3132f.f12970s == id) {
            context = getContext();
            i = C3129c.f12893i;
        } else if (C3132f.f12916I != id) {
            if (C3132f.f12953j0 == id) {
                dismiss();
                return;
            } else if (C3132f.f12960n != id) {
                return;
            } else {
                this.f20156b.setText((CharSequence) null);
                return;
            }
        } else {
            context = getContext();
            i = C3129c.f12898n;
        }
        m9033T(C0464b.m25682b(context, i));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = LayoutInflater.from(getActivity()).inflate(C3134h.f12989f, viewGroup);
        this.f20155a = (TextView) inflate.findViewById(C3132f.f12967q0);
        this.f20156b = (EditText) inflate.findViewById(C3132f.f12938c);
        this.f20157c = (SeekBar) inflate.findViewById(C3132f.f12923P);
        m9035Q(inflate, C3132f.f12910C, C3132f.f12978w, C3132f.f12917J, C3132f.f12972t, C3132f.f12964p, C3132f.f12958m, C3132f.f12909B, C3132f.f12956l, C3132f.f12970s, C3132f.f12916I, C3132f.f12953j0, C3132f.f12960n);
        this.f20157c.setOnSeekBarChangeListener(new C5222a());
        this.f20156b.addTextChangedListener(new C5223b());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m9036P();
    }
}
