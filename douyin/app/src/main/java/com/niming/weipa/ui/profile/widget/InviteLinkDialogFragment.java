package com.niming.weipa.ui.profile.widget;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.weipa.e.c;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.ui.profile.adapter.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class InviteLinkDialogFragment extends BaseDialogFragment {
    Unbinder q0;
    private f r0;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    private boolean s0 = true;
    private boolean t0 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getData(), UserInfo2.ServiceLinkBean.class);
                if (a2 == null || a2.size() == 0) {
                    InviteLinkDialogFragment.this.dismissAllowingStateLoss();
                    ToastUtils.d("暂无交流群呢");
                    return;
                }
                InviteLinkDialogFragment.this.r0.replaceAll(a2);
                return;
            }
            InviteLinkDialogFragment.this.dismissAllowingStateLoss();
            ToastUtils.d("暂无交流群呢");
        }
    }

    private void o() {
        c.b().j(new a());
    }

    private void p() {
        this.r0 = new f(getContext());
        this.recyclerView.setAdapter(this.r0);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    public static InviteLinkDialogFragment q() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        InviteLinkDialogFragment inviteLinkDialogFragment = new InviteLinkDialogFragment();
        inviteLinkDialogFragment.setArguments(bundle);
        return inviteLinkDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), InviteLinkDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_invite_link;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.s0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.t0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
        p();
        o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.s0 = bundle.getBoolean("isCancelAble");
        this.t0 = bundle.getBoolean("isCancelAbleOutSide");
    }
}
