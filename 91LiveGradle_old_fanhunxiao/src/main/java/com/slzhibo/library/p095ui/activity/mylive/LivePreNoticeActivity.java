package com.slzhibo.library.p095ui.activity.mylive;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LivePreNoticeEntity;
import com.slzhibo.library.p095ui.presenter.LivePreNoticePresenter;
import com.slzhibo.library.p095ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p095ui.view.iview.ILivePreNoticeView;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.live.SimpleRxObserver;

/* renamed from: com.slzhibo.library.ui.activity.mylive.LivePreNoticeActivity */
public class LivePreNoticeActivity extends BaseActivity<LivePreNoticePresenter> implements ILivePreNoticeView {
    private EditText etContent;
    private TextView tvCurrentPre;
    private TextView tvNewPre;
    private TextView tvSave;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public LivePreNoticePresenter createPresenter() {
        return new LivePreNoticePresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_live_pre_notice;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R$string.fq_my_live_pre_notice);
        this.etContent = (EditText) findViewById(R$id.et_content);
        this.tvCurrentPre = (TextView) findViewById(R$id.tv_current_pre);
        this.tvNewPre = (TextView) findViewById(R$id.tv_new_pre);
        this.tvSave = (TextView) findViewById(R$id.tv_save);
        ((LivePreNoticePresenter) this.mPresenter).getDataList();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        RxTextView.textChanges(this.etContent).map($$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A.INSTANCE).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Boolean>() {
            /* class com.slzhibo.library.p095ui.activity.mylive.LivePreNoticeActivity.C30531 */

            public void accept(Boolean bool) {
                LivePreNoticeActivity.this.tvSave.setEnabled(bool.booleanValue());
            }
        });
        this.tvSave.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$LivePreNoticeActivity$H_OU22YdWSAybg_FD_cBTAcACm8 */

            public final void onClick(View view) {
                LivePreNoticeActivity.this.lambda$initListener$2$LivePreNoticeActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$2$LivePreNoticeActivity(View view) {
        String trim = this.etContent.getText().toString().trim();
        if (EmojiFilter.containsEmoji(trim)) {
            showToast(R$string.fq_no_emoji_search);
        } else if (trim.length() < 5) {
            showToast(R$string.fq_my_live_pre_notice_chat_short_tips);
        } else if (trim.length() > 25) {
            showToast(R$string.fq_my_live_pre_notice_chat_long_tips);
        } else {
            SureCancelDialog.newInstance(getString(R$string.fq_my_live_sure_submit_pre_notice), new View.OnClickListener(trim) {
                /* class com.slzhibo.library.p095ui.activity.mylive.$$Lambda$LivePreNoticeActivity$m8R8IJrfe4LSvQScalXBzPvXdQI */
                private final /* synthetic */ String f$1;

                {
                    this.f$1 = r2;
                }

                public final void onClick(View view) {
                    LivePreNoticeActivity.this.lambda$null$1$LivePreNoticeActivity(this.f$1, view);
                }
            }).show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$1$LivePreNoticeActivity(String str, View view) {
        ((LivePreNoticePresenter) this.mPresenter).onSaveContent(str);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.ILivePreNoticeView
    public void onDataSuccess(LivePreNoticeEntity livePreNoticeEntity) {
        if (livePreNoticeEntity != null) {
            if (!TextUtils.isEmpty(livePreNoticeEntity.useLiveHerald)) {
                this.tvCurrentPre.setText(getString(R$string.fq_my_live_current_pre_notice_tips, new Object[]{livePreNoticeEntity.useLiveHerald}));
            } else {
                this.tvCurrentPre.setText(R$string.fq_my_live_no_current_pre_notice_tips);
            }
            if (!TextUtils.isEmpty(livePreNoticeEntity.auditLiveHerald)) {
                this.tvNewPre.setText(getString(R$string.fq_my_live_new_pre_notice_tips, new Object[]{livePreNoticeEntity.auditLiveHerald}));
            }
        }
    }

    @Override // com.slzhibo.library.p095ui.view.iview.ILivePreNoticeView
    public void onSaveSuccess() {
        showToast(R$string.fq_submit_suc);
        this.etContent.setText("");
        ((LivePreNoticePresenter) this.mPresenter).getDataList();
    }
}
