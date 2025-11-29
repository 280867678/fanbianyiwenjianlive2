package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.svideo.C5614R;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SvPlayerFragment_ViewBinding */
/* loaded from: classes4.dex */
public class SvPlayerFragment_ViewBinding implements Unbinder {
    private SvPlayerFragment target;

    @UiThread
    public SvPlayerFragment_ViewBinding(SvPlayerFragment svPlayerFragment, View view) {
        this.target = svPlayerFragment;
        svPlayerFragment.rvAvLike = (RecyclerView) Utils.findRequiredViewAsType(view, C5614R.C5619id.rv_av_like, "field 'rvAvLike'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SvPlayerFragment svPlayerFragment = this.target;
        if (svPlayerFragment != null) {
            this.target = null;
            svPlayerFragment.rvAvLike = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
