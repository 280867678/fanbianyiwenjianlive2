package com.wasai.apk.fragment;

import android.os.Bundle;
import com.wasai.apk.R;
import com.wasai.apk.bean.VipInfoBean;
import com.wasai.apk.fragment.VipFragment;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class SVipFragment extends VipFragment {
    @Override // com.wasai.apk.fragment.VipFragment
    protected int getVipType() {
        return 2;
    }

    @Override // com.wasai.apk.fragment.VipFragment, com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.vipTv.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.charge_svip, 0, 0, 0);
        this.openIv.setImageResource(R.drawable.svip_open);
        this.rightsInterestsIv.setImageResource(R.drawable.svip_rights_interests);
        this.bgView.setBackgroundResource(R.drawable.bg_charge_svip);
    }

    @Override // com.wasai.apk.fragment.VipFragment
    protected void setVipTv(VipInfoBean vipInfoBean) {
        this.vipTv.setText("未开通");
        if (vipInfoBean.t_is_svip == 0) {
            this.vipTv.setText(String.format("%s到期", vipInfoBean.svipTime.t_end_time));
        }
    }

    @Override // com.wasai.apk.fragment.VipFragment
    protected List<VipFragment.C5956a> getRightsInterests() {
        return Arrays.asList(new VipFragment.C5956a(R.drawable.svip_rights_interests1, "普通VIP所有特权", "享受普通VIP的所有特权"), new VipFragment.C5956a(R.drawable.svip_rights_interests2, "获取女神联系方式", "可查看女神微信/手机/QQ号"), new VipFragment.C5956a(R.drawable.svip_rights_interests3, "每天免费视频五分钟", "相当于每天送你10元钱"), new VipFragment.C5956a(R.drawable.svip_rights_interests4, "聊天发送图片", "聊天互动形式更丰富"), new VipFragment.C5956a(R.drawable.svip_rights_interests5, "尊贵SVIP会员标识", "svip专用头像，更受女神偏爱"), new VipFragment.C5956a(R.drawable.svip_rights_interests6, "查看访客详情", "访问过的女神更容易撩"));
    }
}
