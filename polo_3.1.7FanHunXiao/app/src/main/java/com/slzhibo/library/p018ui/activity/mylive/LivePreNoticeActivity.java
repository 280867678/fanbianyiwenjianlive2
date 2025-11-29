package com.slzhibo.library.p018ui.activity.mylive;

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
import com.slzhibo.library.p018ui.activity.mylive.LivePreNoticeActivity;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p067e.p304t.p305a.p316h.p317a.p320c.C5008f1;
import p067e.p304t.p305a.p316h.p327e.LivePreNoticePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ILivePreNoticeView;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.EmojiFilter;
import p481f.p482a.Observer;

/* renamed from: com.slzhibo.library.ui.activity.mylive.LivePreNoticeActivity */
/* loaded from: classes2.dex */
public class LivePreNoticeActivity extends BaseActivity<LivePreNoticePresenter> implements ILivePreNoticeView {

    /* renamed from: n */
    public EditText f5328n;

    /* renamed from: o */
    public TextView f5329o;

    /* renamed from: p */
    public TextView f5330p;

    /* renamed from: q */
    public TextView f5331q;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.LivePreNoticeActivity$a */
    /* loaded from: classes2.dex */
    public class C2143a extends SimpleRxObserver<Boolean> {
        public C2143a() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LivePreNoticeActivity.this.f5331q.setEnabled(bool.booleanValue());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_live_pre_notice;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        RxTextView.m2837a(this.f5328n).m484c(C5008f1.f17886b).m508a(bindToLifecycle()).mo118a((Observer) new C2143a());
        this.f5331q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LivePreNoticeActivity.this.m17461a(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_pre_notice);
        this.f5328n = (EditText) findViewById(R$id.et_content);
        this.f5329o = (TextView) findViewById(R$id.tv_current_pre);
        this.f5330p = (TextView) findViewById(R$id.tv_new_pre);
        this.f5331q = (TextView) findViewById(R$id.tv_save);
        ((LivePreNoticePresenter) this.f4602d).m3883i();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ILivePreNoticeView
    /* renamed from: p */
    public void mo3159p() {
        m18393j(R$string.fq_submit_suc);
        this.f5328n.setText("");
        ((LivePreNoticePresenter) this.f4602d).m3883i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public LivePreNoticePresenter mo17085z() {
        return new LivePreNoticePresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17461a(View view) {
        final String trim = this.f5328n.getText().toString().trim();
        if (EmojiFilter.m1470a(trim)) {
            m18393j(R$string.fq_no_emoji_search);
        } else if (trim.length() < 5) {
            m18393j(R$string.fq_my_live_pre_notice_chat_short_tips);
        } else if (trim.length() > 25) {
            m18393j(R$string.fq_my_live_pre_notice_chat_long_tips);
        } else {
            SureCancelDialog.m14655a(getString(R$string.fq_my_live_sure_submit_pre_notice), new View.OnClickListener() { // from class: e.t.a.h.a.c.g1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LivePreNoticeActivity.this.m17458a(trim, view2);
                }
            }).show(getSupportFragmentManager());
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17458a(String str, View view) {
        ((LivePreNoticePresenter) this.f4602d).m3885a(str);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ILivePreNoticeView
    /* renamed from: a */
    public void mo3160a(LivePreNoticeEntity livePreNoticeEntity) {
        if (livePreNoticeEntity != null) {
            if (!TextUtils.isEmpty(livePreNoticeEntity.useLiveHerald)) {
                this.f5329o.setText(getString(R$string.fq_my_live_current_pre_notice_tips, new Object[]{livePreNoticeEntity.useLiveHerald}));
            } else {
                this.f5329o.setText(R$string.fq_my_live_no_current_pre_notice_tips);
            }
            if (!TextUtils.isEmpty(livePreNoticeEntity.auditLiveHerald)) {
                this.f5330p.setText(getString(R$string.fq_my_live_new_pre_notice_tips, new Object[]{livePreNoticeEntity.auditLiveHerald}));
            }
        }
    }
}
