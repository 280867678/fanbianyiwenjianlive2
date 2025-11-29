package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.lvideo.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/ShortVideoActivityView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onClickListener", "Lcom/common/use/delayclick/HOnClickListener;", "initView", "", "setHOnClickListener", "setText", "text", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ShortVideoActivityView extends LinearLayout {
    private HashMap _$_findViewCache;
    private HOnClickListener onClickListener;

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

    public ShortVideoActivityView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ ShortVideoActivityView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_s_v_activity, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getContext(), 32.0f));
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        inflate.setOnClickListener(new ShortVideoActivityView$initView$1(this));
    }

    public final void setText(@Nullable String str) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_activity);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_activity");
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setHOnClickListener(@NotNull HOnClickListener hOnClickListener) {
        Intrinsics.checkNotNullParameter(hOnClickListener, "onClickListener");
        this.onClickListener = hOnClickListener;
    }
}
