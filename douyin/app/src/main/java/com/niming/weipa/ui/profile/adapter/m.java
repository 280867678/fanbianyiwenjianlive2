package com.niming.weipa.ui.profile.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.c;
import com.niming.baseadapter.j;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.profile.widget.LongAdItemView;
import com.niming.weipa.ui.profile.widget.LongVideoItemView;
import com.niming.weipa.ui.profile.widget.SearchModelItemView;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileLikeOrUnLockAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J$\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, d2 = {"Lcom/niming/weipa/ui/profile/adapter/ProfileLikeOrUnLockAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class m extends com.niming.baseadapter.a<VideoInfo2> {

    /* compiled from: ProfileLikeOrUnLockAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a implements j<VideoInfo2> {
        a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull VideoInfo2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            int type = t.getType();
            int i2 = VideoInfo2.SEARCH_MODEL;
            if (type == i2) {
                return i2;
            }
            int type2 = t.getType();
            int i3 = VideoInfo2.AD_MODEL;
            return type2 == i3 ? i3 : t.getIs_long();
        }

        @Override // com.niming.baseadapter.j
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeOrUnLockAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int p0;

        b(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) m.this).listener.a(this.p0, -1, -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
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

    @Override // com.niming.baseadapter.p
    @NotNull
    protected j<VideoInfo2> offerMultiItemViewType() {
        return new a();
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
            view.setOnClickListener(new b(i));
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        LogUtils.b("onViewRecycled   ");
        if (!com.niming.weipa.c.a.a((Activity) getContext())) {
            View view = holder.itemView;
            if (view instanceof ShortVideoItemView) {
                LogUtils.b("onViewRecycled  ProfileLikeOrUnLockAdapter ShortVideoItemView");
                View view2 = holder.itemView;
                if (view2 != null) {
                    ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view2;
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) shortVideoItemView.findViewById(R.id.iv_cover)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) shortVideoItemView.findViewById(R.id.viewBottomShadow)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) shortVideoItemView.findViewById(R.id.iv_like)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) shortVideoItemView.findViewById(R.id.ivPlayIcon)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
            } else if (view instanceof LongVideoItemView) {
                LogUtils.b("onViewRecycled  ProfileLikeOrUnLockAdapter LongVideoItemView");
                View view3 = holder.itemView;
                if (view3 != null) {
                    LongVideoItemView longVideoItemView = (LongVideoItemView) view3;
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) longVideoItemView.findViewById(R.id.iv_cover)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) longVideoItemView.findViewById(R.id.ivAvatar)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) longVideoItemView.findViewById(R.id.iv_like)));
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) longVideoItemView.findViewById(R.id.ivPlayNum)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.LongVideoItemView");
            } else if (view instanceof LongAdItemView) {
                LogUtils.b("onViewRecycled  ProfileLikeOrUnLockAdapter LongAdItemView");
                View view4 = holder.itemView;
                if (view4 != null) {
                    com.niming.framework.image.a.c(getContext()).a((View) ((ImageView) ((LongAdItemView) view4).findViewById(R.id.iv_cover)));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.LongAdItemView");
            }
        }
    }
}
