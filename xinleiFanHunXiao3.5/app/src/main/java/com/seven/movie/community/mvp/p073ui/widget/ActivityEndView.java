package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.C4334R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ActivityEndView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "invacation", "", "getInvacation", "()Ljava/lang/String;", "setInvacation", "(Ljava/lang/String;)V", AopConstants.TIME_KEY, "getTime", "setTime", "initView", "", "setInvacationData", "setStartTime", "setType", "type", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.ActivityEndView */
/* loaded from: classes11.dex */
public final class ActivityEndView extends LinearLayout {
    private HashMap _$_findViewCache;
    @NotNull
    private String invacation;
    @NotNull
    private String time;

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
    public ActivityEndView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.invacation = "";
        this.time = "";
        initView();
    }

    public /* synthetic */ ActivityEndView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final String getInvacation() {
        return this.invacation;
    }

    public final void setInvacation(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.invacation = str;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final void setTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.time = str;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_activity_end, (ViewGroup) this, true);
    }

    public final void setInvacationData(@NotNull String invacation) {
        Intrinsics.checkNotNullParameter(invacation, "invacation");
        this.invacation = invacation;
        TextView tv_name = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
        Intrinsics.checkNotNullExpressionValue(tv_name, "tv_name");
        tv_name.setText("中奖用户推广码：" + invacation);
    }

    public final void setStartTime(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.time = time;
        TextView tv_info = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_info);
        Intrinsics.checkNotNullExpressionValue(tv_info, "tv_info");
        tv_info.setText("活动开始时间：" + time);
    }

    public final void setType(int i) {
        if (i == OneDollarResponse.Companion.getACTIVITY_END()) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_system1));
            TextView tv_name = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name, "tv_name");
            tv_name.setText("官方结算中！");
            TextView tv_info = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_info);
            Intrinsics.checkNotNullExpressionValue(tv_info, "tv_info");
            tv_info.setText("本期活动已经结束！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_AWARD()) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_date_will));
            TextView tv_name2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name2, "tv_name");
            tv_name2.setText("中奖用户推广码：" + this.invacation);
            TextView tv_info2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_info);
            Intrinsics.checkNotNullExpressionValue(tv_info2, "tv_info");
            tv_info2.setText("请尽快与官方人员联系约会事宜！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_REFUND()) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_red));
            TextView tv_name3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name3, "tv_name");
            tv_name3.setText("本期活动流标！");
            TextView tv_info3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_info);
            Intrinsics.checkNotNullExpressionValue(tv_info3, "tv_info");
            tv_info3.setText("用户投入金额已经退还至您的钱包！！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.color_date_will));
            TextView tv_name4 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_name);
            Intrinsics.checkNotNullExpressionValue(tv_name4, "tv_name");
            tv_name4.setText("本活动即将开始！");
            TextView tv_info4 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_info);
            Intrinsics.checkNotNullExpressionValue(tv_info4, "tv_info");
            tv_info4.setText("活动开始(北京时间)：" + this.time);
        }
    }
}
