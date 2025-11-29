package com.niming.weipa.p274ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment_ViewBinding */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PersonalHomePageFragmentWorkFragment f28332b;

    @UiThread
    public PersonalHomePageFragmentWorkFragment_ViewBinding(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment, View view) {
        this.f28332b = personalHomePageFragmentWorkFragment;
        personalHomePageFragmentWorkFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        personalHomePageFragmentWorkFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = this.f28332b;
        if (personalHomePageFragmentWorkFragment != null) {
            this.f28332b = null;
            personalHomePageFragmentWorkFragment.recyclerView = null;
            personalHomePageFragmentWorkFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
