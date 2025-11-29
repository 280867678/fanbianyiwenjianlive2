package com.niming.weipa.p274ui.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;

/* renamed from: com.niming.weipa.ui.setting.FeedbackActivity */
/* loaded from: classes2.dex */
public class FeedbackActivity extends BaseActivity {
    @BindView(R.id.et_feedback_content)
    EditText etFeedbackContent;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_commit)
    TextView tvCommit;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_feedback;
    }

    /* renamed from: a */
    public static void m6846a(Context context) {
        context.startActivity(new Intent(context, FeedbackActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "意见反馈");
    }

    @OnClick({R.id.tv_commit})
    public void onViewClicked() {
        String obj = this.etFeedbackContent.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            m6845a(obj);
        }
    }

    /* renamed from: a */
    private void m6845a(String str) {
        HttpHelper.m9008a().m8994a(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.setting.FeedbackActivity.1
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ToastUtils.m26597a("已收到你的反馈");
                    FeedbackActivity.this.finish();
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        }.setLoadingListener(this, "提交中"));
    }
}
