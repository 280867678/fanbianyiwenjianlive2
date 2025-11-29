package com.niming.weipa.ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private PersonalHomePageFragmentWorkFragment f9001b;

    @UiThread
    public PersonalHomePageFragmentWorkFragment_ViewBinding(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment, View view) {
        this.f9001b = personalHomePageFragmentWorkFragment;
        personalHomePageFragmentWorkFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        personalHomePageFragmentWorkFragment.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = this.f9001b;
        if (personalHomePageFragmentWorkFragment != null) {
            this.f9001b = null;
            personalHomePageFragmentWorkFragment.recyclerView = null;
            personalHomePageFragmentWorkFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
