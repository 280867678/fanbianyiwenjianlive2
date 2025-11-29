package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.p018ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.p018ui.adapter.QMInteractRecordAdapter;
import com.slzhibo.library.p018ui.adapter.QMTagAdapter;
import com.slzhibo.library.p018ui.view.dialog.QMInteractUserDialog;
import com.slzhibo.library.p018ui.view.dialog.SpinnerDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.p018ui.view.headview.QMHdRecordHeadView;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.p018ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.p018ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p312f.GiftDownLoadManager;
import p067e.p304t.p305a.p316h.p325d.OnQMInteractCallback;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.C5970b0;
import p067e.p304t.p305a.p432i.EmojiFilter;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog */
/* loaded from: classes2.dex */
public class QMInteractUserDialog extends BaseDialogFragment {

    /* renamed from: A */
    public QMInteractRecordAdapter f7276A;

    /* renamed from: B */
    public String f7277B;

    /* renamed from: C */
    public String f7278C;

    /* renamed from: D */
    public String f7279D;

    /* renamed from: E */
    public String f7280E;

    /* renamed from: F */
    public String f7281F;

    /* renamed from: H */
    public OnQMInteractCallback f7283H;

    /* renamed from: c */
    public View f7285c;

    /* renamed from: d */
    public View f7286d;

    /* renamed from: e */
    public ImageView f7287e;

    /* renamed from: f */
    public EditText f7288f;

    /* renamed from: g */
    public LinearLayout f7289g;

    /* renamed from: h */
    public TextView f7290h;

    /* renamed from: i */
    public View f7291i;

    /* renamed from: j */
    public RecyclerView f7292j;

    /* renamed from: k */
    public View f7293k;

    /* renamed from: l */
    public ImageView f7294l;

    /* renamed from: m */
    public TextView f7295m;

    /* renamed from: n */
    public EditText f7296n;

    /* renamed from: o */
    public ImageView f7297o;

    /* renamed from: p */
    public TextView f7298p;

    /* renamed from: q */
    public TextView f7299q;

    /* renamed from: r */
    public TextView f7300r;

    /* renamed from: s */
    public RecyclerView f7301s;

    /* renamed from: t */
    public RecyclerView f7302t;

    /* renamed from: u */
    public TextView f7303u;

    /* renamed from: v */
    public Html5WebView f7304v;

    /* renamed from: w */
    public ImageView f7305w;

    /* renamed from: x */
    public SpinnerDialog f7306x;

    /* renamed from: y */
    public HdGiftSelectAdapter f7307y;

    /* renamed from: z */
    public QMTagAdapter f7308z;

    /* renamed from: b */
    public int f7284b = 1;

    /* renamed from: G */
    public long f7282G = 600;

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2660a implements View.OnClickListener {
        public View$OnClickListenerC2660a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.m15100a((String) null);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$b */
    /* loaded from: classes2.dex */
    public class C2661b implements SpinnerDialog.AbstractC2716b {
        public C2661b() {
        }

        @Override // com.slzhibo.library.p018ui.view.dialog.SpinnerDialog.AbstractC2716b
        /* renamed from: a */
        public void mo14984a(String str, int i) {
            if (i == 0) {
                QMInteractUserDialog.this.m15108a(4);
                QMInteractUserDialog.this.m15113A();
            } else if (i == 1) {
                QMInteractUserDialog.this.m15108a(3);
                QMInteractUserDialog.this.m15111E();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$c */
    /* loaded from: classes2.dex */
    public class C2662c extends SimpleRxObserver<QMInteractTaskConfigEntity> {
        public C2662c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
            List<QMInteractTaskEntity> list;
            if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                QMInteractUserDialog.this.f7282G = NumberUtils.string2long(qMInteractTaskConfigEntity.threshold) * 100;
                TextView textView = QMInteractUserDialog.this.f7298p;
                Context context = QMInteractUserDialog.this.mContext;
                int i = R$string.fq_qm_target_gift_price_tips;
                textView.setText(Html.fromHtml(context.getString(i, AppUtils.formatDisplayPrice(String.valueOf(QMInteractUserDialog.this.f7282G), false) + QMInteractUserDialog.this.mContext.getString(R$string.fq_qm_gift_price_unit))));
                QMInteractUserDialog.this.f7308z.setNewData(list);
                QMInteractUserDialog.this.m15109H();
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

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$d */
    /* loaded from: classes2.dex */
    public class C2663d extends ServerResultFunction<QMInteractTaskConfigEntity> {
        public C2663d(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$e */
    /* loaded from: classes2.dex */
    public class C2664e extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public C2664e(Context context) {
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

        public void accept(List<QMInteractTaskEntity> list) {
            if (list != null) {
                QMInteractUserDialog.this.f7276A.setNewData(list);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$f */
    /* loaded from: classes2.dex */
    public class C2665f extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public C2665f(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$g */
    /* loaded from: classes2.dex */
    public class C2666g extends SimpleRxObserver<H5WebDataEntity> {
        public C2666g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                QMInteractUserDialog.this.f7304v.m14372a(h5WebDataEntity.value);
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

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$h */
    /* loaded from: classes2.dex */
    public class C2667h extends ServerResultFunction<H5WebDataEntity> {
        public C2667h(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$i */
    /* loaded from: classes2.dex */
    public class C2668i extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public C2668i(Context context) {
            super(context);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                QMInteractUserDialog.this.f7307y.setNewData(list);
                QMInteractUserDialog.this.m15110F();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$j */
    /* loaded from: classes2.dex */
    public class C2669j extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public C2669j(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$k */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2670k implements View.OnClickListener {
        public View$OnClickListenerC2670k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.m15108a(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$l */
    /* loaded from: classes2.dex */
    public class C2671l implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C2671l() {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            GiftDownLoadManager.m4388g().m4399b(list);
            return Observable.m503a(QMInteractUserDialog.this.m15088f(list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$m */
    /* loaded from: classes2.dex */
    public class C2672m extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C2672m(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$n */
    /* loaded from: classes2.dex */
    public class C2673n implements Consumer<List<GiftDownloadItemEntity>> {
        public C2673n() {
        }

        /* renamed from: a */
        public void accept(List<GiftDownloadItemEntity> list) throws Exception {
            if (list != null) {
                QMInteractUserDialog.this.f7307y.setNewData(list);
                QMInteractUserDialog.this.m15110F();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$o */
    /* loaded from: classes2.dex */
    public class C2674o implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C2674o() {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return Observable.m503a(QMInteractUserDialog.this.m15095b(list));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$p */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2675p implements View.OnClickListener {
        public View$OnClickListenerC2675p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.m15108a(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$q */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2676q implements View.OnClickListener {
        public View$OnClickListenerC2676q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMInteractUserDialog.this.f7306x != null) {
                QMInteractUserDialog.this.f7306x.m13558d(view);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$r */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2677r implements View.OnClickListener {
        public View$OnClickListenerC2677r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$s */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2678s implements View.OnClickListener {
        public View$OnClickListenerC2678s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.m15108a(2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$t */
    /* loaded from: classes2.dex */
    public class C2679t implements BaseQuickAdapter.OnItemClickListener {
        public C2679t() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
            if (giftDownloadItemEntity != null) {
                QMInteractUserDialog.this.f7307y.m17011a(i);
                QMInteractUserDialog.this.f7280E = giftDownloadItemEntity.price;
                QMInteractUserDialog.this.f7279D = giftDownloadItemEntity.markId;
                QMInteractUserDialog.this.f7295m.setText(QMInteractUserDialog.this.f7307y.m17010a(giftDownloadItemEntity));
                QMInteractUserDialog.this.m15108a(1);
                QMInteractUserDialog.this.f7297o.setVisibility(NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.f7280E), NumberUtils.string2Double(QMInteractUserDialog.this.f7296n.getText().toString().trim())) >= ((double) QMInteractUserDialog.this.f7282G) ? 0 : 4);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$u */
    /* loaded from: classes2.dex */
    public class C2680u implements Consumer<Boolean> {
        public C2680u() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            QMInteractUserDialog.this.f7297o.setVisibility(bool.booleanValue() ? 0 : 4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$v */
    /* loaded from: classes2.dex */
    public class C2681v implements Function<CharSequence, Boolean> {
        public C2681v() {
        }

        /* renamed from: a */
        public Boolean apply(CharSequence charSequence) throws Exception {
            boolean z = false;
            if (TextUtils.isEmpty(QMInteractUserDialog.this.f7279D) || TextUtils.isEmpty(QMInteractUserDialog.this.f7280E)) {
                return false;
            }
            if (NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.f7280E), NumberUtils.string2Double(charSequence.toString())) >= QMInteractUserDialog.this.f7282G) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.QMInteractUserDialog$w */
    /* loaded from: classes2.dex */
    public class C2682w implements BaseQuickAdapter.OnItemClickListener {
        public C2682w() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
            if (qMInteractTaskEntity != null) {
                QMInteractUserDialog.this.f7308z.m16926a(i);
                QMInteractUserDialog.this.m15100a(qMInteractTaskEntity.taskName);
            }
        }
    }

    /* renamed from: A */
    public final void m15113A() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_QM_RULE)).m484c(new C2667h(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2666g(this.mContext));
    }

    /* renamed from: D */
    public final void m15112D() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(this.f7277B)).m484c(new C2663d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2662c(this.mContext));
    }

    /* renamed from: E */
    public final void m15111E() {
        ApiRetrofit.getInstance().getApiService().userRecordListService(new RequestParams().getDefaultParams()).m484c(new C2665f(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2664e(this.mContext));
    }

    /* renamed from: F */
    public final void m15110F() {
        List<GiftDownloadItemEntity> data = this.f7307y.getData();
        if (data == null || data.isEmpty()) {
            this.f7307y.m17011a(-1);
            this.f7279D = "";
            this.f7280E = "";
            this.f7295m.setText("");
            return;
        }
        GiftDownloadItemEntity giftDownloadItemEntity = data.get(0);
        this.f7307y.m17011a(0);
        this.f7280E = giftDownloadItemEntity.price;
        this.f7279D = giftDownloadItemEntity.markId;
        TextView textView = this.f7295m;
        textView.setText(C5970b0.m1622a(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
    }

    /* renamed from: H */
    public final void m15109H() {
        int i = 4;
        this.f7291i.setVisibility(this.f7308z.getData().isEmpty() ? 4 : 0);
        View view = this.f7293k;
        if (this.f7308z.getData().isEmpty()) {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        bundle.getString(ConstantUtils.RESULT_ID);
        this.f7277B = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_interact_user;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7305w.setOnClickListener(new View$OnClickListenerC2670k());
        this.f7303u.setOnClickListener(new View$OnClickListenerC2675p());
        view.findViewById(R$id.tv_more).setOnClickListener(new View$OnClickListenerC2676q());
        view.findViewById(R$id.iv_dialog_close).setOnClickListener(new View$OnClickListenerC2677r());
        this.f7295m.setOnClickListener(new View$OnClickListenerC2678s());
        this.f7307y.setOnItemClickListener(new C2679t());
        RxTextView.m2837a(this.f7296n).m484c(new C2681v()).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).m494b(new C2680u());
        RxViewUtils.m1121a().m1120a(this.f7299q, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.j2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                QMInteractUserDialog.this.m15101a(obj);
            }
        });
        this.f7308z.setOnItemClickListener(new C2682w());
        view.findViewById(R$id.iv_tag_close).setOnClickListener(new View$OnClickListenerC2660a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7287e = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f7285c = view.findViewById(R$id.ll_task_send_bg);
        this.f7286d = view.findViewById(R$id.ll_tab_record_bg);
        this.f7288f = (EditText) view.findViewById(R$id.et_task_name);
        this.f7289g = (LinearLayout) view.findViewById(R$id.ll_tag_select_bg);
        this.f7290h = (TextView) view.findViewById(R$id.tv_task_name);
        this.f7291i = view.findViewById(R$id.rl_task_tag_bg);
        TextView textView = (TextView) view.findViewById(R$id.tv_task_change);
        this.f7292j = (RecyclerView) view.findViewById(R$id.rv_task_tag_list);
        this.f7293k = view.findViewById(R$id.fl_task_tag_empty);
        this.f7294l = (ImageView) view.findViewById(R$id.iv_task_tag_empty);
        this.f7295m = (TextView) view.findViewById(R$id.tv_gift_name);
        this.f7296n = (EditText) view.findViewById(R$id.et_gift_num);
        this.f7297o = (ImageView) view.findViewById(R$id.iv_gift_right);
        this.f7298p = (TextView) view.findViewById(R$id.tv_gift_price_tips);
        this.f7299q = (TextView) view.findViewById(R$id.tv_send_invitation);
        this.f7300r = (TextView) view.findViewById(R$id.tv_tab_title);
        this.f7301s = (RecyclerView) view.findViewById(R$id.rv_gift_list);
        this.f7302t = (RecyclerView) view.findViewById(R$id.rv_record_list);
        this.f7303u = (TextView) view.findViewById(R$id.tv_now_practice);
        this.f7304v = (Html5WebView) view.findViewById(R$id.web_view);
        this.f7305w = (ImageView) view.findViewById(R$id.iv_back);
        this.f7304v.getSettings().setLoadWithOverviewMode(false);
        this.f7304v.getSettings().setUseWideViewPort(false);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7287e, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f7294l, R$drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        m15108a(1);
        m15075r();
        m15072v();
        m15071w();
        m15073t();
        m15112D();
    }

    /* renamed from: t */
    public final void m15073t() {
        this.f7306x = new SpinnerDialog(this, Arrays.asList(this.mContext.getResources().getStringArray(R$array.fq_qm_more_menu)));
        this.f7306x.m13560d(0);
        this.f7306x.m13527r(ConvertUtils.m10356a(86.0f));
        this.f7306x.setOnSpinnerItemClickListener(new C2661b());
    }

    /* renamed from: v */
    public final void m15072v() {
        ((DefaultItemAnimator) this.f7292j.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.m13979h(0);
        flexboxLayoutManager.m13978i(1);
        flexboxLayoutManager.m13977j(0);
        flexboxLayoutManager.m13980g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.f7292j.setLayoutManager(flexboxLayoutManager);
        this.f7308z = new QMTagAdapter(R$layout.fq_item_list_qm_recommend_tag);
        this.f7292j.setAdapter(this.f7308z);
        this.f7308z.bindToRecyclerView(this.f7292j);
    }

    /* renamed from: w */
    public final void m15071w() {
        ((DefaultItemAnimator) this.f7302t.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f7302t.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7302t.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_colorWhite, 15.0f));
        this.f7276A = new QMInteractRecordAdapter(R$layout.fq_item_list_qm_hd_record);
        this.f7302t.setAdapter(this.f7276A);
        this.f7276A.bindToRecyclerView(this.f7302t);
        this.f7276A.addHeaderView(new QMHdRecordHeadView(this.mContext));
        this.f7276A.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    /* renamed from: x */
    public void m15070x() {
        this.f7278C = "";
        this.f7281F = "";
        this.f7288f.setText("");
        this.f7296n.setText("");
        this.f7308z.m16926a(-1);
        this.f7297o.setVisibility(4);
        this.f7289g.setVisibility(8);
        this.f7288f.setVisibility(0);
        m15110F();
    }

    /* renamed from: f */
    public final List<GiftDownloadItemEntity> m15088f(List<GiftDownloadItemEntity> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift() && !giftDownloadItemEntity.isScoreGift()) {
                    arrayList.add(giftDownloadItemEntity);
                }
            }
            return m15095b(arrayList);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: q */
    public final String m15077q() {
        int i = this.f7284b;
        if (i == 2) {
            this.f7305w.setImageResource(R$drawable.fq_ic_qm_back_red);
            this.f7300r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_primary));
            return this.mContext.getString(R$string.fq_qm_add_gift_title);
        } else if (i == 3) {
            this.f7305w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7300r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return this.mContext.getString(R$string.fq_qm_hd_record_title);
        } else if (i != 4) {
            this.f7305w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7300r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return "";
        } else {
            this.f7305w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f7300r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return this.mContext.getString(R$string.fq_qm_play_desc_title);
        }
    }

    /* renamed from: r */
    public final void m15075r() {
        this.f7307y = new HdGiftSelectAdapter(R$layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R$color.fq_qm_primary_light);
        this.f7301s.setAdapter(this.f7307y);
        this.f7301s.setLayoutManager(gridLayoutManager);
        this.f7301s.addItemDecoration(rVDividerGiftAdapter);
        this.f7307y.bindToRecyclerView(this.f7301s);
        m15092c(false);
    }

    /* renamed from: c */
    public void m15092c(boolean z) {
        List<GiftDownloadItemEntity> c = GiftDownLoadManager.m4388g().m4398c();
        if (z || c == null || c.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).m484c(new C2672m(this)).m522a(new C2671l()).m479d(new C2669j(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2668i(this.mContext));
        } else {
            Observable.m503a(GiftDownLoadManager.m4388g().m4398c()).m522a((Function) new C2674o()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2673n());
        }
    }

    /* renamed from: b */
    public final List<GiftDownloadItemEntity> m15095b(List<GiftDownloadItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.isEmpty() || (size = arrayList.size() % 4) <= 0) {
            return arrayList;
        }
        int i = 4 - size;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static QMInteractUserDialog m15099a(String str, String str2, OnQMInteractCallback lVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        QMInteractUserDialog qMInteractUserDialog = new QMInteractUserDialog();
        qMInteractUserDialog.setArguments(bundle);
        qMInteractUserDialog.m15102a(lVar);
        return qMInteractUserDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15101a(Object obj) {
        this.f7278C = this.f7288f.getText().toString().trim();
        this.f7281F = this.f7296n.getText().toString().trim();
        if (TextUtils.isEmpty(this.f7278C) || this.f7278C.length() < 2 || this.f7278C.length() > 15) {
            showToast(R$string.fq_qm_task_empty_tips_2_hint);
        } else if (EmojiFilter.m1470a(this.f7278C)) {
            showToast(R$string.fq_qm_input_emoji_tips);
        } else if (TextUtils.isEmpty(this.f7279D)) {
            showToast(R$string.fq_qm_select_gift_tips);
        } else if (TextUtils.isEmpty(this.f7281F)) {
            showToast(R$string.fq_qm_input_gift_num_tips);
        } else if (NumberUtils.string2long(this.f7281F) > 9999) {
            showToast(R$string.fq_qm_count_empty_tips);
        } else if (NumberUtils.mul(NumberUtils.string2Double(this.f7280E), NumberUtils.string2Double(this.f7296n.getText().toString().trim())) < this.f7282G) {
            showToast(R$string.fq_qm_conform_lowest_gift_price_tips);
        } else {
            OnQMInteractCallback lVar = this.f7283H;
            if (lVar != null) {
                lVar.mo4238a(this.f7278C, this.f7279D, this.f7280E, this.f7281F);
            }
        }
    }

    /* renamed from: a */
    public void m15102a(OnQMInteractCallback lVar) {
        this.f7283H = lVar;
    }

    /* renamed from: a */
    public final void m15108a(int i) {
        SpinnerDialog spinnerDialog;
        this.f7284b = i;
        int i2 = 0;
        this.f7285c.setVisibility(i == 1 ? 0 : 4);
        this.f7286d.setVisibility((i == 2 || i == 3 || i == 4) ? 0 : 4);
        this.f7301s.setVisibility(i == 2 ? 0 : 4);
        this.f7302t.setVisibility(i == 3 ? 0 : 4);
        this.f7304v.setVisibility(i == 4 ? 0 : 4);
        TextView textView = this.f7303u;
        if (!(i == 4 || i == 3)) {
            i2 = 4;
        }
        textView.setVisibility(i2);
        if (this.f7286d.getVisibility() == 0) {
            this.f7300r.setText(m15077q());
        }
        if (i == 1 && (spinnerDialog = this.f7306x) != null) {
            spinnerDialog.m14985s(-1);
        }
    }

    /* renamed from: a */
    public final void m15100a(String str) {
        this.f7278C = str;
        if (TextUtils.isEmpty(str)) {
            this.f7289g.setVisibility(8);
            this.f7288f.setVisibility(0);
            this.f7288f.setText("");
            this.f7288f.setEnabled(true);
            this.f7290h.setText("");
            this.f7308z.m16926a(-1);
            return;
        }
        this.f7289g.setVisibility(0);
        this.f7288f.setVisibility(8);
        this.f7288f.setEnabled(false);
        this.f7288f.setText(str);
        this.f7290h.setText(str);
    }
}
