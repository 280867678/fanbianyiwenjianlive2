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
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class NoticeAppV2DialogFragment extends BaseDialogFragment {
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    Unbinder q0;
    private ArrayList<NoticeMessage> r0;
    @BindView(R.id.rl_top)
    CardView rlTop;
    private String s0;
    private String t0;
    @BindView(R.id.tvNoticeContent)
    TextView tvNoticeContent;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    private String u0;
    private String v0;
    private boolean w0 = true;
    private boolean x0 = true;
    a y0;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();
    }

    public static NoticeAppV2DialogFragment a(ArrayList<NoticeMessage> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("messages", arrayList);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), NoticeAppV2DialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_notice_message_v2;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.4f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.w0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.x0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
    }

    @OnClick({R.id.tv_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_notice_close) {
            a aVar = this.y0;
            if (aVar != null) {
                aVar.a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tv_update_btn) {
            a aVar2 = this.y0;
            if (aVar2 != null) {
                aVar2.b();
            }
            dismissAllowingStateLoss();
        }
    }

    public static NoticeAppV2DialogFragment a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    public static NoticeAppV2DialogFragment a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str2);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        bundle.putString("title", str);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.r0 = (ArrayList) bundle.getSerializable("messages");
        this.s0 = bundle.getString("title");
        this.t0 = bundle.getString("noticeContent");
        this.u0 = bundle.getString("enTitle");
        this.v0 = bundle.getString("sureText");
        this.w0 = bundle.getBoolean("isCancelAble");
        this.x0 = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
        this.tvNoticeContent.setText(this.t0);
        if (!TextUtils.isEmpty(this.s0)) {
            this.tvTitle.setText(this.s0);
        }
    }

    public void a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
    }

    public void a(a aVar) {
        this.y0 = aVar;
    }
}
