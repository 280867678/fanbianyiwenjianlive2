package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u000fB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "initView", "", "setListener", "status", "", "Companion", "RefreshDataListener", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class StatusView extends LinearLayout {
    public static final Companion Companion = new Companion();
    public static final int LOADING = 2;
    public static final int LOAD_FAILURE = 1;
    public static final int LOAD_MORE = 0;
    public static final int LOAD_SUCCESS = 3;
    private HashMap _$_findViewCache;
    private RefreshDataListener listener;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView$Companion;", "", "()V", "LOADING", "", "LOAD_FAILURE", "LOAD_MORE", "LOAD_SUCCESS", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "", "loadFailure", "", "loadMore", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public StatusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ StatusView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_status_view, this, true);
    }

    public final void status(int i) {
        String str = "tv_name";
        String str2 = "lav_loading";
        String str3 = "iv_icon";
        String str4 = "fl_layout";
        FrameLayout frameLayout;
        ImageView imageView;
        LottieAnimationView lottieAnimationView;
        TextView textView;
        if (i == 0) {
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str4);
            frameLayout.setVisibility(0);
            imageView = (ImageView) _$_findCachedViewById(R.id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(imageView, str3);
            imageView.setVisibility(8);
            lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, str2);
            lottieAnimationView.setVisibility(8);
            ((LottieAnimationView) _$_findCachedViewById(R.id.lav_loading)).cancelAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_name), R.style.text_system1_12_regular);
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("更多明细");
            ((FrameLayout) _$_findCachedViewById(R.id.fl_layout)).setOnClickListener(new StatusView$status$1(this));
        } else if (i == 1) {
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str4);
            frameLayout.setVisibility(0);
            imageView = (ImageView) _$_findCachedViewById(R.id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(imageView, str3);
            imageView.setVisibility(getVisibility());
            lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, str2);
            lottieAnimationView.setVisibility(8);
            ((LottieAnimationView) _$_findCachedViewById(R.id.lav_loading)).cancelAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_name), R.style.text_99_12_regular);
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("加载失败，请点击重试！");
            ((FrameLayout) _$_findCachedViewById(R.id.fl_layout)).setOnClickListener(new StatusView$status$2(this));
        } else if (i == 2) {
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str4);
            frameLayout.setVisibility(0);
            imageView = (ImageView) _$_findCachedViewById(R.id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(imageView, str3);
            imageView.setVisibility(8);
            lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lav_loading);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, str2);
            lottieAnimationView.setVisibility(0);
            ((LottieAnimationView) _$_findCachedViewById(R.id.lav_loading)).playAnimation();
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_name), R.style.text_99_12_regular);
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("加载中…");
            ((FrameLayout) _$_findCachedViewById(R.id.fl_layout)).setOnClickListener(StatusView$status$3.INSTANCE);
        } else if (i == 3) {
            frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_layout);
            Intrinsics.checkNotNullExpressionValue(frameLayout, str4);
            frameLayout.setVisibility(8);
        }
    }

    public final void setListener(@NotNull RefreshDataListener refreshDataListener) {
        Intrinsics.checkNotNullParameter(refreshDataListener, "listener");
        this.listener = refreshDataListener;
    }
}
