package com.seven.movie.lvideo.mvp.ui.activity;

import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "v", "Landroidx/core/widget/NestedScrollView;", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "onScrollChange"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoActivity$initView$6 implements OnScrollChangeListener {
    final /* synthetic */ UploadLVideoActivity this$0;

    UploadLVideoActivity$initView$6(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public final void onScrollChange(@Nullable NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        i = this.this$0;
        nestedScrollView = nestedScrollView != null ? Integer.valueOf(nestedScrollView.getScrollY()) : null;
        Intrinsics.checkNotNull(nestedScrollView);
        i.scrollviewHeight = nestedScrollView.intValue();
    }
}
