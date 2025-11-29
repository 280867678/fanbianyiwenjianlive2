package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.VipBean;
import com.wasai.apk.bean.VipInfoBean;
import com.wasai.apk.dialog.PayChooserDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class VipFragment extends BaseFragment {
    AbsRecycleAdapter adapter;
    @BindView
    View bgView;
    @BindView
    ImageView openIv;
    @BindView
    RecyclerView packageRv;
    @BindView
    ImageView rightsInterestsIv;
    @BindView
    RecyclerView rightsInterestsRv;
    Unbinder unbinder;
    @BindView
    TextView vipBtn;
    @BindView
    TextView vipPay;
    @BindView
    TextView vipTv;

    protected int getVipType() {
        return 0;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_vip;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setRightsInterestsRv();
        getVipList();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        refreshVip();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    @OnClick
    public void onClick(View view) {
        AbsRecycleAdapter aVar = this.adapter;
        if (aVar != null && aVar.m3507a() != null) {
            VipBean vipBean = null;
            Iterator it2 = this.adapter.m3507a().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                VipBean vipBean2 = (VipBean) it2.next();
                if (vipBean2.isSelected) {
                    vipBean = vipBean2;
                    break;
                }
            }
            if (vipBean == null) {
                ToastUtil.m3820a("请选择VIP");
            } else {
                new PayChooserDialog(getActivity(), vipBean.t_id).show();
            }
        }
    }

    protected void setVipTv(VipInfoBean vipInfoBean) {
        this.vipTv.setText("未开通");
        if (vipInfoBean.t_is_vip == 0) {
            this.vipTv.setText(String.format("%s到期", vipInfoBean.vipTime.t_end_time));
        }
    }

    private void refreshVip() {
        AppManager.m4489h().m4504a(new OnCommonListener<VipInfoBean>() { // from class: com.wasai.apk.fragment.VipFragment.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(VipInfoBean vipInfoBean) {
                if (VipFragment.this.getActivity() != null && !VipFragment.this.getActivity().isFinishing()) {
                    VipFragment.this.setVipTv(vipInfoBean);
                }
            }
        });
    }

    private void setRightsInterestsRv() {
        AbsRecycleAdapter aVar = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a(R.layout.item_vip_rights_interests, C5956a.class)) { // from class: com.wasai.apk.fragment.VipFragment.2
            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                C5956a aVar2 = (C5956a) obj;
                ((TextView) hVar.m3470a(R.id.title_tv)).setCompoundDrawablesRelativeWithIntrinsicBounds(0, aVar2.f22849a, 0, 0);
                ((TextView) hVar.m3470a(R.id.title_tv)).setText(aVar2.f22850b);
                ((TextView) hVar.m3470a(R.id.sub_title_tv)).setText(aVar2.f22851c);
            }
        };
        this.rightsInterestsRv.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        this.rightsInterestsRv.setAdapter(aVar);
        aVar.m3497c(getRightsInterests());
    }

    protected List<C5956a> getRightsInterests() {
        return Arrays.asList(new C5956a(R.drawable.vip_rights_interests1, "视频无限畅聊", "与女神1v1视频私聊"), new C5956a(R.drawable.vip_rights_interests2, "文字聊天免费", "聊得越多 约会成功率越高"), new C5956a(R.drawable.vip_rights_interests3, "私密照片免费", "私密照片免费看"), new C5956a(R.drawable.vip_rights_interests4, "私密视频免费", "私密视频免费看"), new C5956a(R.drawable.vip_rights_interests5, "优质位置展示", "让更多女神关注你"), new C5956a(R.drawable.vip_rights_interests6, "尊贵会员标识", "让女神更在乎你"));
    }

    private void getVipList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("t_vip_type", Integer.valueOf(getVipType()));
        OkHttpUtils.m387e().m380a(ChatApi.f21813ai).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<VipBean>>() { // from class: com.wasai.apk.fragment.VipFragment.3
            /* renamed from: a */
            public void onResponse(BaseListResponse<VipBean> baseListResponse, int i) {
                List<VipBean> list;
                if (VipFragment.this.getActivity() != null && !VipFragment.this.getActivity().isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    list.get(0).isSelected = true;
                    VipFragment.this.setVipList(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVipList(List<VipBean> list) {
        if (this.adapter == null) {
            final DecimalFormat decimalFormat = new DecimalFormat("#.##");
            this.adapter = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a[]{new AbsRecycleAdapter.C6129a(R.layout.item_vip_package, VipBean.class)}) { // from class: com.wasai.apk.fragment.VipFragment.4
                @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
                /* renamed from: a */
                public void mo3501a(ViewHolder hVar, Object obj) {
                    VipBean vipBean = (VipBean) obj;
                    int i = 0;
                    if (vipBean.isSelected) {
                        VipFragment.this.vipPay.setText(String.format("立即支付%s元", decimalFormat.format(vipBean.t_money)));
                    }
                    hVar.itemView.setSelected(vipBean.isSelected);
                    ((TextView) hVar.m3470a(R.id.month_tv)).setText(vipBean.t_setmeal_name);
                    ((TextView) hVar.m3470a(R.id.price_tv)).setText(String.format("￥%s", decimalFormat.format(vipBean.t_money)));
                    ((TextView) hVar.m3470a(R.id.day_price_tv)).setText(vipBean.t_remarks);
                    TextView textView = (TextView) hVar.m3470a(R.id.day_price_tv);
                    if (TextUtils.isEmpty(vipBean.t_remarks)) {
                        i = 4;
                    }
                    textView.setVisibility(i);
                }
            };
            this.adapter.m3504a(new OnItemClickListener() { // from class: com.wasai.apk.fragment.VipFragment.5
                @Override // com.wasai.apk.view.recycle.OnItemClickListener
                /* renamed from: a */
                public void mo3475a(View view, Object obj, int i) {
                    VipBean vipBean = (VipBean) VipFragment.this.adapter.m3507a().get(i);
                    for (VipBean vipBean2 : VipFragment.this.adapter.m3507a()) {
                        vipBean2.isSelected = vipBean2 == vipBean;
                    }
                    VipFragment.this.adapter.notifyDataSetChanged();
                }
            });
            this.adapter.m3497c(list);
            this.packageRv.setLayoutManager(new GridLayoutManager(getActivity(), 3));
            this.packageRv.setAdapter(this.adapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.wasai.apk.fragment.VipFragment$a */
    /* loaded from: classes2.dex */
    public class C5956a {

        /* renamed from: a */
        public int f22849a;

        /* renamed from: b */
        public String f22850b;

        /* renamed from: c */
        public String f22851c;

        public C5956a(int i, String str, String str2) {
            this.f22849a = i;
            this.f22850b = str;
            this.f22851c = str2;
        }
    }
}
