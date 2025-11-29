package com.seven.movie.home.mvp.ui.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.content.bean.IssueBean;
import com.seven.movie.home.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/home/mvp/ui/view/IssueView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initView", "", "setIssueData", "data", "Lcom/seven/movie/commonservice/content/bean/IssueBean;", "isActivity", "", "activity", "Landroid/app/Activity;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IssueView extends FrameLayout {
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

    public IssueView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ IssueView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.item_issue_view, this, true);
    }

    public final void setIssueData(@NotNull IssueBean issueBean, boolean z, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(issueBean, "data");
        Intrinsics.checkNotNullParameter(activity, "activity");
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerMCNAvatar();
        String headImgPath = issueBean.getHeadImgPath();
        if (headImgPath != null) {
            hImageConfig.loadSelfPlaceholderImg((ImageView) _$_findCachedViewById(R.id.iv_avatar), headImgPath, true);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_name");
        textView.setText(issueBean.getObjName());
        textView = (TextView) _$_findCachedViewById(R.id.tv_movie_num);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_movie_num");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(issueBean.getWorkNum());
        stringBuilder.append("部长视频");
        textView.setText(stringBuilder.toString());
        ((RoundTextView) _$_findCachedViewById(R.id.rtv_ttention)).setOnClickListener(new IssueView$setIssueData$2(issueBean, z, activity));
    }
}
