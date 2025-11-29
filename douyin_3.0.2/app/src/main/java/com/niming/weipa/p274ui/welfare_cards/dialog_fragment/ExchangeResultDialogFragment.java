package com.niming.weipa.p274ui.welfare_cards.dialog_fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1496j;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;

/* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment */
/* loaded from: classes2.dex */
public class ExchangeResultDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    AbstractC5462b f28954b;

    /* renamed from: c */
    private TextView f28955c;

    /* renamed from: d */
    private TextView f28956d;

    /* renamed from: e */
    private TextView f28957e;

    /* renamed from: f */
    private ImageView f28958f;

    /* renamed from: g */
    private RelativeLayout f28959g;

    /* renamed from: h */
    private CharSequence f28960h;

    /* renamed from: i */
    private CharSequence f28961i;

    /* renamed from: j */
    private boolean f28962j;

    /* renamed from: k */
    private boolean f28963k;

    /* renamed from: l */
    private boolean f28964l;

    /* renamed from: m */
    private float f28965m;

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5462b {
        /* renamed from: a */
        void m6599a(boolean z);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_exchange_result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ExchangeResultDialogFragment m6614b(C5461a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f28967a);
        bundle.putCharSequence("desc", aVar.f28968b);
        bundle.putBoolean(C1496j.f10018c, aVar.f28969c);
        bundle.putFloat("dimamount", aVar.f28972f);
        bundle.putBoolean("isCancelableOutside", aVar.f28971e);
        bundle.putBoolean("isCancelable", aVar.f28970d);
        ExchangeResultDialogFragment exchangeResultDialogFragment = new ExchangeResultDialogFragment();
        exchangeResultDialogFragment.setArguments(bundle);
        return exchangeResultDialogFragment;
    }

    /* renamed from: c */
    public void m6613c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28963k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28964l;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f28965m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f28960h = bundle.getCharSequence("title");
            this.f28961i = bundle.getCharSequence("desc");
            this.f28962j = bundle.getBoolean(C1496j.f10018c);
            this.f28964l = bundle.getBoolean("isCancelableOutside", true);
            this.f28963k = bundle.getBoolean("isCancelable", true);
            this.f28965m = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28959g = (RelativeLayout) view.findViewById(R.id.rl_top);
        this.f28955c = (TextView) view.findViewById(R.id.tv_status);
        this.f28956d = (TextView) view.findViewById(R.id.tv_status_desc);
        this.f28957e = (TextView) view.findViewById(R.id.tv_sure);
        this.f28958f = (ImageView) view.findViewById(R.id.iv_status);
        if (this.f28962j) {
            this.f28959g.setBackground(ContextCompat.m35941a(getActivity(), (int) R.drawable.bg_dialog_fragment_exchange_result_success));
            this.f28958f.setImageDrawable(ContextCompat.m35941a(getActivity(), (int) R.drawable.icon_exchange_success));
            if (TextUtils.isEmpty(this.f28960h)) {
                this.f28960h = "兑换成功";
            }
            if (TextUtils.isEmpty(this.f28961i)) {
                this.f28961i = "恭喜恭喜,快去查看福利卡吧";
            }
        } else {
            this.f28959g.setBackground(ContextCompat.m35941a(getActivity(), (int) R.drawable.bg_dialog_fragment_exchange_result_failed));
            this.f28958f.setImageDrawable(ContextCompat.m35941a(getActivity(), (int) R.drawable.icon_exchange_failed));
            if (TextUtils.isEmpty(this.f28960h)) {
                this.f28960h = "兑换失败";
            }
            if (TextUtils.isEmpty(this.f28961i)) {
                this.f28961i = "啊哦~网络不给力哦";
            }
        }
        this.f28955c.setText(this.f28960h);
        this.f28956d.setText(this.f28961i);
        this.f28957e.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ExchangeResultDialogFragment.this.f28954b != null) {
                    ExchangeResultDialogFragment.this.f28954b.m6599a(ExchangeResultDialogFragment.this.f28962j);
                }
                ExchangeResultDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public ExchangeResultDialogFragment m6616a(AbstractC5462b bVar) {
        this.f28954b = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.welfare_cards.dialog_fragment.ExchangeResultDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5461a {

        /* renamed from: a */
        private CharSequence f28967a;

        /* renamed from: b */
        private CharSequence f28968b;

        /* renamed from: c */
        private boolean f28969c;

        /* renamed from: d */
        private boolean f28970d;

        /* renamed from: e */
        private boolean f28971e;

        /* renamed from: f */
        private float f28972f = 0.5f;

        /* renamed from: a */
        public C5461a m6608a(boolean z) {
            this.f28969c = z;
            return this;
        }

        /* renamed from: a */
        public C5461a m6609a(CharSequence charSequence) {
            this.f28967a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5461a m6606b(CharSequence charSequence) {
            this.f28968b = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5461a m6605b(boolean z) {
            this.f28970d = z;
            return this;
        }

        /* renamed from: c */
        public C5461a m6603c(boolean z) {
            this.f28971e = z;
            return this;
        }

        /* renamed from: a */
        public C5461a m6611a(float f) {
            this.f28972f = f;
            return this;
        }

        /* renamed from: a */
        public ExchangeResultDialogFragment m6612a() {
            return ExchangeResultDialogFragment.m6614b(this);
        }
    }
}
