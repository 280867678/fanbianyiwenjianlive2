package com.niming.weipa.p274ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentLikeFragment_ViewBinding */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentLikeFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PersonalHomePageFragmentLikeFragment f28325b;

    @UiThread
    public PersonalHomePageFragmentLikeFragment_ViewBinding(PersonalHomePageFragmentLikeFragment personalHomePageFragmentLikeFragment, View view) {
        this.f28325b = personalHomePageFragmentLikeFragment;
        personalHomePageFragmentLikeFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        personalHomePageFragmentLikeFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PersonalHomePageFragmentLikeFragment personalHomePageFragmentLikeFragment = this.f28325b;
        if (personalHomePageFragmentLikeFragment != null) {
            this.f28325b = null;
            personalHomePageFragmentLikeFragment.recyclerView = null;
            personalHomePageFragmentLikeFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
