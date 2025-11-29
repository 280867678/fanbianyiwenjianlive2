package com.niming.weipa.ui.focus_on.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.j;
import com.niming.framework.image.d;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.RecommendDataNullView;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.ui.search.view.CommonLongVideoItemView;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AllCategoriesAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/AllCategoriesAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "offerMultiItemViewType", "Lcom/niming/baseadapter/IMulItemViewType;", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.baseadapter.a<VideoInfo2> {

    /* compiled from: AllCategoriesAdapter.kt */
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0305a implements j<VideoInfo2> {
        C0305a() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, @NotNull VideoInfo2 t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            return t.getIs_long();
        }

        @Override // com.niming.baseadapter.j
        @Nullable
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int p0;

        b(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) a.this).listener.a(this.p0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllCategoriesAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class c implements View.OnClickListener {
        final /* synthetic */ int p0;

        c(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) a.this).listener.a(this.p0, 1, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (i == 0) {
            return new ShortVideoItemView(context);
        }
        if (i != 1) {
            return new RecommendDataNullView(context);
        }
        return new CommonLongVideoItemView(context);
    }

    @Override // com.niming.baseadapter.p
    @NotNull
    protected j<VideoInfo2> offerMultiItemViewType() {
        return new C0305a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof ShortVideoItemView) {
            ((ShortVideoItemView) itemView).setData(videoInfo2);
            itemView.setOnClickListener(new b(i));
        } else if (itemView instanceof CommonLongVideoItemView) {
            ((CommonLongVideoItemView) itemView).setData(videoInfo2);
            itemView.setOnClickListener(new c(i));
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull com.niming.baseadapter.c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        if (view instanceof ShortVideoItemView) {
            if (view != null) {
                ShortVideoItemView shortVideoItemView = (ShortVideoItemView) view;
                ImageView imageView = (ImageView) shortVideoItemView.findViewById(R.id.iv_cover);
                ImageView imageView2 = (ImageView) shortVideoItemView.findViewById(R.id.ivAvatar);
                if (imageView != null) {
                    u.a("onViewRecycled", "onViewRecycled");
                    Context context = getContext();
                    if (context != null) {
                        Activity activity = (Activity) context;
                        if (!com.niming.weipa.c.a.a(activity)) {
                            LogUtils.b("wulawula", "释放短视频图片内存");
                            com.niming.framework.image.a.a(activity).a((View) imageView);
                            com.niming.framework.image.a.a(activity).a((View) imageView2);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.profile.widget.ShortVideoItemView");
            }
        }
        View view2 = holder.itemView;
        if (!(view2 instanceof CommonLongVideoItemView)) {
            return;
        }
        if (view2 != null) {
            CommonLongVideoItemView commonLongVideoItemView = (CommonLongVideoItemView) view2;
            if (commonLongVideoItemView.getIvCover() != null) {
                u.a("onViewRecycled", "onViewRecycled");
                Context context2 = getContext();
                if (context2 != null) {
                    Activity activity2 = (Activity) context2;
                    if (!com.niming.weipa.c.a.a(activity2)) {
                        LogUtils.b("wulawula", "释放长视频图片内存");
                        d a2 = com.niming.framework.image.a.a(activity2);
                        ImageView ivCover = commonLongVideoItemView.getIvCover();
                        if (ivCover == null) {
                            Intrinsics.throwNpe();
                        }
                        a2.a((View) ivCover);
                        ImageView ivAvatar = commonLongVideoItemView.getIvAvatar();
                        if (ivAvatar != null) {
                            com.niming.framework.image.a.a(activity2).a((View) ivAvatar);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.CommonLongVideoItemView");
    }
}
