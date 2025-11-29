package com.niming.weipa.ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: InputMessageFragment.java */
/* loaded from: classes2.dex */
public class b extends com.niming.weipa.base.a implements View.OnClickListener {
    private EditText B0;
    private TextView C0;
    String D0;
    Handler E0 = new Handler();
    private e F0;

    /* compiled from: InputMessageFragment.java */
    /* loaded from: classes2.dex */
    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            b.this.v();
            return true;
        }
    }

    /* compiled from: InputMessageFragment.java */
    /* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0317b implements Runnable {
        RunnableC0317b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.B0.requestFocus();
            ((InputMethodManager) b.this.getContext().getSystemService("input_method")).showSoftInput(b.this.B0, 1);
        }
    }

    public static b u() {
        Bundle bundle = new Bundle();
        b bVar = new b();
        bVar.setArguments(bundle);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (this.F0 != null) {
            String obj = this.B0.getText().toString();
            if (!TextUtils.isEmpty(obj)) {
                this.F0.a(false, obj);
            }
        }
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_input_message;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_send) {
            v();
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        e eVar = this.F0;
        if (eVar != null) {
            eVar.dismiss();
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.B0.getWindowToken(), 0);
        super.onDestroy();
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.E0.postDelayed(new RunnableC0317b(), 500L);
    }

    public void t() {
        EditText editText = this.B0;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        this.B0 = (EditText) view.findViewById(R.id.et_write_comment);
        this.C0 = (TextView) view.findViewById(R.id.btn_send);
        this.C0.setOnClickListener(this);
        this.B0.setOnEditorActionListener(new a());
        this.B0.setEnabled(true);
        this.C0.setEnabled(true);
    }

    public void a(e eVar) {
        this.F0 = eVar;
    }
}
