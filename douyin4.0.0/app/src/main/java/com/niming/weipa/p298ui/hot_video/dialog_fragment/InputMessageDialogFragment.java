package com.niming.weipa.p298ui.hot_video.dialog_fragment;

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
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment */
/* loaded from: classes2.dex */
public class InputMessageDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    String f30786a;

    /* renamed from: d */
    private EditText f30788d;

    /* renamed from: e */
    private TextView f30789e;

    /* renamed from: g */
    private OnSendMessageClickListener f30791g;

    /* renamed from: f */
    private Context f30790f = null;

    /* renamed from: b */
    Handler f30787b = new Handler();

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_input_message;
    }

    /* renamed from: e */
    public static InputMessageDialogFragment m9013e() {
        Bundle bundle = new Bundle();
        InputMessageDialogFragment inputMessageDialogFragment = new InputMessageDialogFragment();
        inputMessageDialogFragment.setArguments(bundle);
        return inputMessageDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f30790f = context;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        getDialog().getWindow().setSoftInputMode(32);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f30788d = (EditText) view.findViewById(R.id.et_write_comment);
        this.f30789e = (TextView) view.findViewById(R.id.btn_send);
        this.f30789e.setOnClickListener(this);
        this.f30788d.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                InputMessageDialogFragment.this.m9011h();
                return true;
            }
        });
        this.f30788d.setEnabled(true);
        this.f30789e.setEnabled(true);
    }

    /* renamed from: g */
    public void m9012g() {
        EditText editText = this.f30788d;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f30787b.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment.2
            @Override // java.lang.Runnable
            public void run() {
                InputMessageDialogFragment.this.f30788d.requestFocus();
                if (InputMessageDialogFragment.this.f30790f != null) {
                    ((InputMethodManager) InputMessageDialogFragment.this.f30790f.getSystemService("input_method")).showSoftInput(InputMessageDialogFragment.this.f30788d, 1);
                }
            }
        }, 500L);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        OnSendMessageClickListener eVar = this.f30791g;
        if (eVar != null) {
            eVar.mo8998b();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f30788d.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            m9011h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m9011h() {
        if (this.f30791g != null) {
            String obj = this.f30788d.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.f30791g.mo8999a(false, obj);
            }
        }
    }

    /* renamed from: a */
    public void m9016a(OnSendMessageClickListener eVar) {
        this.f30791g = eVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        OnSendMessageClickListener eVar = this.f30791g;
        if (eVar != null) {
            eVar.mo9000a();
        }
        return super.show(mVar, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        OnSendMessageClickListener eVar = this.f30791g;
        if (eVar != null) {
            eVar.mo9000a();
        }
        super.show(gVar, str);
    }
}
