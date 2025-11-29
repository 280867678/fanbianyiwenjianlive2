package com.kwad.components.ad.reward.i;

import android.view.ViewGroup;
import android.view.ViewStub;

/* loaded from: classes6.dex */
public abstract class x extends d {
    protected ViewGroup m;

    @Override // com.kwad.components.ad.reward.i.d
    public ViewGroup a() {
        return this.m;
    }

    public final void a(ViewGroup viewGroup, int i, int i2) {
        if (this.m != null) {
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(i);
        this.m = (ViewGroup) (viewStub != null ? viewStub.inflate() : viewGroup.findViewById(i2));
    }
}
