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
import androidx.core.content.C0453b;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.DialogFragment;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;

/* loaded from: classes.dex */
public class EditFragment extends DialogFragment implements View.OnClickListener {

    /* renamed from: a */
    private TextView f19969a;

    /* renamed from: b */
    private EditText f19970b;

    /* renamed from: c */
    private SeekBar f19971c;

    /* renamed from: d */
    private TextSticker f19972d = null;

    /* renamed from: e */
    private InputMethodManager f19973e;

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.EditFragment$a */
    /* loaded from: classes.dex */
    class C5124a implements SeekBar.OnSeekBarChangeListener {
        C5124a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                EditFragment.this.m23091N(i);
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
    class C5125b implements TextWatcher {
        C5125b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditFragment.this.f19969a.setText(editable.toString());
            if (EditFragment.this.f19972d != null) {
                EditFragment.this.f19972d.mo18666F(editable.toString());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: M */
    private void m23090M(View view, int... iArr) {
        for (int i : iArr) {
            view.findViewById(i).setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m23091N(int i) {
        this.f19969a.setAlpha(i / 225.0f);
        this.f19972d.setTextAlpha(i);
    }

    /* renamed from: O */
    private void m23092O(int i) {
        this.f19969a.setTextColor(i);
        this.f19972d.setTextColor(i);
    }

    /* renamed from: P */
    public static EditFragment m23093P(AbstractC0546j abstractC0546j, TextSticker textSticker) {
        EditFragment editFragment = new EditFragment();
        editFragment.f19972d = textSticker;
        editFragment.show(abstractC0546j, "edit");
        return editFragment;
    }

    /* renamed from: L */
    public void mo18657L() {
        String text = this.f19972d.getText();
        this.f19969a.setText(text);
        this.f19970b.setText(text);
        this.f19970b.setSelection(text.length());
        int textAlpha = this.f19972d.getTextAlpha();
        this.f19971c.setProgress(textAlpha);
        this.f19969a.setTextColor(this.f19972d.getTextColor());
        this.f19969a.setAlpha(textAlpha / 255.0f);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.f19973e = inputMethodManager;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f19970b, 0);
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
        if (C3090f.f12876C == id) {
            context = getContext();
            i = C3087c.f12863m;
        } else if (C3090f.f12944w == id) {
            context = getContext();
            i = C3087c.f12861k;
        } else if (C3090f.f12883J == id) {
            context = getContext();
            i = C3087c.f12865o;
        } else if (C3090f.f12938t == id) {
            context = getContext();
            i = C3087c.f12860j;
        } else if (C3090f.f12930p == id) {
            context = getContext();
            i = C3087c.f12858h;
        } else if (C3090f.f12924m == id) {
            context = getContext();
            i = C3087c.f12857g;
        } else if (C3090f.f12875B == id) {
            context = getContext();
            i = C3087c.f12862l;
        } else if (C3090f.f12922l == id) {
            context = getContext();
            i = C3087c.f12856f;
        } else if (C3090f.f12936s == id) {
            context = getContext();
            i = C3087c.f12859i;
        } else if (C3090f.f12882I != id) {
            if (C3090f.f12919j0 == id) {
                dismiss();
                return;
            } else if (C3090f.f12926n != id) {
                return;
            } else {
                this.f19970b.setText((CharSequence) null);
                return;
            }
        } else {
            context = getContext();
            i = C3087c.f12864n;
        }
        m23092O(C0453b.m2466b(context, i));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = LayoutInflater.from(getActivity()).inflate(C3092h.f12955f, viewGroup);
        this.f19969a = (TextView) inflate.findViewById(C3090f.f12933q0);
        this.f19970b = (EditText) inflate.findViewById(C3090f.f12904c);
        this.f19971c = (SeekBar) inflate.findViewById(C3090f.f12889P);
        m23090M(inflate, C3090f.f12876C, C3090f.f12944w, C3090f.f12883J, C3090f.f12938t, C3090f.f12930p, C3090f.f12924m, C3090f.f12875B, C3090f.f12922l, C3090f.f12936s, C3090f.f12882I, C3090f.f12919j0, C3090f.f12926n);
        this.f19971c.setOnSeekBarChangeListener(new C5124a());
        this.f19970b.addTextChangedListener(new C5125b());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        mo18657L();
    }
}
