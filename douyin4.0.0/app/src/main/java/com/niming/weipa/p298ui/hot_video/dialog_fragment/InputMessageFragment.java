package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.niming.weipa.base.AbstractC5212a;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.b */
/* loaded from: classes2.dex */
public class InputMessageFragment extends AbstractC5212a implements View.OnClickListener {

    /* renamed from: j */
    String f30795j;

    /* renamed from: k */
    Handler f30796k = new Handler();

    /* renamed from: l */
    private EditText f30797l;

    /* renamed from: m */
    private TextView f30798m;

    /* renamed from: n */
    private OnSendMessageClickListener f30799n;

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_input_message;
    }

    /* renamed from: r */
    public static InputMessageFragment m9004r() {
        Bundle bundle = new Bundle();
        InputMessageFragment bVar = new InputMessageFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        this.f30797l = (EditText) view.findViewById(R.id.et_write_comment);
        this.f30798m = (TextView) view.findViewById(R.id.btn_send);
        this.f30798m.setOnClickListener(this);
        this.f30797l.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.b.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                InputMessageFragment.this.m9002t();
                return true;
            }
        });
        this.f30797l.setEnabled(true);
        this.f30798m.setEnabled(true);
    }

    /* renamed from: s */
    public void m9003s() {
        EditText editText = this.f30797l;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f30796k.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.b.2
            @Override // java.lang.Runnable
            public void run() {
                InputMessageFragment.this.f30797l.requestFocus();
                ((InputMethodManager) InputMessageFragment.this.getContext().getSystemService("input_method")).showSoftInput(InputMessageFragment.this.f30797l, 1);
            }
        }, 500L);
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        OnSendMessageClickListener eVar = this.f30799n;
        if (eVar != null) {
            eVar.mo8998b();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f30797l.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            m9002t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m9002t() {
        if (this.f30799n != null) {
            String obj = this.f30797l.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.f30799n.mo8999a(false, obj);
            }
        }
    }

    /* renamed from: a */
    public void m9006a(OnSendMessageClickListener eVar) {
        this.f30799n = eVar;
    }
}
