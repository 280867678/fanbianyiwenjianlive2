package com.niming.weipa.ui.vip.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.c;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.VipCard;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class GetVipCardDialogFragment extends BaseDialogFragment {
    public static final int B0 = 0;
    public static final int C0 = 1;
    public static final int D0 = 2;
    public static final int E0 = 3;
    private int A0;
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
    Unbinder q0;
    private boolean r0;
    private boolean s0;
    private float t0;
    @BindView(R.id.tv_desc)
    TextView tvDesc;
    private VipCard u0;
    private int v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9217a = true;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9218b = true;

        /* renamed from: c  reason: collision with root package name */
        private float f9219c = 0.5f;

        /* renamed from: d  reason: collision with root package name */
        private VipCard f9220d;

        public a a(VipCard vipCard) {
            this.f9220d = vipCard;
            return this;
        }

        public a b(boolean z) {
            this.f9218b = z;
            return this;
        }

        public a a(boolean z) {
            this.f9217a = z;
            return this;
        }

        public a a(float f) {
            this.f9219c = f;
            return this;
        }

        public GetVipCardDialogFragment a() {
            return GetVipCardDialogFragment.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GetVipCardDialogFragment b(a aVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("vipCard", aVar.f9220d);
        bundle.putBoolean("isCancelableOutside", aVar.f9218b);
        bundle.putBoolean("isCancelable", aVar.f9217a);
        bundle.putFloat("dimamount", aVar.f9219c);
        GetVipCardDialogFragment getVipCardDialogFragment = new GetVipCardDialogFragment();
        getVipCardDialogFragment.setArguments(bundle);
        return getVipCardDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), GetVipCardDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_get_vip_card;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.t0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.s0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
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

    public GetVipCardDialogFragment a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.s0 = bundle.getBoolean("isCancelableOutside", true);
        this.r0 = bundle.getBoolean("isCancelable", true);
        this.t0 = bundle.getFloat("dimamount", 0.5f);
        this.u0 = (VipCard) bundle.getSerializable("vipCard");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        char c2;
        this.q0 = ButterKnife.a(this, view);
        String key = this.u0.getKey();
        switch (key.hashCode()) {
            case -1649586248:
                if (key.equals(com.niming.weipa.b.a.x)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 79838129:
                if (key.equals(com.niming.weipa.b.a.u)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 106631306:
                if (key.equals(com.niming.weipa.b.a.v)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1091185627:
                if (key.equals(com.niming.weipa.b.a.w)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            this.v0 = R.drawable.icon_get_card_platinum_bg;
            this.w0 = R.drawable.icon_get_card_platinum_tip;
            this.x0 = R.drawable.icon_get_card_platinum_img;
            this.y0 = R.drawable.icon_get_card_platinum_sure;
            this.z0 = R.drawable.icon_get_card_platinum_close;
            this.A0 = R.color.get_vip_card_desc_platinum_text_color;
        } else if (c2 == 1) {
            this.v0 = R.drawable.icon_get_card_experience_bg;
            this.w0 = R.drawable.icon_get_card_experience_tip;
            this.x0 = R.drawable.icon_get_card_experience_img;
            this.y0 = R.drawable.icon_get_card_platinum_sure;
            this.z0 = R.drawable.icon_get_card_experience_close;
            this.A0 = R.color.get_vip_card_desc_experience_text_color;
        } else if (c2 == 2) {
            this.v0 = R.drawable.icon_get_card_gold_bg;
            this.w0 = R.drawable.icon_get_card_gold_tip;
            this.x0 = R.drawable.icon_get_card_gold_img;
            this.y0 = R.drawable.icon_get_card_platinum_sure;
            this.z0 = R.drawable.icon_get_card_gold_close;
            this.A0 = R.color.get_vip_card_desc_gold_text_color;
        } else if (c2 != 3) {
            this.v0 = R.drawable.icon_get_card_platinum_bg;
            this.w0 = R.drawable.icon_get_card_platinum_tip;
            this.x0 = R.drawable.icon_get_card_platinum_img;
            this.y0 = R.drawable.icon_get_card_platinum_sure;
            this.z0 = R.drawable.icon_get_card_platinum_close;
            this.A0 = R.color.get_vip_card_desc_platinum_text_color;
        } else {
            this.v0 = R.drawable.icon_get_card_black_gold_bg;
            this.w0 = R.drawable.icon_get_card_black_gold_tip;
            this.x0 = R.drawable.icon_get_card_black_gold_img;
            this.y0 = R.drawable.icon_get_card_black_gold_sure;
            this.z0 = R.drawable.icon_get_card_black_gold_close;
            this.A0 = R.color.get_vip_card_desc_black_gold_text_color;
        }
        this.ivGetCardBg.setImageDrawable(c.c(getActivity(), this.v0));
        this.ivGetCardIcon.setImageDrawable(c.c(getActivity(), this.x0));
        this.ivGetCardTip.setImageDrawable(c.c(getActivity(), this.w0));
        this.ivNoticeClose.setImageDrawable(c.c(getActivity(), this.z0));
        this.ivSure.setImageDrawable(c.c(getActivity(), this.y0));
        this.tvDesc.setTextColor(c.a(getActivity(), this.A0));
        this.tvDesc.setText(String.format("无限观影天数%1$d天", Integer.valueOf(this.u0.getDailyUntil())));
    }
}
