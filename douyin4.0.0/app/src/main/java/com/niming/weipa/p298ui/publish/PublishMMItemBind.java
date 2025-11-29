package com.niming.weipa.p298ui.publish;

import android.view.View;
import android.widget.ImageView;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishMMItemBind.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J(\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/PublishMMItemBind;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "()V", "feedbackImagePickItemViewListener", "Lcom/niming/weipa/ui/publish/PublishMMItemBind$FeedbackImagePickItemViewListener;", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "pictureMode", "", "setFeedbackImagePickItemViewListener", "FeedbackImagePickItemViewListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PublishMMItemBind extends QuickItemBinder<BaseMedia> {

    /* renamed from: a */
    private AbstractC6236a f31790a;

    /* compiled from: PublishMMItemBind.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/PublishMMItemBind$FeedbackImagePickItemViewListener;", "", "clickAdd", "", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "clickCell", "clickDelete", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6236a {
        /* renamed from: a */
        void m7619a(@Nullable BaseMedia baseMedia);

        /* renamed from: b */
        void m7615b(@Nullable BaseMedia baseMedia);

        /* renamed from: c */
        void m7614c(@Nullable BaseMedia baseMedia);
    }

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_publish_mm_image;
    }

    public PublishMMItemBind() {
        m27150a(R.id.ivCover);
        m27150a(R.id.ivDeleteIcon);
        m27150a(R.id.viewAddVideo);
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull BaseMedia data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.ivCover);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivDeleteIcon);
        holder.getView(R.id.viewAddVideo);
        ImageView imageView3 = (ImageView) holder.getView(R.id.ivAddVideo);
        String path = data.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "data.path");
        m7622a(path.length() > 0, holder);
    }

    /* renamed from: a */
    private final void m7622a(boolean z, BaseViewHolder baseViewHolder) {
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

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull BaseMedia data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
        int id = view.getId();
        if (id != R.id.viewAddVideo) {
            switch (id) {
                case R.id.ivCover /* 2131296711 */:
                    AbstractC6236a aVar = this.f31790a;
                    if (aVar != null) {
                        aVar.m7615b(data);
                        return;
                    }
                    return;
                case R.id.ivDeleteIcon /* 2131296712 */:
                    AbstractC6236a aVar2 = this.f31790a;
                    if (aVar2 != null) {
                        aVar2.m7614c(data);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            AbstractC6236a aVar3 = this.f31790a;
            if (aVar3 != null) {
                aVar3.m7619a(data);
            }
        }
    }

    /* renamed from: a */
    public final void m7623a(@Nullable AbstractC6236a aVar) {
        this.f31790a = aVar;
    }
}
