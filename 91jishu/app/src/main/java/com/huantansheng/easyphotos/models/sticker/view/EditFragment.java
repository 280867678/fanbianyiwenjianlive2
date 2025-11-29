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
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;

/* loaded from: classes.dex */
public class EditFragment extends DialogFragment implements View.OnClickListener {

    /* renamed from: a */
    private TextView f19982a;

    /* renamed from: b */
    private EditText f19983b;

    /* renamed from: c */
    private SeekBar f19984c;

    /* renamed from: d */
    private TextSticker f19985d = null;

    /* renamed from: e */
    private InputMethodManager f19986e;

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.EditFragment$a */
    /* loaded from: classes.dex */
    class C5149a implements SeekBar.OnSeekBarChangeListener {
        C5149a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                EditFragment.this.m8124N(i);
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
    class C5150b implements TextWatcher {
        C5150b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditFragment.this.f19982a.setText(editable.toString());
            if (EditFragment.this.f19985d != null) {
                EditFragment.this.f19985d.m8116F(editable.toString());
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
    private void m8125M(View view, int... iArr) {
        for (int i : iArr) {
            view.findViewById(i).setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m8124N(int i) {
        this.f19982a.setAlpha(i / 225.0f);
        this.f19985d.setTextAlpha(i);
    }

    /* renamed from: O */
    private void m8123O(int i) {
        this.f19982a.setTextColor(i);
        this.f19985d.setTextColor(i);
    }

    /* renamed from: P */
    public static EditFragment m8122P(AbstractC0557j abstractC0557j, TextSticker textSticker) {
        EditFragment editFragment = new EditFragment();
        editFragment.f19985d = textSticker;
        editFragment.show(abstractC0557j, "edit");
        return editFragment;
    }

    /* renamed from: L */
    public void m8126L() {
        String text = this.f19985d.getText();
        this.f19982a.setText(text);
        this.f19983b.setText(text);
        this.f19983b.setSelection(text.length());
        int textAlpha = this.f19985d.getTextAlpha();
        this.f19984c.setProgress(textAlpha);
        this.f19982a.setTextColor(this.f19985d.getTextColor());
        this.f19982a.setAlpha(textAlpha / 255.0f);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.f19986e = inputMethodManager;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f19983b, 0);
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
        if (C3108f.f12882C == id) {
            context = getContext();
            i = C3105c.f12869m;
        } else if (C3108f.f12950w == id) {
            context = getContext();
            i = C3105c.f12867k;
        } else if (C3108f.f12889J == id) {
            context = getContext();
            i = C3105c.f12871o;
        } else if (C3108f.f12944t == id) {
            context = getContext();
            i = C3105c.f12866j;
        } else if (C3108f.f12936p == id) {
            context = getContext();
            i = C3105c.f12864h;
        } else if (C3108f.f12930m == id) {
            context = getContext();
            i = C3105c.f12863g;
        } else if (C3108f.f12881B == id) {
            context = getContext();
            i = C3105c.f12868l;
        } else if (C3108f.f12928l == id) {
            context = getContext();
            i = C3105c.f12862f;
        } else if (C3108f.f12942s == id) {
            context = getContext();
            i = C3105c.f12865i;
        } else if (C3108f.f12888I != id) {
            if (C3108f.f12925j0 == id) {
                dismiss();
                return;
            } else if (C3108f.f12932n != id) {
                return;
            } else {
                this.f19983b.setText((CharSequence) null);
                return;
            }
        } else {
            context = getContext();
            i = C3105c.f12870n;
        }
        m8123O(C0464b.m24647b(context, i));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = LayoutInflater.from(getActivity()).inflate(C3110h.f12961f, viewGroup);
        this.f19982a = (TextView) inflate.findViewById(C3108f.f12939q0);
        this.f19983b = (EditText) inflate.findViewById(C3108f.f12910c);
        this.f19984c = (SeekBar) inflate.findViewById(C3108f.f12895P);
        m8125M(inflate, C3108f.f12882C, C3108f.f12950w, C3108f.f12889J, C3108f.f12944t, C3108f.f12936p, C3108f.f12930m, C3108f.f12881B, C3108f.f12928l, C3108f.f12942s, C3108f.f12888I, C3108f.f12925j0, C3108f.f12932n);
        this.f19984c.setOnSeekBarChangeListener(new C5149a());
        this.f19983b.addTextChangedListener(new C5150b());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m8126L();
    }
}
