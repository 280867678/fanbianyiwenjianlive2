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
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.NoticeMessage;
import com.niming.weipa.utils.CommonExt;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class NoticeAppV2DialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f27080b;

    /* renamed from: c */
    AbstractC4850a f27081c;

    /* renamed from: d */
    private ArrayList<NoticeMessage> f27082d;

    /* renamed from: e */
    private String f27083e;

    /* renamed from: f */
    private String f27084f;

    /* renamed from: g */
    private String f27085g;

    /* renamed from: h */
    private String f27086h;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.rl_top)
    CardView rlTop;
    @BindView(R.id.tvNoticeContent)
    TextView tvNoticeContent;
    @BindView(R.id.tvOfficialSite)
    TextView tvOfficialSite;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    /* renamed from: i */
    private boolean f27087i = true;

    /* renamed from: j */
    private boolean f27088j = true;

    /* renamed from: com.niming.weipa.notice.NoticeAppV2DialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4850a {
        /* renamed from: a */
        void m8771a();

        /* renamed from: b */
        void m8770b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.4f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_notice_message_v2;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m8773a(ArrayList<NoticeMessage> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("messages", arrayList);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m8775a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: a */
    public static NoticeAppV2DialogFragment m8774a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("noticeContent", str2);
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        bundle.putString("title", str);
        NoticeAppV2DialogFragment noticeAppV2DialogFragment = new NoticeAppV2DialogFragment();
        noticeAppV2DialogFragment.setArguments(bundle);
        return noticeAppV2DialogFragment;
    }

    /* renamed from: c */
    public void m8772c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f27087i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f27088j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f27082d = (ArrayList) bundle.getSerializable("messages");
        this.f27083e = bundle.getString("title");
        this.f27084f = bundle.getString("noticeContent");
        this.f27085g = bundle.getString("enTitle");
        this.f27086h = bundle.getString("sureText");
        this.f27087i = bundle.getBoolean("isCancelAble");
        this.f27088j = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27080b = ButterKnife.m30466a(this, view);
        this.tvNoticeContent.setText(this.f27084f);
        this.tvOfficialSite.setText(CommonExt.m6448c());
        if (!TextUtils.isEmpty(this.f27083e)) {
            this.tvTitle.setText(this.f27083e);
        }
    }

    /* renamed from: a */
    public void m8777a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f27080b.unbind();
    }

    @OnClick({R.id.tv_update_btn, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_notice_close) {
            AbstractC4850a aVar = this.f27081c;
            if (aVar != null) {
                aVar.m8770b();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tv_update_btn) {
            AbstractC4850a aVar2 = this.f27081c;
            if (aVar2 != null) {
                aVar2.m8771a();
            }
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: a */
    public void m8776a(AbstractC4850a aVar) {
        this.f27081c = aVar;
    }
}
