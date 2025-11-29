package com.niming.weipa.p298ui.vip.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.VipCard;
import com.niming.weipa.p292a.AbstractC5211a;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment */
/* loaded from: classes2.dex */
public class GetVipCardDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    public static final int f32293b = 0;

    /* renamed from: d */
    public static final int f32294d = 1;

    /* renamed from: e */
    public static final int f32295e = 2;

    /* renamed from: f */
    public static final int f32296f = 3;

    /* renamed from: a */
    Unbinder f32297a;

    /* renamed from: g */
    private boolean f32298g;

    /* renamed from: h */
    private boolean f32299h;

    /* renamed from: i */
    private float f32300i;
    @BindView(R.id.iv_get_card_bg)
    ImageView ivGetCardBg;
    @BindView(R.id.iv_get_card_icon)
    ImageView ivGetCardIcon;
    @BindView(R.id.iv_get_card_tip)
    ImageView ivGetCardTip;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.iv_sure)
    ImageView ivSure;

    /* renamed from: j */
    private VipCard f32301j;

    /* renamed from: k */
    private int f32302k;

    /* renamed from: l */
    private int f32303l;

    /* renamed from: m */
    private int f32304m;

    /* renamed from: n */
    private int f32305n;

    /* renamed from: o */
    private int f32306o;

    /* renamed from: p */
    private int f32307p;
    @BindView(R.id.tv_desc)
    TextView tvDesc;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_get_vip_card;
    }

    /* renamed from: a */
    public void m6886a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static GetVipCardDialogFragment m6883b(C6462a aVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("vipCard", aVar.f32311d);
        bundle.putBoolean("isCancelableOutside", aVar.f32309b);
        bundle.putBoolean("isCancelable", aVar.f32308a);
        bundle.putFloat("dimamount", aVar.f32310c);
        GetVipCardDialogFragment getVipCardDialogFragment = new GetVipCardDialogFragment();
        getVipCardDialogFragment.setArguments(bundle);
        return getVipCardDialogFragment;
    }

    /* renamed from: a */
    public GetVipCardDialogFragment m6885a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f32300i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32298g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32299h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f32299h = bundle.getBoolean("isCancelableOutside", true);
        this.f32298g = bundle.getBoolean("isCancelable", true);
        this.f32300i = bundle.getFloat("dimamount", 0.5f);
        this.f32301j = (VipCard) bundle.getSerializable("vipCard");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        char c;
        this.f32297a = ButterKnife.m34323a(this, view);
        String key = this.f32301j.getKey();
        int hashCode = key.hashCode();
        if (hashCode == -1649586248) {
            if (key.equals(AbstractC5211a.f29106x)) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 79838129) {
            if (key.equals(AbstractC5211a.f29103u)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 106631306) {
            if (hashCode == 1091185627 && key.equals(AbstractC5211a.f29105w)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (key.equals(AbstractC5211a.f29104v)) {
                c = 2;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                this.f32302k = R.drawable.icon_get_card_platinum_bg;
                this.f32303l = R.drawable.icon_get_card_platinum_tip;
                this.f32304m = R.drawable.icon_get_card_platinum_img;
                this.f32305n = R.drawable.icon_get_card_platinum_sure;
                this.f32306o = R.drawable.icon_get_card_platinum_close;
                this.f32307p = R.color.get_vip_card_desc_platinum_text_color;
                break;
            case 1:
                this.f32302k = R.drawable.icon_get_card_experience_bg;
                this.f32303l = R.drawable.icon_get_card_experience_tip;
                this.f32304m = R.drawable.icon_get_card_experience_img;
                this.f32305n = R.drawable.icon_get_card_platinum_sure;
                this.f32306o = R.drawable.icon_get_card_experience_close;
                this.f32307p = R.color.get_vip_card_desc_experience_text_color;
                break;
            case 2:
                this.f32302k = R.drawable.icon_get_card_gold_bg;
                this.f32303l = R.drawable.icon_get_card_gold_tip;
                this.f32304m = R.drawable.icon_get_card_gold_img;
                this.f32305n = R.drawable.icon_get_card_platinum_sure;
                this.f32306o = R.drawable.icon_get_card_gold_close;
                this.f32307p = R.color.get_vip_card_desc_gold_text_color;
                break;
            case 3:
                this.f32302k = R.drawable.icon_get_card_black_gold_bg;
                this.f32303l = R.drawable.icon_get_card_black_gold_tip;
                this.f32304m = R.drawable.icon_get_card_black_gold_img;
                this.f32305n = R.drawable.icon_get_card_black_gold_sure;
                this.f32306o = R.drawable.icon_get_card_black_gold_close;
                this.f32307p = R.color.get_vip_card_desc_black_gold_text_color;
                break;
            default:
                this.f32302k = R.drawable.icon_get_card_platinum_bg;
                this.f32303l = R.drawable.icon_get_card_platinum_tip;
                this.f32304m = R.drawable.icon_get_card_platinum_img;
                this.f32305n = R.drawable.icon_get_card_platinum_sure;
                this.f32306o = R.drawable.icon_get_card_platinum_close;
                this.f32307p = R.color.get_vip_card_desc_platinum_text_color;
                break;
        }
        this.ivGetCardBg.setImageDrawable(ContextCompat.m39737a(getActivity(), this.f32302k));
        this.ivGetCardIcon.setImageDrawable(ContextCompat.m39737a(getActivity(), this.f32304m));
        this.ivGetCardTip.setImageDrawable(ContextCompat.m39737a(getActivity(), this.f32303l));
        this.ivNoticeClose.setImageDrawable(ContextCompat.m39737a(getActivity(), this.f32306o));
        this.ivSure.setImageDrawable(ContextCompat.m39737a(getActivity(), this.f32305n));
        this.tvDesc.setTextColor(ContextCompat.m39724c(getActivity(), this.f32307p));
        this.tvDesc.setText(String.format("无限观影天数%1$d天", Integer.valueOf(this.f32301j.getDailyUntil())));
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f32297a.unbind();
    }

    @OnClick({R.id.iv_sure, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_notice_close) {
            dismissAllowingStateLoss();
        } else if (id == R.id.iv_sure) {
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C6462a {

        /* renamed from: a */
        private boolean f32308a = true;

        /* renamed from: b */
        private boolean f32309b = true;

        /* renamed from: c */
        private float f32310c = 0.5f;

        /* renamed from: d */
        private VipCard f32311d;

        /* renamed from: a */
        public C6462a m6880a(VipCard vipCard) {
            this.f32311d = vipCard;
            return this;
        }

        /* renamed from: a */
        public C6462a m6878a(boolean z) {
            this.f32308a = z;
            return this;
        }

        /* renamed from: b */
        public C6462a m6876b(boolean z) {
            this.f32309b = z;
            return this;
        }

        /* renamed from: a */
        public C6462a m6881a(float f) {
            this.f32310c = f;
            return this;
        }

        /* renamed from: a */
        public GetVipCardDialogFragment m6882a() {
            return GetVipCardDialogFragment.m6883b(this);
        }
    }
}
