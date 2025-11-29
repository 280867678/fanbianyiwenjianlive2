package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.p018ui.activity.mylive.AwardDetailActivity;
import com.slzhibo.library.p018ui.adapter.LeaveMessageAdapter;
import com.slzhibo.library.p018ui.view.dialog.AddAddressDialog;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.p018ui.view.headview.LeaveMsgHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p067e.p304t.p305a.p316h.p317a.p320c.C5010g;
import p067e.p304t.p305a.p316h.p327e.AwardDetailPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.SoftKeyboardUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity */
/* loaded from: classes2.dex */
public class AwardDetailActivity extends BaseActivity<AwardDetailPresenter> implements IAwardDetailView {

    /* renamed from: n */
    public String f5205n;

    /* renamed from: o */
    public TextView f5206o;

    /* renamed from: p */
    public EditText f5207p;

    /* renamed from: q */
    public SmartRefreshLayout f5208q;

    /* renamed from: r */
    public RecyclerView f5209r;

    /* renamed from: s */
    public LeaveMsgHeadView f5210s;

    /* renamed from: t */
    public AwardDetailEntity f5211t;

    /* renamed from: v */
    public LeaveMessageAdapter f5213v;

    /* renamed from: u */
    public List<MessageDetailEntity> f5212u = new ArrayList();

    /* renamed from: w */
    public boolean f5214w = true;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2119a implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$a$a */
        /* loaded from: classes2.dex */
        public class C2120a implements AddAddressDialog.AbstractC2411c {
            public C2120a() {
            }

            @Override // com.slzhibo.library.p018ui.view.dialog.AddAddressDialog.AbstractC2411c
            /* renamed from: a */
            public void mo15913a(String str) {
                ((AwardDetailPresenter) AwardDetailActivity.this.f4602d).m3788a(AwardDetailActivity.this.f5205n, str);
            }
        }

        public View$OnClickListenerC2119a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AwardDetailActivity.this.f5214w) {
                AddAddressDialog.m15917a(new C2120a()).show(AwardDetailActivity.this.getSupportFragmentManager());
            } else if (AwardDetailActivity.this.f5211t != null) {
                String winningStatus = AwardDetailActivity.this.f5211t.getWinningStatus();
                char c = 65535;
                int hashCode = winningStatus.hashCode();
                if (hashCode != 48) {
                    if (hashCode == 49 && winningStatus.equals("1")) {
                        c = 1;
                    }
                } else if (winningStatus.equals("0")) {
                    c = 0;
                }
                if (c == 0) {
                    AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
                    awardDetailActivity.m17604j(awardDetailActivity.f4601c.getString(R$string.fq_hd_pls_add_address));
                } else if (c == 1) {
                    AwardDetailActivity.this.m17595n0();
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$b */
    /* loaded from: classes2.dex */
    public class C2121b implements OnRefreshLoadMoreListener {
        public C2121b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f4606h++;
            ((AwardDetailPresenter) awardDetailActivity.f4602d).m3790a(AwardDetailActivity.this.f5205n, AwardDetailActivity.this.f4606h, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f4606h = 1;
            awardDetailActivity.m17611f(false);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$c */
    /* loaded from: classes2.dex */
    public class C2122c implements StateView.AbstractC2856e {
        public C2122c() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f4606h = 1;
            awardDetailActivity.m17611f(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2123d implements View.OnClickListener {
        public View$OnClickListenerC2123d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AwardDetailActivity.this.m17595n0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$e */
    /* loaded from: classes2.dex */
    public class C2124e implements TextView.OnEditorActionListener {
        public C2124e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return true;
            }
            AwardDetailActivity.this.m17604j(AwardDetailActivity.this.f5207p.getText().toString().trim());
            return true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$f */
    /* loaded from: classes2.dex */
    public class C2125f extends SimpleRxObserver<Boolean> {
        public C2125f() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            AwardDetailActivity.this.f5213v.notifyDataSetChanged();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2126g implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$g$a */
        /* loaded from: classes2.dex */
        public class C2127a implements ResultCallBack<Object> {
            public C2127a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
                awardDetailActivity.m17604j(awardDetailActivity.f4601c.getString(R$string.fq_hd_prize_deliver_tips));
                AwardDetailActivity.this.m17601k0();
                AwardDetailActivity.this.f5210s.m14522a(AwardDetailActivity.this.f5214w, "2");
                AwardDetailActivity.this.m17597m0();
            }
        }

        public View$OnClickListenerC2126g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AwardDetailPresenter) AwardDetailActivity.this.f4602d).m3781b(AwardDetailActivity.this.f5205n, new C2127a());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_award_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        super.mo17295C();
        this.f4603e.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5206o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardDetailActivity.this.m17622a(view);
            }
        });
        this.f5210s.setAddressOnClickListener(new View$OnClickListenerC2119a());
        this.f5208q.setOnRefreshLoadMoreListener(new C2121b());
        this.f4604f.setOnRetryClickListener(new C2122c());
        this.f5213v.setOnGivenPrizeClickListener(new View$OnClickListenerC2123d());
        this.f5207p.setOnEditorActionListener(new C2124e());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: d */
    public void mo3124d(int i, String str) {
    }

    /* renamed from: h0 */
    public final void m17608h0() {
        this.f5210s = new LeaveMsgHeadView(this.f4601c);
        this.f5213v = new LeaveMessageAdapter(this.f5212u);
        this.f5209r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5209r.setHasFixedSize(true);
        this.f5209r.addItemDecoration(new RVDividerListMsg(this.f4601c, 17170445));
        this.f5213v.bindToRecyclerView(this.f5209r);
        this.f5209r.setAdapter(this.f5213v);
        this.f5213v.addHeaderView(this.f5210s);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: i */
    public void mo3122i(int i, String str) {
    }

    /* renamed from: i0 */
    public final boolean m17606i0() {
        AwardDetailEntity awardDetailEntity = this.f5211t;
        if (awardDetailEntity == null) {
            return false;
        }
        return TextUtils.equals(awardDetailEntity.getWinningStatus(), "1") || TextUtils.equals(this.f5211t.getWinningStatus(), "2");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        final String stringExtra = intent.getStringExtra(ConstantUtils.RESULT_ITEM);
        this.f5205n = intent.getStringExtra(ConstantUtils.RESULT_ID);
        this.f5214w = intent.getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.f5214w) {
            m18408a(stringExtra, getString(R$string.fq_hd_appeal), new View.OnClickListener() { // from class: e.t.a.h.a.c.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AwardDetailActivity.this.m17618a(stringExtra, view);
                }
            });
        } else {
            m18401d(stringExtra);
        }
        this.f5207p = (EditText) findViewById(R$id.et_input_message);
        this.f5206o = (TextView) findViewById(R$id.tv_send_btn);
        this.f5209r = (RecyclerView) findViewById(R$id.rv_msg_detail_list);
        this.f5208q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17608h0();
        m17611f(true);
    }

    /* renamed from: j0 */
    public final boolean m17603j0() {
        AwardDetailEntity awardDetailEntity = this.f5211t;
        if (awardDetailEntity == null) {
            return true;
        }
        return C5991i.m1493a((Object) new Date(NumberUtils.string2long(awardDetailEntity.getWinningTime()) * 1000), (Object) new Date()) > 7;
    }

    /* renamed from: k0 */
    public final void m17601k0() {
        Observable.m503a(this.f5213v.getData()).m484c(C5010g.f17888b).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2125f());
    }

    /* renamed from: l0 */
    public final void m17599l0() {
    }

    /* renamed from: m0 */
    public final void m17597m0() {
        EventBus.m309d().m320a(new AwardDetailEvent());
    }

    /* renamed from: n0 */
    public final void m17595n0() {
        SureCancelDialog.m14652a(this.f4601c.getString(R$string.fq_hd_ensure_give_prize), this.f4601c.getString(R$string.fq_hd_ensure_give_prize_content), this.f4601c.getString(R$string.fq_btn_cancel), this.f4601c.getString(R$string.fq_hd_has_given_award), R$color.fq_text_black, new View$OnClickListenerC2126g()).show(getSupportFragmentManager());
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m17615c(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessageDetailEntity messageDetailEntity = (MessageDetailEntity) it.next();
            if (messageDetailEntity.getType() == 290) {
                messageDetailEntity.setSelected(true);
            }
        }
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: b */
    public void mo3125b(List<MessageDetailEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5213v.setNewData(list);
            if (!TextUtils.isEmpty(this.f5211t.getAddress()) && m17606i0()) {
                this.f5213v.addData(0, (int) ((AwardDetailPresenter) this.f4602d).m3786a(this.f5211t.getUserId(), this.f5211t.getAddress(), this.f5211t.getSaveAddressTime(), TextUtils.equals(this.f5211t.getWinningStatus(), "2"), this.f5214w));
            }
            m17599l0();
        } else {
            this.f5213v.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5208q, z, z2);
    }

    /* renamed from: f */
    public final void m17611f(boolean z) {
        ((AwardDetailPresenter) this.f4602d).m3795a(this.f4604f, this.f5205n, z);
    }

    /* renamed from: j */
    public final void m17604j(String str) {
        AwardDetailEntity awardDetailEntity;
        if (!TextUtils.isEmpty(str) && (awardDetailEntity = this.f5211t) != null) {
            ((AwardDetailPresenter) this.f4602d).m3787a(awardDetailEntity.getWinningRecordId(), str, this.f5214w ? this.f5211t.getAnchorId() : this.f5211t.getUserId());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AwardDetailPresenter mo17085z() {
        return new AwardDetailPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: f */
    public void mo3123f(int i, String str) {
        m18393j(R$string.fq_hd_add_address_failure);
    }

    /* renamed from: a */
    public /* synthetic */ void m17618a(String str, View view) {
        AwardDetailEntity awardDetailEntity = this.f5211t;
        if (awardDetailEntity != null) {
            ((AwardDetailPresenter) this.f4602d).m3789a(awardDetailEntity.getWinningRecordId(), new p067e.p304t.p305a.p316h.p317a.p320c.AwardDetailActivity(this, str));
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17622a(View view) {
        m17604j(this.f5207p.getText().toString().trim());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: a */
    public void mo3127a(MessageDetailEntity messageDetailEntity) {
        m18393j(R$string.fq_hd_add_address_success);
        this.f5213v.addData((LeaveMessageAdapter) messageDetailEntity);
        this.f5210s.m14522a(this.f5214w, "1");
        m17597m0();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: b */
    public void mo3126b(MessageDetailEntity messageDetailEntity) {
        this.f5207p.setText("");
        this.f5213v.addData((LeaveMessageAdapter) messageDetailEntity);
        SoftKeyboardUtils.m1634a(this.f4600b);
        m17599l0();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardDetailView
    /* renamed from: a */
    public void mo3128a(AwardDetailEntity awardDetailEntity) {
        this.f5211t = awardDetailEntity;
        this.f5210s.m14523a(this.f5214w, awardDetailEntity);
        ((AwardDetailPresenter) this.f4602d).f18347e = this.f5214w ? this.f5211t.getAnchorAvatar() : awardDetailEntity.getUserAvatar();
        boolean z = true;
        this.f4606h = 1;
        ((AwardDetailPresenter) this.f4602d).m3790a(this.f5205n, this.f4606h, true);
        EditText editText = this.f5207p;
        if (!TextUtils.equals("0", this.f5211t.getWinningStatus()) && !TextUtils.equals("1", this.f5211t.getWinningStatus())) {
            z = false;
        }
        editText.setEnabled(z);
    }
}
