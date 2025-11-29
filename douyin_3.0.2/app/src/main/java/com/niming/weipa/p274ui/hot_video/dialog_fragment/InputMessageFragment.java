package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.weipa.base.AbstractC4808a;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.b */
/* loaded from: classes2.dex */
public class InputMessageFragment extends AbstractC4808a implements View.OnClickListener {

    /* renamed from: j */
    String f27860j;

    /* renamed from: k */
    Handler f27861k = new Handler();

    /* renamed from: l */
    private EditText f27862l;

    /* renamed from: m */
    private TextView f27863m;

    /* renamed from: n */
    private OnSendMessageClickListener f27864n;

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_input_message;
    }

    /* renamed from: s */
    public static InputMessageFragment m7912s() {
        Bundle bundle = new Bundle();
        InputMessageFragment bVar = new InputMessageFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f27862l = (EditText) view.findViewById(R.id.et_write_comment);
        this.f27863m = (TextView) view.findViewById(R.id.btn_send);
        this.f27863m.setOnClickListener(this);
        this.f27862l.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.b.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                InputMessageFragment.this.m7910u();
                return true;
            }
        });
        this.f27862l.setEnabled(true);
        this.f27863m.setEnabled(true);
    }

    /* renamed from: t */
    public void m7911t() {
        EditText editText = this.f27862l;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f27861k.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.b.2
            @Override // java.lang.Runnable
            public void run() {
                InputMessageFragment.this.f27862l.requestFocus();
                ((InputMethodManager) InputMessageFragment.this.getContext().getSystemService("input_method")).showSoftInput(InputMessageFragment.this.f27862l, 1);
            }
        }, 500L);
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        OnSendMessageClickListener eVar = this.f27864n;
        if (eVar != null) {
            eVar.mo7904b();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f27862l.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            m7910u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m7910u() {
        if (this.f27864n != null) {
            String obj = this.f27862l.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.f27864n.mo7905a(false, obj);
            }
        }
    }

    /* renamed from: a */
    public void m7914a(OnSendMessageClickListener eVar) {
        this.f27864n = eVar;
    }
}
