package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.seven.movie.commonservice.community.bean.ActivityUserInfop;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.C4334R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/InvestRecordHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initView", "", "setActivityInfo", "activityUserInfop", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "setData", "oneDollarResponse", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "setPerson", "peopleNum", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.InvestRecordHeadView */
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestRecordHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ InvestRecordHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_invest_record_head, (ViewGroup) this, true);
    }

    public final void setData(@Nullable OneDollarResponse oneDollarResponse) {
        TextView tv_nick_name = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_nick_name);
        Intrinsics.checkNotNullExpressionValue(tv_nick_name, "tv_nick_name");
        StringBuilder sb = new StringBuilder();
        sb.append('#');
        String str = null;
        sb.append(oneDollarResponse != null ? oneDollarResponse.getActName() : null);
        sb.append('#');
        tv_nick_name.setText(sb.toString());
        TextView tv_id = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_id);
        Intrinsics.checkNotNullExpressionValue(tv_id, "tv_id");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("活动ID：");
        if (oneDollarResponse != null) {
            str = oneDollarResponse.getActCode();
        }
        sb2.append(str);
        tv_id.setText(sb2.toString());
        TextView tv_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        StringBuilder sb3 = new StringBuilder();
        int i = 0;
        sb3.append((oneDollarResponse != null ? oneDollarResponse.getBettingAmount() : 0) / 100);
        sb3.append((char) 20803);
        tv_money.setText(sb3.toString());
        TextView tv_person = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_person);
        Intrinsics.checkNotNullExpressionValue(tv_person, "tv_person");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("本期参与人数：");
        if (oneDollarResponse != null) {
            i = oneDollarResponse.getPeopleNum();
        }
        sb4.append(i);
        tv_person.setText(sb4.toString());
    }

    public final void setActivityInfo(@Nullable ActivityUserInfop activityUserInfop) {
        TextView tv_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        sb.append((activityUserInfop != null ? activityUserInfop.getBettingAmount() : 0) / 100);
        sb.append((char) 20803);
        tv_money.setText(sb.toString());
        TextView tv_person = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_person);
        Intrinsics.checkNotNullExpressionValue(tv_person, "tv_person");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("本期参与人数：");
        if (activityUserInfop != null) {
            i = activityUserInfop.getPeopleNum();
        }
        sb2.append(i);
        tv_person.setText(sb2.toString());
    }

    public final void setPerson(int i) {
        TextView tv_person = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_person);
        Intrinsics.checkNotNullExpressionValue(tv_person, "tv_person");
        tv_person.setText("本期参与人数：" + i);
    }
}
