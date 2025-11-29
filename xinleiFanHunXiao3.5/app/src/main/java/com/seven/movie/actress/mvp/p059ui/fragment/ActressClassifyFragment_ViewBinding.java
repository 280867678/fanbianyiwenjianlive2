package com.seven.movie.actress.mvp.p059ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.actress.C3623R;
import com.seven.movie.commonres.widget.filter.FilterLabelView;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment_ViewBinding */
/* loaded from: classes8.dex */
public class ActressClassifyFragment_ViewBinding implements Unbinder {
    private ActressClassifyFragment target;

    @UiThread
    public ActressClassifyFragment_ViewBinding(ActressClassifyFragment actressClassifyFragment, View view) {
        this.target = actressClassifyFragment;
        actressClassifyFragment.flvMovieFilter = (FilterLabelView) Utils.findRequiredViewAsType(view, C3623R.C3628id.flv_movie_filter, "field 'flvMovieFilter'", FilterLabelView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ActressClassifyFragment actressClassifyFragment = this.target;
        if (actressClassifyFragment != null) {
            this.target = null;
            actressClassifyFragment.flvMovieFilter = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
