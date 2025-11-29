package com.niming.weipa.p298ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment */
/* loaded from: classes2.dex */
public class ExchangeResultDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    AbstractC6499b f32441a;

    /* renamed from: b */
    private TextView f32442b;

    /* renamed from: d */
    private TextView f32443d;

    /* renamed from: e */
    private TextView f32444e;

    /* renamed from: f */
    private ImageView f32445f;

    /* renamed from: g */
    private RelativeLayout f32446g;

    /* renamed from: h */
    private CharSequence f32447h;

    /* renamed from: i */
    private CharSequence f32448i;

    /* renamed from: j */
    private boolean f32449j;

    /* renamed from: k */
    private boolean f32450k;

    /* renamed from: l */
    private boolean f32451l;

    /* renamed from: m */
    private float f32452m;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6499b {
        /* renamed from: a */
        void m6774a(boolean z);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_exchange_result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ExchangeResultDialogFragment m6788b(C6498a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f32454a);
        bundle.putCharSequence("desc", aVar.f32455b);
        bundle.putBoolean(C1708j.f11548c, aVar.f32456c);
        bundle.putFloat("dimamount", aVar.f32459f);
        bundle.putBoolean("isCancelableOutside", aVar.f32458e);
        bundle.putBoolean("isCancelable", aVar.f32457d);
        ExchangeResultDialogFragment exchangeResultDialogFragment = new ExchangeResultDialogFragment();
        exchangeResultDialogFragment.setArguments(bundle);
        return exchangeResultDialogFragment;
    }

    /* renamed from: a */
    public void m6792a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32450k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32451l;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f32452m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f32447h = bundle.getCharSequence("title");
            this.f32448i = bundle.getCharSequence("desc");
            this.f32449j = bundle.getBoolean(C1708j.f11548c);
            this.f32451l = bundle.getBoolean("isCancelableOutside", true);
            this.f32450k = bundle.getBoolean("isCancelable", true);
            this.f32452m = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32446g = (RelativeLayout) view.findViewById(R.id.rl_top);
        this.f32442b = (TextView) view.findViewById(R.id.tv_status);
        this.f32443d = (TextView) view.findViewById(R.id.tv_status_desc);
        this.f32444e = (TextView) view.findViewById(R.id.tv_sure);
        this.f32445f = (ImageView) view.findViewById(R.id.iv_status);
        if (this.f32449j) {
            this.f32446g.setBackground(ContextCompat.m39737a(getActivity(), (int) R.drawable.bg_dialog_fragment_exchange_result_success));
            this.f32445f.setImageDrawable(ContextCompat.m39737a(getActivity(), (int) R.drawable.icon_exchange_success));
            if (TextUtils.isEmpty(this.f32447h)) {
                this.f32447h = "兑换成功";
            }
            if (TextUtils.isEmpty(this.f32448i)) {
                this.f32448i = "恭喜恭喜,快去查看福利卡吧";
            }
        } else {
            this.f32446g.setBackground(ContextCompat.m39737a(getActivity(), (int) R.drawable.bg_dialog_fragment_exchange_result_failed));
            this.f32445f.setImageDrawable(ContextCompat.m39737a(getActivity(), (int) R.drawable.icon_exchange_failed));
            if (TextUtils.isEmpty(this.f32447h)) {
                this.f32447h = "兑换失败";
            }
            if (TextUtils.isEmpty(this.f32448i)) {
                this.f32448i = "啊哦~网络不给力哦";
            }
        }
        this.f32442b.setText(this.f32447h);
        this.f32443d.setText(this.f32448i);
        this.f32444e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ExchangeResultDialogFragment.this.f32441a != null) {
                    ExchangeResultDialogFragment.this.f32441a.m6774a(ExchangeResultDialogFragment.this.f32449j);
                }
                ExchangeResultDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public ExchangeResultDialogFragment m6790a(AbstractC6499b bVar) {
        this.f32441a = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C6498a {

        /* renamed from: a */
        private CharSequence f32454a;

        /* renamed from: b */
        private CharSequence f32455b;

        /* renamed from: c */
        private boolean f32456c;

        /* renamed from: d */
        private boolean f32457d;

        /* renamed from: e */
        private boolean f32458e;

        /* renamed from: f */
        private float f32459f = 0.5f;

        /* renamed from: a */
        public C6498a m6783a(boolean z) {
            this.f32456c = z;
            return this;
        }

        /* renamed from: a */
        public C6498a m6784a(CharSequence charSequence) {
            this.f32454a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C6498a m6781b(CharSequence charSequence) {
            this.f32455b = charSequence;
            return this;
        }

        /* renamed from: b */
        public C6498a m6780b(boolean z) {
            this.f32457d = z;
            return this;
        }

        /* renamed from: c */
        public C6498a m6778c(boolean z) {
            this.f32458e = z;
            return this;
        }

        /* renamed from: a */
        public C6498a m6786a(float f) {
            this.f32459f = f;
            return this;
        }

        /* renamed from: a */
        public ExchangeResultDialogFragment m6787a() {
            return ExchangeResultDialogFragment.m6788b(this);
        }
    }
}
