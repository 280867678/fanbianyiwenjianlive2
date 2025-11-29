package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ActivityEndView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "invacation", "", "getInvacation", "()Ljava/lang/String;", "setInvacation", "(Ljava/lang/String;)V", "time", "getTime", "setTime", "initView", "", "setInvacationData", "setStartTime", "setType", "type", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public ActivityEndView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        context = "";
        this.invacation = context;
        this.time = context;
        initView();
    }

    public /* synthetic */ ActivityEndView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
        LayoutInflater.from(getContext()).inflate(R.layout.widget_activity_end, this, true);
    }

    public final void setInvacationData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "invacation");
        this.invacation = str;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_name");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("中奖用户推广码：");
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
    }

    public final void setStartTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, AopConstants.TIME_KEY);
        this.time = str;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_info);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_info");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("活动开始时间：");
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
    }

    public final void setType(int i) {
        String str = "tv_info";
        String str2 = "tv_name";
        TextView textView;
        if (i == OneDollarResponse.Companion.getACTIVITY_END()) {
            ((TextView) _$_findCachedViewById(R.id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_system1));
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setText("官方结算中！");
            textView = (TextView) _$_findCachedViewById(R.id.tv_info);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("本期活动已经结束！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_AWARD()) {
            ((TextView) _$_findCachedViewById(R.id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_date_will));
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            r0 = new StringBuilder();
            r0.append("中奖用户推广码：");
            r0.append(this.invacation);
            textView.setText(r0.toString());
            textView = (TextView) _$_findCachedViewById(R.id.tv_info);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("请尽快与官方人员联系约会事宜！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_REFUND()) {
            ((TextView) _$_findCachedViewById(R.id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_red));
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setText("本期活动流标！");
            textView = (TextView) _$_findCachedViewById(R.id.tv_info);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setText("用户投入金额已经退还至您的钱包！！");
        } else if (i == OneDollarResponse.Companion.getACTIVITY_COMING_SOON()) {
            ((TextView) _$_findCachedViewById(R.id.tv_name)).setTextColor(ContextCompat.getColor(getContext(), R.color.color_date_will));
            textView = (TextView) _$_findCachedViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setText("本活动即将开始！");
            textView = (TextView) _$_findCachedViewById(R.id.tv_info);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            r0 = new StringBuilder();
            r0.append("活动开始(北京时间)：");
            r0.append(this.time);
            textView.setText(r0.toString());
        }
    }
}
