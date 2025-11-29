package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.StatusView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "initView", "", "setListener", "status", "", "Companion", "RefreshDataListener", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.StatusView */
/* loaded from: classes11.dex */
public final class StatusView extends LinearLayout {
    public static final Companion Companion = new Companion(null);
    public static final int LOADING = 2;
    public static final int LOAD_FAILURE = 1;
    public static final int LOAD_MORE = 0;
    public static final int LOAD_SUCCESS = 3;
    private HashMap _$_findViewCache;
    private RefreshDataListener listener;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "", "loadFailure", "", "loadMore", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.StatusView$RefreshDataListener */
    /* loaded from: classes11.dex */
    public interface RefreshDataListener {
        void loadFailure();

        void loadMore();
    }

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ StatusView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView$Companion;", "", "()V", "LOADING", "", "LOAD_FAILURE", "LOAD_MORE", "LOAD_SUCCESS", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.StatusView$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_status_view, (ViewGroup) this, true);
    }

    public final void status(int i) {
        if (i == 0) {
            FrameLayout fl_layout = (FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(fl_layout, "fl_layout");
            fl_layout.setVisibility(0);
            ImageView iv_icon = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(iv_icon, "iv_icon");
            iv_icon.setVisibility(8);
            LottieAnimationView lav_loading = (LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lav_loading, "lav_loading");
            lav_loading.setVisibility(8);
            ((LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading)).cancelAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name), C4334R.C4342style.text_system1_12_regular);
            TextView tv_name = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name, "tv_name");
            tv_name.setText("更多明细");
            ((FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.StatusView$status$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatusView.RefreshDataListener refreshDataListener;
                    refreshDataListener = StatusView.this.listener;
                    if (refreshDataListener != null) {
                        refreshDataListener.loadMore();
                    }
                }
            });
        } else if (i == 1) {
            FrameLayout fl_layout2 = (FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(fl_layout2, "fl_layout");
            fl_layout2.setVisibility(0);
            ImageView iv_icon2 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(iv_icon2, "iv_icon");
            iv_icon2.setVisibility(getVisibility());
            LottieAnimationView lav_loading2 = (LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lav_loading2, "lav_loading");
            lav_loading2.setVisibility(8);
            ((LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading)).cancelAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name), C4334R.C4342style.text_99_12_regular);
            TextView tv_name2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name2, "tv_name");
            tv_name2.setText("加载失败，请点击重试！");
            ((FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.StatusView$status$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatusView.RefreshDataListener refreshDataListener;
                    refreshDataListener = StatusView.this.listener;
                    if (refreshDataListener != null) {
                        refreshDataListener.loadFailure();
                    }
                }
            });
        } else if (i == 2) {
            FrameLayout fl_layout3 = (FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(fl_layout3, "fl_layout");
            fl_layout3.setVisibility(0);
            ImageView iv_icon3 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(iv_icon3, "iv_icon");
            iv_icon3.setVisibility(8);
            LottieAnimationView lav_loading3 = (LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lav_loading3, "lav_loading");
            lav_loading3.setVisibility(0);
            ((LottieAnimationView) _$_findCachedViewById(C4334R.C4339id.lav_loading)).playAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name), C4334R.C4342style.text_99_12_regular);
            TextView tv_name3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name3, "tv_name");
            tv_name3.setText("加载中…");
            ((FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout)).setOnClickListener(StatusView$status$3.INSTANCE);
        } else if (i == 3) {
            FrameLayout fl_layout4 = (FrameLayout) _$_findCachedViewById(C4334R.C4339id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(fl_layout4, "fl_layout");
            fl_layout4.setVisibility(8);
        }
    }

    public final void setListener(@NotNull RefreshDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
