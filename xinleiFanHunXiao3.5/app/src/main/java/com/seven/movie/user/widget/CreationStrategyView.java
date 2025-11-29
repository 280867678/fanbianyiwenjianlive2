package com.seven.movie.user.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.widget.CreationStrategyView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/user/widget/CreationStrategyView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "creationStrategyListener", "Lcom/seven/movie/user/widget/CreationStrategyView$CreationStrategyListener;", "initView", "", "setCreationStrategyOnClick", "CreationStrategyListener", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreationStrategyView extends LinearLayout {
    private HashMap _$_findViewCache;
    private CreationStrategyListener creationStrategyListener;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/user/widget/CreationStrategyView$CreationStrategyListener;", "", "skillOnClick", "", "toolOnClick", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface CreationStrategyListener {
        void skillOnClick();

        void toolOnClick();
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

    public /* synthetic */ CreationStrategyView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationStrategyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.view_creator_strategy, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        ((FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_skill)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.CreationStrategyView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CreationStrategyView.CreationStrategyListener creationStrategyListener;
                creationStrategyListener = CreationStrategyView.this.creationStrategyListener;
                if (creationStrategyListener != null) {
                    creationStrategyListener.skillOnClick();
                }
            }
        });
        ((FrameLayout) _$_findCachedViewById(C5753R.C5758id.fl_tool)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.widget.CreationStrategyView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CreationStrategyView.CreationStrategyListener creationStrategyListener;
                creationStrategyListener = CreationStrategyView.this.creationStrategyListener;
                if (creationStrategyListener != null) {
                    creationStrategyListener.toolOnClick();
                }
            }
        });
    }

    public final void setCreationStrategyOnClick(@NotNull CreationStrategyListener creationStrategyListener) {
        Intrinsics.checkNotNullParameter(creationStrategyListener, "creationStrategyListener");
        this.creationStrategyListener = creationStrategyListener;
    }
}
