package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.LiveEvaluationEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGridItem4;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.LogUtils;
import p067e.slzhibo.library.ui.view.widget.p353a0.p356d.RxTextView;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog */
/* loaded from: classes2.dex */
public class LiveEndEvaluationDialog extends BaseDialogFragment {

    /* renamed from: C */
    public long f6918C;

    /* renamed from: b */
    public LinearLayout f6922b;

    /* renamed from: c */
    public TextView f6923c;

    /* renamed from: d */
    public TextView f6924d;

    /* renamed from: e */
    public TextView f6925e;

    /* renamed from: f */
    public TextView f6926f;

    /* renamed from: g */
    public TextView f6927g;

    /* renamed from: h */
    public TextView f6928h;

    /* renamed from: i */
    public TextView f6929i;

    /* renamed from: j */
    public TextView f6930j;

    /* renamed from: k */
    public RecyclerView f6931k;

    /* renamed from: l */
    public EditText f6932l;

    /* renamed from: m */
    public ImageView f6933m;

    /* renamed from: n */
    public ImageView f6934n;

    /* renamed from: o */
    public ImageView f6935o;

    /* renamed from: p */
    public ImageView f6936p;

    /* renamed from: q */
    public ImageView f6937q;

    /* renamed from: r */
    public ImageView f6938r;

    /* renamed from: s */
    public ImageView f6939s;

    /* renamed from: t */
    public Html5WebView f6940t;

    /* renamed from: u */
    public View.OnClickListener f6941u;

    /* renamed from: v */
    public ImageView[] f6942v;

    /* renamed from: w */
    public C2537p f6943w;

    /* renamed from: x */
    public String f6944x;

    /* renamed from: y */
    public String f6945y;

    /* renamed from: z */
    public String f6946z;

    /* renamed from: A */
    public String f6916A = "0";

    /* renamed from: B */
    public String f6917B = "5";

    /* renamed from: D */
    public long f6919D = 0;

    /* renamed from: E */
    public long f6920E = 0;

    /* renamed from: F */
    public int f6921F = 150;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$a */
    /* loaded from: classes2.dex */
    public class C2522a extends ServerResultFunction<Object> {
        public C2522a(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$b */
    /* loaded from: classes2.dex */
    public class C2523b extends SimpleRxObserver<LiveEvaluationEntity> {
        public C2523b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LiveEvaluationEntity liveEvaluationEntity) {
            if (liveEvaluationEntity == null || TextUtils.isEmpty(liveEvaluationEntity.score)) {
                LiveEndEvaluationDialog.this.f6943w.setNewData(LiveEndEvaluationDialog.this.m15516a(4));
                LiveEndEvaluationDialog.this.f6923c.setText(LiveEndEvaluationDialog.this.m15507b(4));
                return;
            }
            int string2int = NumberUtils.string2int(liveEvaluationEntity.score, 5) - 1;
            LiveEndEvaluationDialog.this.f6943w.m15479a(LiveEndEvaluationDialog.this.m15506b(string2int, liveEvaluationEntity.tags));
            LiveEndEvaluationDialog.this.f6923c.setText(LiveEndEvaluationDialog.this.m15507b(string2int));
            for (int i = 0; i < LiveEndEvaluationDialog.this.f6942v.length; i++) {
                ImageView imageView = LiveEndEvaluationDialog.this.f6942v[i];
                if (i <= string2int) {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_on);
                } else {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_off);
                }
            }
            LiveEndEvaluationDialog.this.f6932l.setText(liveEvaluationEntity.evaluationContent);
            LiveEndEvaluationDialog.this.m15500c(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            LiveEndEvaluationDialog.this.f6943w.setNewData(LiveEndEvaluationDialog.this.m15516a(4));
            LiveEndEvaluationDialog.this.f6923c.setText(LiveEndEvaluationDialog.this.m15507b(4));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$c */
    /* loaded from: classes2.dex */
    public class C2524c extends ServerResultFunction<LiveEvaluationEntity> {
        public C2524c(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$d */
    /* loaded from: classes2.dex */
    public class C2525d extends SimpleRxObserver<H5WebDataEntity> {
        public C2525d(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                LiveEndEvaluationDialog.this.f6940t.m14372a(h5WebDataEntity.value);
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

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$e */
    /* loaded from: classes2.dex */
    public class C2526e extends ServerResultFunction<H5WebDataEntity> {
        public C2526e(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$f */
    /* loaded from: classes2.dex */
    public class RunnableC2527f implements Runnable {
        public RunnableC2527f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int measuredHeight = LiveEndEvaluationDialog.this.f6922b.getMeasuredHeight();
            if (measuredHeight > 0) {
                ViewGroup.LayoutParams layoutParams = LiveEndEvaluationDialog.this.f6940t.getLayoutParams();
                layoutParams.height = measuredHeight;
                LiveEndEvaluationDialog.this.f6940t.setLayoutParams(layoutParams);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$g */
    /* loaded from: classes2.dex */
    public class C2528g implements BaseQuickAdapter.OnItemClickListener {
        public C2528g() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
            if (menuEntity != null) {
                LiveEndEvaluationDialog.this.f6943w.m15480a(String.valueOf(i), menuEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2529h implements View.OnClickListener {
        public View$OnClickListenerC2529h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2530i implements View.OnClickListener {
        public View$OnClickListenerC2530i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.m15487x();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$j */
    /* loaded from: classes2.dex */
    public class C2531j extends SimpleRxObserver<Integer> {
        public C2531j() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            LiveEndEvaluationDialog.this.f6926f.setText(LiveEndEvaluationDialog.this.mContext.getString(R$string.fq_text_other_comment, String.valueOf(LiveEndEvaluationDialog.this.f6921F - num.intValue())));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$k */
    /* loaded from: classes2.dex */
    public class C2532k implements Function<CharSequence, Integer> {
        public C2532k(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.length());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$l */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2533l implements View.OnClickListener {
        public View$OnClickListenerC2533l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.m15503c(2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$m */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2534m implements View.OnClickListener {
        public View$OnClickListenerC2534m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.m15503c(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$n */
    /* loaded from: classes2.dex */
    public class C2535n extends SimpleRxObserver<Object> {
        public C2535n(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            LiveEndEvaluationDialog.this.showToast(R$string.fq_submit_suc);
            LiveEndEvaluationDialog.this.m15500c(true);
            LiveEndEvaluationDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            LiveEndEvaluationDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$o */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2536o implements View.OnClickListener {
        public View$OnClickListenerC2536o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            for (int i = 0; i < LiveEndEvaluationDialog.this.f6942v.length; i++) {
                ImageView imageView = LiveEndEvaluationDialog.this.f6942v[i];
                if (i <= intValue) {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_on);
                } else {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_off);
                }
            }
            LiveEndEvaluationDialog.this.f6943w.m15482a();
            LiveEndEvaluationDialog.this.f6943w.setNewData(LiveEndEvaluationDialog.this.m15516a(intValue));
            LiveEndEvaluationDialog.this.f6923c.setText(LiveEndEvaluationDialog.this.m15507b(intValue));
            LiveEndEvaluationDialog.this.f6917B = String.valueOf(intValue + 1);
        }

        public /* synthetic */ View$OnClickListenerC2536o(LiveEndEvaluationDialog liveEndEvaluationDialog, RunnableC2527f fVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6944x = bundle.getString("liveId");
        this.f6945y = bundle.getString("liveCount");
        this.f6946z = bundle.getString("chargeType");
        this.f6916A = bundle.getString("ticketPrice");
        this.f6918C = bundle.getLong("watchDuration", 0L);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_end_evaluation;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6943w.setOnItemClickListener(new C2528g());
        this.f6939s.setOnClickListener(new View$OnClickListenerC2529h());
        this.f6928h.setOnClickListener(new View$OnClickListenerC2530i());
        RxTextView.m2837a(this.f6932l).m484c(new C2532k(this)).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2531j());
        this.f6929i.setOnClickListener(new View$OnClickListenerC2533l());
        this.f6938r.setOnClickListener(new View$OnClickListenerC2534m());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f6922b = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.f6923c = (TextView) view.findViewById(R$id.fq_text_score_description);
        this.f6924d = (TextView) view.findViewById(R$id.tv_watch_time);
        this.f6925e = (TextView) view.findViewById(R$id.tv_ticket_price);
        this.f6926f = (TextView) view.findViewById(R$id.tv_other_comment);
        this.f6931k = (RecyclerView) view.findViewById(R$id.fq_rv_comment);
        this.f6927g = (TextView) view.findViewById(R$id.tv_score_result);
        this.f6928h = (TextView) view.findViewById(R$id.tv_submit);
        this.f6930j = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.f6933m = (ImageView) view.findViewById(R$id.fq_img_star_0);
        this.f6934n = (ImageView) view.findViewById(R$id.fq_img_star_1);
        this.f6935o = (ImageView) view.findViewById(R$id.fq_img_star_2);
        this.f6936p = (ImageView) view.findViewById(R$id.fq_img_star_3);
        this.f6937q = (ImageView) view.findViewById(R$id.fq_img_star_4);
        this.f6938r = (ImageView) view.findViewById(R$id.iv_back);
        this.f6939s = (ImageView) view.findViewById(R$id.iv_close);
        this.f6932l = (EditText) view.findViewById(R$id.et_content);
        this.f6929i = (TextView) view.findViewById(R$id.tv_rule_desc);
        this.f6940t = (Html5WebView) view.findViewById(R$id.web_view);
        this.f6942v = new ImageView[]{this.f6933m, this.f6934n, this.f6935o, this.f6936p, this.f6937q};
        this.f6941u = new View$OnClickListenerC2536o(this, null);
        int i = 0;
        while (true) {
            ImageView[] imageViewArr = this.f6942v;
            if (i < imageViewArr.length) {
                ImageView imageView = imageViewArr[i];
                imageView.setTag(Integer.valueOf(i));
                imageView.setOnClickListener(this.f6941u);
                i++;
            } else {
                m15490t();
                this.f6940t.getSettings().setLoadWithOverviewMode(false);
                this.f6940t.getSettings().setUseWideViewPort(false);
                this.f6922b.post(new RunnableC2527f());
                m15503c(1);
                m15488w();
                m15489v();
                return;
            }
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6924d.setText(m15492q());
        this.f6925e.setText(AppUtils.formatMoneyUnitStr(this.mContext, this.f6916A, true));
        this.f6926f.setText(this.mContext.getString(R$string.fq_text_other_comment, String.valueOf(this.f6921F)));
    }

    /* renamed from: q */
    public final String m15492q() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f6918C;
        this.f6919D = currentTimeMillis - j;
        if (j <= 0) {
            return "00'00'";
        }
        long j2 = this.f6919D;
        if (j2 <= 0) {
            return "00'00'";
        }
        this.f6920E = j2 / 1000;
        return C5991i.m1481c(j2);
    }

    /* renamed from: r */
    public final List<String> m15491r() {
        return this.f6943w.m15477b();
    }

    /* renamed from: t */
    public final void m15490t() {
        ((DefaultItemAnimator) this.f6931k.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f6931k.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.f6943w = new C2537p(this, R$layout.fq_item_comment, false);
        this.f6931k.addItemDecoration(new RVDividerGridItem4(this.mContext, 17170445));
        this.f6931k.setAdapter(this.f6943w);
    }

    /* renamed from: v */
    public final void m15489v() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PAY_LIVE)).m484c(new C2526e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2525d(this.mContext));
    }

    /* renamed from: w */
    public final void m15488w() {
        ApiRetrofit.getInstance().getApiService().getLiveEvaluationService(new RequestParams().getTicketRoomBaseInfoParams(this.f6944x, this.f6945y)).m484c(new C2524c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2523b(this.mContext));
    }

    /* renamed from: x */
    public final void m15487x() {
        String trim = this.f6932l.getText().toString().trim();
        List<String> r = m15491r();
        LogUtils.m10297d(r);
        ApiRetrofit.getInstance().getApiService().getLiveEndEvaluationService(new RequestParams().getLiveEndEvaluationParams(this.f6944x, this.f6945y, this.f6946z, this.f6920E, this.f6917B, trim, r)).m484c(new C2522a(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2535n(this.mContext));
    }

    /* renamed from: b */
    public final List<MenuEntity> m15506b(int i, String str) {
        if (i == 0) {
            return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_1_tips), str);
        }
        if (i == 1) {
            return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_2_tips), str);
        }
        if (i == 2) {
            return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_3_tips), str);
        }
        if (i == 3) {
            return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_4_tips), str);
        }
        if (i != 4) {
            return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips), str);
        }
        return m15508a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips), str);
    }

    /* renamed from: c */
    public final void m15503c(int i) {
        int i2 = 0;
        this.f6922b.setVisibility(i == 1 ? 0 : 4);
        this.f6929i.setVisibility(i == 1 ? 0 : 4);
        this.f6939s.setVisibility(i == 1 ? 0 : 4);
        this.f6940t.setVisibility(i == 2 ? 0 : 4);
        ImageView imageView = this.f6938r;
        if (i != 2) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        this.f6930j.setText(i == 1 ? R$string.fq_pay_live_score_title : R$string.fq_week_star_rule_desc);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog$p */
    /* loaded from: classes2.dex */
    public class C2537p extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {

        /* renamed from: a */
        public boolean f6958a;

        /* renamed from: b */
        public List<String> f6959b = new ArrayList();

        /* renamed from: c */
        public List<String> f6960c = new ArrayList();

        public C2537p(LiveEndEvaluationDialog liveEndEvaluationDialog, int i, boolean z) {
            super(i);
            this.f6958a = z;
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.f6959b.contains(String.valueOf(baseViewHolder.getAdapterPosition())) && menuEntity.isSelected;
            TextView textView = (TextView) baseViewHolder.getView(R$id.fq_tv_comment);
            textView.setText(menuEntity.menuTitle);
            textView.setSelected(z);
            textView.setEnabled(!this.f6958a);
        }

        /* renamed from: b */
        public List<String> m15477b() {
            return this.f6960c;
        }

        /* renamed from: a */
        public void m15478a(boolean z) {
            this.f6958a = z;
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public void m15480a(String str, MenuEntity menuEntity) {
            if (this.f6959b.contains(str)) {
                this.f6959b.remove(str);
                this.f6960c.remove(menuEntity.menuTitle);
                menuEntity.setSelected(false);
            } else {
                if (this.f6959b.size() == 3) {
                    this.f6959b.remove(0);
                    this.f6960c.remove(0);
                    menuEntity.setSelected(false);
                }
                this.f6959b.add(str);
                this.f6960c.add(menuEntity.menuTitle);
                menuEntity.setSelected(true);
            }
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public void m15482a() {
            this.f6959b.clear();
            this.f6960c.clear();
        }

        /* renamed from: a */
        public void m15479a(List<MenuEntity> list) {
            if (!(list == null || list.isEmpty())) {
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).isSelected) {
                        this.f6959b.add(String.valueOf(i));
                        this.f6960c.add(list.get(i).menuTitle);
                    }
                }
                setNewData(list);
            }
        }
    }

    /* renamed from: a */
    public static LiveEndEvaluationDialog m15510a(String str, String str2, String str3, long j, String str4) {
        Bundle bundle = new Bundle();
        LiveEndEvaluationDialog liveEndEvaluationDialog = new LiveEndEvaluationDialog();
        bundle.putString("liveId", str);
        bundle.putString("liveCount", str2);
        bundle.putString("chargeType", str3);
        bundle.putLong("watchDuration", j);
        bundle.putString("ticketPrice", str4);
        liveEndEvaluationDialog.setArguments(bundle);
        return liveEndEvaluationDialog;
    }

    /* renamed from: b */
    public final String m15507b(int i) {
        return this.mContext.getResources().getStringArray(R$array.fq_live_end_score_menu)[i];
    }

    /* renamed from: c */
    public final void m15500c(boolean z) {
        float f;
        this.f6927g.setText(z ? R$string.fq_pay_score_result : R$string.fq_text_rate_this_live);
        int i = 0;
        int i2 = 0;
        while (true) {
            ImageView[] imageViewArr = this.f6942v;
            f = 1.0f;
            if (i2 >= imageViewArr.length) {
                break;
            }
            ImageView imageView = imageViewArr[i2];
            if (z) {
                f = 0.4f;
            }
            imageView.setAlpha(f);
            imageView.setEnabled(!z);
            i2++;
        }
        this.f6923c.setAlpha(z ? 0.4f : 1.0f);
        this.f6928h.setEnabled(!z);
        this.f6928h.setText(z ? R$string.fq_pay_submit_yes : R$string.fq_pay_anonymous_submit);
        EditText editText = this.f6932l;
        if (!z) {
            i = R$drawable.fq_shape_anchor_pay_et_bg;
        }
        editText.setBackgroundResource(i);
        this.f6932l.setEnabled(!z);
        RecyclerView recyclerView = this.f6931k;
        if (z) {
            f = 0.4f;
        }
        recyclerView.setAlpha(f);
        this.f6931k.setEnabled(!z);
        this.f6943w.m15478a(z);
    }

    /* renamed from: a */
    public final List<MenuEntity> m15516a(int i) {
        if (i == 0) {
            return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_1_tips));
        }
        if (i == 1) {
            return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_2_tips));
        }
        if (i == 2) {
            return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_3_tips));
        }
        if (i == 3) {
            return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_4_tips));
        }
        if (i != 4) {
            return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips));
        }
        return m15509a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips));
    }

    /* renamed from: a */
    public final List<MenuEntity> m15509a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = str;
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final List<MenuEntity> m15508a(String[] strArr, String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = str2;
            menuEntity.isSelected = !TextUtils.isEmpty(str) && str.contains(str2);
            arrayList.add(menuEntity);
        }
        return arrayList;
    }
}
