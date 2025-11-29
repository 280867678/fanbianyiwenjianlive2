package com.niming.weipa.ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.j;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class ExchangeResultDialogFragment extends BaseDialogFragment {
    private float A0;
    c B0;
    private TextView q0;
    private TextView r0;
    private TextView s0;
    private ImageView t0;
    private RelativeLayout u0;
    private CharSequence v0;
    private CharSequence w0;
    private boolean x0;
    private boolean y0;
    private boolean z0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExchangeResultDialogFragment exchangeResultDialogFragment = ExchangeResultDialogFragment.this;
            c cVar = exchangeResultDialogFragment.B0;
            if (cVar != null) {
                cVar.a(exchangeResultDialogFragment.x0);
            }
            ExchangeResultDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f9249a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f9250b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f9251c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f9252d;
        private boolean e;
        private float f = 0.5f;

        public b a(CharSequence charSequence) {
            this.f9250b = charSequence;
            return this;
        }

        public b b(CharSequence charSequence) {
            this.f9249a = charSequence;
            return this;
        }

        public b c(boolean z) {
            this.f9251c = z;
            return this;
        }

        public b a(boolean z) {
            this.f9252d = z;
            return this;
        }

        public b b(boolean z) {
            this.e = z;
            return this;
        }

        public b a(float f) {
            this.f = f;
            return this;
        }

        public ExchangeResultDialogFragment a() {
            return ExchangeResultDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ExchangeResultDialogFragment b(b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", bVar.f9249a);
        bundle.putCharSequence("desc", bVar.f9250b);
        bundle.putBoolean(j.f3202c, bVar.f9251c);
        bundle.putFloat("dimamount", bVar.f);
        bundle.putBoolean("isCancelableOutside", bVar.e);
        bundle.putBoolean("isCancelable", bVar.f9252d);
        ExchangeResultDialogFragment exchangeResultDialogFragment = new ExchangeResultDialogFragment();
        exchangeResultDialogFragment.setArguments(bundle);
        return exchangeResultDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), ExchangeResultDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_exchange_result;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.A0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.y0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.z0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.v0 = bundle.getCharSequence("title");
            this.w0 = bundle.getCharSequence("desc");
            this.x0 = bundle.getBoolean(j.f3202c);
            this.z0 = bundle.getBoolean("isCancelableOutside", true);
            this.y0 = bundle.getBoolean("isCancelable", true);
            this.A0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.u0 = (RelativeLayout) view.findViewById(R.id.rl_top);
        this.q0 = (TextView) view.findViewById(R.id.tv_status);
        this.r0 = (TextView) view.findViewById(R.id.tv_status_desc);
        this.s0 = (TextView) view.findViewById(R.id.tv_sure);
        this.t0 = (ImageView) view.findViewById(R.id.iv_status);
        if (this.x0) {
            this.u0.setBackground(androidx.core.content.c.c(getActivity(), R.drawable.bg_dialog_fragment_exchange_result_success));
            this.t0.setImageDrawable(androidx.core.content.c.c(getActivity(), R.drawable.icon_exchange_success));
            if (TextUtils.isEmpty(this.v0)) {
                this.v0 = "兑换成功";
            }
            if (TextUtils.isEmpty(this.w0)) {
                this.w0 = "恭喜恭喜,快去查看福利卡吧";
            }
        } else {
            this.u0.setBackground(androidx.core.content.c.c(getActivity(), R.drawable.bg_dialog_fragment_exchange_result_failed));
            this.t0.setImageDrawable(androidx.core.content.c.c(getActivity(), R.drawable.icon_exchange_failed));
            if (TextUtils.isEmpty(this.v0)) {
                this.v0 = "兑换失败";
            }
            if (TextUtils.isEmpty(this.w0)) {
                this.w0 = "啊哦~网络不给力哦";
            }
        }
        this.q0.setText(this.v0);
        this.r0.setText(this.w0);
        this.s0.setOnClickListener(new a());
    }

    public ExchangeResultDialogFragment a(c cVar) {
        this.B0 = cVar;
        return this;
    }
}
