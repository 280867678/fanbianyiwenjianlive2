package com.niming.weipa.ui.publish;

import android.view.View;
import android.widget.ImageView;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishMMItemBind.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J(\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/publish/PublishMMItemBind;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "()V", "feedbackImagePickItemViewListener", "Lcom/niming/weipa/ui/publish/PublishMMItemBind$FeedbackImagePickItemViewListener;", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "pictureMode", "", "setFeedbackImagePickItemViewListener", "FeedbackImagePickItemViewListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends c<BaseMedia> {
    private AbstractC0330a e;

    /* compiled from: PublishMMItemBind.kt */
    /* renamed from: com.niming.weipa.ui.publish.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0330a {
        void a(@Nullable BaseMedia baseMedia);

        void b(@Nullable BaseMedia baseMedia);

        void c(@Nullable BaseMedia baseMedia);
    }

    public a() {
        a(R.id.ivCover);
        a(R.id.ivDeleteIcon);
        a(R.id.viewAddVideo);
    }

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_publish_mm_image;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull BaseMedia data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.ivCover);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivDeleteIcon);
        holder.getView(R.id.viewAddVideo);
        ImageView imageView3 = (ImageView) holder.getView(R.id.ivAddVideo);
        String path = data.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "data.path");
        a(path.length() > 0, holder);
    }

    private final void a(boolean z, BaseViewHolder baseViewHolder) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.ivCover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.ivDeleteIcon);
        baseViewHolder.getView(R.id.viewAddVideo);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.ivAddVideo);
        if (z) {
            imageView.setVisibility(0);
            imageView2.setVisibility(0);
            return;
        }
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull BaseMedia data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.a((a) holder, view, (View) data, i);
        switch (view.getId()) {
            case R.id.ivCover /* 2131296713 */:
                AbstractC0330a aVar = this.e;
                if (aVar != null) {
                    aVar.c(data);
                    return;
                }
                return;
            case R.id.ivDeleteIcon /* 2131296714 */:
                AbstractC0330a aVar2 = this.e;
                if (aVar2 != null) {
                    aVar2.b(data);
                    return;
                }
                return;
            case R.id.viewAddVideo /* 2131297546 */:
                AbstractC0330a aVar3 = this.e;
                if (aVar3 != null) {
                    aVar3.a(data);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void a(@Nullable AbstractC0330a aVar) {
        this.e = aVar;
    }
}
