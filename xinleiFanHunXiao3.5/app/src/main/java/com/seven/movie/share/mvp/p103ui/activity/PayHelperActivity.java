package com.seven.movie.share.mvp.p103ui.activity;

import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.share.C5497R;
import com.seven.movie.share.mvp.adapter.PayHelperAdapter;
import com.seven.movie.share.mvp.contract.PayHelperContract;
import com.seven.movie.share.mvp.presenter.PayHelperPresenter;
import com.seven.movie.share.p102di.component.DaggerPayHelperComponent;
import com.seven.movie.share.p102di.module.PayHelperModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.SHARE_PAY_HELPER)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0014J\b\u0010\u0010\u001a\u00020\u000eH\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J\u0016\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/share/mvp/ui/activity/PayHelperActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/share/mvp/presenter/PayHelperPresenter;", "Lcom/seven/movie/share/mvp/contract/PayHelperContract$View;", "()V", "adapter", "Lcom/seven/movie/share/mvp/adapter/PayHelperAdapter;", "getAdapter", "()Lcom/seven/movie/share/mvp/adapter/PayHelperAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getLayoutId", "", "initRecyclerView", "", "initTitleBarView", "initWidget", "setText", "url", "", C1065j.f695d, "title", "setUrls", "urls", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDownLine", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.share.mvp.ui.activity.PayHelperActivity */
/* loaded from: classes3.dex */
public final class PayHelperActivity extends HLWBaseActivity<PayHelperPresenter> implements PayHelperContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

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

    @NotNull
    public final PayHelperAdapter getAdapter() {
        return (PayHelperAdapter) this.adapter$delegate.getValue();
    }

    public PayHelperActivity() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(PayHelperActivity$adapter$2.INSTANCE);
        this.adapter$delegate = lazy;
    }

    public static final /* synthetic */ PayHelperPresenter access$getMPresenter$p(PayHelperActivity payHelperActivity) {
        return (PayHelperPresenter) payHelperActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerPayHelperComponent.builder().appComponent(appComponent).payHelperModule(new PayHelperModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5497R.C5504layout.activity_pay_helper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initRecyclerView();
        ((TextView) _$_findCachedViewById(C5497R.C5502id.tv_text)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.share.mvp.ui.activity.PayHelperActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PayHelperPresenter access$getMPresenter$p = PayHelperActivity.access$getMPresenter$p(PayHelperActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.onClick();
                }
            }
        });
    }

    @Override // com.seven.movie.share.mvp.contract.PayHelperContract.View
    public void setText(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        TextView tv_text = (TextView) _$_findCachedViewById(C5497R.C5502id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        tv_text.setVisibility(0);
        TextView tv_text2 = (TextView) _$_findCachedViewById(C5497R.C5502id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text2, "tv_text");
        tv_text2.setText(url);
    }

    @Override // com.seven.movie.share.mvp.contract.PayHelperContract.View
    public void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mTitleBarView.updateTitle(title);
    }

    @Override // com.seven.movie.share.mvp.contract.PayHelperContract.View
    public void setUrls(@NotNull List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        getAdapter().setNewData(urls);
    }

    @Override // com.seven.movie.share.mvp.contract.PayHelperContract.View
    public void showDownLine() {
        TextView tv_text = (TextView) _$_findCachedViewById(C5497R.C5502id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text, "tv_text");
        TextPaint paint = tv_text.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "tv_text.paint");
        paint.setFlags(8);
        TextView tv_text2 = (TextView) _$_findCachedViewById(C5497R.C5502id.tv_text);
        Intrinsics.checkNotNullExpressionValue(tv_text2, "tv_text");
        TextPaint paint2 = tv_text2.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint2, "tv_text.paint");
        paint2.setAntiAlias(true);
    }

    public final void initRecyclerView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C5497R.C5502id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(linearLayoutManager);
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C5497R.C5502id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setAdapter(getAdapter());
    }
}
