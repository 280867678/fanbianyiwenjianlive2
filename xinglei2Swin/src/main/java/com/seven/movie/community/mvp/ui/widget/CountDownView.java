package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.seven.movie.commonres.utils.CountDownManager;
import com.seven.movie.commonres.utils.CountDownManager.TimeClickListener;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CountDownView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "countDownManager", "Lcom/seven/movie/commonres/utils/CountDownManager;", "time", "", "timeClickListener", "Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "getTimeClickListener", "()Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "setTimeClickListener", "(Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;)V", "destroyCountDownTime", "", "initView", "setListener", "startCountDownTime", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CountDownView extends LinearLayout {
    private HashMap _$_findViewCache;
    private CountDownManager countDownManager;
    private long time;
    @Nullable
    private TimeClickListener timeClickListener;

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

    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Nullable
    public final TimeClickListener getTimeClickListener() {
        return this.timeClickListener;
    }

    public final void setTimeClickListener(@Nullable TimeClickListener timeClickListener) {
        this.timeClickListener = timeClickListener;
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_count_down, this, true);
        this.countDownManager = new CountDownManager();
    }

    public final void startCountDownTime(long j) {
        this.time = j;
        if (this.countDownManager == null) {
            this.countDownManager = new CountDownManager();
        }
        CountDownManager countDownManager = this.countDownManager;
        if (countDownManager != null) {
            countDownManager.setTime(j);
        }
        if (Long.valueOf(j).equals(Integer.valueOf(0)) == null) {
            j = this.countDownManager;
            if (j != null) {
                j.startTimer();
            }
            j = this.countDownManager;
            if (j != null) {
                j.setTimeClickListener(new CountDownView$startCountDownTime$1(this));
            }
        }
    }

    public final void setListener(@NotNull TimeClickListener timeClickListener) {
        Intrinsics.checkNotNullParameter(timeClickListener, "timeClickListener");
        this.timeClickListener = timeClickListener;
    }

    public final void destroyCountDownTime() {
        CountDownManager countDownManager = this.countDownManager;
        if (countDownManager != null) {
            countDownManager.destroyTimer();
        }
        this.countDownManager = null;
    }
}
