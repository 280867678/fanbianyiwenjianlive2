package com.niming.weipa.p298ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageFragmentWorkFragment_ViewBinding */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentWorkFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private PersonalHomePageFragmentWorkFragment f31441b;

    @UiThread
    public PersonalHomePageFragmentWorkFragment_ViewBinding(PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment, View view) {
        this.f31441b = personalHomePageFragmentWorkFragment;
        personalHomePageFragmentWorkFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        personalHomePageFragmentWorkFragment.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        PersonalHomePageFragmentWorkFragment personalHomePageFragmentWorkFragment = this.f31441b;
        if (personalHomePageFragmentWorkFragment != null) {
            this.f31441b = null;
            personalHomePageFragmentWorkFragment.recyclerView = null;
            personalHomePageFragmentWorkFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
