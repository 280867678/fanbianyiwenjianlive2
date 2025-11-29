package com.niming.weipa.p298ui.find_account.dialog_fragment;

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

/* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment */
/* loaded from: classes2.dex */
public class FindAccountResultDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    public static final int f29796a = 2;

    /* renamed from: b */
    AbstractC5454b f29797b;

    /* renamed from: d */
    private TextView f29798d;

    /* renamed from: e */
    private TextView f29799e;

    /* renamed from: f */
    private TextView f29800f;

    /* renamed from: g */
    private ImageView f29801g;

    /* renamed from: h */
    private RelativeLayout f29802h;

    /* renamed from: i */
    private CharSequence f29803i;

    /* renamed from: j */
    private CharSequence f29804j;

    /* renamed from: k */
    private boolean f29805k;

    /* renamed from: l */
    private boolean f29806l;

    /* renamed from: m */
    private boolean f29807m;

    /* renamed from: n */
    private float f29808n;

    /* renamed from: o */
    private int f29809o;

    /* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5454b {
        /* renamed from: a */
        void mo7446a(boolean z);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_find_account_result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static FindAccountResultDialogFragment m10658b(C5453a aVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", aVar.f29811a);
        bundle.putCharSequence("desc", aVar.f29812b);
        bundle.putBoolean(C1708j.f11548c, aVar.f29813c);
        bundle.putFloat("dimamount", aVar.f29816f);
        bundle.putInt("findType", aVar.f29817g);
        bundle.putBoolean("isCancelableOutside", aVar.f29815e);
        bundle.putBoolean("isCancelable", aVar.f29814d);
        FindAccountResultDialogFragment findAccountResultDialogFragment = new FindAccountResultDialogFragment();
        findAccountResultDialogFragment.setArguments(bundle);
        return findAccountResultDialogFragment;
    }

    /* renamed from: a */
    public void m10662a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f29806l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f29807m;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f29808n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f29803i = bundle.getCharSequence("title");
            this.f29804j = bundle.getCharSequence("desc");
            this.f29805k = bundle.getBoolean(C1708j.f11548c);
            this.f29809o = bundle.getInt("findType");
            this.f29807m = bundle.getBoolean("isCancelableOutside", true);
            this.f29806l = bundle.getBoolean("isCancelable", true);
            this.f29808n = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f29802h = (RelativeLayout) view.findViewById(R.id.rl_top);
        this.f29798d = (TextView) view.findViewById(R.id.tv_status);
        this.f29799e = (TextView) view.findViewById(R.id.tv_status_desc);
        this.f29800f = (TextView) view.findViewById(R.id.tv_sure);
        this.f29801g = (ImageView) view.findViewById(R.id.iv_status);
        if (this.f29805k) {
            this.f29802h.setBackground(ContextCompat.m39737a(getActivity(), (int) R.drawable.bg_dialog_fragment_find_account_result_success));
            this.f29801g.setImageDrawable(ContextCompat.m39737a(getActivity(), (int) R.drawable.icon_find_account_success));
            if (this.f29809o != 2) {
                if (TextUtils.isEmpty(this.f29803i)) {
                    this.f29803i = "恭喜找回成功";
                }
                if (TextUtils.isEmpty(this.f29804j)) {
                    this.f29804j = "您的账号信息已恢复";
                }
                this.f29800f.setText("朕知道了");
            } else {
                this.f29803i = "身份卡识别成功";
                this.f29804j = "您的账号信息已恢复";
                this.f29800f.setText("前往查看");
            }
        } else {
            this.f29802h.setBackground(ContextCompat.m39737a(getActivity(), (int) R.drawable.bg_dialog_fragment_find_account_result_failed));
            this.f29801g.setImageDrawable(ContextCompat.m39737a(getActivity(), (int) R.drawable.icon_find_account_error));
            if (this.f29809o != 2) {
                if (TextUtils.isEmpty(this.f29803i)) {
                    this.f29803i = "很遗憾找回失败";
                }
                if (TextUtils.isEmpty(this.f29804j)) {
                    this.f29804j = "该手机号未绑定过抖阴\n请输入曾绑定的手机号码";
                }
                this.f29800f.setText("重新找回");
            } else {
                this.f29803i = "身份卡找回失败";
                if (TextUtils.isEmpty(this.f29804j)) {
                    this.f29804j = "请重新扫描/上传身份卡";
                }
                this.f29800f.setText("重新识别");
            }
        }
        this.f29798d.setText(this.f29803i);
        this.f29799e.setText(this.f29804j);
        this.f29800f.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (FindAccountResultDialogFragment.this.f29797b != null) {
                    FindAccountResultDialogFragment.this.f29797b.mo7446a(FindAccountResultDialogFragment.this.f29805k);
                }
                FindAccountResultDialogFragment.this.dismissAllowingStateLoss();
            }
        });
    }

    /* renamed from: a */
    public FindAccountResultDialogFragment m10660a(AbstractC5454b bVar) {
        this.f29797b = bVar;
        return this;
    }

    /* renamed from: com.niming.weipa.ui.find_account.dialog_fragment.FindAccountResultDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5453a {

        /* renamed from: a */
        private CharSequence f29811a;

        /* renamed from: b */
        private CharSequence f29812b;

        /* renamed from: c */
        private boolean f29813c;

        /* renamed from: d */
        private boolean f29814d;

        /* renamed from: e */
        private boolean f29815e;

        /* renamed from: f */
        private float f29816f = 0.5f;

        /* renamed from: g */
        private int f29817g;

        /* renamed from: a */
        public C5453a m10655a(int i) {
            this.f29817g = i;
            return this;
        }

        /* renamed from: a */
        public C5453a m10652a(boolean z) {
            this.f29813c = z;
            return this;
        }

        /* renamed from: a */
        public C5453a m10653a(CharSequence charSequence) {
            this.f29811a = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5453a m10650b(CharSequence charSequence) {
            this.f29812b = charSequence;
            return this;
        }

        /* renamed from: b */
        public C5453a m10649b(boolean z) {
            this.f29814d = z;
            return this;
        }

        /* renamed from: c */
        public C5453a m10647c(boolean z) {
            this.f29815e = z;
            return this;
        }

        /* renamed from: a */
        public C5453a m10656a(float f) {
            this.f29816f = f;
            return this;
        }

        /* renamed from: a */
        public FindAccountResultDialogFragment m10657a() {
            return FindAccountResultDialogFragment.m10658b(this);
        }
    }
}
