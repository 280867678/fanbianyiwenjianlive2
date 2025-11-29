package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment2 */
/* loaded from: classes2.dex */
public class InputMessageDialogFragment2 extends BaseDialogFragment {

    /* renamed from: b */
    OnSendMessageClickListener f27859b;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_input_message_2;
    }

    /* renamed from: i */
    public static InputMessageDialogFragment2 m7917i() {
        Bundle bundle = new Bundle();
        InputMessageDialogFragment2 inputMessageDialogFragment2 = new InputMessageDialogFragment2();
        inputMessageDialogFragment2.setArguments(bundle);
        return inputMessageDialogFragment2;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        getDialog().getWindow().setSoftInputMode(32);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        InputMessageFragment s = InputMessageFragment.m7912s();
        getChildFragmentManager().mo33999a().m33850a(R.id.fl_content, s, s.getClass().getSimpleName()).mo33825h();
    }

    /* renamed from: a */
    public void m7918a(OnSendMessageClickListener eVar) {
        this.f27859b = eVar;
    }
}
