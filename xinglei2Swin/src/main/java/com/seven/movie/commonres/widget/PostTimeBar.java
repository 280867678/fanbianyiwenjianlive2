package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.utils.TextStyleUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/commonres/widget/PostTimeBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getTime", "", "initListener", "", "initView", "setProgress", "progress", "setTime", "time", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public PostTimeBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ PostTimeBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_post_time, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        initListener();
    }

    public final void initListener() {
        ((SeekBar) _$_findCachedViewById(R$id.progress)).setOnSeekBarChangeListener(new PostTimeBar$initListener$1(this));
    }

    public final void setTime(int i) {
        SeekBar seekBar = (SeekBar) _$_findCachedViewById(R$id.progress);
        String str = NotificationCompat.CATEGORY_PROGRESS;
        Intrinsics.checkNotNullExpressionValue(seekBar, str);
        seekBar.setMax(i);
        setProgress(i);
        seekBar = (SeekBar) _$_findCachedViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(seekBar, str);
        seekBar.setProgress(i);
    }

    public final void setProgress(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        textView.setText("");
        ((TextView) _$_findCachedViewById(R$id.tv_title)).append("最近");
        textView = (TextView) _$_findCachedViewById(R$id.tv_title);
        Context context = getContext();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(' ');
        stringBuilder.append(i);
        stringBuilder.append(' ');
        textView.append(TextStyleUtils.specifyColorAndBoldStyle(context, stringBuilder.toString(), R$color.color_theme1));
        ((TextView) _$_findCachedViewById(R$id.tv_title)).append("天内发布的帖子");
    }

    public final int getTime() {
        SeekBar seekBar = (SeekBar) _$_findCachedViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(seekBar, NotificationCompat.CATEGORY_PROGRESS);
        return seekBar.getProgress();
    }
}
