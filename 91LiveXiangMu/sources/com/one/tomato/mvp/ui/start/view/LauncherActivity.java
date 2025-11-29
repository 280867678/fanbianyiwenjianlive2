package com.one.tomato.mvp.ui.start.view;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.PagerSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.ui.start.adapater.LauncherAdapater;
import com.one.tomato.utils.AppIdHistoryManger;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LauncherActivity.kt */
/* loaded from: classes3.dex */
public final class LauncherActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private LauncherAdapater adapter;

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
        return R.layout.activity_launcher;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: LauncherActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, LauncherActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 0, false));
        }
        new PagerSnapHelper().attachToRecyclerView((RecyclerView) _$_findCachedViewById(R$id.recycler_view));
        Context mContext = getMContext();
        RecyclerView recycler_view = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        this.adapter = new LauncherAdapater(mContext, recycler_view);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        setListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        ArrayList arrayListOf;
        arrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf((int) R.drawable.icon_launcher_1), Integer.valueOf((int) R.drawable.icon_launcher_2), Integer.valueOf((int) R.drawable.icon_launcher_4));
        LauncherAdapater launcherAdapater = this.adapter;
        if (launcherAdapater != null) {
            launcherAdapater.setNewData(arrayListOf);
        }
        LauncherAdapater launcherAdapater2 = this.adapter;
        if (launcherAdapater2 != null) {
            launcherAdapater2.setEnableLoadMore(false);
        }
        initIndex(arrayListOf.size() - 1);
        updateIndex(0);
        AppIdHistoryManger.INSTANCE.deleteHistoryAppId(this);
    }

    public final void setListener() {
        LauncherActivity$setListener$clickJoinCallBack$1 launcherActivity$setListener$clickJoinCallBack$1 = new LauncherActivity$setListener$clickJoinCallBack$1(this);
        LauncherAdapater launcherAdapater = this.adapter;
        if (launcherAdapater != null) {
            launcherAdapater.setClickJoinCallBack(launcherActivity$setListener$clickJoinCallBack$1);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.tomato.mvp.ui.start.view.LauncherActivity$setListener$1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    Intrinsics.checkParameterIsNotNull(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i);
                    if (i == 0) {
                        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        if (layoutManager != null) {
                            LauncherActivity.this.updateIndex(((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition());
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
                    }
                }
            });
        }
    }

    private final void initIndex(int i) {
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                ImageView imageView = new ImageView(getMContext());
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.line_index);
                if (linearLayout != null) {
                    linearLayout.addView(imageView);
                }
                imageView.setImageResource(R.drawable.launcher_index_select);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = (int) DisplayMetricsUtils.dp2px(6.0f);
                    layoutParams2.height = (int) DisplayMetricsUtils.dp2px(6.0f);
                    layoutParams2.setMargins((int) DisplayMetricsUtils.dp2px(6.0f), 0, (int) DisplayMetricsUtils.dp2px(6.0f), 0);
                    if (i2 != i) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIndex(int i) {
        int childCount;
        List<Integer> data;
        LauncherAdapater launcherAdapater = this.adapter;
        if (i == ((launcherAdapater == null || (data = launcherAdapater.getData()) == null) ? 0 : data.size()) - 1) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.line_index);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.line_index);
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.line_index);
        if (linearLayout3 != null && (childCount = linearLayout3.getChildCount() - 1) >= 0) {
            int i2 = 0;
            while (true) {
                View childAt = linearLayout3.getChildAt(i2);
                Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(i)");
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    imageView.setSelected(false);
                    if (i == i2) {
                        imageView.setSelected(true);
                    }
                }
                if (i2 != childCount) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
