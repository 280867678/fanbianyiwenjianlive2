package com.niming.weipa.p298ui.profile.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.profile.widget.LongAdItemView;
import com.niming.weipa.p298ui.profile.widget.LongVideoItemView;
import com.niming.weipa.p298ui.profile.widget.SearchModelItemView;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileLikeOrUnLockAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J$\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.adapter.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileLikeOrUnLockAdapter extends BaseAdapter<VideoInfo2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLikeOrUnLockAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (i == VideoInfo2.SHORT_VIDEO_MODEL) {
            return new ShortVideoItemView(context);
        }
        if (i == VideoInfo2.LONG_VIDEO_MODEL) {
            return new LongVideoItemView(context);
        }
        if (i == VideoInfo2.SEARCH_MODEL) {
            return new SearchModelItemView(context);
        }
        if (i == VideoInfo2.AD_MODEL) {
            return new LongAdItemView(context);
        }
        return new ShortVideoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo2 videoInfo2) {
        if (view instanceof ShortVideoItemView) {
            ((ShortVideoItemView) view).setData(videoInfo2);
        } else if (view instanceof LongVideoItemView) {
            ((LongVideoItemView) view).setData(videoInfo2);
        } else if (view instanceof SearchModelItemView) {
            ((SearchModelItemView) view).setData(videoInfo2);
        } else if (view instanceof LongAdItemView) {
            ((LongAdItemView) view).setData(videoInfo2 != null ? videoInfo2.getAd2() : null);
        }
        if (view != null) {
            view.setOnClickListener(new View$OnClickListenerC6050b(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.adapter.m$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6050b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f31343b;

        View$OnClickListenerC6050b(int i) {
            this.f31343b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ProfileLikeOrUnLockAdapter.this.listener.mo6818a(this.f31343b, -1, -1);
        }
    }

    /* compiled from: ProfileLikeOrUnLockAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter$offerMultiItemViewType$1", "Lcom/niming/baseadapter/IMulItemViewType;", "Lcom/niming/weipa/model/VideoInfo2;", "getItemView", "Landroid/view/View;", "viewType", "", "getItemViewType", "position", "t", "getViewTypeCount", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.adapter.m$a */
    /* loaded from: classes2.dex */
    public static final class C6049a implements IMulItemViewType<VideoInfo2> {
        @Override // com.niming.baseadapter.IMulItemViewType
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.IMulItemViewType
        public int getViewTypeCount() {
            return 4;
        }

        C6049a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull VideoInfo2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            if (t.getType() == VideoInfo2.SEARCH_MODEL) {
                return VideoInfo2.SEARCH_MODEL;
            }
            if (t.getType() == VideoInfo2.AD_MODEL) {
                return VideoInfo2.AD_MODEL;
            }
            return t.getIs_long();
        }
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    protected IMulItemViewType<VideoInfo2> offerMultiItemViewType() {
        return new C6049a();
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        LogUtils.m31413b("onViewRecycled   ");
        if (!ImageLoaderUtils.m11524a((Activity) getContext())) {
            View view = holder.itemView;
            if (view instanceof ShortVideoItemView) {
                LogUtils.m31413b("onViewRecycled  ProfileLikeOrUnLockAdapter ShortVideoItemView");
                View view2 = holder.itemView;
                if (view2 != null) {
                    ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view2;
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) shortVideoItemView.findViewById(R.id.iv_cover)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) shortVideoItemView.findViewById(R.id.viewBottomShadow)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) shortVideoItemView.findViewById(R.id.iv_like)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) shortVideoItemView.findViewById(R.id.ivPlayIcon)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
            } else if (view instanceof LongVideoItemView) {
                LogUtils.m31413b("onViewRecycled  ProfileLikeOrUnLockAdapter LongVideoItemView");
                View view3 = holder.itemView;
                if (view3 != null) {
                    LongVideoItemView longVideoItemView = (LongVideoItemView) view3;
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) longVideoItemView.findViewById(R.id.iv_cover)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) longVideoItemView.findViewById(R.id.ivAvatar)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) longVideoItemView.findViewById(R.id.iv_like)));
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) longVideoItemView.findViewById(R.id.ivPlayNum)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.LongVideoItemView");
            } else if (view instanceof LongAdItemView) {
                LogUtils.m31413b("onViewRecycled  ProfileLikeOrUnLockAdapter LongAdItemView");
                View view4 = holder.itemView;
                if (view4 != null) {
                    GlideApp.m12024c(getContext()).m28480a((View) ((ImageView) ((LongAdItemView) view4).findViewById(R.id.iv_cover)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.LongAdItemView");
            }
        }
    }
}
