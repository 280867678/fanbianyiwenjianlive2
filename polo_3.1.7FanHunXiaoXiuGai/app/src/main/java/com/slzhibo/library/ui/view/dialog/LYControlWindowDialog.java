package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.ui.adapter.LYModelAdapter;
import com.slzhibo.library.ui.view.custom.FQPaintView;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.chart.SuitLines;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.p325d.OnLYDeviceCallback;
import p067e.slzhibo.library.ui.view.widget.p367m.Unit;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog */
/* loaded from: classes2.dex */
public class LYControlWindowDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f6879f;

    /* renamed from: g */
    public TextView f6880g;

    /* renamed from: h */
    public TextView f6881h;

    /* renamed from: i */
    public View f6882i;

    /* renamed from: j */
    public ImageView f6883j;

    /* renamed from: k */
    public SuitLines f6884k;

    /* renamed from: l */
    public FQPaintView f6885l;

    /* renamed from: m */
    public RecyclerView f6886m;

    /* renamed from: n */
    public LYModelAdapter f6887n;

    /* renamed from: p */
    public List<LYModelDataEntity.Data> f6889p;

    /* renamed from: q */
    public LYModelDataEntity.Data f6890q;

    /* renamed from: r */
    public String f6891r;

    /* renamed from: s */
    public OnLYDeviceCallback f6892s;

    /* renamed from: t */
    public String f6893t;

    /* renamed from: o */
    public int f6888o = 0;

    /* renamed from: u */
    public boolean f6894u = true;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2509b implements View.OnClickListener {
        public View$OnClickListenerC2509b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowDialog.this.f6892s != null) {
                if (LYControlWindowDialog.this.m15535v()) {
                    LYControlWindowDialog.this.f6892s.mo4249a(LYControlWindowDialog.this.f6888o, LYControlWindowDialog.this.m15537r());
                } else {
                    LYControlWindowDialog.this.f6892s.mo4249a(LYControlWindowDialog.this.f6888o, LYControlWindowDialog.this.f6890q);
                }
                LYControlWindowDialog.this.f6894u = true;
                LYControlWindowDialog.this.dismiss();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2510c implements View.OnClickListener {
        public View$OnClickListenerC2510c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowDialog.this.f6892s != null) {
                LYControlWindowDialog.this.f6894u = false;
                LYControlWindowDialog.this.dismiss();
                LYControlWindowDialog.this.f6892s.mo4250a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2511d implements View.OnClickListener {
        public View$OnClickListenerC2511d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYControlWindowDialog.this.m15534w();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$e */
    /* loaded from: classes2.dex */
    public class C2512e implements BaseQuickAdapter.OnItemClickListener {
        public C2512e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            LYModelDataEntity.Data data = (LYModelDataEntity.Data) baseQuickAdapter.getItem(i);
            if (data != null) {
                LYControlWindowDialog.this.f6890q = data;
                LYControlWindowDialog.this.f6887n.m16991a(i);
                LYControlWindowDialog.this.f6888o = data.modelType;
                if (LYControlWindowDialog.this.m15535v()) {
                    LYControlWindowDialog lYControlWindowDialog = LYControlWindowDialog.this;
                    lYControlWindowDialog.m15560a(lYControlWindowDialog.f6888o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog lYControlWindowDialog2 = LYControlWindowDialog.this;
                lYControlWindowDialog2.m15560a(lYControlWindowDialog2.f6888o, data);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$f */
    /* loaded from: classes2.dex */
    public class C2513f extends SimpleRxObserver<LYModelDataEntity> {
        public C2513f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LYModelDataEntity lYModelDataEntity) {
            if (lYModelDataEntity != null) {
                LYControlWindowDialog.this.f6889p = lYModelDataEntity.modelData;
                LYControlWindowDialog.this.f6893t = lYModelDataEntity.secondPrice;
                LYControlWindowDialog.this.f6887n.setNewData(LYControlWindowDialog.this.f6889p);
                LYModelDataEntity.Data data = new LYModelDataEntity.Data();
                data.modelType = -2;
                data.name = LYControlWindowDialog.this.getString(R$string.fq_ly_mode_custom);
                LYControlWindowDialog.this.f6887n.addData((LYModelAdapter) data);
                if (LYControlWindowDialog.this.m15535v()) {
                    LYControlWindowDialog.this.f6887n.m16991a(LYControlWindowDialog.this.f6887n.getData().size() - 1);
                    LYControlWindowDialog lYControlWindowDialog = LYControlWindowDialog.this;
                    lYControlWindowDialog.m15560a(lYControlWindowDialog.f6888o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog.this.f6887n.m16991a(0);
                LYControlWindowDialog lYControlWindowDialog2 = LYControlWindowDialog.this;
                lYControlWindowDialog2.f6890q = lYControlWindowDialog2.f6887n.getData().get(0);
                LYControlWindowDialog lYControlWindowDialog3 = LYControlWindowDialog.this;
                lYControlWindowDialog3.f6888o = lYControlWindowDialog3.f6890q.modelType;
                if (LYControlWindowDialog.this.m15535v()) {
                    LYControlWindowDialog lYControlWindowDialog4 = LYControlWindowDialog.this;
                    lYControlWindowDialog4.m15560a(lYControlWindowDialog4.f6888o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog lYControlWindowDialog5 = LYControlWindowDialog.this;
                lYControlWindowDialog5.m15560a(lYControlWindowDialog5.f6888o, LYControlWindowDialog.this.f6890q);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$g */
    /* loaded from: classes2.dex */
    public class C2514g extends ServerResultFunction<LYModelDataEntity> {
        public C2514g(LYControlWindowDialog lYControlWindowDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6891r = bundle.getString(ConstantUtils.RESULT_ID);
        this.f6888o = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.5d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_ly_control_window;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6885l.setMoveListener(new C2508a());
        this.f6879f.setOnClickListener(new View$OnClickListenerC2509b());
        view.findViewById(R$id.iv_scaling_shrink).setOnClickListener(new View$OnClickListenerC2510c());
        this.f6883j.setOnClickListener(new View$OnClickListenerC2511d());
        this.f6887n.setOnItemClickListener(new C2512e());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6879f = (TextView) view.findViewById(R$id.tv_send);
        this.f6880g = (TextView) view.findViewById(R$id.tv_time);
        this.f6881h = (TextView) view.findViewById(R$id.tv_money);
        this.f6882i = view.findViewById(R$id.rl_preview_bg);
        this.f6883j = (ImageView) view.findViewById(R$id.iv_edit);
        this.f6884k = (SuitLines) view.findViewById(R$id.chart_view);
        this.f6885l = (FQPaintView) view.findViewById(R$id.fq_paint_view);
        this.f6886m = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f6884k.setMinAndMaxOfY(0.0f, 20.0f);
        this.f6882i.setVisibility(8);
        m15536t();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f6894u) {
            m15534w();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6894u = true;
        m15533x();
    }

    /* renamed from: r */
    public final LYModelDataEntity.Data m15537r() {
        LYModelDataEntity.Data customLYModelDataEntity = this.f6884k.getCustomLYModelDataEntity();
        customLYModelDataEntity.totalPrice = String.valueOf(NumberUtils.string2int(customLYModelDataEntity.duration) * NumberUtils.string2int(this.f6893t));
        customLYModelDataEntity.f4639id = "";
        return customLYModelDataEntity;
    }

    /* renamed from: t */
    public final void m15536t() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.f6887n = new LYModelAdapter(R$layout.fq_item_list_ly_model);
        this.f6886m.setAdapter(this.f6887n);
        this.f6886m.setLayoutManager(linearLayoutManager);
        this.f6887n.bindToRecyclerView(this.f6886m);
    }

    /* renamed from: v */
    public final boolean m15535v() {
        return this.f6888o == -2;
    }

    /* renamed from: w */
    public void m15534w() {
        this.f6884k.m14142f();
        this.f6880g.setText(C5991i.m1481c(0L));
        this.f6881h.setText(AppUtils.formatMoneyUnitStr(this.mContext, "0", false));
        this.f6885l.m16587a();
        this.f6879f.setEnabled(false);
    }

    /* renamed from: x */
    public final void m15533x() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.f6891r)).m484c(new C2514g(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2513f(this.mContext));
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYControlWindowDialog$a */
    /* loaded from: classes2.dex */
    public class C2508a implements FQPaintView.AbstractC2293b {
        public C2508a() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.FQPaintView.AbstractC2293b
        /* renamed from: a */
        public void mo15531a(float f) {
            if (LYControlWindowDialog.this.m15535v()) {
                LYControlWindowDialog.this.f6884k.m14155a(new Unit(f * 20.0f));
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.FQPaintView.AbstractC2293b
        /* renamed from: a */
        public void mo15532a() {
            if (LYControlWindowDialog.this.m15535v()) {
                LYControlWindowDialog.this.f6880g.setText(C5991i.m1481c(LYControlWindowDialog.this.f6884k.getCustomTime() * 1000));
                LYControlWindowDialog.this.f6881h.setText(AppUtils.formatMoneyUnitStr(LYControlWindowDialog.this.mContext, String.valueOf(LYControlWindowDialog.this.f6884k.getCustomTime() * NumberUtils.string2int(LYControlWindowDialog.this.f6893t)), false));
                if (LYControlWindowDialog.this.f6884k.m14139i()) {
                    LYControlWindowDialog.this.f6879f.setEnabled(true);
                }
            }
        }
    }

    /* renamed from: a */
    public static LYControlWindowDialog m15550a(String str, int i, OnLYDeviceCallback fVar) {
        LYControlWindowDialog lYControlWindowDialog = new LYControlWindowDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        lYControlWindowDialog.setArguments(bundle);
        lYControlWindowDialog.m15552a(fVar);
        return lYControlWindowDialog;
    }

    /* renamed from: a */
    public void m15552a(OnLYDeviceCallback fVar) {
        this.f6892s = fVar;
    }

    /* renamed from: a */
    public final void m15560a(int i, LYModelDataEntity.Data data) {
        this.f6888o = i;
        this.f6885l.setFrozen(i != -2);
        if (i != -2) {
            this.f6879f.setEnabled(true);
        } else {
            this.f6879f.setEnabled(this.f6884k.m14139i());
        }
        this.f6883j.setVisibility(m15535v() ? 0 : 4);
        if (data != null) {
            this.f6880g.setText(C5991i.m1481c(NumberUtils.string2long(data.duration) * 1000));
            this.f6881h.setText(AppUtils.formatMoneyUnitStr(this.mContext, data.totalPrice, false));
            this.f6884k.setDynamicMode(false);
            this.f6884k.m14154a(m15551a(data.waveBand));
            return;
        }
        this.f6884k.setDynamicMode(true);
        this.f6880g.setText(C5991i.m1481c(this.f6884k.getCustomTime() * 1000));
        this.f6881h.setText(AppUtils.formatMoneyUnitStr(this.mContext, String.valueOf(this.f6884k.getCustomTime() * NumberUtils.string2int(this.f6893t)), false));
    }

    /* renamed from: a */
    public final List<Unit> m15551a(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : C5970b0.m1617c(str)) {
            arrayList.add(new Unit(NumberUtils.string2int(str2)));
        }
        return arrayList;
    }
}
