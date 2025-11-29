package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.p325d.YYLinkCallback;
import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;

/* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog */
/* loaded from: classes2.dex */
public class YYLinkAnchorInviteDialog extends BaseDialogFragment {

    /* renamed from: b */
    public ImageView f7601b;

    /* renamed from: c */
    public TextView f7602c;

    /* renamed from: d */
    public String f7603d;

    /* renamed from: e */
    public String f7604e;

    /* renamed from: f */
    public String f7605f;

    /* renamed from: h */
    public Disposable f7607h;

    /* renamed from: i */
    public YYLinkCallback f7608i;

    /* renamed from: k */
    public boolean f7610k;

    /* renamed from: g */
    public boolean f7606g = false;

    /* renamed from: j */
    public long f7609j = 60;

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$a */
    /* loaded from: classes2.dex */
    public class C2757a extends ServerResultFunction<YYRTCEntity> {
        public C2757a(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$b */
    /* loaded from: classes2.dex */
    public class C2758b extends SimpleRxObserver<YYRTCEntity> {
        public C2758b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYRTCEntity yYRTCEntity) {
            YYLinkAnchorInviteDialog.this.m14755q();
            YYLinkAnchorInviteDialog.this.dismiss();
            if (YYLinkAnchorInviteDialog.this.f7608i != null) {
                YYLinkAnchorInviteDialog.this.f7608i.mo4224a(YYLinkAnchorInviteDialog.this.f7606g, false, yYRTCEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            YYLinkAnchorInviteDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2759c implements View.OnClickListener {
        public View$OnClickListenerC2759c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkAnchorInviteDialog.this.m14754r();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2760d implements View.OnClickListener {
        public View$OnClickListenerC2760d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkAnchorInviteDialog.this.m14753t();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$e */
    /* loaded from: classes2.dex */
    public class C2761e implements Action {
        public C2761e() {
        }

        @Override // p481f.p482a.p483a0.Action
        public void run() throws Exception {
            YYLinkAnchorInviteDialog.this.f7610k = false;
            YYLinkAnchorInviteDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$f */
    /* loaded from: classes2.dex */
    public class C2762f implements Consumer<Long> {
        public C2762f() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            YYLinkAnchorInviteDialog.this.f7602c.setText(YYLinkAnchorInviteDialog.this.mContext.getString(R$string.fq_yy_link_refuse_time, String.valueOf(YYLinkAnchorInviteDialog.this.f7609j - l.longValue())));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$g */
    /* loaded from: classes2.dex */
    public class C2763g implements Consumer<AbstractC6273c> {
        public C2763g() {
        }

        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
            YYLinkAnchorInviteDialog.this.f7610k = true;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$h */
    /* loaded from: classes2.dex */
    public class C2764h extends ServerResultFunction<YYRTCEntity> {
        public C2764h(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$i */
    /* loaded from: classes2.dex */
    public class C2765i extends ServerResultFunction<YYRTCEntity> {
        public C2765i(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$j */
    /* loaded from: classes2.dex */
    public class C2766j extends SimpleRxObserver<YYRTCEntity> {
        public C2766j(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYRTCEntity yYRTCEntity) {
            YYLinkAnchorInviteDialog.this.m14755q();
            YYLinkAnchorInviteDialog.this.dismiss();
            if (YYLinkAnchorInviteDialog.this.f7608i != null) {
                YYLinkAnchorInviteDialog.this.f7608i.mo4224a(YYLinkAnchorInviteDialog.this.f7606g, true, yYRTCEntity);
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

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog$k */
    /* loaded from: classes2.dex */
    public class C2767k extends ServerResultFunction<YYRTCEntity> {
        public C2767k(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7603d = bundle.getString(ConstantUtils.RESULT_ID);
        this.f7604e = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.f7605f = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f7606g = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_link_anchor_invite;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_sure).setOnClickListener(new View$OnClickListenerC2759c());
        this.f7602c.setOnClickListener(new View$OnClickListenerC2760d());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7601b = (ImageView) view.findViewById(R$id.iv_anchor_avatar);
        this.f7602c = (TextView) view.findViewById(R$id.tv_cancel);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f7610k = false;
        m14755q();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m14752v();
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.f7601b, this.f7605f, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
    }

    /* renamed from: q */
    public void m14755q() {
        Disposable bVar = this.f7607h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f7607h.dispose();
            this.f7610k = false;
        }
    }

    /* renamed from: r */
    public final void m14754r() {
        Observable mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.f7606g) {
            mVar = apiService.voiceRoomUserAcceptService(new RequestParams().getLiveIdCountParams(this.f7603d, this.f7604e)).m484c(new C2764h(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.f7603d, this.f7604e, true)).m484c(new C2765i(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2766j(this.mContext));
    }

    /* renamed from: t */
    public final void m14753t() {
        Observable mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.f7606g) {
            mVar = apiService.voiceRoomUserRefuseService(new RequestParams().getLiveIdCountParams(this.f7603d, this.f7604e)).m484c(new C2767k(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.f7603d, this.f7604e, false)).m484c(new C2757a(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2758b(this.mContext));
    }

    /* renamed from: v */
    public final void m14752v() {
        if (this.f7609j > 0 && !this.f7610k) {
            m14755q();
            this.f7607h = Flowable.m577a(0L, this.f7609j + 1, 0L, 1L, TimeUnit.SECONDS).m563a(AndroidSchedulers.m453a()).m557b(new C2763g()).m570a(new C2762f()).m571a(new C2761e()).m553d();
        }
    }

    /* renamed from: a */
    public static YYLinkAnchorInviteDialog m14762a(String str, String str2, String str3, boolean z, YYLinkCallback pVar) {
        Bundle bundle = new Bundle();
        YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog = new YYLinkAnchorInviteDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putString(ConstantUtils.RESULT_ITEM, str3);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        yYLinkAnchorInviteDialog.m14763a(pVar);
        yYLinkAnchorInviteDialog.setArguments(bundle);
        return yYLinkAnchorInviteDialog;
    }

    /* renamed from: a */
    public void m14763a(YYLinkCallback pVar) {
        this.f7608i = pVar;
    }
}
