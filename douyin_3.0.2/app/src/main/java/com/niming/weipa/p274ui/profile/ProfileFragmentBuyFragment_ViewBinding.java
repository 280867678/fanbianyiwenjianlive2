package com.niming.weipa.p274ui.profile;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.profile.ProfileFragmentBuyFragment_ViewBinding */
/* loaded from: classes2.dex */
public class ProfileFragmentBuyFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private ProfileFragmentBuyFragment f28205b;

    @UiThread
    public ProfileFragmentBuyFragment_ViewBinding(ProfileFragmentBuyFragment profileFragmentBuyFragment, View view) {
        this.f28205b = profileFragmentBuyFragment;
        profileFragmentBuyFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        profileFragmentBuyFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ProfileFragmentBuyFragment profileFragmentBuyFragment = this.f28205b;
        if (profileFragmentBuyFragment != null) {
            this.f28205b = null;
            profileFragmentBuyFragment.recyclerView = null;
            profileFragmentBuyFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
