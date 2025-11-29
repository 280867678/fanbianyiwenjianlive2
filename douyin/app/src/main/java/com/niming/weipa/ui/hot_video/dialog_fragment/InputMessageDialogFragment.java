package com.niming.weipa.ui.hot_video.dialog_fragment;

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
import androidx.fragment.app.g;
import androidx.fragment.app.m;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class InputMessageDialogFragment extends BaseDialogFragment {
    private EditText q0;
    private TextView r0;
    String s0;
    private Context t0 = null;
    Handler u0 = new Handler();
    private e v0;

    /* loaded from: classes2.dex */
    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            InputMessageDialogFragment.this.q();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMessageDialogFragment.this.q0.requestFocus();
            if (InputMessageDialogFragment.this.t0 != null) {
                ((InputMethodManager) InputMessageDialogFragment.this.t0.getSystemService("input_method")).showSoftInput(InputMessageDialogFragment.this.q0, 1);
            }
        }
    }

    public static InputMessageDialogFragment p() {
        Bundle bundle = new Bundle();
        InputMessageDialogFragment inputMessageDialogFragment = new InputMessageDialogFragment();
        inputMessageDialogFragment.setArguments(bundle);
        return inputMessageDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.v0 != null) {
            String obj = this.q0.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.v0.a(false, obj);
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_input_message;
    }

    public void o() {
        EditText editText = this.q0;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.t0 = context;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            q();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        e eVar = this.v0;
        if (eVar != null) {
            eVar.dismiss();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.q0.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.u0.postDelayed(new b(), 500L);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        getDialog().getWindow().setSoftInputMode(32);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b
    public int show(m mVar, String str) {
        e eVar = this.v0;
        if (eVar != null) {
            eVar.b();
        }
        return super.show(mVar, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = (EditText) view.findViewById(R.id.et_write_comment);
        this.r0 = (TextView) view.findViewById(R.id.btn_send);
        this.r0.setOnClickListener(this);
        this.q0.setOnEditorActionListener(new a());
        this.q0.setEnabled(true);
        this.r0.setEnabled(true);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.v4.app.BaseDialogFragment, androidx.fragment.app.b
    public void show(g gVar, String str) {
        e eVar = this.v0;
        if (eVar != null) {
            eVar.b();
        }
        super.show(gVar, str);
    }

    public void a(e eVar) {
        this.v0 = eVar;
    }
}
