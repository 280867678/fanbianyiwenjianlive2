package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.seven.movie.commonservice.community.bean.ActivityUserInfop;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/InvestRecordHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initView", "", "setActivityInfo", "activityUserInfop", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "setData", "oneDollarResponse", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "setPerson", "peopleNum", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class InvestRecordHeadView extends LinearLayout {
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

    public InvestRecordHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ InvestRecordHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_invest_record_head, this, true);
    }

    public final void setData(@Nullable OneDollarResponse oneDollarResponse) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_nick_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_nick_name");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('#');
        String str = null;
        stringBuilder.append(oneDollarResponse != null ? oneDollarResponse.getActName() : null);
        stringBuilder.append('#');
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_id);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_id");
        stringBuilder = new StringBuilder();
        stringBuilder.append("活动ID：");
        if (oneDollarResponse != null) {
            str = oneDollarResponse.getActCode();
        }
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        stringBuilder = new StringBuilder();
        int i = 0;
        stringBuilder.append((oneDollarResponse != null ? oneDollarResponse.getBettingAmount() : 0) / 100);
        stringBuilder.append('元');
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_person);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_person");
        stringBuilder = new StringBuilder();
        stringBuilder.append("本期参与人数：");
        if (oneDollarResponse != null) {
            i = oneDollarResponse.getPeopleNum();
        }
        stringBuilder.append(i);
        textView.setText(stringBuilder.toString());
    }

    public final void setActivityInfo(@Nullable ActivityUserInfop activityUserInfop) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        stringBuilder.append((activityUserInfop != null ? activityUserInfop.getBettingAmount() : 0) / 100);
        stringBuilder.append('元');
        textView.setText(stringBuilder.toString());
        textView = (TextView) _$_findCachedViewById(R.id.tv_person);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_person");
        stringBuilder = new StringBuilder();
        stringBuilder.append("本期参与人数：");
        if (activityUserInfop != null) {
            i = activityUserInfop.getPeopleNum();
        }
        stringBuilder.append(i);
        textView.setText(stringBuilder.toString());
    }

    public final void setPerson(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_person);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_person");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("本期参与人数：");
        stringBuilder.append(i);
        textView.setText(stringBuilder.toString());
    }
}
