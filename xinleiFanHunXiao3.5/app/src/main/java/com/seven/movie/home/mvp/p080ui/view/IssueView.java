package com.seven.movie.home.mvp.p080ui.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.IssueBean;
import com.seven.movie.home.C4541R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/view/IssueView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initView", "", "setIssueData", "data", "Lcom/seven/movie/commonservice/content/bean/IssueBean;", "isActivity", "", "activity", "Landroid/app/Activity;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.view.IssueView */
/* loaded from: classes12.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IssueView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ IssueView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(C4541R.C4548layout.item_issue_view, (ViewGroup) this, true);
    }

    public final void setIssueData(@NotNull final IssueBean data, final boolean z, @NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(activity, "activity");
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerMCNAvatar();
        String headImgPath = data.getHeadImgPath();
        if (headImgPath != null) {
            hImageConfig.loadSelfPlaceholderImg((ImageView) _$_findCachedViewById(C4541R.C4546id.iv_avatar), headImgPath, true);
        }
        TextView tv_name = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_name);
        Intrinsics.checkNotNullExpressionValue(tv_name, "tv_name");
        tv_name.setText(data.getObjName());
        TextView tv_movie_num = (TextView) _$_findCachedViewById(C4541R.C4546id.tv_movie_num);
        Intrinsics.checkNotNullExpressionValue(tv_movie_num, "tv_movie_num");
        tv_movie_num.setText(data.getWorkNum() + "部长视频");
        ((RoundTextView) _$_findCachedViewById(C4541R.C4546id.rtv_ttention)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.home.mvp.ui.view.IssueView$setIssueData$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PActress pActress = new PActress();
                pActress.setId(IssueBean.this.getObjId());
                pActress.setName(IssueBean.this.getObjName());
                pActress.setVodNum(IssueBean.this.getWorkNum());
                pActress.setHeadImg(IssueBean.this.getHeadImgPath());
                pActress.setModuleType(8);
                Bundle bundle = new Bundle();
                bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
                StartActivityUtils.startActressDetail(bundle);
                if (z) {
                    activity.finish();
                }
            }
        });
    }
}
