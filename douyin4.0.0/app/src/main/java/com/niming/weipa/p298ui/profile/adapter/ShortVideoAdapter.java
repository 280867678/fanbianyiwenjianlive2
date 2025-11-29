package com.niming.weipa.p298ui.profile.adapter;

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
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShortVideoAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J \u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.adapter.p  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ShortVideoAdapter extends BaseEmptyAdapter<VideoInfo2> {
    public ShortVideoAdapter(@Nullable Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: a */
    protected View mo6830a(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new ShortVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: b */
    protected View mo6827b(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) itemView).setData("空空乳液～");
        } else if (itemView instanceof ShortVideoItemView) {
            itemView.setOnClickListener(new View$OnClickListenerC6054a(i));
            ((ShortVideoItemView) itemView).setData(videoInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortVideoAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.adapter.p$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6054a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f31350b;

        View$OnClickListenerC6054a(int i) {
            this.f31350b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                BaseAdapter.AbstractC5107a aVar = ShortVideoAdapter.this.listener;
                int i = this.f31350b;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                aVar.mo6818a(i, 0, v.getId());
            }
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        if (holder.itemView instanceof ShortVideoItemView) {
            View view = holder.itemView;
            if (view != null) {
                ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view;
                ImageView imageView = (ImageView) shortVideoItemView.findViewById(R.id.iv_cover);
                ImageView imageView2 = (ImageView) shortVideoItemView.findViewById(R.id.ivAvatar);
                if (imageView != null) {
                    L.m6439a("onViewRecycled", "onViewRecycled");
                    Context context = getContext();
                    if (context != null) {
                        Activity activity = (Activity) context;
                        if (!ImageLoaderUtils.m11524a(activity)) {
                            LogUtils.m31413b("wulawula", "释放短视频图片内存");
                            GlideApp.m12034a(activity).m28480a((View) imageView);
                            GlideApp.m12034a(activity).m28480a((View) imageView2);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
        }
    }
}
