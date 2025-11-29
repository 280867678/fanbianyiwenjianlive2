package com.niming.weipa.ui.profile.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.a;
import com.niming.baseadapter.b;
import com.niming.baseadapter.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShortVideoAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J \u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "onViewRecycled", "holder", "Lcom/niming/baseadapter/BaseViewHolder;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class p extends b<VideoInfo2> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortVideoAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ int p0;

        a(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                a.b bVar = ((com.niming.baseadapter.a) p.this).listener;
                int i = this.p0;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                bVar.a(i, 0, v.getId());
            }
        }
    }

    public p(@Nullable Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View b(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new CommonVideoEmptyItemView(context);
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View a(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new ShortVideoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) itemView).setData("空空乳液～");
        } else if (itemView instanceof ShortVideoItemView) {
            itemView.setOnClickListener(new a(i));
            ((ShortVideoItemView) itemView).setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NotNull c holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        if (!(view instanceof ShortVideoItemView)) {
            return;
        }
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
