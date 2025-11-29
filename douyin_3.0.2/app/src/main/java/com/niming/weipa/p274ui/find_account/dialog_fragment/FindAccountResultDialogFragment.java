package com.niming.weipa.p274ui.find_account.dialog_fragment;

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

/* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment */
/* loaded from: classes2.dex */
public class FindAccountResultDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    public static final int f27399b = 2;

    /* renamed from: c */
    AbstractC4970b f27400c;

    /* renamed from: d */
    private TextView f27401d;

    /* renamed from: e */
    private TextView f27402e;

    /* renamed from: f */
    private TextView f27403f;

    /* renamed from: g */
    private ImageView f27404g;

    /* renamed from: h */
    private RelativeLayout f27405h;

    /* renamed from: i */
    private CharSequence f27406i;

    /* renamed from: j */
    private CharSequence f27407j;

    /* renamed from: k */
    private boolean f27408k;

    /* renamed from: l */
    private boolean f27409l;

    /* renamed from: m */
    private boolean f27410m;

    /* renamed from: n */
    private float f27411n;

    /* renamed from: o */
    private int f27412o;

    /* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4970b {
        /* renamed from: a */
        void mo7107a(boolean z);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_find_account_result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static FindAccountResultDialogFragment m8509b(C4969a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f27414a);
        bundle.putCharSequence("desc", aVar.f27415b);
        bundle.putBoolean(C1496j.f10018c, aVar.f27416c);
        bundle.putFloat("dimamount", aVar.f27419f);
        bundle.putInt("findType", aVar.f27420g);
        bundle.putBoolean("isCancelableOutside", aVar.f27418e);
        bundle.putBoolean("isCancelable", aVar.f27417d);
        FindAccountResultDialogFragment findAccountResultDialogFragment = new FindAccountResultDialogFragment();
        findAccountResultDialogFragment.setArguments(bundle);
        return findAccountResultDialogFragment;
    }

    /* renamed from: c */
    public void m8508c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f27409l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f27410m;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return this.f27411n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        if (bundle != null) {
            this.f27406i = bundle.getCharSequence("title");
            this.f27407j = bundle.getCharSequence("desc");
            this.f27408k = bundle.getBoolean(C1496j.f10018c);
            this.f27412o = bundle.getInt("findType");
            this.f27410m = bundle.getBoolean("isCancelableOutside", true);
            this.f27409l = bundle.getBoolean("isCancelable", true);
            this.f27411n = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27405h = (RelativeLayout) view.findViewById(R.id.rl_top);
        this.f27401d = (TextView) view.findViewById(R.id.tv_status);
        this.f27402e = (TextView) view.findViewById(R.id.tv_status_desc);
        this.f27403f = (TextView) view.findViewById(R.id.tv_sure);
        this.f27404g = (ImageView) view.findViewById(R.id.iv_status);
        if (this.f27408k) {
            this.f27405h.setBackground(ContextCompat.m35941a(getActivity(), (int) R.drawable.bg_dialog_fragment_find_account_result_success));
            this.f27404g.setImageDrawable(ContextCompat.m35941a(getActivity(), (int) R.drawable.icon_find_account_success));
            if (this.f27412o != 2) {
                if (TextUtils.isEmpty(this.f27406i)) {
                    this.f27406i = "恭喜找回成功";
                }
                if (TextUtils.isEmpty(this.f27407j)) {
                    this.f27407j = "您的账号信息已恢复";
                }
                this.f27403f.setText("朕知道了");
            } else {
                this.f27406i = "身份卡识别成功";
                this.f27407j = "您的账号信息已恢复";
                this.f27403f.setText("前往查看");
            }
        } else {
            this.f27405h.setBackground(ContextCompat.m35941a(getActivity(), (int) R.drawable.bg_dialog_fragment_find_account_result_failed));
            this.f27404g.setImageDrawable(ContextCompat.m35941a(getActivity(), (int) R.drawable.icon_find_account_error));
            if (this.f27412o != 2) {
                if (TextUtils.isEmpty(this.f27406i)) {
                    this.f27406i = "很遗憾找回失败";
                }
                if (TextUtils.isEmpty(this.f27407j)) {
                    this.f27407j = "该手机号未绑定过抖阴\n请输入曾绑定的手机号码";
                }
                this.f27403f.setText("重新找回");
            } else {
                this.f27406i = "身份卡找回失败";
                if (TextUtils.isEmpty(this.f27407j)) {
                    this.f27407j = "请重新扫描/上传身份卡";
                }
                this.f27403f.setText("重新识别");
            }
        }
        this.f27401d.setText(this.f27406i);
        this.f27402e.setText(this.f27407j);
        this.f27403f.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (FindAccountResultDialogFragment.this.f27400c != null) {
                    FindAccountResultDialogFragment.this.f27400c.mo7107a(FindAccountResultDialogFragment.this.f27408k);
                }
                FindAccountResultDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public FindAccountResultDialogFragment m8511a(AbstractC4970b bVar) {
        this.f27400c = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C4969a {

        /* renamed from: a */
        private CharSequence f27414a;

        /* renamed from: b */
        private CharSequence f27415b;

        /* renamed from: c */
        private boolean f27416c;

        /* renamed from: d */
        private boolean f27417d;

        /* renamed from: e */
        private boolean f27418e;

        /* renamed from: f */
        private float f27419f = 0.5f;

        /* renamed from: g */
        private int f27420g;

        /* renamed from: a */
        public C4969a m8505a(int i) {
            this.f27420g = i;
            return this;
        }

        /* renamed from: a */
        public C4969a m8502a(boolean z) {
            this.f27416c = z;
            return this;
        }

        /* renamed from: a */
        public C4969a m8503a(CharSequence charSequence) {
            this.f27414a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4969a m8500b(CharSequence charSequence) {
            this.f27415b = charSequence;
            return this;
        }

        /* renamed from: b */
        public C4969a m8499b(boolean z) {
            this.f27417d = z;
            return this;
        }

        /* renamed from: c */
        public C4969a m8497c(boolean z) {
            this.f27418e = z;
            return this;
        }

        /* renamed from: a */
        public C4969a m8506a(float f) {
            this.f27419f = f;
            return this;
        }

        /* renamed from: a */
        public FindAccountResultDialogFragment m8507a() {
            return FindAccountResultDialogFragment.m8509b(this);
        }
    }
}
