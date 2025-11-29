package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.InputMessageDialogFragment2 */
/* loaded from: classes2.dex */
public class InputMessageDialogFragment2 extends BaseDialogFragment {

    /* renamed from: a */
    OnSendMessageClickListener f30794a;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_input_message_2;
    }

    /* renamed from: e */
    public static InputMessageDialogFragment2 m9009e() {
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
    protected void mo6183a(View view) {
        InputMessageFragment r = InputMessageFragment.m9004r();
        getChildFragmentManager().mo37677a().m37528a(R.id.fl_content, r, r.getClass().getSimpleName()).mo37503h();
    }

    /* renamed from: a */
    public void m9010a(OnSendMessageClickListener eVar) {
        this.f30794a = eVar;
    }
}
