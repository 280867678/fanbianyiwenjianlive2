package com.niming.weipa.update;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class NoticeAppDialogFragment extends BaseDialogFragment {
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    Unbinder q0;
    private CharSequence r0;
    @BindView(R.id.rl_top)
    CardView rlTop;
    private String s0;
    private String t0;
    @BindView(R.id.tv_des_text)
    TextView tvDesText;
    @BindView(R.id.tv_en_title)
    TextView tvEnTitle;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.fl_update_btn)
    TextView tvUpdateBtn;
    private String u0;
    private boolean v0 = true;
    private boolean w0 = true;
    a x0;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();
    }

    public static NoticeAppDialogFragment a(CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), NoticeAppDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_notice_message;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.v0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.w0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
    }

    @OnClick({R.id.fl_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.fl_update_btn) {
            a aVar = this.x0;
            if (aVar != null) {
                aVar.b();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.iv_notice_close) {
            a aVar2 = this.x0;
            if (aVar2 != null) {
                aVar2.a();
            }
            dismissAllowingStateLoss();
        }
    }

    public static NoticeAppDialogFragment a(CharSequence charSequence, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    public static NoticeAppDialogFragment a(String str, String str2) {
        return a("温馨提示", "System Tips", str, str2);
    }

    public static NoticeAppDialogFragment a(String str, String str2, CharSequence charSequence, String str3) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("title", str);
        bundle.putSerializable("enTitle", str2);
        bundle.putCharSequence("message", charSequence);
        bundle.putSerializable("sureText", str3);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.r0 = bundle.getCharSequence("message");
        this.s0 = bundle.getString("title");
        this.t0 = bundle.getString("enTitle");
        this.u0 = bundle.getString("sureText");
        this.v0 = bundle.getBoolean("isCancelAble");
        this.w0 = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
        this.tvDesText.setText(this.r0);
        this.tvDesText.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvDesText.setHighlightColor(0);
        if (!TextUtils.isEmpty(this.t0)) {
            this.tvEnTitle.setText(this.t0);
        }
        if (!TextUtils.isEmpty(this.s0)) {
            this.tvTitle.setText(this.s0);
        }
        if (!TextUtils.isEmpty(this.u0)) {
            this.tvUpdateBtn.setText(this.u0);
        }
    }

    public void a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
    }

    public void a(a aVar) {
        this.x0 = aVar;
    }
}
