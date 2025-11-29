package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment */
/* loaded from: classes2.dex */
public class InputMessageDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    String f27851b;

    /* renamed from: d */
    private EditText f27853d;

    /* renamed from: e */
    private TextView f27854e;

    /* renamed from: g */
    private OnSendMessageClickListener f27856g;

    /* renamed from: f */
    private Context f27855f = null;

    /* renamed from: c */
    Handler f27852c = new Handler();

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_input_message;
    }

    /* renamed from: i */
    public static InputMessageDialogFragment m7921i() {
        Bundle bundle = new Bundle();
        InputMessageDialogFragment inputMessageDialogFragment = new InputMessageDialogFragment();
        inputMessageDialogFragment.setArguments(bundle);
        return inputMessageDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f27855f = context;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        getDialog().getWindow().setSoftInputMode(32);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27853d = (EditText) view.findViewById(R.id.et_write_comment);
        this.f27854e = (TextView) view.findViewById(R.id.btn_send);
        this.f27854e.setOnClickListener(this);
        this.f27853d.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                InputMessageDialogFragment.this.m7919k();
                return true;
            }
        });
        this.f27853d.setEnabled(true);
        this.f27854e.setEnabled(true);
    }

    /* renamed from: j */
    public void m7920j() {
        EditText editText = this.f27853d;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f27852c.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment.2
            @Override // java.lang.Runnable
            public void run() {
                InputMessageDialogFragment.this.f27853d.requestFocus();
                if (InputMessageDialogFragment.this.f27855f != null) {
                    ((InputMethodManager) InputMessageDialogFragment.this.f27855f.getSystemService("input_method")).showSoftInput(InputMessageDialogFragment.this.f27853d, 1);
                }
            }
        }, 500L);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        OnSendMessageClickListener eVar = this.f27856g;
        if (eVar != null) {
            eVar.mo7904b();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f27853d.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            m7919k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m7919k() {
        if (this.f27856g != null) {
            String obj = this.f27853d.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.f27856g.mo7905a(false, obj);
            }
        }
    }

    /* renamed from: a */
    public void m7924a(OnSendMessageClickListener eVar) {
        this.f27856g = eVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        OnSendMessageClickListener eVar = this.f27856g;
        if (eVar != null) {
            eVar.mo7906a();
        }
        return super.show(mVar, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        OnSendMessageClickListener eVar = this.f27856g;
        if (eVar != null) {
            eVar.mo7906a();
        }
        super.show(gVar, str);
    }
}
