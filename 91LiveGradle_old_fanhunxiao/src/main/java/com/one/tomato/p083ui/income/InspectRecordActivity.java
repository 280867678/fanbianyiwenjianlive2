package com.one.tomato.p083ui.income;

import android.content.Context;
import android.content.Intent;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.InspectRecord;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.recyclerview.BaseGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections._ArraysJvm;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.ui.income.InspectRecordActivity */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_inspect_record;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.ui.income.InspectRecordActivity$Companion */
    /* compiled from: InspectRecordActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, InspectRecordActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBarUtil.init(this, (int) R.id.ll_title);
        setListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        getIncomeAccountBalance();
        requestInspectList();
    }

    private final void setListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new InspectRecordActivity$setListener$1(this));
        TextView textView = (TextView) _$_findCachedViewById(R$id.right_txt);
        if (textView != null) {
            textView.setOnClickListener(new InspectRecordActivity$setListener$2(this));
        }
    }

    private final void getIncomeAccountBalance() {
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new InspectRecordActivity$getIncomeAccountBalance$1(this));
    }

    private final void requestInspectList() {
        ApiImplService.Companion.getApiImplService().requestInspectList(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new InspectRecordActivity$requestInspectList$1(this)).subscribe(new InspectRecordActivity$requestInspectList$2(this));
    }

    /* access modifiers changed from: private */
    public final void initRecordAdapter(ArrayList<InspectRecord> arrayList) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.inspect_adapter_titles);
        Intrinsics.checkExpressionValueIsNotNull(stringArray, "resources.getStringArray…y.inspect_adapter_titles)");
        ref$ObjectRef.element.addAll(_ArraysJvm.asList(stringArray));
        if (arrayList.isEmpty()) {
            ref$ObjectRef.element.add("--");
            ref$ObjectRef.element.add("--");
            ref$ObjectRef.element.add("--");
            ref$ObjectRef.element.add("--");
        } else {
            Iterator<InspectRecord> it = arrayList.iterator();
            while (it.hasNext()) {
                InspectRecord next = it.next();
                double d = (double) 100;
                ref$ObjectRef.element.add(FormatUtil.formatTwo(Double.valueOf(next.amount / d)));
                ref$ObjectRef.element.add(FormatUtil.formatTwo(Double.valueOf(next.amount / d)));
                ref$ObjectRef.element.add(FormatUtil.formatTwo(Double.valueOf(next.auditAmount / d)));
                ref$ObjectRef.element.add(AppUtil.getString(next.status == 1 ? R.string.inspect_status_pass : R.string.inspect_status_un_pass));
            }
        }
        InspectRecordActivity$initRecordAdapter$adapter$1 inspectRecordActivity$initRecordAdapter$adapter$1 = new InspectRecordActivity$initRecordAdapter$adapter$1(this, ref$ObjectRef, getMContext(), R.layout.item_credit_rule, ref$ObjectRef.element, (RecyclerView) _$_findCachedViewById(R$id.recyclerView));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setVerticalSpan(R.dimen.dimen_1);
        builder.setHorizontalSpan(R.dimen.dimen_1);
        builder.setColor(getResources().getColor(R.color.disable));
        builder.setShowLastLine(false);
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).addItemDecoration(builder.build());
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).setLayoutManager(new BaseGridLayoutManager(getMContext(), 4));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView)).setAdapter(inspectRecordActivity$initRecordAdapter$adapter$1);
        inspectRecordActivity$initRecordAdapter$adapter$1.setEnableLoadMore(false);
    }
}
