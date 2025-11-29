package com.one.cucumber.main;

import com.one.cucumber.p276a.AbstractC8623b;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;

/* loaded from: classes4.dex */
public abstract class AbsFeatureFragment extends BaseRecyclerViewFragment implements AbstractC8623b {
    /* renamed from: b */
    public abstract void mo40977b();

    @Override // com.one.cucumber.p276a.AbstractC8623b
    /* renamed from: a */
    public void mo37239a() {
        if (this.recyclerView != null) {
            this.recyclerView.scrollToPosition(0);
        }
    }
}
