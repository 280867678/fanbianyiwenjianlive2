package com.niming.weipa.p274ui.vip.dialog_fragment;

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
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.VipCard;
import com.niming.weipa.p268a.AbstractC4806a;

/* renamed from: com.niming.weipa.ui.vip.dialog_fragment.GetVipCardDialogFragment */
/* loaded from: classes2.dex */
public class GetVipCardDialogFragment extends BaseDialogFragment {

    /* renamed from: c */
    public static final int f28819c = 0;

    /* renamed from: d */
    public static final int f28820d = 1;

    /* renamed from: e */
    public static final int f28821e = 2;

    /* renamed from: f */
    public static final int f28822f = 3;

    /* renamed from: b */
    Unbinder f28823b;

    /* renamed from: g */
    private boolean f28824g;

    /* renamed from: h */
    private boolean f28825h;

    /* renamed from: i */
    private float f28826i;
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
    private VipCard f28827j;

    /* renamed from: k */
    private int f28828k;

    /* renamed from: l */
    private int f28829l;

    /* renamed from: m */
    private int f28830m;

    /* renamed from: n */
    private int f28831n;

    /* renamed from: o */
    private int f28832o;

    /* renamed from: p */
    private int f28833p;
    @BindView(R.id.tv_desc)
    TextView tvDesc;

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_get_vip_card;
    }

    /* renamed from: c */
    public void m6696c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static GetVipCardDialogFragment m6697b(C5429a aVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("vipCard", aVar.f28837d);
        bundle.putBoolean("isCancelableOutside", aVar.f28835b);
        bundle.putBoolean("isCancelable", aVar.f28834a);
        bundle.putFloat("dimamount", aVar.f28836c);
        GetVipCardDialogFragment getVipCardDialogFragment = new GetVipCardDialogFragment();
        getVipCardDialogFragment.setArguments(bundle);
        return getVipCardDialogFragment;
    }

    /* renamed from: a */
    public GetVipCardDialogFragment m6699a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f28826i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28824g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28825h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f28825h = bundle.getBoolean("isCancelableOutside", true);
        this.f28824g = bundle.getBoolean("isCancelable", true);
        this.f28826i = bundle.getFloat("dimamount", 0.5f);
        this.f28827j = (VipCard) bundle.getSerializable("vipCard");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        char c;
        this.f28823b = ButterKnife.m30466a(this, view);
        String key = this.f28827j.getKey();
        int hashCode = key.hashCode();
        if (hashCode == -1649586248) {
            if (key.equals(AbstractC4806a.f26867w)) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode == 79838129) {
            if (key.equals(AbstractC4806a.f26864t)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 106631306) {
            if (hashCode == 1091185627 && key.equals(AbstractC4806a.f26866v)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (key.equals(AbstractC4806a.f26865u)) {
                c = 2;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                this.f28828k = R.drawable.icon_get_card_platinum_bg;
                this.f28829l = R.drawable.icon_get_card_platinum_tip;
                this.f28830m = R.drawable.icon_get_card_platinum_img;
                this.f28831n = R.drawable.icon_get_card_platinum_sure;
                this.f28832o = R.drawable.icon_get_card_platinum_close;
                this.f28833p = R.color.get_vip_card_desc_platinum_text_color;
                break;
            case 1:
                this.f28828k = R.drawable.icon_get_card_experience_bg;
                this.f28829l = R.drawable.icon_get_card_experience_tip;
                this.f28830m = R.drawable.icon_get_card_experience_img;
                this.f28831n = R.drawable.icon_get_card_platinum_sure;
                this.f28832o = R.drawable.icon_get_card_experience_close;
                this.f28833p = R.color.get_vip_card_desc_experience_text_color;
                break;
            case 2:
                this.f28828k = R.drawable.icon_get_card_gold_bg;
                this.f28829l = R.drawable.icon_get_card_gold_tip;
                this.f28830m = R.drawable.icon_get_card_gold_img;
                this.f28831n = R.drawable.icon_get_card_platinum_sure;
                this.f28832o = R.drawable.icon_get_card_gold_close;
                this.f28833p = R.color.get_vip_card_desc_gold_text_color;
                break;
            case 3:
                this.f28828k = R.drawable.icon_get_card_black_gold_bg;
                this.f28829l = R.drawable.icon_get_card_black_gold_tip;
                this.f28830m = R.drawable.icon_get_card_black_gold_img;
                this.f28831n = R.drawable.icon_get_card_black_gold_sure;
                this.f28832o = R.drawable.icon_get_card_black_gold_close;
                this.f28833p = R.color.get_vip_card_desc_black_gold_text_color;
                break;
            default:
                this.f28828k = R.drawable.icon_get_card_platinum_bg;
                this.f28829l = R.drawable.icon_get_card_platinum_tip;
                this.f28830m = R.drawable.icon_get_card_platinum_img;
                this.f28831n = R.drawable.icon_get_card_platinum_sure;
                this.f28832o = R.drawable.icon_get_card_platinum_close;
                this.f28833p = R.color.get_vip_card_desc_platinum_text_color;
                break;
        }
        this.ivGetCardBg.setImageDrawable(ContextCompat.m35941a(getActivity(), this.f28828k));
        this.ivGetCardIcon.setImageDrawable(ContextCompat.m35941a(getActivity(), this.f28830m));
        this.ivGetCardTip.setImageDrawable(ContextCompat.m35941a(getActivity(), this.f28829l));
        this.ivNoticeClose.setImageDrawable(ContextCompat.m35941a(getActivity(), this.f28832o));
        this.ivSure.setImageDrawable(ContextCompat.m35941a(getActivity(), this.f28831n));
        this.tvDesc.setTextColor(ContextCompat.m35928c(getActivity(), this.f28833p));
        this.tvDesc.setText(String.format("无限观影天数%1$d天", Integer.valueOf(this.f28827j.getDailyUntil())));
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f28823b.unbind();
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
    public static class C5429a {

        /* renamed from: a */
        private boolean f28834a = true;

        /* renamed from: b */
        private boolean f28835b = true;

        /* renamed from: c */
        private float f28836c = 0.5f;

        /* renamed from: d */
        private VipCard f28837d;

        /* renamed from: a */
        public C5429a m6693a(VipCard vipCard) {
            this.f28837d = vipCard;
            return this;
        }

        /* renamed from: a */
        public C5429a m6691a(boolean z) {
            this.f28834a = z;
            return this;
        }

        /* renamed from: b */
        public C5429a m6689b(boolean z) {
            this.f28835b = z;
            return this;
        }

        /* renamed from: a */
        public C5429a m6694a(float f) {
            this.f28836c = f;
            return this;
        }

        /* renamed from: a */
        public GetVipCardDialogFragment m6695a() {
            return GetVipCardDialogFragment.m6697b(this);
        }
    }
}
