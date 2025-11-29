package com.one.cucumber.p292ui.mine;

import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.FragmentManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.utils.ViewTreeObserver$OnGlobalLayoutListenerC10622af;

/* renamed from: com.one.cucumber.ui.mine.FilmTypeFragment */
/* loaded from: classes4.dex */
public class FilmTypeFragment extends DialogFragment implements DialogInterface.OnShowListener, View.OnClickListener, ViewTreeObserver$OnGlobalLayoutListenerC10622af.AbstractC10623a {

    /* renamed from: a */
    private EditText f33161a;

    /* renamed from: b */
    private TextView f33162b;

    /* renamed from: c */
    private TextView f33163c;

    /* renamed from: d */
    private ViewTreeObserver$OnGlobalLayoutListenerC10622af f33164d;

    /* renamed from: e */
    private AbstractC9888a f33165e;

    /* renamed from: f */
    private String f33166f = "";

    /* renamed from: com.one.cucumber.ui.mine.FilmTypeFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9888a {
        /* renamed from: a */
        void mo38538a(String str);
    }

    /* renamed from: a */
    public static FilmTypeFragment m38909a() {
        return new FilmTypeFragment();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C8607R.style.MyDialog);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View inflate = layoutInflater.inflate(C8607R.C8611layout.fragment_film_type, (ViewGroup) null);
        m38902b(inflate);
        m38906a(inflate);
        return inflate;
    }

    @Override // android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().setCancelable(true);
        getDialog().setCanceledOnTouchOutside(true);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f33164d.m36668a();
    }

    @Override // android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        m38908a(1.0f);
    }

    /* renamed from: b */
    private void m38902b(View view) {
        this.f33164d = new ViewTreeObserver$OnGlobalLayoutListenerC10622af(getActivity());
        this.f33161a = (EditText) view.findViewById(C8607R.C8610id.et_type);
        this.f33162b = (TextView) view.findViewById(C8607R.C8610id.tv_textsize);
        this.f33163c = (TextView) view.findViewById(C8607R.C8610id.tv_complete);
        String str = TextUtils.isEmpty(this.f33166f) ? "" : this.f33166f;
        this.f33161a.setText(str);
        this.f33161a.setSelection(str.length());
        this.f33161a.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.mine.FilmTypeFragment.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextView textView = FilmTypeFragment.this.f33162b;
                textView.setText(charSequence.length() + "/100");
            }
        });
        getDialog().setOnShowListener(this);
        this.f33164d.m36666a(this);
        this.f33163c.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m38906a(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setFillEnabled(true);
        view.startAnimation(translateAnimation);
    }

    /* renamed from: a */
    public void m38905a(EditText editText) {
        if (editText != null) {
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            editText.requestFocus();
            if (getContext() != null) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
            }
        }
    }

    /* renamed from: a */
    private void m38908a(float f) {
        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
        attributes.alpha = f;
        getActivity().getWindow().setAttributes(attributes);
    }

    @Override // com.one.cucumber.utils.ViewTreeObserver$OnGlobalLayoutListenerC10622af.AbstractC10623a
    /* renamed from: a */
    public void mo36664a(boolean z, int i) {
        if (!z) {
            dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        m38908a(0.618f);
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.mine.FilmTypeFragment.2
            @Override // java.lang.Runnable
            public void run() {
                FilmTypeFragment filmTypeFragment = FilmTypeFragment.this;
                filmTypeFragment.m38905a(filmTypeFragment.f33161a);
            }
        }, 700L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.tv_complete) {
            AbstractC9888a aVar = this.f33165e;
            if (aVar != null) {
                aVar.mo38538a(this.f33161a.getText().toString());
            }
            dismiss();
        }
    }

    /* renamed from: a */
    public void m38904a(AbstractC9888a aVar) {
        this.f33165e = aVar;
    }

    /* renamed from: a */
    public void m38907a(FragmentManager fragmentManager, String str, String str2) {
        this.f33166f = str2;
        super.show(fragmentManager, str);
    }
}
