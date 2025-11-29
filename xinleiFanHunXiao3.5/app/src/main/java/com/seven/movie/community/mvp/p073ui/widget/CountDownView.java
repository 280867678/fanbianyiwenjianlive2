package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.CountDownManager;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.community.C4334R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CountDownView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "countDownManager", "Lcom/seven/movie/commonres/utils/CountDownManager;", AopConstants.TIME_KEY, "", "timeClickListener", "Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "getTimeClickListener", "()Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "setTimeClickListener", "(Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;)V", "destroyCountDownTime", "", "initView", "setListener", "startCountDownTime", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CountDownView */
/* loaded from: classes11.dex */
public final class CountDownView extends LinearLayout {
    private HashMap _$_findViewCache;
    private CountDownManager countDownManager;
    private long time;
    @Nullable
    private CountDownManager.TimeClickListener timeClickListener;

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
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final CountDownManager.TimeClickListener getTimeClickListener() {
        return this.timeClickListener;
    }

    public final void setTimeClickListener(@Nullable CountDownManager.TimeClickListener timeClickListener) {
        this.timeClickListener = timeClickListener;
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_count_down, (ViewGroup) this, true);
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
        if (!Long.valueOf(j).equals(0)) {
            CountDownManager countDownManager2 = this.countDownManager;
            if (countDownManager2 != null) {
                countDownManager2.startTimer();
            }
            CountDownManager countDownManager3 = this.countDownManager;
            if (countDownManager3 != null) {
                countDownManager3.setTimeClickListener(new CountDownManager.TimeClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CountDownView$startCountDownTime$1
                    @Override // com.seven.movie.commonres.utils.CountDownManager.TimeClickListener
                    public void countDownCompelete() {
                        ToastUtils.showShort("完成");
                        CountDownManager.TimeClickListener timeClickListener = CountDownView.this.getTimeClickListener();
                        if (timeClickListener != null) {
                            timeClickListener.countDownCompelete();
                        }
                    }

                    @Override // com.seven.movie.commonres.utils.CountDownManager.TimeClickListener
                    public void getTime(long j2) {
                        CountDownManager.TimeClickListener timeClickListener = CountDownView.this.getTimeClickListener();
                        if (timeClickListener != null) {
                            timeClickListener.getTime(j2);
                        }
                        List<String> miniteToTimes = TimesUtils.getMiniteToTimes(j2);
                        TextView tv_day = (TextView) CountDownView.this._$_findCachedViewById(C4334R.C4339id.tv_day);
                        Intrinsics.checkNotNullExpressionValue(tv_day, "tv_day");
                        tv_day.setText(miniteToTimes.get(0));
                        TextView tv_hour = (TextView) CountDownView.this._$_findCachedViewById(C4334R.C4339id.tv_hour);
                        Intrinsics.checkNotNullExpressionValue(tv_hour, "tv_hour");
                        tv_hour.setText(miniteToTimes.get(1));
                        TextView tv_minite = (TextView) CountDownView.this._$_findCachedViewById(C4334R.C4339id.tv_minite);
                        Intrinsics.checkNotNullExpressionValue(tv_minite, "tv_minite");
                        tv_minite.setText(miniteToTimes.get(2));
                        TextView tv_second = (TextView) CountDownView.this._$_findCachedViewById(C4334R.C4339id.tv_second);
                        Intrinsics.checkNotNullExpressionValue(tv_second, "tv_second");
                        tv_second.setText(miniteToTimes.get(3));
                    }
                });
            }
        }
    }

    public final void setListener(@NotNull CountDownManager.TimeClickListener timeClickListener) {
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
