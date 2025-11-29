package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkApplyAdapter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.YYLinkEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.p325d.YYLinkCallback;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog */
/* loaded from: classes2.dex */
public class YYLinkSendApplyDialog extends BaseBottomDialogFragment {

    /* renamed from: B */
    public YYLinkApplyEntity f7619B;

    /* renamed from: C */
    public YYLinkCallback f7620C;

    /* renamed from: D */
    public Disposable f7621D;

    /* renamed from: E */
    public long f7622E;

    /* renamed from: F */
    public long f7623F;

    /* renamed from: f */
    public View f7624f;

    /* renamed from: g */
    public View f7625g;

    /* renamed from: h */
    public TextView f7626h;

    /* renamed from: i */
    public YYLinkEmptyView f7627i;

    /* renamed from: j */
    public RecyclerView f7628j;

    /* renamed from: k */
    public ImageView f7629k;

    /* renamed from: l */
    public ImageView f7630l;

    /* renamed from: m */
    public TextView f7631m;

    /* renamed from: n */
    public TextView f7632n;

    /* renamed from: o */
    public TextView f7633o;

    /* renamed from: p */
    public View f7634p;

    /* renamed from: q */
    public View f7635q;

    /* renamed from: r */
    public YYLinkApplyAdapter f7636r;

    /* renamed from: t */
    public SureCancelDialog f7638t;

    /* renamed from: u */
    public String f7639u;

    /* renamed from: v */
    public String f7640v;

    /* renamed from: w */
    public String f7641w;

    /* renamed from: x */
    public int f7642x;

    /* renamed from: y */
    public boolean f7643y;

    /* renamed from: s */
    public int f7637s = 1;

    /* renamed from: z */
    public boolean f7644z = false;

    /* renamed from: A */
    public boolean f7618A = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$a */
    /* loaded from: classes2.dex */
    public class C2768a extends ServerResultFunction<Object> {
        public C2768a(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$b */
    /* loaded from: classes2.dex */
    public class C2769b extends ServerResultFunction<Object> {
        public C2769b(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$c */
    /* loaded from: classes2.dex */
    public class C2770c extends SimpleRxObserver<Object> {
        public C2770c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            YYLinkSendApplyDialog.this.m14741J();
            if (YYLinkSendApplyDialog.this.f7619B != null) {
                YYLinkSendApplyDialog.this.f7619B.setMuteStatus(false);
                YYLinkSendApplyDialog.this.f7630l.setImageResource(R$drawable.fq_ic_yy_link_mute_cancel);
                YYLinkSendApplyDialog.this.f7619B = null;
            }
            YYLinkSendApplyDialog.this.m14739a(1);
            YYLinkSendApplyDialog.this.dismiss();
            if (YYLinkSendApplyDialog.this.f7620C != null) {
                YYLinkSendApplyDialog.this.f7620C.mo4227a();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$d */
    /* loaded from: classes2.dex */
    public class C2771d extends ServerResultFunction<Object> {
        public C2771d(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$e */
    /* loaded from: classes2.dex */
    public class C2772e extends ServerResultFunction<Object> {
        public C2772e(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$f */
    /* loaded from: classes2.dex */
    public class C2773f extends SimpleRxObserver<Object> {
        public C2773f(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkSendApplyDialog.this.f7620C != null) {
                YYLinkSendApplyDialog.this.f7620C.mo4225a(YYLinkSendApplyDialog.this.f7619B.isMuteStatus());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$g */
    /* loaded from: classes2.dex */
    public class C2774g extends SimpleRxObserver<YYLinkApplyEntity> {
        public C2774g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null) {
                yYLinkApplyEntity.status = "1";
                YYLinkSendApplyDialog.this.m14737a(yYLinkApplyEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$h */
    /* loaded from: classes2.dex */
    public class C2775h extends ServerResultFunction<YYLinkApplyEntity> {
        public C2775h(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$i */
    /* loaded from: classes2.dex */
    public class C2776i implements Consumer<Integer> {
        public C2776i() {
        }

        /* renamed from: a */
        public void accept(Integer num) throws Exception {
            if (num.intValue() <= 0) {
                YYLinkSendApplyDialog.this.f7626h.setText(R$string.fq_yy_link_no_one_apply_tips);
                return;
            }
            TextView textView = YYLinkSendApplyDialog.this.f7626h;
            textView.setText("(" + num + "/20)");
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$j */
    /* loaded from: classes2.dex */
    public class C2777j implements Function<List<YYLinkApplyEntity>, ObservableSource<Integer>> {
        public C2777j(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        /* renamed from: a */
        public ObservableSource<Integer> apply(List<YYLinkApplyEntity> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            for (YYLinkApplyEntity yYLinkApplyEntity : list) {
                if (!yYLinkApplyEntity.isLinking()) {
                    arrayList.add(yYLinkApplyEntity);
                }
            }
            return Observable.m503a(Integer.valueOf(arrayList.size()));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2778k implements View.OnClickListener {
        public View$OnClickListenerC2778k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkSendApplyDialog.this.m14743H();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$l */
    /* loaded from: classes2.dex */
    public class C2779l implements Action {
        public C2779l(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$m */
    /* loaded from: classes2.dex */
    public class C2780m implements Consumer<Long> {
        public C2780m() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (YYLinkSendApplyDialog.this.f7632n != null) {
                YYLinkSendApplyDialog.this.f7632n.setText(C5991i.m1478d(l.longValue() + YYLinkSendApplyDialog.this.f7623F));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$n */
    /* loaded from: classes2.dex */
    public class C2781n implements Consumer<AbstractC6273c> {
        public C2781n(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$o */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2782o implements View.OnClickListener {
        public View$OnClickListenerC2782o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSendApplyDialog.this.isRestrictionUser()) {
                YYLinkSendApplyDialog.this.m14745E();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$p */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2783p implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$p$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2784a implements View.OnClickListener {
            public View$OnClickListenerC2784a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YYLinkSendApplyDialog.this.f7622E = 0L;
                YYLinkSendApplyDialog.this.f7623F = 0L;
                YYLinkSendApplyDialog.this.m14744F();
            }
        }

        public View$OnClickListenerC2783p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.f7638t = SureCancelDialog.m14652a(null, yYLinkSendApplyDialog.mContext.getString(R$string.fq_yy_close_current_link_tips), YYLinkSendApplyDialog.this.mContext.getString(R$string.fq_btn_cancel), YYLinkSendApplyDialog.this.mContext.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new View$OnClickListenerC2784a());
            YYLinkSendApplyDialog.this.f7638t.show(YYLinkSendApplyDialog.this.getChildFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$q */
    /* loaded from: classes2.dex */
    public class C2785q extends ServerResultFunction<List<YYLinkApplyEntity>> {
        public C2785q(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$r */
    /* loaded from: classes2.dex */
    public class C2786r extends ServerResultFunction<List<YYLinkApplyEntity>> {
        public C2786r(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$s */
    /* loaded from: classes2.dex */
    public class C2787s extends SimpleRxObserver<List<YYLinkApplyEntity>> {
        public C2787s(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }

        public void accept(List<YYLinkApplyEntity> list) {
            if (list == null) {
                YYLinkSendApplyDialog.this.m14741J();
                YYLinkSendApplyDialog.this.m14739a(1);
                YYLinkSendApplyDialog.this.f7636r.setNewData(null);
                YYLinkSendApplyDialog.this.m14706w();
                return;
            }
            YYLinkSendApplyDialog.this.f7636r.setNewData(list);
            YYLinkSendApplyDialog.this.m14706w();
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.f7619B = yYLinkSendApplyDialog.m14708t();
            if (YYLinkSendApplyDialog.this.f7619B == null || TextUtils.isEmpty(YYLinkSendApplyDialog.this.f7619B.userId)) {
                YYLinkSendApplyDialog.this.m14739a(1);
                return;
            }
            if (TextUtils.isEmpty(YYLinkSendApplyDialog.this.f7619B.status)) {
                YYLinkSendApplyDialog.this.f7619B.status = "2";
            }
            if (YYLinkSendApplyDialog.this.f7618A) {
                YYLinkSendApplyDialog.this.m14741J();
            }
            YYLinkSendApplyDialog yYLinkSendApplyDialog2 = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog2.m14737a(yYLinkSendApplyDialog2.f7619B);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$t */
    /* loaded from: classes2.dex */
    public class C2788t extends ServerResultFunction<Object> {
        public C2788t(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$u */
    /* loaded from: classes2.dex */
    public class C2789u extends ServerResultFunction<Object> {
        public C2789u(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog$v */
    /* loaded from: classes2.dex */
    public class C2790v extends SimpleRxObserver<Object> {
        public C2790v(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkSendApplyDialog.this.f7619B == null) {
                YYLinkSendApplyDialog.this.f7619B = new YYLinkApplyEntity();
                YYLinkSendApplyDialog.this.f7619B.userId = UserInfoManager.getInstance().getUserId();
                YYLinkSendApplyDialog.this.f7619B.status = "2";
            }
            YYLinkSendApplyDialog.this.m14741J();
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.m14737a(yYLinkSendApplyDialog.f7619B);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            if (i == 210024) {
                WarnDialog.m14683a("YY_LINK_APPLY", AppUtils.getUserApplyLinkErrorCodeTips(str)).show(YYLinkSendApplyDialog.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: A */
    public void m14747A() {
        m14741J();
        TextView textView = this.f7632n;
        if (textView != null) {
            textView.setText(C5991i.m1478d(0L));
            this.f7622E = System.currentTimeMillis();
        }
    }

    /* renamed from: D */
    public final void m14746D() {
        Observable mVar;
        if (this.f7643y || !this.f7644z) {
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.f7639u, this.f7640v);
            if (this.f7643y) {
                mVar = apiService.voiceRoomUserApplyListService(liveIdCountParams).m484c(new C2785q(this)).m479d(new HttpResultFunction());
            } else {
                mVar = apiService.videoRoomUserApplyListService(liveIdCountParams).m484c(new C2786r(this)).m479d(new HttpResultFunction());
            }
            mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2787s(this.mContext));
            return;
        }
        m14729a(this.f7639u, this.f7640v);
    }

    /* renamed from: E */
    public final void m14745E() {
        Observable mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.f7639u, this.f7640v);
        if (this.f7643y) {
            mVar = apiService.voiceRoomUserApplyService(liveIdCountParams).m484c(new C2788t(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserApplyLinkService(liveIdCountParams).m484c(new C2789u(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2790v(this.mContext));
    }

    /* renamed from: F */
    public final void m14744F() {
        Observable mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.f7639u, this.f7640v);
        if (this.f7643y) {
            mVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).m484c(new C2768a(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).m484c(new C2769b(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2770c(this.mContext));
    }

    /* renamed from: H */
    public final void m14743H() {
        Observable mVar;
        if (this.f7619B != null) {
            String userId = UserInfoManager.getInstance().getUserId();
            YYLinkApplyEntity yYLinkApplyEntity = this.f7619B;
            int i = (yYLinkApplyEntity == null || !yYLinkApplyEntity.isMuteStatus()) ? 1 : 0;
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(this.f7639u, this.f7640v, userId, i);
            if (this.f7643y) {
                mVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).m484c(new C2771d(this)).m479d(new HttpResultFunction());
            } else {
                mVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).m484c(new C2772e(this)).m479d(new HttpResultFunction());
            }
            mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2773f(this.mContext));
        }
    }

    /* renamed from: I */
    public void m14742I() {
        Disposable bVar = this.f7621D;
        if (bVar == null || bVar.isDisposed()) {
            if (this.f7622E != 0) {
                this.f7623F = (System.currentTimeMillis() - this.f7622E) / 1000;
            }
            this.f7621D = Flowable.m575a(0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2781n(this)).m570a(new C2780m()).m571a(new C2779l(this)).m553d();
        }
    }

    /* renamed from: J */
    public final void m14741J() {
        Disposable bVar = this.f7621D;
        if (bVar != null && !bVar.isDisposed()) {
            this.f7621D.dispose();
        }
    }

    /* renamed from: L */
    public void m14740L() {
        YYLinkApplyEntity yYLinkApplyEntity = this.f7619B;
        if (yYLinkApplyEntity == null) {
            this.f7619B = new YYLinkApplyEntity();
            this.f7619B.userId = UserInfoManager.getInstance().getUserId();
            this.f7619B.status = "1";
        } else {
            yYLinkApplyEntity.status = "1";
            yYLinkApplyEntity.userId = UserInfoManager.getInstance().getUserId();
        }
        m14741J();
        m14737a(this.f7619B);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        AnchorEntity anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f7642x = bundle.getInt(ConstantUtils.RESULT_COUNT);
        this.f7643y = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.f7644z = bundle.getBoolean(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.f7618A = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
        String str = "";
        this.f7639u = anchorEntity != null ? anchorEntity.liveId : str;
        this.f7640v = anchorEntity != null ? anchorEntity.liveCount : str;
        if (anchorEntity != null) {
            str = anchorEntity.avatar;
        }
        this.f7641w = str;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_link_apply_audience;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7630l.setOnClickListener(new View$OnClickListenerC2778k());
        this.f7633o.setOnClickListener(new View$OnClickListenerC2782o());
        this.f7634p.setOnClickListener(new View$OnClickListenerC2783p());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7624f = view.findViewById(R$id.ll_apply_list_bg);
        this.f7625g = view.findViewById(R$id.ll_link_detail);
        this.f7626h = (TextView) view.findViewById(R$id.tv_apply_num);
        this.f7628j = (RecyclerView) view.findViewById(R$id.rv_apply);
        this.f7629k = (ImageView) view.findViewById(R$id.iv_user_avatar);
        this.f7630l = (ImageView) view.findViewById(R$id.iv_mic_icon);
        this.f7631m = (TextView) view.findViewById(R$id.tv_link_status);
        this.f7632n = (TextView) view.findViewById(R$id.tv_link_time);
        this.f7634p = view.findViewById(R$id.ll_link_call_bg);
        this.f7635q = view.findViewById(R$id.fl_mute_bg);
        this.f7633o = (TextView) view.findViewById(R$id.tv_apply_link);
        m14707v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f7643y || this.f7642x != 1) {
            this.f7633o.setEnabled(true);
            this.f7627i.m14608a(60);
            m14746D();
            return;
        }
        this.f7633o.setEnabled(false);
        this.f7627i.m14608a(62);
        this.f7636r.setNewData(null);
        m14706w();
        m14741J();
        m14739a(1);
    }

    /* renamed from: t */
    public final YYLinkApplyEntity m14708t() {
        for (YYLinkApplyEntity yYLinkApplyEntity : this.f7636r.getData()) {
            if (AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                return yYLinkApplyEntity;
            }
        }
        return null;
    }

    /* renamed from: v */
    public final void m14707v() {
        this.f7627i = new YYLinkEmptyView(this.mContext, 60);
        this.f7628j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7636r = new YYLinkApplyAdapter(R$layout.fq_item_list_yy_link_apply_audience);
        this.f7628j.setAdapter(this.f7636r);
        this.f7636r.bindToRecyclerView(this.f7628j);
        this.f7636r.setEmptyView(this.f7627i);
    }

    /* renamed from: w */
    public final void m14706w() {
        List<YYLinkApplyEntity> data = this.f7636r.getData();
        if (data == null || data.isEmpty()) {
            this.f7626h.setText(R$string.fq_yy_link_no_one_apply_tips);
        } else {
            Observable.m503a(data).m522a((Function) new C2777j(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2776i());
        }
    }

    /* renamed from: x */
    public boolean m14705x() {
        YYLinkApplyEntity yYLinkApplyEntity = this.f7619B;
        return yYLinkApplyEntity != null && yYLinkApplyEntity.isLinkApplying();
    }

    /* renamed from: r */
    public void m14710r() {
        this.f7622E = 0L;
        this.f7623F = 0L;
    }

    /* renamed from: b */
    public void m14728b(int i) {
        this.f7642x = i;
        if (i == 1) {
            this.f7633o.setEnabled(false);
            this.f7627i.m14608a(62);
            this.f7636r.setNewData(null);
            m14706w();
            return;
        }
        this.f7633o.setEnabled(true);
        this.f7627i.m14608a(60);
    }

    /* renamed from: a */
    public static YYLinkSendApplyDialog m14738a(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, YYLinkCallback pVar) {
        Bundle bundle = new Bundle();
        YYLinkSendApplyDialog yYLinkSendApplyDialog = new YYLinkSendApplyDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        yYLinkSendApplyDialog.m14731a(pVar);
        yYLinkSendApplyDialog.setArguments(bundle);
        return yYLinkSendApplyDialog;
    }

    /* renamed from: a */
    public void m14731a(YYLinkCallback pVar) {
        this.f7620C = pVar;
    }

    /* renamed from: a */
    public void m14730a(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.f7619B;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            this.f7630l.setImageResource(yYLinkApplyEntity.isMuteStatus() ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
        }
    }

    /* renamed from: a */
    public final void m14739a(int i) {
        this.f7637s = i;
        int i2 = 0;
        this.f7624f.setVisibility(this.f7637s == 1 ? 0 : 4);
        View view = this.f7625g;
        if (this.f7637s != 2) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    /* renamed from: a */
    public final void m14729a(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).m484c(new C2775h(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2774g(this.mContext));
    }

    /* renamed from: a */
    public void m14737a(YYLinkApplyEntity yYLinkApplyEntity) {
        m14739a(2);
        GlideUtils.loadAvatar(this.mContext, this.f7629k, this.f7641w, R$drawable.fq_ic_placeholder_avatar);
        m14742I();
        if (yYLinkApplyEntity.isLinking()) {
            this.f7635q.setVisibility(0);
            this.f7631m.setText(R$string.fq_yy_linking);
        } else {
            this.f7631m.setText(R$string.fq_yy_link_apply_send_tips);
            this.f7635q.setVisibility(4);
        }
        this.f7630l.setImageResource(yYLinkApplyEntity.isMuteStatus() ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
    }
}
