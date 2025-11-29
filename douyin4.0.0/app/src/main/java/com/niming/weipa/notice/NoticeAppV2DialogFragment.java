package com.niming.weipa.notice;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.niming.weipa.model.NoticeMessage;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class NoticeAppV2DialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    Unbinder f29372a;

    /* renamed from: b */
    AbstractC5269a f29373b;

    /* renamed from: d */
    private ArrayList<NoticeMessage> f29374d;

    /* renamed from: e */
    private String f29375e;

    /* renamed from: f */
    private String f29376f;

    /* renamed from: g */
    private String f29377g;

    /* renamed from: h */
    private String f29378h;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.rl_top)
    CardView rlTop;
    @BindView(R.id.tvNoticeContent)
    TextView tvNoticeContent;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    /* renamed from: i */
    private boolean f29379i = true;

    /* renamed from: j */
    private boolean f29380j = true;

    /* renamed from: com.niming.weipa.notice.NoticeAppV2DialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5269a {
        /* renamed from: a */
        void m11089a();

        /* renamed from: b */
        void m11088b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.4f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_notice_message_v2;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m11090a(ArrayList<NoticeMessage> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("messages", arrayList);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m11092a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m11091a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str2);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        bundle.putString("title", str);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: a */
    public void m11095a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f29379i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f29380j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f29374d = (ArrayList) bundle.getSerializable("messages");
        this.f29375e = bundle.getString("title");
        this.f29376f = bundle.getString("noticeContent");
        this.f29377g = bundle.getString("enTitle");
        this.f29378h = bundle.getString("sureText");
        this.f29379i = bundle.getBoolean("isCancelAble");
        this.f29380j = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f29372a = ButterKnife.m34323a(this, view);
        this.tvNoticeContent.setText(this.f29376f);
        if (!TextUtils.isEmpty(this.f29375e)) {
            this.tvTitle.setText(this.f29375e);
        }
    }

    /* renamed from: a */
    public void m11094a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f29372a.unbind();
    }

    @OnClick({R.id.tv_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_notice_close) {
            AbstractC5269a aVar = this.f29373b;
            if (aVar != null) {
                aVar.m11088b();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tv_update_btn) {
            AbstractC5269a aVar2 = this.f29373b;
            if (aVar2 != null) {
                aVar2.m11089a();
            }
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: a */
    public void m11093a(AbstractC5269a aVar) {
        this.f29373b = aVar;
    }
}
