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
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class NoticeAppDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    Unbinder f32477a;

    /* renamed from: b */
    AbstractC6501a f32478b;

    /* renamed from: d */
    private CharSequence f32479d;

    /* renamed from: e */
    private String f32480e;

    /* renamed from: f */
    private String f32481f;

    /* renamed from: g */
    private String f32482g;

    /* renamed from: h */
    private boolean f32483h = true;

    /* renamed from: i */
    private boolean f32484i = true;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.rl_top)
    CardView rlTop;
    @BindView(R.id.tv_des_text)
    TextView tvDesText;
    @BindView(R.id.tv_en_title)
    TextView tvEnTitle;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.fl_update_btn)
    TextView tvUpdateBtn;

    /* renamed from: com.niming.weipa.update.NoticeAppDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6501a {
        /* renamed from: a */
        void mo6762a();

        /* renamed from: b */
        void mo6761b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_notice_message;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6766a(CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6765a(CharSequence charSequence, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6764a(String str, String str2) {
        return m6763a("温馨提示", "System Tips", str, str2);
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6763a(String str, String str2, CharSequence charSequence, String str3) {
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

    /* renamed from: a */
    public void m6769a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32483h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32484i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f32479d = bundle.getCharSequence("message");
        this.f32480e = bundle.getString("title");
        this.f32481f = bundle.getString("enTitle");
        this.f32482g = bundle.getString("sureText");
        this.f32483h = bundle.getBoolean("isCancelAble");
        this.f32484i = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32477a = ButterKnife.m34323a(this, view);
        this.tvDesText.setText(this.f32479d);
        this.tvDesText.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvDesText.setHighlightColor(0);
        if (!TextUtils.isEmpty(this.f32481f)) {
            this.tvEnTitle.setText(this.f32481f);
        }
        if (!TextUtils.isEmpty(this.f32480e)) {
            this.tvTitle.setText(this.f32480e);
        }
        if (!TextUtils.isEmpty(this.f32482g)) {
            this.tvUpdateBtn.setText(this.f32482g);
        }
    }

    /* renamed from: a */
    public void m6768a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f32477a.unbind();
    }

    @OnClick({R.id.fl_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.fl_update_btn) {
            AbstractC6501a aVar = this.f32478b;
            if (aVar != null) {
                aVar.mo6762a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.iv_notice_close) {
            AbstractC6501a aVar2 = this.f32478b;
            if (aVar2 != null) {
                aVar2.mo6761b();
            }
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: a */
    public void m6767a(AbstractC6501a aVar) {
        this.f32478b = aVar;
    }
}
