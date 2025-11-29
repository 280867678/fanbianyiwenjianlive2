package com.niming.weipa.p298ui.search.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.search.view.CommonLongVideoItemView;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CommonLongVideoAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/search/adapter/CommonLongVideoAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CommonLongVideoAdapter extends BaseEmptyAdapter<VideoInfo2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLongVideoAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof CommonLongVideoItemView) {
            view.setOnClickListener(new View$OnClickListenerC6288a(i));
            ((CommonLongVideoItemView) view).setData(videoInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLongVideoAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.a.a$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6288a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f31916b;

        View$OnClickListenerC6288a(int i) {
            this.f31916b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            BaseAdapter.AbstractC5107a aVar = CommonLongVideoAdapter.this.listener;
            int i = this.f31916b;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            aVar.mo6818a(i, 0, v.getId());
        }
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: a */
    protected View mo6830a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new CommonLongVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: b */
    protected View mo6827b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (holder.itemView instanceof CommonLongVideoItemView) {
            View view = holder.itemView;
            if (view != null) {
                CommonLongVideoItemView commonLongVideoItemView = (CommonLongVideoItemView) view;
                if (!ImageLoaderUtils.m11524a((Activity) getContext())) {
                    LogUtils.m31413b("wulawula", "释放长视频图片内存");
                    ImageView ivCover = commonLongVideoItemView.getIvCover();
                    if (ivCover != null) {
                        GlideApp.m12024c(getContext()).m28480a((View) ivCover);
                    }
                    ImageView ivAvatar = commonLongVideoItemView.getIvAvatar();
                    if (ivAvatar != null) {
                        GlideApp.m12024c(getContext()).m28480a((View) ivAvatar);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.CommonLongVideoItemView");
        }
    }
}
