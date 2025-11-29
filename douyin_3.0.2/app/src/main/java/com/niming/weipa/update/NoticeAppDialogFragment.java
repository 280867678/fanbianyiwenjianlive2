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
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class NoticeAppDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f28990b;

    /* renamed from: c */
    AbstractC5464a f28991c;

    /* renamed from: d */
    private CharSequence f28992d;

    /* renamed from: e */
    private String f28993e;

    /* renamed from: f */
    private String f28994f;

    /* renamed from: g */
    private String f28995g;

    /* renamed from: h */
    private boolean f28996h = true;

    /* renamed from: i */
    private boolean f28997i = true;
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
    public interface AbstractC5464a {
        /* renamed from: a */
        void mo6587a();

        /* renamed from: b */
        void mo6586b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_notice_message;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6592a(CharSequence charSequence) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6591a(CharSequence charSequence, boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("message", charSequence);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppDialogFragment noticeAppDialogFragment = new NoticeAppDialogFragment();
        noticeAppDialogFragment.setArguments(bundle);
        return noticeAppDialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6590a(String str, String str2) {
        return m6589a("温馨提示", "System Tips", str, str2);
    }

    /* renamed from: a */
    public static NoticeAppDialogFragment m6589a(String str, String str2, CharSequence charSequence, String str3) {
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

    /* renamed from: c */
    public void m6588c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28996h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28997i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f28992d = bundle.getCharSequence("message");
        this.f28993e = bundle.getString("title");
        this.f28994f = bundle.getString("enTitle");
        this.f28995g = bundle.getString("sureText");
        this.f28996h = bundle.getBoolean("isCancelAble");
        this.f28997i = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28990b = ButterKnife.m30466a(this, view);
        this.tvDesText.setText(this.f28992d);
        this.tvDesText.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvDesText.setHighlightColor(0);
        if (!TextUtils.isEmpty(this.f28994f)) {
            this.tvEnTitle.setText(this.f28994f);
        }
        if (!TextUtils.isEmpty(this.f28993e)) {
            this.tvTitle.setText(this.f28993e);
        }
        if (!TextUtils.isEmpty(this.f28995g)) {
            this.tvUpdateBtn.setText(this.f28995g);
        }
    }

    /* renamed from: a */
    public void m6594a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f28990b.unbind();
    }

    @OnClick({R.id.fl_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.fl_update_btn) {
            AbstractC5464a aVar = this.f28991c;
            if (aVar != null) {
                aVar.mo6587a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.iv_notice_close) {
            AbstractC5464a aVar2 = this.f28991c;
            if (aVar2 != null) {
                aVar2.mo6586b();
            }
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: a */
    public void m6593a(AbstractC5464a aVar) {
        this.f28991c = aVar;
    }
}
