package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.lvideo.C4717R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/ShortVideoActivityView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onClickListener", "Lcom/common/use/delayclick/HOnClickListener;", "initView", "", "setHOnClickListener", "setText", "text", "", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.ShortVideoActivityView */
/* loaded from: classes14.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoActivityView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ ShortVideoActivityView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.view_s_v_activity, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getContext(), 32.0f));
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.ShortVideoActivityView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HOnClickListener hOnClickListener;
                hOnClickListener = ShortVideoActivityView.this.onClickListener;
                if (hOnClickListener != null) {
                    hOnClickListener.onClick(view2);
                }
            }
        });
    }

    public final void setText(@Nullable String str) {
        TextView tv_activity = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_activity);
        Intrinsics.checkNotNullExpressionValue(tv_activity, "tv_activity");
        if (str == null) {
            str = "";
        }
        tv_activity.setText(str);
    }

    public final void setHOnClickListener(@NotNull HOnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onClickListener = onClickListener;
    }
}
