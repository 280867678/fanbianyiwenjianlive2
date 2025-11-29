package com.niming.weipa.ui.find_account.dialog_fragment;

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
public class FindAccountResultDialogFragment extends BaseDialogFragment {
    public static final int D0 = 2;
    private float A0;
    private int B0;
    c C0;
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
            FindAccountResultDialogFragment findAccountResultDialogFragment = FindAccountResultDialogFragment.this;
            c cVar = findAccountResultDialogFragment.C0;
            if (cVar != null) {
                cVar.a(findAccountResultDialogFragment.x0);
            }
            FindAccountResultDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8552a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f8553b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8554c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8555d;
        private boolean e;
        private float f = 0.5f;
        private int g;

        public b a(int i) {
            this.g = i;
            return this;
        }

        public b b(CharSequence charSequence) {
            this.f8552a = charSequence;
            return this;
        }

        public b c(boolean z) {
            this.f8554c = z;
            return this;
        }

        public b a(CharSequence charSequence) {
            this.f8553b = charSequence;
            return this;
        }

        public b b(boolean z) {
            this.e = z;
            return this;
        }

        public b a(boolean z) {
            this.f8555d = z;
            return this;
        }

        public b a(float f) {
            this.f = f;
            return this;
        }

        public FindAccountResultDialogFragment a() {
            return FindAccountResultDialogFragment.b(this);
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FindAccountResultDialogFragment b(b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("title", bVar.f8552a);
        bundle.putCharSequence("desc", bVar.f8553b);
        bundle.putBoolean(j.f3202c, bVar.f8554c);
        bundle.putFloat("dimamount", bVar.f);
        bundle.putInt("findType", bVar.g);
        bundle.putBoolean("isCancelableOutside", bVar.e);
        bundle.putBoolean("isCancelable", bVar.f8555d);
        FindAccountResultDialogFragment findAccountResultDialogFragment = new FindAccountResultDialogFragment();
        findAccountResultDialogFragment.setArguments(bundle);
        return findAccountResultDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), FindAccountResultDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_find_account_result;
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
            this.B0 = bundle.getInt("findType");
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
            this.u0.setBackground(androidx.core.content.c.c(getActivity(), R.drawable.bg_dialog_fragment_find_account_result_success));
            this.t0.setImageDrawable(androidx.core.content.c.c(getActivity(), R.drawable.icon_find_account_success));
            if (this.B0 != 2) {
                if (TextUtils.isEmpty(this.v0)) {
                    this.v0 = "恭喜找回成功";
                }
                if (TextUtils.isEmpty(this.w0)) {
                    this.w0 = "您的账号信息已恢复";
                }
                this.s0.setText("朕知道了");
            } else {
                this.v0 = "身份卡识别成功";
                this.w0 = "您的账号信息已恢复";
                this.s0.setText("前往查看");
            }
        } else {
            this.u0.setBackground(androidx.core.content.c.c(getActivity(), R.drawable.bg_dialog_fragment_find_account_result_failed));
            this.t0.setImageDrawable(androidx.core.content.c.c(getActivity(), R.drawable.icon_find_account_error));
            if (this.B0 != 2) {
                if (TextUtils.isEmpty(this.v0)) {
                    this.v0 = "很遗憾找回失败";
                }
                if (TextUtils.isEmpty(this.w0)) {
                    this.w0 = "该手机号未绑定过抖阴\n请输入曾绑定的手机号码";
                }
                this.s0.setText("重新找回");
            } else {
                this.v0 = "身份卡找回失败";
                if (TextUtils.isEmpty(this.w0)) {
                    this.w0 = "请重新扫描/上传身份卡";
                }
                this.s0.setText("重新识别");
            }
        }
        this.q0.setText(this.v0);
        this.r0.setText(this.w0);
        this.s0.setOnClickListener(new a());
    }

    public FindAccountResultDialogFragment a(c cVar) {
        this.C0 = cVar;
        return this;
    }
}
