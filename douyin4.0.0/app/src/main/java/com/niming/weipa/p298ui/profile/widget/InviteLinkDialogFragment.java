package com.niming.weipa.p298ui.profile.widget;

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
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.adapter.InviteLinkDialogAdapter;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment */
/* loaded from: classes2.dex */
public class InviteLinkDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    Unbinder f31550a;

    /* renamed from: b */
    private InviteLinkDialogAdapter f31551b;

    /* renamed from: d */
    private boolean f31552d = true;

    /* renamed from: e */
    private boolean f31553e = true;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_invite_link;
    }

    /* renamed from: e */
    public static InviteLinkDialogFragment m7963e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        InviteLinkDialogFragment inviteLinkDialogFragment = new InviteLinkDialogFragment();
        inviteLinkDialogFragment.setArguments(bundle);
        return inviteLinkDialogFragment;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f31550a = ButterKnife.m34323a(this, view);
        m7962g();
        m7961h();
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f31550a.unbind();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f31552d = bundle.getBoolean("isCancelAble");
        this.f31553e = bundle.getBoolean("isCancelAbleOutSide");
    }

    /* renamed from: g */
    private void m7962g() {
        this.f31551b = new InviteLinkDialogAdapter(getContext());
        this.recyclerView.setAdapter(this.f31551b);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f31552d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f31553e;
    }

    /* renamed from: h */
    private void m7961h() {
        HttpHelper2.m11293a().m11174o(new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), UserInfo2.ServiceLinkBean.class);
                    if (b == null || b.size() == 0) {
                        InviteLinkDialogFragment.this.dismissAllowingStateLoss();
                        ToastUtils.m30055a("暂无交流群呢");
                        return;
                    }
                    InviteLinkDialogFragment.this.f31551b.replaceAll(b);
                    return;
                }
                InviteLinkDialogFragment.this.dismissAllowingStateLoss();
                ToastUtils.m30055a("暂无交流群呢");
            }
        });
    }

    /* renamed from: a */
    public void m7965a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }
}
