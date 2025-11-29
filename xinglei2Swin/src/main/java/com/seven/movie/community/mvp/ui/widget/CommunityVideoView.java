package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0016J4\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0014¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityVideoView;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dismissProgressDialog", "", "onFullScreen", "showProgressDialog", "deltaX", "", "seekTime", "", "seekTimePosition", "", "totalTime", "totalTimeDuration", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityVideoView extends UpPlayerVideoView {
    private HashMap _$_findViewCache;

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

    public CommunityVideoView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public /* synthetic */ CommunityVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public void onFullScreen() {
        super.onFullScreen();
        View errorView = getErrorView();
        if (errorView != null) {
            errorView.setVisibility(8);
        }
        ImageView imageView = this.imgSetting;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    protected void showProgressDialog(float f, @Nullable String str, int i, @Nullable String str2, int i2) {
        if (isIfCurrentIsFullscreen()) {
            super.showProgressDialog(f, str, i, str2, i2);
        }
    }

    protected void dismissProgressDialog() {
        if (isIfCurrentIsFullscreen()) {
            super.dismissProgressDialog();
        }
    }
}
