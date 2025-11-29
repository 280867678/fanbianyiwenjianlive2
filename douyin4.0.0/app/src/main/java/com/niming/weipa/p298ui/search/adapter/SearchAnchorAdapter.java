package com.niming.weipa.p298ui.search.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequests;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.FocusPlayerItemView;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.widget.CircleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchAnchorAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.a.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchAnchorAdapter extends BaseAdapter<RelationListBean> {
    public SearchAnchorAdapter(@Nullable Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        FocusPlayerItemView focusPlayerItemView = new FocusPlayerItemView(context);
        focusPlayerItemView.setShowAddIcon(false);
        return focusPlayerItemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable RelationListBean relationListBean) {
        if (view instanceof FocusPlayerItemView) {
            ((FocusPlayerItemView) view).setData(relationListBean);
            view.setOnClickListener(new View$OnClickListenerC6292a(relationListBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.a.g$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6292a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f31926b;

        View$OnClickListenerC6292a(RelationListBean relationListBean) {
            this.f31926b = relationListBean;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoInfo2 videoInfo2 = new VideoInfo2();
            VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
            RelationListBean relationListBean = this.f31926b;
            String str = null;
            userBean.setAvatar(relationListBean != null ? relationListBean.getAvatar() : null);
            RelationListBean relationListBean2 = this.f31926b;
            userBean.setCode(relationListBean2 != null ? relationListBean2.getCode() : null);
            RelationListBean relationListBean3 = this.f31926b;
            if (relationListBean3 != null) {
                str = relationListBean3.getNick();
            }
            userBean.setNick(str);
            videoInfo2.setUser(userBean);
            PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
            Context context = SearchAnchorAdapter.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.m8153a(context, videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder.itemView instanceof FocusPlayerItemView) && !ImageLoaderUtils.m11524a(getContext())) {
            LogUtils.m31413b("回收搜索主播内存");
            GlideRequests c = GlideApp.m12024c(getContext());
            View view = holder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            c.m28480a((View) ((CircleImageView) view.findViewById(C5205R.C5207id.ivAvatar)));
        }
    }
}
