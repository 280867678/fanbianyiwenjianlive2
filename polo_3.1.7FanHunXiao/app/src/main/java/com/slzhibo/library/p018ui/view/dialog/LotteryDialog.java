package com.slzhibo.library.p018ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.StringRes;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.model.LotteryTurntableDrawEntity;
import com.slzhibo.library.model.LotteryTurntableInfoEntity;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.model.LuckValueEntity;
import com.slzhibo.library.model.TurntableMode;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.adapter.LotteryRecordAdapter;
import com.slzhibo.library.p018ui.adapter.LotteryTopAnchorAdapter;
import com.slzhibo.library.p018ui.adapter.LotteryTopUserAdapter;
import com.slzhibo.library.p018ui.view.custom.LotteryBoomView;
import com.slzhibo.library.p018ui.view.custom.LotteryTicketBtnView;
import com.slzhibo.library.p018ui.view.custom.luckpan.LuckPanView;
import com.slzhibo.library.p018ui.view.dialog.LotteryDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerLotteryRecord;
import com.slzhibo.library.p018ui.view.emptyview.LotteryTopEmptyView;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.LotteryAnchorTopHeadView;
import com.slzhibo.library.p018ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.p018ui.view.widget.marqueen.MarqueeView;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import p067e.p099b.p100a.p102b.CacheDiskUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p099b.p100a.p102b.SPUtils;
import p067e.p304t.p305a.p312f.GiftDownLoadManager;
import p067e.p304t.p305a.p312f.ResHotLoadManager;
import p067e.p304t.p305a.p316h.p325d.OnLotteryBoomCallback;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack;
import p067e.p304t.p305a.p316h.p328f.p329a.MarqueeLotteryNoticeView;
import p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p400v.MarqueeFactory;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p067e.p304t.p305a.p432i.SvgaUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog */
/* loaded from: classes2.dex */
public class LotteryDialog extends BaseBottomDialogFragment {

    /* renamed from: A */
    public FrameLayout f6970A;

    /* renamed from: A0 */
    public boolean f6971A0;

    /* renamed from: B */
    public LinearLayout f6972B;

    /* renamed from: B0 */
    public boolean f6973B0;

    /* renamed from: C */
    public LinearLayout f6974C;

    /* renamed from: D */
    public RelativeLayout f6975D;

    /* renamed from: E */
    public Html5WebView f6976E;

    /* renamed from: F */
    public RecyclerView f6977F;

    /* renamed from: G */
    public RecyclerView f6978G;

    /* renamed from: H */
    public RecyclerView f6979H;

    /* renamed from: I */
    public SmartRefreshLayout f6980I;

    /* renamed from: J */
    public LotteryTicketBtnView f6981J;

    /* renamed from: K */
    public LotteryTicketBtnView f6982K;

    /* renamed from: L */
    public LotteryTicketBtnView f6983L;

    /* renamed from: M */
    public LotteryTopAnchorAdapter f6984M;

    /* renamed from: N */
    public LotteryTopUserAdapter f6985N;

    /* renamed from: O */
    public LotteryRecordAdapter f6986O;

    /* renamed from: P */
    public LotteryTopEmptyView f6987P;

    /* renamed from: Q */
    public LotteryTopEmptyView f6988Q;

    /* renamed from: R */
    public LotteryAnchorTopHeadView f6989R;

    /* renamed from: S */
    public LotteryRecordHeadView f6990S;

    /* renamed from: T */
    public LuckPanView f6991T;

    /* renamed from: U */
    public LuckPanView f6992U;

    /* renamed from: V */
    public LotteryBoomView f6993V;

    /* renamed from: W */
    public LotteryBoomView f6994W;

    /* renamed from: X */
    public MorePopDialog f6995X;

    /* renamed from: f */
    public TextView f7003f;

    /* renamed from: g */
    public TextView f7005g;

    /* renamed from: g0 */
    public String f7006g0;

    /* renamed from: h */
    public TextView f7007h;

    /* renamed from: h0 */
    public AbstractC2573p0 f7008h0;

    /* renamed from: i */
    public TextView f7009i;

    /* renamed from: i0 */
    public SVGAImageView f7010i0;

    /* renamed from: j */
    public TextView f7011j;

    /* renamed from: j0 */
    public ArrayList<LotteryPrizeEntity> f7012j0;

    /* renamed from: k */
    public TextView f7013k;

    /* renamed from: l */
    public TextView f7015l;

    /* renamed from: l0 */
    public MarqueeFactory<LinearLayout, LotteryLuckReportEntity> f7016l0;

    /* renamed from: m */
    public TextView f7017m;

    /* renamed from: m0 */
    public View f7018m0;

    /* renamed from: n */
    public TextView f7019n;

    /* renamed from: n0 */
    public String f7020n0;

    /* renamed from: o */
    public TextView f7021o;

    /* renamed from: o0 */
    public String f7022o0;

    /* renamed from: p */
    public TextView f7023p;

    /* renamed from: p0 */
    public String f7024p0;

    /* renamed from: q */
    public ImageView f7025q;

    /* renamed from: q0 */
    public String f7026q0;

    /* renamed from: r */
    public ImageView f7027r;

    /* renamed from: r0 */
    public Bitmap f7028r0;

    /* renamed from: s */
    public ImageView f7029s;

    /* renamed from: s0 */
    public boolean f7030s0;

    /* renamed from: t */
    public ImageView f7031t;

    /* renamed from: t0 */
    public boolean f7032t0;

    /* renamed from: u */
    public MarqueeView f7033u;

    /* renamed from: v */
    public FrameLayout f7035v;

    /* renamed from: w */
    public LinearLayout f7037w;

    /* renamed from: w0 */
    public String f7038w0;

    /* renamed from: x */
    public LinearLayout f7039x;

    /* renamed from: x0 */
    public double f7040x0;

    /* renamed from: y */
    public LinearLayout f7041y;

    /* renamed from: y0 */
    public SVGAParser f7042y0;

    /* renamed from: z */
    public LinearLayout f7043z;

    /* renamed from: z0 */
    public SimpleSVGACallBack f7044z0;

    /* renamed from: Y */
    public int f6996Y = 1;

    /* renamed from: Z */
    public int f6997Z = 1;

    /* renamed from: a0 */
    public int f6998a0 = 1;

    /* renamed from: b0 */
    public int f6999b0 = 0;

    /* renamed from: c0 */
    public int f7000c0 = 0;

    /* renamed from: d0 */
    public boolean f7001d0 = false;

    /* renamed from: e0 */
    public boolean f7002e0 = false;

    /* renamed from: f0 */
    public boolean f7004f0 = false;

    /* renamed from: k0 */
    public List<LotteryLuckReportEntity> f7014k0 = new ArrayList();

    /* renamed from: u0 */
    public boolean f7034u0 = true;

    /* renamed from: v0 */
    public boolean f7036v0 = true;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2539a implements View.OnClickListener {
        public View$OnClickListenerC2539a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.f6974C.getVisibility() != 0) {
                LotteryDialog.this.f7035v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
                LotteryDialog.this.f7029s.setVisibility(4);
                LotteryDialog.this.f7015l.setSelected(true);
                LotteryDialog.this.f7017m.setSelected(false);
                LotteryDialog.this.m15410b(2);
                LotteryDialog.this.m15437Y();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$a0 */
    /* loaded from: classes2.dex */
    public class C2540a0 implements Observer<HttpResultPageModel<LotteryRecordEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7046b;

        public C2540a0(boolean z) {
            this.f7046b = z;
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<LotteryRecordEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                if (this.f7046b) {
                    LotteryDialog.this.f6986O.replaceData(httpResultPageModel.dataList);
                } else {
                    LotteryDialog.this.f6986O.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(LotteryDialog.this.f6980I, httpResultPageModel.isMorePage(), this.f7046b);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (this.f7046b) {
                LotteryDialog.this.f7007h.setVisibility(4);
                LotteryDialog.this.f6980I.setVisibility(0);
                LotteryDialog.this.f6976E.setVisibility(4);
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (!this.f7046b) {
                LotteryDialog.this.f6980I.finishLoadMore();
                return;
            }
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog.this.f6980I.setVisibility(0);
            LotteryDialog.this.f6976E.setVisibility(4);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (this.f7046b) {
                LotteryDialog.this.f7007h.setVisibility(0);
                LotteryDialog.this.f6980I.setVisibility(4);
                LotteryDialog.this.f6976E.setVisibility(4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2541b implements View.OnClickListener {
        public View$OnClickListenerC2541b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = 4;
            if (!LotteryDialog.this.f7001d0) {
                LotteryDialog.this.f7035v.setBackgroundResource(LotteryDialog.this.m15453L() ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
                ImageView imageView = LotteryDialog.this.f7029s;
                if (LotteryDialog.this.m15453L()) {
                    i = 0;
                }
                imageView.setVisibility(i);
            } else {
                LotteryDialog.this.f7035v.setBackgroundResource(LotteryDialog.this.m15449O() ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
                ImageView imageView2 = LotteryDialog.this.f7029s;
                if (LotteryDialog.this.m15449O()) {
                    i = 0;
                }
                imageView2.setVisibility(i);
            }
            LotteryDialog.this.f7015l.setSelected(true);
            LotteryDialog.this.f7017m.setSelected(false);
            LotteryDialog.this.m15410b(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$b0 */
    /* loaded from: classes2.dex */
    public class C2542b0 extends ServerResultFunction<HttpResultPageModel<LotteryRecordEntity>> {
        public C2542b0(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2543c implements View.OnClickListener {
        public View$OnClickListenerC2543c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.m15363h(true);
            LotteryDialog.this.m15437Y();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$c0 */
    /* loaded from: classes2.dex */
    public class C2544c0 extends SimpleRxObserver<LuckValueEntity> {
        public C2544c0() {
        }

        /* renamed from: a */
        public void accept(LuckValueEntity luckValueEntity) {
            if (luckValueEntity != null) {
                int i = luckValueEntity.normalLuckValue;
                if (i == 0) {
                    LotteryDialog.this.f6999b0 = i;
                } else {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.f6999b0 = Math.max(lotteryDialog.f6999b0, luckValueEntity.normalLuckValue);
                }
                int i2 = luckValueEntity.richLuckValue;
                if (i2 == 0) {
                    LotteryDialog.this.f7000c0 = i2;
                } else {
                    LotteryDialog lotteryDialog2 = LotteryDialog.this;
                    lotteryDialog2.f7000c0 = Math.max(lotteryDialog2.f7000c0, luckValueEntity.richLuckValue);
                }
                LotteryDialog.this.f6992U.setProgress(LotteryDialog.this.f7000c0);
                LotteryDialog.this.f6991T.setProgress(LotteryDialog.this.f6999b0);
                LotteryDialog.this.m15366g0();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2545d implements View.OnClickListener {
        public View$OnClickListenerC2545d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.m15363h(false);
            LotteryDialog.this.m15397b0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$d0 */
    /* loaded from: classes2.dex */
    public class C2546d0 implements Function<Observable<Object>, ObservableSource<?>> {

        /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$d0$a */
        /* loaded from: classes2.dex */
        public class C2547a implements Function<Object, ObservableSource<?>> {
            public C2547a(C2546d0 d0Var) {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p481f.p482a.p483a0.Function
            public ObservableSource<?> apply(Object obj) throws Exception {
                return Observable.m503a(1).m496b(10L, TimeUnit.SECONDS);
            }
        }

        public C2546d0(LotteryDialog lotteryDialog) {
        }

        /* renamed from: a */
        public ObservableSource<?> apply(Observable<Object> mVar) throws Exception {
            return mVar.m522a((Function<? super Object, ? extends ObservableSource<? extends R>>) new C2547a(this));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2548e implements View.OnClickListener {
        public View$OnClickListenerC2548e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.f6974C.getVisibility() != 0 && LotteryDialog.this.f6995X != null) {
                LotteryDialog.this.f6995X.m13558d(LotteryDialog.this.f7009i);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$e0 */
    /* loaded from: classes2.dex */
    public class C2549e0 extends ServerResultFunction<LuckValueEntity> {
        public C2549e0(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2550f implements View.OnClickListener {
        public View$OnClickListenerC2550f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.f7008h0 != null) {
                LotteryDialog.this.dismiss();
                LotteryDialog.this.f7008h0.mo15316a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$f0 */
    /* loaded from: classes2.dex */
    public class C2551f0 implements Observer<HttpResultPageModel<LotteryLuckReportEntity>> {
        public C2551f0() {
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<LotteryLuckReportEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                List<LotteryLuckReportEntity> list = httpResultPageModel.dataList;
                if (LotteryDialog.this.f7033u.isFlipping()) {
                    LotteryDialog.this.f7033u.stopFlipping();
                }
                if (list == null || list.size() <= 0) {
                    LotteryDialog.this.f7018m0.setVisibility(4);
                    return;
                }
                LotteryDialog.this.f7018m0.setVisibility(0);
                LotteryDialog.this.f7014k0.clear();
                LotteryDialog.this.f7014k0.addAll(list);
                LotteryDialog.this.m15465E();
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.f7018m0.setVisibility(4);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$g0 */
    /* loaded from: classes2.dex */
    public class C2554g0 implements Observer<LotteryTurntableDrawEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7057b;

        public C2554g0(boolean z) {
            this.f7057b = z;
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableDrawEntity lotteryTurntableDrawEntity) {
            LotteryDialog.this.f7012j0 = (ArrayList) lotteryTurntableDrawEntity.awardList;
            int i = lotteryTurntableDrawEntity.code;
            if (this.f7057b) {
                LotteryDialog.this.f6992U.m15964a(i);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.f7000c0 = Math.max(lotteryDialog.f7000c0, lotteryTurntableDrawEntity.luckValue);
                LotteryDialog.this.f6992U.setProgress(LotteryDialog.this.f7000c0);
                if (LotteryDialog.this.m15449O()) {
                    LotteryDialog.this.m15381d(true);
                }
            } else {
                LotteryDialog.this.f6991T.m15964a(i);
                LotteryDialog lotteryDialog2 = LotteryDialog.this;
                lotteryDialog2.f6999b0 = Math.max(lotteryDialog2.f6999b0, lotteryTurntableDrawEntity.luckValue);
                LotteryDialog.this.f6991T.setProgress(LotteryDialog.this.f6999b0);
                if (LotteryDialog.this.m15453L()) {
                    LotteryDialog.this.m15381d(false);
                }
            }
            LotteryDialog.this.m15366g0();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            th.printStackTrace();
            if (this.f7057b) {
                LotteryDialog.this.f7030s0 = false;
            } else {
                LotteryDialog.this.f7032t0 = false;
            }
            LotteryDialog.this.m14682c(true);
            if (th instanceof ApiException) {
                ApiException apiException = (ApiException) th;
                int code = apiException.getCode();
                String msg = apiException.getMsg();
                if (!TextUtils.isEmpty(msg)) {
                    LotteryDialog.this.showToast(msg);
                }
                if (code != 200038) {
                    return;
                }
                if (this.f7057b) {
                    LotteryDialog.this.m15439W();
                } else {
                    LotteryDialog.this.m15438X();
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$h0 */
    /* loaded from: classes2.dex */
    public class C2557h0 extends ServerResultFunction<HttpResultPageModel<LotteryLuckReportEntity>> {
        public C2557h0(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$i */
    /* loaded from: classes2.dex */
    public class C2558i implements OnLotteryBoomCallback {
        public C2558i() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLotteryBoomCallback
        /* renamed from: a */
        public void mo4275a() {
            LotteryDialog.this.f6973B0 = false;
            LotteryDialog.this.f6999b0 = 0;
            if (!LotteryDialog.this.f7001d0) {
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.m15375e(lotteryDialog.m15453L());
            }
            LotteryDialog.this.f6991T.m15957b();
            LotteryDialog.this.m15438X();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$i0 */
    /* loaded from: classes2.dex */
    public class C2559i0 extends ServerResultFunction<LotteryTurntableDrawEntity> {
        public C2559i0(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$j */
    /* loaded from: classes2.dex */
    public class C2560j implements OnLotteryBoomCallback {
        public C2560j() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLotteryBoomCallback
        /* renamed from: a */
        public void mo4275a() {
            LotteryDialog.this.f6971A0 = false;
            LotteryDialog.this.f7000c0 = 0;
            if (LotteryDialog.this.f7001d0) {
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.m15375e(lotteryDialog.m15449O());
            }
            LotteryDialog.this.f6992U.m15957b();
            LotteryDialog.this.m15439W();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$j0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2561j0 implements View.OnClickListener {
        public View$OnClickListenerC2561j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.f7030s0 || LotteryDialog.this.f7032t0) {
                LotteryDialog.this.showToast(R$string.fq_luck_draw);
                return;
            }
            if (!LotteryDialog.this.f7001d0 || !LotteryDialog.this.f7010i0.m13371c()) {
                LotteryDialog.this.f7010i0.setVisibility(0);
            } else {
                LotteryDialog.this.f7010i0.setVisibility(4);
            }
            LotteryDialog.this.m15367g(false);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15375e(lotteryDialog.m15453L());
            LotteryDialog.this.m15467D();
            LotteryDialog.this.m15353k(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2562k implements View.OnClickListener {
        public View$OnClickListenerC2562k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppUtils.onRechargeListener(LotteryDialog.this.mContext);
            LogEventUtils.m1158d(LotteryDialog.this.getString(R$string.fq_lottery_recharge_entrance));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$k0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2563k0 implements View.OnClickListener {
        public View$OnClickListenerC2563k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.f7032t0 || LotteryDialog.this.f7030s0) {
                LotteryDialog.this.showToast(R$string.fq_luck_draw);
                return;
            }
            if (LotteryDialog.this.f7001d0 || !LotteryDialog.this.f7010i0.m13371c()) {
                LotteryDialog.this.f7010i0.setVisibility(0);
            } else {
                LotteryDialog.this.f7010i0.setVisibility(4);
            }
            LotteryDialog.this.m15367g(true);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15375e(lotteryDialog.m15449O());
            LotteryDialog.this.m15467D();
            LotteryDialog.this.m15350l(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$l */
    /* loaded from: classes2.dex */
    public class C2564l extends SimpleSVGACallBack {
        public C2564l() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            super.mo2833a();
            LotteryDialog.this.m15467D();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$l0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2565l0 implements View.OnClickListener {
        public View$OnClickListenerC2565l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.m15388d(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$m */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2566m implements View.OnClickListener {
        public View$OnClickListenerC2566m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.f6974C.setVisibility(4);
            if (LotteryDialog.this.f7001d0) {
                LotteryDialog.this.m15350l(true);
            } else {
                LotteryDialog.this.m15353k(true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$m0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2567m0 implements View.OnClickListener {
        public View$OnClickListenerC2567m0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.m15388d(10);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$n */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2568n implements View.OnClickListener {
        public View$OnClickListenerC2568n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.f7015l.setSelected(true);
            LotteryDialog.this.f7017m.setSelected(false);
            LotteryDialog.this.m15410b(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$n0 */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2569n0 implements View.OnClickListener {
        public View$OnClickListenerC2569n0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.m15388d(100);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$o */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2570o implements View.OnClickListener {
        public View$OnClickListenerC2570o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.f7015l.setSelected(true);
            LotteryDialog.this.f7017m.setSelected(false);
            LotteryDialog.this.m15410b(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$o0 */
    /* loaded from: classes2.dex */
    public class C2571o0 extends Html5WebView.C2840b {
        public C2571o0() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog.this.f6980I.setVisibility(4);
            LotteryDialog.this.f6976E.setVisibility(0);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LotteryDialog.this.f7007h.setVisibility(0);
            LotteryDialog.this.f6980I.setVisibility(4);
            LotteryDialog.this.f6976E.setVisibility(4);
        }

        public /* synthetic */ C2571o0(LotteryDialog lotteryDialog, View$OnClickListenerC2562k kVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$p */
    /* loaded from: classes2.dex */
    public class C2572p implements Observer<LotteryTurntableInfoEntity> {
        public C2572p() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            Map<String, LotteryPrizeEntity> map;
            if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                LotteryDialog.this.f7034u0 = false;
                LotteryDialog.this.f7024p0 = lotteryTurntableInfoEntity.version;
                LotteryDialog.this.m15430a(lotteryTurntableInfoEntity);
                LotteryDialog.this.f7002e0 = true;
                LotteryDialog.this.m15389c0();
            }
            LotteryDialog.this.m15333t();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LotteryDialog.this.m15333t();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (LotteryDialog.this.f7034u0) {
                LotteryDialog.this.m15374e0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$p0 */
    /* loaded from: classes2.dex */
    public interface AbstractC2573p0 {
        /* renamed from: a */
        void mo15316a();

        /* renamed from: a */
        void mo15315a(AnchorEntity anchorEntity);

        /* renamed from: a */
        void mo15314a(UserEntity userEntity);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$q */
    /* loaded from: classes2.dex */
    public class C2574q implements Observer<LotteryTurntableInfoEntity> {
        public C2574q() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            if (lotteryTurntableInfoEntity == null) {
                LotteryDialog.this.f7002e0 = false;
                if (LotteryDialog.this.f7034u0) {
                    LotteryDialog.this.m15380d0();
                    return;
                }
                return;
            }
            LotteryDialog.this.m15430a(lotteryTurntableInfoEntity);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            LotteryDialog.this.f7002e0 = true;
            LotteryDialog.this.m15389c0();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.f7002e0 = false;
            if (LotteryDialog.this.f7034u0) {
                LotteryDialog.this.m15380d0();
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (LotteryDialog.this.f7034u0) {
                LotteryDialog.this.m15374e0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$r */
    /* loaded from: classes2.dex */
    public class C2575r extends ServerResultFunction<LotteryTurntableInfoEntity> {
        public C2575r(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$s */
    /* loaded from: classes2.dex */
    public class C2576s implements Observer<LotteryTurntableInfoEntity> {
        public C2576s() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            Map<String, LotteryPrizeEntity> map;
            if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                LotteryDialog.this.f7036v0 = false;
                LotteryDialog.this.f7026q0 = lotteryTurntableInfoEntity.version;
                LotteryDialog.this.m15406b(lotteryTurntableInfoEntity);
                LotteryDialog.this.f7004f0 = true;
                LotteryDialog.this.m15389c0();
            }
            LotteryDialog.this.m15328w();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LotteryDialog.this.m15328w();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (LotteryDialog.this.f7036v0) {
                LotteryDialog.this.m15374e0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$t */
    /* loaded from: classes2.dex */
    public class C2577t implements Observer<LotteryTurntableInfoEntity> {
        public C2577t() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            if (lotteryTurntableInfoEntity == null) {
                LotteryDialog.this.f7004f0 = false;
                if (LotteryDialog.this.f7036v0) {
                    LotteryDialog.this.m15380d0();
                    return;
                }
                return;
            }
            LotteryDialog.this.m15406b(lotteryTurntableInfoEntity);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            LotteryDialog.this.f7004f0 = true;
            LotteryDialog.this.m15389c0();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.f7004f0 = false;
            if (LotteryDialog.this.f7036v0) {
                LotteryDialog.this.m15380d0();
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (LotteryDialog.this.f7036v0) {
                LotteryDialog.this.m15374e0();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$u */
    /* loaded from: classes2.dex */
    public class C2578u extends ServerResultFunction<LotteryTurntableInfoEntity> {
        public C2578u(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$v */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2579v implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ boolean f7078b;

        public View$OnClickListenerC2579v(boolean z) {
            this.f7078b = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SPUtils.m10252a().m10238b(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP, true);
            LotteryDialog.this.m15356j(this.f7078b);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$w */
    /* loaded from: classes2.dex */
    public class C2580w implements Observer<List<AnchorEntity>> {
        public C2580w() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                LotteryDialog.this.f6989R.m14518a(list);
                if (!list.isEmpty() && list.size() <= 3) {
                    LotteryDialog.this.f6984M.setNewData(LotteryDialog.this.m15338r());
                } else if (list.size() > 3) {
                    LotteryDialog.this.f6984M.setNewData(list.subList(3, list.size()));
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15359i(lotteryDialog.f7015l.isSelected());
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15359i(lotteryDialog.f7015l.isSelected());
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            LotteryDialog.this.f7007h.setVisibility(0);
            LotteryDialog.this.f7041y.setVisibility(4);
            LotteryDialog.this.f6978G.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$x */
    /* loaded from: classes2.dex */
    public class C2581x extends ServerResultFunction<List<AnchorEntity>> {
        public C2581x(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$y */
    /* loaded from: classes2.dex */
    public class C2582y implements Observer<List<LotteryUserRankEntity>> {
        public C2582y() {
        }

        /* renamed from: a */
        public void onNext(List<LotteryUserRankEntity> list) {
            if (list != null) {
                LotteryDialog.this.f6985N.setNewData(list);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15359i(lotteryDialog.f7015l.isSelected());
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LotteryDialog.this.f7007h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.m15359i(lotteryDialog.f7015l.isSelected());
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            LotteryDialog.this.f7007h.setVisibility(0);
            LotteryDialog.this.f7041y.setVisibility(4);
            LotteryDialog.this.f6978G.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$z */
    /* loaded from: classes2.dex */
    public class C2583z extends ServerResultFunction<List<LotteryUserRankEntity>> {
        public C2583z(LotteryDialog lotteryDialog) {
        }
    }

    /* renamed from: W */
    public final void m15439W() {
        this.f7004f0 = false;
        this.f7036v0 = false;
        m15350l(false);
    }

    /* renamed from: X */
    public final void m15438X() {
        this.f7002e0 = false;
        this.f7034u0 = false;
        m15353k(false);
    }

    /* renamed from: Y */
    public final void m15437Y() {
        ApiRetrofit.getInstance().getApiService().getTurntableAnchorRankService(new RequestParams().getDefaultParams()).m484c(new C2581x(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2580w());
    }

    /* renamed from: Z */
    public final void m15436Z() {
        ApiRetrofit.getInstance().getApiService().getTurntableLuckReportService(new RequestParams().getDefaultParams()).m484c(new C2557h0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.PAUSE)).mo118a((Observer) new C2551f0());
    }

    /* renamed from: a0 */
    public final void m15411a0() {
        ApiRetrofit.getInstance().getApiService().getLuckValueService(new RequestParams().getTurntableLuckValueList(this.f7006g0)).m484c(new C2549e0(this)).m479d(new HttpResultFunction()).m496b(10L, TimeUnit.SECONDS).m474f(new C2546d0(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.PAUSE)).mo118a((Observer) new C2544c0());
    }

    /* renamed from: b0 */
    public final void m15397b0() {
        ApiRetrofit.getInstance().getApiService().getTurntableUserRankService(new RequestParams().getDefaultParams()).m484c(new C2583z(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2582y());
    }

    /* renamed from: c0 */
    public final void m15389c0() {
        int i = 4;
        this.f7007h.setVisibility(4);
        this.f6974C.setVisibility(4);
        if (this.f7039x.getVisibility() != 0) {
            LinearLayout linearLayout = this.f7039x;
            if (this.f6996Y == 1) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        if (this.f6970A.getVisibility() != 0) {
            this.f6970A.setVisibility(0);
            this.f6972B.setVisibility(0);
            this.f7011j.setVisibility(0);
        }
    }

    /* renamed from: d0 */
    public final void m15380d0() {
        this.f7007h.setVisibility(4);
        this.f6974C.setVisibility(0);
    }

    /* renamed from: e0 */
    public final void m15374e0() {
        this.f7007h.setVisibility(0);
        if (this.f7039x.getVisibility() == 0) {
            this.f6970A.setVisibility(4);
            this.f6972B.setVisibility(4);
            this.f7011j.setVisibility(4);
            return;
        }
        this.f7039x.setVisibility(4);
    }

    /* renamed from: f0 */
    public final void m15370f0() {
        String str;
        if (this.f7001d0) {
            if (m15449O()) {
                int i = this.f6998a0;
                if (i == 1) {
                    str = "ZP_luxury_eggs_1";
                } else if (i != 10) {
                    if (i == 100) {
                        str = "ZP_luxury_eggs_100";
                    }
                    str = "";
                } else {
                    str = "ZP_luxury_eggs_10";
                }
            } else {
                int i2 = this.f6998a0;
                if (i2 == 1) {
                    str = "ZP_luxury_1";
                } else if (i2 != 10) {
                    if (i2 == 100) {
                        str = "ZP_luxury_100";
                    }
                    str = "";
                } else {
                    str = "ZP_luxury_10";
                }
            }
        } else if (m15453L()) {
            int i3 = this.f6997Z;
            if (i3 == 1) {
                str = "ZP_ordinary_eggs_1";
            } else if (i3 != 10) {
                if (i3 == 100) {
                    str = "ZP_ordinary_eggs_100";
                }
                str = "";
            } else {
                str = "ZP_ordinary_eggs_10";
            }
        } else {
            int i4 = this.f6997Z;
            if (i4 == 1) {
                str = "ZP_ordinary_1";
            } else if (i4 != 10) {
                if (i4 == 100) {
                    str = "ZP_ordinary_100";
                }
                str = "";
            } else {
                str = "ZP_ordinary_10";
            }
        }
        if (!TextUtils.isEmpty(str)) {
            SLLiveSDK.getSingleton().statisticsReport(str);
        }
    }

    /* renamed from: g0 */
    public final void m15366g0() {
        int i = this.f7001d0 ? this.f7000c0 : this.f6999b0;
        if (i > 400) {
            i = 400;
        }
        this.f7011j.setText(getString(R$string.fq_lottery_lucky_value, String.valueOf(i), String.valueOf(400)));
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7006g0 = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return (this.mHeightPixels == 1280 && this.mWidthPixels == 720) ? 0.82d : 0.75d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery;
    }

    /* renamed from: h0 */
    public final void m15362h0() {
        int x = m15326x();
        this.f6981J.setItemSelected(x == 1);
        this.f6982K.setItemSelected(x == 10);
        this.f6983L.setItemSelected(x == 100);
        String string = getString(R$string.fq_lottery_use_tips);
        if (x == 1) {
            string = this.f7001d0 ? m15434a(3) : m15434a(0);
        } else if (x != 10) {
            if (x == 100) {
                string = m15434a(this.f7001d0 ? 5 : 2);
            }
            this.f7023p.setText(string);
        } else {
            string = this.f7001d0 ? m15434a(4) : m15434a(1);
        }
        this.f7023p.setText(string);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.f7003f.setOnClickListener(new View$OnClickListenerC2561j0());
        this.f7005g.setOnClickListener(new View$OnClickListenerC2563k0());
        this.f6981J.setOnClickListener(new View$OnClickListenerC2565l0());
        this.f6982K.setOnClickListener(new View$OnClickListenerC2567m0());
        this.f6983L.setOnClickListener(new View$OnClickListenerC2569n0());
        view.findViewById(R$id.tv_lucky_top).setOnClickListener(new View$OnClickListenerC2539a());
        this.f7025q.setOnClickListener(new View$OnClickListenerC2541b());
        this.f7015l.setOnClickListener(new View$OnClickListenerC2543c());
        this.f7017m.setOnClickListener(new View$OnClickListenerC2545d());
        this.f7009i.setOnClickListener(new View$OnClickListenerC2548e());
        view.findViewById(R$id.tv_my_backpack).setOnClickListener(new View$OnClickListenerC2550f());
        this.f6991T.setRotateListener(new C2552g());
        this.f6992U.setRotateListener(new C2555h());
        this.f6993V.setOnLotteryBoomCallback(new C2558i());
        this.f6994W.setOnLotteryBoomCallback(new C2560j());
        this.f7044z0 = new C2564l();
        this.f7010i0.setCallback(this.f7044z0);
        view.findViewById(R$id.tv_reload).setOnClickListener(new View$OnClickListenerC2566m());
        this.f6980I.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.f.b.r1
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                LotteryDialog.this.m15422a(refreshLayout);
            }
        });
        this.f7011j.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.m15432a(view2);
            }
        });
        this.f7013k.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.m15408b(view2);
            }
        });
        view.findViewById(R$id.iv_notice_bell).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.m15394c(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6991T = (LuckPanView) view.findViewById(R$id.general_rotate);
        this.f6992U = (LuckPanView) view.findViewById(R$id.luxury_rotate);
        this.f7013k = (TextView) view.findViewById(R$id.tv_price);
        this.f7010i0 = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.f7042y0 = new SVGAParser(this.mContext);
        this.f7003f = (TextView) view.findViewById(R$id.tv_general_roulette);
        this.f7005g = (TextView) view.findViewById(R$id.tv_luxury_roulette);
        this.f7007h = (TextView) view.findViewById(R$id.tv_loading_text);
        this.f7009i = (TextView) view.findViewById(R$id.tv_more);
        this.f7011j = (TextView) view.findViewById(R$id.tv_lucky_value);
        this.f7023p = (TextView) view.findViewById(R$id.tv_ticket_tips);
        this.f7031t = (ImageView) view.findViewById(R$id.iv_dot);
        this.f6981J = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_1);
        this.f6982K = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_10);
        this.f6983L = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_100);
        this.f7025q = (ImageView) view.findViewById(R$id.iv_back);
        this.f7027r = (ImageView) view.findViewById(R$id.iv_lottery_top_luck);
        this.f7029s = (ImageView) view.findViewById(R$id.iv_full_stars);
        this.f7033u = (MarqueeView) view.findViewById(R$id.marquee_notice_tips);
        this.f7018m0 = view.findViewById(R$id.ll_marquee_root);
        this.f7035v = (FrameLayout) view.findViewById(R$id.fl_lottery_dialog_bg);
        this.f7037w = (LinearLayout) view.findViewById(R$id.ll_top_content_bg);
        this.f7039x = (LinearLayout) view.findViewById(R$id.ll_lottery_content_bg);
        this.f7041y = (LinearLayout) view.findViewById(R$id.ll_top_anchor_bg);
        this.f7043z = (LinearLayout) view.findViewById(R$id.ll_more_content_bg);
        this.f6970A = (FrameLayout) view.findViewById(R$id.fl_rotate_content_view);
        this.f6972B = (LinearLayout) view.findViewById(R$id.ll_ticket_btn_bg);
        this.f6974C = (LinearLayout) view.findViewById(R$id.ll_loading_fail_bg);
        this.f6975D = (RelativeLayout) view.findViewById(R$id.rl_notice_bell_bg);
        this.f6976E = (Html5WebView) view.findViewById(R$id.web_view);
        this.f7015l = (TextView) view.findViewById(R$id.tv_top_anchor);
        this.f7017m = (TextView) view.findViewById(R$id.tv_top_user);
        this.f7019n = (TextView) view.findViewById(R$id.tv_top_tips);
        this.f7021o = (TextView) view.findViewById(R$id.tv_more_title);
        this.f6977F = (RecyclerView) view.findViewById(R$id.recycler_view_anchor);
        this.f6978G = (RecyclerView) view.findViewById(R$id.recycler_view_user);
        this.f6979H = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        this.f6980I = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.f6993V = (LotteryBoomView) view.findViewById(R$id.general_boom_view);
        this.f6994W = (LotteryBoomView) view.findViewById(R$id.luxury_boom_view);
        this.f7016l0 = new MarqueeLotteryNoticeView(this.mContext);
        this.f7033u.setMarqueeFactory(this.f7016l0);
        this.f7003f.setSelected(true);
        this.f6981J.setTicketName(getString(R$string.fq_lottery_1));
        this.f6982K.setTicketName(getString(R$string.fq_lottery_10));
        this.f6983L.setTicketName(getString(R$string.fq_lottery_100));
        this.f7028r0 = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_gift_default);
        int i = 0;
        this.f7031t.setVisibility(SPUtils.m10252a().m10244a(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true) ? 0 : 4);
        RelativeLayout relativeLayout = this.f6975D;
        if (!SysConfigInfoManager.getInstance().isEnableTurntableUpdateTip()) {
            i = 4;
        }
        relativeLayout.setVisibility(i);
        m15431a(this.f7013k);
        m15366g0();
        m15362h0();
        m15463F();
        m15471A();
        m15458I();
        m15460H();
        m15456J();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        MorePopDialog morePopDialog = this.f6995X;
        if (morePopDialog != null && morePopDialog.m13556e()) {
            this.f6995X.m13596a();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f7033u.isFlipping()) {
            this.f7033u.stopFlipping();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f6996Y != 1) {
            this.f6996Y = 1;
            m15410b(this.f6996Y);
        }
        this.f7039x.setVisibility(4);
        this.f6974C.setVisibility(4);
        this.f7002e0 = false;
        this.f7004f0 = false;
        m15411a0();
        m15436Z();
        if (this.f7001d0) {
            m15350l(true);
        } else {
            m15353k(true);
        }
    }

    /* renamed from: A */
    public final void m15471A() {
        this.f6987P = new LotteryTopEmptyView(this.mContext, 43);
        this.f6989R = new LotteryAnchorTopHeadView(this.mContext);
        this.f6984M = new LotteryTopAnchorAdapter(R$layout.fq_item_list_lottery_top_anchor);
        this.f6977F.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6977F.setAdapter(this.f6984M);
        this.f6984M.bindToRecyclerView(this.f6977F);
        this.f6984M.addHeaderView(this.f6989R);
        this.f6984M.setEmptyView(this.f6987P);
        this.f6987P.setOnEventListener(new View$OnClickListenerC2568n());
        this.f6989R.setOnAvatarClickListener(new LotteryAnchorTopHeadView.AbstractC2815d() { // from class: e.t.a.h.f.b.m1
            @Override // com.slzhibo.library.p018ui.view.headview.LotteryAnchorTopHeadView.AbstractC2815d
            /* renamed from: a */
            public final void mo3438a(AnchorEntity anchorEntity) {
                LotteryDialog.this.m15407b(anchorEntity);
            }
        });
        this.f6984M.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.k1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LotteryDialog.this.m15421a(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: D */
    public final void m15467D() {
        int i = 0;
        this.f6993V.setVisibility((this.f7001d0 || !m15453L()) ? 4 : 0);
        LotteryBoomView lotteryBoomView = this.f6994W;
        if (!this.f7001d0 || !m15449O()) {
            i = 4;
        }
        lotteryBoomView.setVisibility(i);
    }

    /* renamed from: E */
    public final void m15465E() {
        this.f7016l0.m2057a(this.f7014k0);
        this.f7033u.startFlipping();
    }

    /* renamed from: F */
    public final void m15463F() {
        this.f6995X = new MorePopDialog(this);
        this.f6995X.m13560d(0).m13584a(BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE, 5);
        this.f6995X.m13573b(R$id.tv_plate_play).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LotteryDialog.this.m15386d(view);
            }
        });
        this.f6995X.m13573b(R$id.tv_lottery_record).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LotteryDialog.this.m15379e(view);
            }
        });
    }

    /* renamed from: H */
    public final void m15460H() {
        this.f6990S = new LotteryRecordHeadView(this.mContext);
        this.f6986O = new LotteryRecordAdapter(R$layout.fq_item_list_lottery_record);
        this.f6979H.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6979H.addItemDecoration(new RVDividerLotteryRecord(this.mContext));
        this.f6979H.setAdapter(this.f6986O);
        this.f6986O.bindToRecyclerView(this.f6979H);
        this.f6986O.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 45));
        this.f6986O.addHeaderView(this.f6990S);
        this.f6986O.setHeaderAndEmpty(true);
        this.f6990S.setOnDateSelectedListener(new LotteryRecordHeadView.AbstractC2817b() { // from class: e.t.a.h.f.b.u1
            @Override // com.slzhibo.library.p018ui.view.headview.LotteryRecordHeadView.AbstractC2817b
            /* renamed from: a */
            public final void mo3416a(Date date) {
                LotteryDialog.this.m15415a(date);
            }
        });
    }

    /* renamed from: I */
    public final void m15458I() {
        this.f6988Q = new LotteryTopEmptyView(this.mContext, 44);
        this.f6985N = new LotteryTopUserAdapter(R$layout.fq_item_list_lottery_top_user);
        this.f6978G.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6978G.setAdapter(this.f6985N);
        this.f6985N.bindToRecyclerView(this.f6978G);
        this.f6985N.setEmptyView(this.f6988Q);
        this.f6988Q.setOnEventListener(new View$OnClickListenerC2570o());
        this.f6985N.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.f.b.t1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LotteryDialog.this.m15400b(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: J */
    public final void m15456J() {
        this.f6976E.setWebViewClient(new C2571o0(this, null));
        this.f6976E.setBackgroundColor(0);
        this.f6976E.getBackground().setAlpha(0);
        this.f6976E.setHorizontalScrollBarEnabled(false);
        this.f6976E.setVerticalScrollBarEnabled(false);
    }

    /* renamed from: L */
    public final boolean m15453L() {
        return this.f6999b0 >= 400;
    }

    /* renamed from: O */
    public final boolean m15449O() {
        return this.f7000c0 >= 400;
    }

    /* renamed from: P */
    public void m15447P() {
        SvgaUtils.m1614a(ResHotLoadManager.m4344b().m4346a("lottery_anim_boom.svga"), this.f7010i0, this.f7042y0, this.f7044z0);
    }

    /* renamed from: T */
    public void m15442T() {
        this.f6993V.m16195a();
        this.f6994W.m16195a();
        this.f6991T.m15965a();
        this.f6992U.m15965a();
        this.f7033u.stopFlipping();
        SPUtils.m10252a().m10238b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
        SPUtils.m10252a().m10238b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
    }

    /* renamed from: t */
    public final void m15333t() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.f7006g0, false)).m484c(new C2575r(this)).m522a(new Function() { // from class: e.t.a.h.f.b.o1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LotteryDialog.this.m15393c((LotteryTurntableInfoEntity) obj);
            }
        }).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2574q());
    }

    /* renamed from: v */
    public final long m15330v() {
        GiftDownloadItemEntity d = GiftDownLoadManager.m4388g().m4395d();
        if (d != null) {
            return NumberUtils.string2long(d.price);
        }
        return 100L;
    }

    /* renamed from: w */
    public final void m15328w() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.f7006g0, true)).m484c(new C2578u(this)).m522a(new Function() { // from class: e.t.a.h.f.b.q1
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return LotteryDialog.this.m15385d((LotteryTurntableInfoEntity) obj);
            }
        }).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2577t());
    }

    /* renamed from: x */
    public final int m15326x() {
        return this.f7001d0 ? this.f6998a0 : this.f6997Z;
    }

    /* renamed from: e */
    public /* synthetic */ void m15379e(View view) {
        if (isRestrictionUser()) {
            SLLiveSDK.getSingleton().statisticsReport("ZP_more_record");
            this.f7035v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
            this.f7029s.setVisibility(4);
            this.f6995X.m13596a();
            this.f7021o.setText(R$string.fq_lottery_record);
            m15410b(4);
            if (TextUtils.isEmpty(this.f7038w0)) {
                this.f7038w0 = C5991i.m1480c("yyyy-MM-dd");
            }
            m15416a(this.f7038w0, true);
        }
    }

    /* renamed from: f */
    public /* synthetic */ void m15373f(View view) {
        AppUtils.onRechargeListener(this.mContext);
        LogEventUtils.m1158d(getString(R$string.fq_lottery_recharge_entrance));
    }

    /* renamed from: g */
    public final void m15367g(boolean z) {
        this.f7001d0 = z;
        this.f7003f.setSelected(!z);
        this.f7005g.setSelected(z);
        int i = 0;
        this.f6991T.setVisibility(!z ? 0 : 4);
        LuckPanView luckPanView = this.f6992U;
        if (!z) {
            i = 4;
        }
        luckPanView.setVisibility(i);
        m15366g0();
        m15362h0();
    }

    /* renamed from: h */
    public final void m15363h(boolean z) {
        this.f7015l.setSelected(z);
        this.f7017m.setSelected(!z);
        this.f7019n.setText(z ? R$string.fq_lottery_anchor_top_tips : R$string.fq_lottery_user_top_tips);
    }

    /* renamed from: i */
    public final void m15359i(boolean z) {
        int i = 0;
        this.f7041y.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.f6978G;
        if (z) {
            i = 4;
        }
        recyclerView.setVisibility(i);
    }

    /* renamed from: j */
    public final void m15356j(boolean z) {
        if (this.f7030s0 || this.f7032t0) {
            showToast(R$string.fq_luck_draw);
            return;
        }
        if (z) {
            this.f7030s0 = true;
        } else {
            this.f7032t0 = true;
        }
        m14682c(false);
        m15370f0();
        ApiRetrofit.getInstance().getApiService().getTurntableDrawService(new RequestParams().getTurntableDrawParams(this.f7006g0, this.f7001d0, m15326x(), this.f7001d0 ? this.f7020n0 : this.f7022o0)).m484c(new C2559i0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2554g0(z));
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: k */
    public final void m15353k(boolean z) {
        if (this.f7002e0) {
            m15389c0();
        } else if (z) {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.f.b.p1
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return LotteryDialog.this.m15420a((Boolean) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2572p());
        } else {
            m15333t();
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: l */
    public final void m15350l(boolean z) {
        if (this.f7004f0) {
            m15389c0();
        } else if (z) {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.f.b.x1
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return LotteryDialog.this.m15399b((Boolean) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2576s());
        } else {
            m15328w();
        }
    }

    /* renamed from: m */
    public final void m15347m(boolean z) {
        if (isRestrictionUser()) {
            if (m15326x() == 0) {
                showToast(R$string.fq_select_lottery_type);
            } else if (GiftDownLoadManager.m4388g().m4395d() == null) {
                showToast(R$string.fq_luck_gift_error_tips);
            } else {
                double mul = NumberUtils.mul(this.f7001d0 ? this.f6998a0 * 20 : this.f6997Z, m15330v());
                double d = this.f7040x0;
                if (d <= 0.0d || d < mul) {
                    SureCancelDialog.m14649a(getString(R$string.fq_virtual_gold_short), getString(R$string.fq_text_whether_recharge), getString(R$string.fq_btn_cancel), getString(R$string.fq_go_recharge), new View$OnClickListenerC2562k()).show(getChildFragmentManager());
                } else if (!SPUtils.m10252a().m10251a(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP)) {
                    SureCancelDialog.m14649a(getString(R$string.fq_virtual_gold_lottery), getString(R$string.fq_virtual_gold_lottery_tips), getString(R$string.fq_think_again), getString(R$string.fq_allow), new View$OnClickListenerC2579v(z)).show(getChildFragmentManager());
                } else {
                    m15356j(z);
                }
            }
        }
    }

    /* renamed from: r */
    public final List<AnchorEntity> m15338r() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = "";
        arrayList.add(anchorEntity);
        return arrayList;
    }

    /* renamed from: c */
    public /* synthetic */ void m15394c(View view) {
        if (SPUtils.m10252a().m10244a(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true)) {
            this.f7031t.setVisibility(4);
            SPUtils.m10252a().m10238b(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, false);
        }
        LotteryNoticeCenterDialog.newInstance().show(getChildFragmentManager());
    }

    /* renamed from: d */
    public /* synthetic */ void m15386d(View view) {
        SLLiveSDK.getSingleton().statisticsReport("ZP_more_desc");
        this.f7035v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
        this.f7029s.setVisibility(4);
        this.f6995X.m13596a();
        this.f7021o.setText(R$string.fq_lottery_plate_play_desc);
        m15410b(3);
        this.f6976E.loadUrl(AppUtils.getApiURl() + "static/turntableIntroduce.htm");
    }

    /* renamed from: b */
    public /* synthetic */ void m15408b(View view) {
        if (isRestrictionUser()) {
            SureCancelDialog.m14655a(getString(R$string.fq_text_whether_recharge), new View.OnClickListener() { // from class: e.t.a.h.f.b.l1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LotteryDialog.this.m15373f(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$g */
    /* loaded from: classes2.dex */
    public class C2552g implements RotateListener {

        /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$g$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2553a implements View.OnClickListener {
            public View$OnClickListenerC2553a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LotteryDialog.this.m15347m(false);
            }
        }

        public C2552g() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener
        /* renamed from: a */
        public void mo3483a(int i, String str) {
            LotteryDialog.this.f7032t0 = false;
            LotteryDialog.this.m14682c(true);
            if (LotteryDialog.this.isAdded()) {
                if (LotteryDialog.this.f7012j0 == null || LotteryDialog.this.f7012j0.isEmpty()) {
                    LotteryDialog.this.showToast(R$string.fq_lottery_no_winning_tips);
                } else {
                    LotteryResultTipsDialog.m15305a(LotteryDialog.this.f7012j0, new View$OnClickListenerC2553a()).show(LotteryDialog.this.getChildFragmentManager());
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener
        /* renamed from: a */
        public void mo3484a() {
            LotteryDialog.this.m15347m(false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$h */
    /* loaded from: classes2.dex */
    public class C2555h implements RotateListener {

        /* renamed from: com.slzhibo.library.ui.view.dialog.LotteryDialog$h$a */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC2556a implements View.OnClickListener {
            public View$OnClickListenerC2556a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LotteryDialog.this.m15347m(true);
            }
        }

        public C2555h() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener
        /* renamed from: a */
        public void mo3483a(int i, String str) {
            LotteryDialog.this.f7030s0 = false;
            LotteryDialog.this.m14682c(true);
            if (LotteryDialog.this.isAdded()) {
                if (LotteryDialog.this.f7012j0 == null || LotteryDialog.this.f7012j0.isEmpty()) {
                    LotteryDialog.this.showToast(R$string.fq_lottery_no_winning_tips);
                } else {
                    LotteryResultTipsDialog.m15305a(LotteryDialog.this.f7012j0, new View$OnClickListenerC2556a()).show(LotteryDialog.this.getChildFragmentManager());
                }
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener
        /* renamed from: a */
        public void mo3484a() {
            LotteryDialog.this.m15347m(true);
        }
    }

    /* renamed from: a */
    public static LotteryDialog m15418a(String str, AbstractC2573p0 p0Var) {
        Bundle bundle = new Bundle();
        LotteryDialog lotteryDialog = new LotteryDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        lotteryDialog.setArguments(bundle);
        lotteryDialog.m15429a(p0Var);
        return lotteryDialog;
    }

    /* renamed from: c */
    public /* synthetic */ ObservableSource m15393c(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        m15413a(false, ConstantUtils.GENERAL_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return Observable.m503a(lotteryTurntableInfoEntity);
    }

    /* renamed from: b */
    public /* synthetic */ void m15407b(AnchorEntity anchorEntity) {
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.f7008h0 != null) {
            dismiss();
            this.f7008h0.mo15315a(anchorEntity);
        }
    }

    /* renamed from: c */
    public final String m15395c(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a = m15417a(String.valueOf(i), map);
        return a != null ? a.propName : "";
    }

    /* renamed from: c */
    public void m15396c(@StringRes int i) {
        TextView textView = this.f7013k;
        if (textView != null) {
            textView.setText(i);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15422a(RefreshLayout refreshLayout) {
        this.pageNum++;
        m15416a(this.f7038w0, false);
    }

    /* renamed from: d */
    public /* synthetic */ ObservableSource m15385d(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        m15413a(true, ConstantUtils.LUXURY_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return Observable.m503a(lotteryTurntableInfoEntity);
    }

    /* renamed from: b */
    public /* synthetic */ void m15400b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AbstractC2573p0 p0Var;
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if ((view.getId() == R$id.iv_avatar || view.getId() == R$id.tv_anchor_name) && (p0Var = this.f7008h0) != null) {
                p0Var.mo15314a(AppUtils.formatUserEntity(anchorEntity));
            }
        }
    }

    /* renamed from: d */
    public void m15381d(boolean z) {
        if (z) {
            if (!this.f6971A0) {
                this.f6971A0 = true;
                SPUtils.m10252a().m10238b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
                m15439W();
            }
        } else if (!this.f6973B0) {
            this.f6973B0 = true;
            SPUtils.m10252a().m10238b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
            m15438X();
        }
    }

    /* renamed from: e */
    public final void m15375e(boolean z) {
        this.f7035v.setBackgroundResource(z ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
        this.f7029s.setVisibility(z ? 0 : 4);
        this.f6981J.m16185a(z);
        this.f6982K.m16185a(z);
        this.f6983L.m16185a(z);
    }

    /* renamed from: a */
    public /* synthetic */ void m15432a(View view) {
        LotteryLuckyValueTipsDialog.newInstance().show(getChildFragmentManager());
    }

    /* renamed from: a */
    public void m15429a(AbstractC2573p0 p0Var) {
        this.f7008h0 = p0Var;
    }

    /* renamed from: a */
    public /* synthetic */ void m15421a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.f7008h0 != null) {
            dismiss();
            this.f7008h0.mo15315a(anchorEntity);
        }
    }

    /* renamed from: b */
    public /* synthetic */ LotteryTurntableInfoEntity m15399b(Boolean bool) throws Exception {
        return m15414a(true, ConstantUtils.LUXURY_TURNTABLE_KEY);
    }

    /* renamed from: b */
    public final void m15406b(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        if (i == 0) {
            this.f7000c0 = i;
        } else {
            this.f7000c0 = Math.max(this.f7000c0, i);
        }
        this.f7020n0 = lotteryTurntableInfoEntity.version;
        LuckPanView.C2407c cVar = new LuckPanView.C2407c();
        cVar.m15948a(turntableMode.bgColors);
        cVar.m15943b(turntableMode.prizeNum);
        cVar.m15947a(turntableMode.prizeNames);
        cVar.m15944b(turntableMode.bitmaps);
        cVar.m15942c(turntableMode.bgColors.length);
        cVar.m15949a(turntableMode.codes);
        cVar.m15946b(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        cVar.m15951a(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        cVar.m15952a();
        this.f6992U.setConfig(cVar);
        this.f6992U.setProgress(this.f7000c0);
        this.f6994W.m16193a(lotteryTurntableInfoEntity.boomDetail);
        m15366g0();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.f7000c0 = 400;
            this.f6992U.setProgress(this.f7000c0);
            this.f6992U.m15954c();
            this.f6994W.setVisibility(4);
            this.f6994W.m16189b();
            if (this.f7001d0) {
                m15375e(m15449O());
                if (SPUtils.m10252a().m10251a(ConstantUtils.LOAD_LUXURY_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    m15467D();
                    return;
                }
                SPUtils.m10252a().m10238b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, true);
                m15447P();
            }
        }
    }

    /* renamed from: e */
    public final Bitmap m15376e(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.f7028r0;
        }
        try {
            return Glide.with(this).asBitmap().load(GlideUtils.formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return this.f7028r0;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return this.f7028r0;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15415a(Date date) {
        this.pageNum = 1;
        this.f7038w0 = C5991i.m1489a(date, "yyyy-MM-dd");
        m15416a(this.f7038w0, true);
    }

    /* renamed from: d */
    public final void m15388d(int i) {
        if (this.f7001d0) {
            this.f6998a0 = i;
        } else {
            this.f6997Z = i;
        }
        m15362h0();
    }

    /* renamed from: a */
    public /* synthetic */ LotteryTurntableInfoEntity m15420a(Boolean bool) throws Exception {
        return m15414a(false, ConstantUtils.GENERAL_TURNTABLE_KEY);
    }

    /* renamed from: a */
    public final void m15430a(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        this.f7022o0 = lotteryTurntableInfoEntity.version;
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        this.f6999b0 = i;
        if (i == 0) {
            this.f6999b0 = i;
        } else {
            this.f6999b0 = Math.max(this.f6999b0, i);
        }
        LuckPanView.C2407c cVar = new LuckPanView.C2407c();
        cVar.m15948a(turntableMode.bgColors);
        cVar.m15943b(turntableMode.prizeNum);
        cVar.m15947a(turntableMode.prizeNames);
        cVar.m15944b(turntableMode.bitmaps);
        cVar.m15942c(turntableMode.bgColors.length);
        cVar.m15949a(turntableMode.codes);
        cVar.m15946b(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        cVar.m15951a(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        cVar.m15952a();
        this.f6991T.setConfig(cVar);
        this.f6991T.setProgress(this.f6999b0);
        this.f6993V.m16193a(lotteryTurntableInfoEntity.boomDetail);
        m15366g0();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.f6973B0 = true;
            this.f6999b0 = 400;
            this.f6991T.setProgress(this.f6999b0);
            this.f6991T.m15954c();
            this.f6993V.setVisibility(4);
            this.f6993V.m16189b();
            if (!this.f7001d0) {
                m15375e(m15453L());
                if (SPUtils.m10252a().m10251a(ConstantUtils.LOAD_GENERAL_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    m15467D();
                    return;
                }
                SPUtils.m10252a().m10238b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, true);
                m15447P();
            }
        }
    }

    /* renamed from: d */
    public final String m15387d(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a = m15417a(String.valueOf(i), map);
        return a != null ? a.propNum : "";
    }

    /* renamed from: b */
    public final void m15410b(int i) {
        this.f6996Y = i;
        int i2 = 0;
        this.f7025q.setVisibility(i == 1 ? 4 : 0);
        this.f7027r.setVisibility(i == 1 ? 0 : 4);
        this.f7039x.setVisibility(i == 1 ? 0 : 4);
        this.f7037w.setVisibility(i == 2 ? 0 : 4);
        LinearLayout linearLayout = this.f7043z;
        if (!(i == 3 || i == 4)) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
    }

    /* renamed from: b */
    public final String m15398b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -734239628) {
            if (str.equals("yellow")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 112785) {
            if (hashCode == 3027034 && str.equals("blue")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("red")) {
                c = 1;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? "#FFFFFF" : "#D4E9FF" : "#FFD4D4" : "#FFECA2";
    }

    /* renamed from: b */
    public final Bitmap m15409b(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a = m15417a(String.valueOf(i), map);
        if (a == null) {
            return this.f7028r0;
        }
        if (NumberUtils.string2int(a.propNum) == 0) {
            return BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_xxcy);
        }
        return m15376e(a.propUrl);
    }

    /* renamed from: a */
    public final void m15416a(String str, boolean z) {
        ApiRetrofit.getInstance().getApiService().getLotteryDrawRecordService(new RequestParams().getTurntableDrawRecordParams(this.pageNum, str)).m484c(new C2542b0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2540a0(z));
    }

    /* renamed from: a */
    public final String m15434a(int i) {
        return String.format(getResources().getStringArray(R$array.fq_lottery_ticket_tips)[i], m15419a(getResources().getStringArray(R$array.fq_lottery_ticket_gold)[i]));
    }

    /* renamed from: a */
    public TurntableMode m15412a(boolean z, Map<String, LotteryPrizeEntity> map) {
        TurntableMode turntableMode = new TurntableMode();
        if (map == null) {
            return null;
        }
        Integer[] numArr = new Integer[9];
        String[] strArr = new String[9];
        String[] strArr2 = new String[9];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            numArr[0] = m15433a(0, map);
            strArr[0] = m15387d(0, map);
            strArr2[0] = m15395c(0, map);
            arrayList.add(m15409b(0, map));
            arrayList2.add(0);
            numArr[1] = m15433a(5, map);
            strArr[1] = m15387d(5, map);
            strArr2[1] = m15395c(5, map);
            arrayList.add(m15409b(5, map));
            arrayList2.add(5);
            numArr[2] = m15433a(2, map);
            strArr[2] = m15387d(2, map);
            strArr2[2] = m15395c(2, map);
            arrayList.add(m15409b(2, map));
            arrayList2.add(2);
            numArr[3] = m15433a(7, map);
            strArr[3] = m15387d(7, map);
            strArr2[3] = m15395c(7, map);
            arrayList.add(m15409b(7, map));
            arrayList2.add(7);
            numArr[4] = m15433a(4, map);
            strArr[4] = m15387d(4, map);
            strArr2[4] = m15395c(4, map);
            arrayList.add(m15409b(4, map));
            arrayList2.add(4);
            numArr[5] = m15433a(1, map);
            strArr[5] = m15387d(1, map);
            strArr2[5] = m15395c(1, map);
            arrayList.add(m15409b(1, map));
            arrayList2.add(1);
            numArr[6] = m15433a(8, map);
            strArr[6] = m15387d(8, map);
            strArr2[6] = m15395c(8, map);
            arrayList.add(m15409b(8, map));
            arrayList2.add(8);
            numArr[7] = m15433a(3, map);
            strArr[7] = m15387d(3, map);
            strArr2[7] = m15395c(3, map);
            arrayList.add(m15409b(3, map));
            arrayList2.add(3);
            numArr[8] = m15433a(6, map);
            strArr[8] = m15387d(6, map);
            strArr2[8] = m15395c(6, map);
            arrayList.add(m15409b(6, map));
            arrayList2.add(6);
        } else {
            numArr[0] = m15433a(0, map);
            strArr[0] = m15387d(0, map);
            strArr2[0] = m15395c(0, map);
            arrayList.add(m15409b(0, map));
            arrayList2.add(0);
            numArr[1] = m15433a(7, map);
            strArr[1] = m15387d(7, map);
            strArr2[1] = m15395c(7, map);
            arrayList.add(m15409b(7, map));
            arrayList2.add(7);
            numArr[2] = m15433a(2, map);
            strArr[2] = m15387d(2, map);
            strArr2[2] = m15395c(2, map);
            arrayList.add(m15409b(2, map));
            arrayList2.add(2);
            numArr[3] = m15433a(5, map);
            strArr[3] = m15387d(5, map);
            strArr2[3] = m15395c(5, map);
            arrayList.add(m15409b(5, map));
            arrayList2.add(5);
            numArr[4] = m15433a(6, map);
            strArr[4] = m15387d(6, map);
            strArr2[4] = m15395c(6, map);
            arrayList.add(m15409b(6, map));
            arrayList2.add(6);
            numArr[5] = m15433a(1, map);
            strArr[5] = m15387d(1, map);
            strArr2[5] = m15395c(1, map);
            arrayList.add(m15409b(1, map));
            arrayList2.add(1);
            numArr[6] = m15433a(4, map);
            strArr[6] = m15387d(4, map);
            strArr2[6] = m15395c(4, map);
            arrayList.add(m15409b(4, map));
            arrayList2.add(4);
            numArr[7] = m15433a(8, map);
            strArr[7] = m15387d(8, map);
            strArr2[7] = m15395c(8, map);
            arrayList.add(m15409b(8, map));
            arrayList2.add(8);
            numArr[8] = m15433a(3, map);
            strArr[8] = m15387d(3, map);
            strArr2[8] = m15395c(3, map);
            arrayList.add(m15409b(3, map));
            arrayList2.add(3);
        }
        turntableMode.bgColors = numArr;
        turntableMode.prizeNum = strArr;
        turntableMode.prizeNames = strArr2;
        turntableMode.bitmaps = arrayList;
        turntableMode.codes = arrayList2;
        return turntableMode;
    }

    /* renamed from: a */
    public final LotteryPrizeEntity m15417a(String str, Map<String, LotteryPrizeEntity> map) {
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public final Integer m15433a(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a = m15417a(String.valueOf(i), map);
        if (a == null) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
        try {
            return Integer.valueOf(Color.parseColor(m15398b(a.color)));
        } catch (Exception unused) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
    }

    /* renamed from: a */
    public final LotteryTurntableInfoEntity m15414a(boolean z, String str) {
        Map<String, LotteryPrizeEntity> map;
        LotteryTurntableInfoEntity lotteryTurntableInfoEntity = (LotteryTurntableInfoEntity) CacheDiskUtils.m10387c().m10400a(str, (Parcelable.Creator<Object>) LotteryTurntableInfoEntity.CREATOR);
        if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.isEmpty())) {
            lotteryTurntableInfoEntity.turntableInfoData = m15412a(z, lotteryTurntableInfoEntity.turntableAward);
        }
        return lotteryTurntableInfoEntity;
    }

    /* renamed from: a */
    public final LotteryTurntableInfoEntity m15413a(boolean z, String str, LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            CacheDiskUtils.m10387c().m10398a(str, (Parcelable) new LotteryTurntableInfoEntity());
        } else {
            CacheDiskUtils.m10387c().m10398a(str, (Parcelable) lotteryTurntableInfoEntity);
        }
        lotteryTurntableInfoEntity.turntableInfoData = m15412a(z, lotteryTurntableInfoEntity.turntableAward);
        return lotteryTurntableInfoEntity;
    }

    /* renamed from: a */
    public void m15435a(double d) {
        this.f7040x0 = d;
        TextView textView = this.f7013k;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d, true));
        }
    }

    /* renamed from: a */
    public final String m15419a(String str) {
        return String.valueOf(new Double(NumberUtils.mul(AppUtils.changeF2Y(String.valueOf(m15330v())), NumberUtils.string2Double(str))).longValue());
    }

    /* renamed from: a */
    public final void m15431a(TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_placeholder_gold);
        drawable.setBounds(0, 0, ConvertUtils.m10356a(20.0f), ConvertUtils.m10356a(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_lottery_arrow_y);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}
