package com.seven.movie.community.mvp.ui.fragment;

import android.view.ViewTreeObserver;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/seven/movie/community/mvp/ui/fragment/ImagePreviewFragment$onCreateView$2", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "onPreDraw", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImagePreviewFragment$onCreateView$2 implements OnPreDrawListener {
    final /* synthetic */ ImagePreviewFragment this$0;

    ImagePreviewFragment$onCreateView$2(ImagePreviewFragment imagePreviewFragment) {
        this.this$0 = imagePreviewFragment;
    }

    public boolean onPreDraw() {
        ImageView access$getImage$p = ImagePreviewFragment.access$getImage$p(this.this$0);
        if (access$getImage$p != null) {
            ViewTreeObserver viewTreeObserver = access$getImage$p.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
        }
        FragmentActivity activity = this.this$0.getActivity();
        Intrinsics.checkNotNull(activity);
        activity.supportStartPostponedEnterTransition();
        return true;
    }
}
