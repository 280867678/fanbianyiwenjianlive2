package com.niming.weipa.f.b.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.c;
import com.niming.framework.image.d;
import com.niming.weipa.R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.FocusPlayerItemView;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.widget.CircleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchAnchorAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, d2 = {"Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class g extends com.niming.baseadapter.a<RelationListBean> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ RelationListBean p0;

        a(RelationListBean relationListBean) {
            this.p0 = relationListBean;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoInfo2 videoInfo2 = new VideoInfo2();
            VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
            RelationListBean relationListBean = this.p0;
            String str = null;
            userBean.setAvatar(relationListBean != null ? relationListBean.getAvatar() : null);
            RelationListBean relationListBean2 = this.p0;
            userBean.setCode(relationListBean2 != null ? relationListBean2.getCode() : null);
            RelationListBean relationListBean3 = this.p0;
            if (relationListBean3 != null) {
                str = relationListBean3.getNick();
            }
            userBean.setNick(str);
            videoInfo2.setUser(userBean);
            PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
            Context context = g.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.a(context, videoInfo2);
        }
    }

    public g(@Nullable Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable RelationListBean relationListBean) {
        if (view instanceof FocusPlayerItemView) {
            ((FocusPlayerItemView) view).setData(relationListBean);
            view.setOnClickListener(new a(relationListBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        FocusPlayerItemView focusPlayerItemView = new FocusPlayerItemView(context);
        focusPlayerItemView.setShowAddIcon(false);
        return focusPlayerItemView;
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder.itemView instanceof FocusPlayerItemView) && !com.niming.weipa.c.a.a(getContext())) {
            LogUtils.b("回收搜索主播内存");
            d c2 = com.niming.framework.image.a.c(getContext());
            View view = holder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            c2.a((View) ((CircleImageView) view.findViewById(R.id.ivAvatar)));
        }
    }
}
