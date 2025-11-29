package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonres/widget/PostTimeBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getTime", "", "initListener", "", "initView", "setProgress", NotificationCompat.CATEGORY_PROGRESS, "setTime", AopConstants.TIME_KEY, "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PostTimeBar extends LinearLayout {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostTimeBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ PostTimeBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_post_time, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initListener();
    }

    public final void initListener() {
        ((SeekBar) _$_findCachedViewById(C4053R.C4058id.progress)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.seven.movie.commonres.widget.PostTimeBar$initListener$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
                PostTimeBar.this.setProgress(i);
            }
        });
    }

    public final void setTime(int i) {
        SeekBar progress = (SeekBar) _$_findCachedViewById(C4053R.C4058id.progress);
        Intrinsics.checkNotNullExpressionValue(progress, "progress");
        progress.setMax(i);
        setProgress(i);
        SeekBar progress2 = (SeekBar) _$_findCachedViewById(C4053R.C4058id.progress);
        Intrinsics.checkNotNullExpressionValue(progress2, "progress");
        progress2.setProgress(i);
    }

    public final void setProgress(int i) {
        TextView tv_title = (TextView) _$_findCachedViewById(C4053R.C4058id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setText("");
        ((TextView) _$_findCachedViewById(C4053R.C4058id.tv_title)).append("最近");
        Context context = getContext();
        StringBuilder sb = new StringBuilder();
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        ((TextView) _$_findCachedViewById(C4053R.C4058id.tv_title)).append(TextStyleUtils.specifyColorAndBoldStyle(context, sb.toString(), C4053R.C4056color.color_theme1));
        ((TextView) _$_findCachedViewById(C4053R.C4058id.tv_title)).append("天内发布的帖子");
    }

    public final int getTime() {
        SeekBar progress = (SeekBar) _$_findCachedViewById(C4053R.C4058id.progress);
        Intrinsics.checkNotNullExpressionValue(progress, "progress");
        return progress.getProgress();
    }
}
