package com.seven.movie.im.mvp.ui.adapter;

import android.widget.ImageView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.im.R;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "convert", "", "holder", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WorkOrderHeaderAdapter extends HLWBaseAdapter<String, HLWBaseViewHolder> {
    @NotNull
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(WorkOrderHeaderAdapter$mPopupWindowService$2.INSTANCE);

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public WorkOrderHeaderAdapter() {
        super(R.layout.item_image);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable String str) {
        Object obj = null;
        HImageConfig hImageConfig = hLWBaseViewHolder != null ? hLWBaseViewHolder.getmHImageConfig() : null;
        ObjectRef objectRef = new ObjectRef();
        if (hLWBaseViewHolder != null) {
            obj = (ImageView) hLWBaseViewHolder.getView(R.id.iv_img);
        }
        objectRef.element = obj;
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
            imageView2.setOnClickListener(new WorkOrderHeaderAdapter$convert$1(this, objectRef, hLWBaseViewHolder));
        }
    }
}
