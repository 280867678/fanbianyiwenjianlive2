package com.seven.movie.p084im.mvp.p087ui.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p071im.service.ImageSelectCallBack;
import com.seven.movie.p084im.C4615R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "convert", "", "holder", "data", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.adapter.WorkOrderHeaderAdapter */
/* loaded from: classes13.dex */
public final class WorkOrderHeaderAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    @NotNull
    private final Lazy mPopupWindowService$delegate;

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public WorkOrderHeaderAdapter() {
        super(C4615R.C4622layout.item_image);
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(WorkOrderHeaderAdapter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void convert(@Nullable final HLWBaseViewHolder hLWBaseViewHolder, @Nullable String str) {
        T t = 0;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (hLWBaseViewHolder != null) {
            t = (ImageView) hLWBaseViewHolder.getView(C4615R.C4620id.iv_img);
        }
        objectRef.element = t;
        if (hImageConfig != null) {
            ImageView imageView = (ImageView) objectRef.element;
            Intrinsics.checkNotNull(imageView);
            if (str == null) {
                str = "";
            }
            hImageConfig.loadSizeOriginImg(imageView, str);
        }
        ImageView imageView2 = (ImageView) objectRef.element;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.adapter.WorkOrderHeaderAdapter$convert$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context context;
                    PopupWindowService mPopupWindowService = WorkOrderHeaderAdapter.this.getMPopupWindowService();
                    context = ((BaseQuickAdapter) WorkOrderHeaderAdapter.this).mContext;
                    ImageView imageView3 = (ImageView) objectRef.element;
                    HLWBaseViewHolder hLWBaseViewHolder2 = hLWBaseViewHolder;
                    mPopupWindowService.largeImageViewerPopupView(context, imageView3, hLWBaseViewHolder2 != null ? hLWBaseViewHolder2.getLayoutPosition() : 0, WorkOrderHeaderAdapter.this.getData(), true, new ImageSelectCallBack() { // from class: com.seven.movie.im.mvp.ui.adapter.WorkOrderHeaderAdapter$convert$1.1
                        @Override // com.seven.movie.commonservice.p071im.service.ImageSelectCallBack
                        @NotNull
                        public ImageView getCurrentImageView(int i) {
                            View viewByPosition = WorkOrderHeaderAdapter.this.getViewByPosition(i, C4615R.C4620id.iv_img);
                            if (viewByPosition != null) {
                                return (ImageView) viewByPosition;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
                        }
                    });
                }
            });
        }
    }
}
