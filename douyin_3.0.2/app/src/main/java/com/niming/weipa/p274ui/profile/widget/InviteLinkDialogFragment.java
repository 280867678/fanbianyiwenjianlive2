package com.niming.weipa.p274ui.profile.widget;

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
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.profile.p281a.InviteLinkDialogAdapter;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment */
/* loaded from: classes2.dex */
public class InviteLinkDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f28417b;

    /* renamed from: c */
    private InviteLinkDialogAdapter f28418c;

    /* renamed from: d */
    private boolean f28419d = true;

    /* renamed from: e */
    private boolean f28420e = true;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_invite_link;
    }

    /* renamed from: i */
    public static InviteLinkDialogFragment m7168i() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        InviteLinkDialogFragment inviteLinkDialogFragment = new InviteLinkDialogFragment();
        inviteLinkDialogFragment.setArguments(bundle);
        return inviteLinkDialogFragment;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28417b = ButterKnife.m30466a(this, view);
        m7167j();
        m7166k();
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f28417b.unbind();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f28419d = bundle.getBoolean("isCancelAble");
        this.f28420e = bundle.getBoolean("isCancelAbleOutSide");
    }

    /* renamed from: j */
    private void m7167j() {
        this.f28418c = new InviteLinkDialogAdapter(getContext());
        this.recyclerView.setAdapter(this.f28418c);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28419d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28420e;
    }

    /* renamed from: k */
    private void m7166k() {
        HttpHelper2.m8877a().m8807n(new AbsHttpCallback() { // from class: com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), UserInfo2.ServiceLinkBean.class);
                    if (b == null || b.size() == 0) {
                        InviteLinkDialogFragment.this.dismissAllowingStateLoss();
                        ToastUtils.m26597a("暂无交流群呢");
                        return;
                    }
                    InviteLinkDialogFragment.this.f28418c.replaceAll(b);
                    return;
                }
                InviteLinkDialogFragment.this.dismissAllowingStateLoss();
                ToastUtils.m26597a("暂无交流群呢");
            }
        });
    }

    /* renamed from: c */
    public void m7169c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }
}
