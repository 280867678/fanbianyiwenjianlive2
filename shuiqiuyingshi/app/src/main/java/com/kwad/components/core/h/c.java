package com.kwad.components.core.h;

import com.kwad.components.core.l.i;
import com.kwad.sdk.api.core.fragment.KsFragment;

/* loaded from: classes6.dex */
public class c extends KsFragment implements com.kwad.sdk.h.kwai.b {

    /* renamed from: a  reason: collision with root package name */
    private final com.kwad.sdk.h.kwai.a f2566a = new com.kwad.sdk.h.kwai.a();

    /* renamed from: b  reason: collision with root package name */
    private boolean f2567b = true;

    @Override // com.kwad.sdk.h.kwai.b
    public boolean a() {
        return this.f2566a.a();
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onDestroy() {
        super.onDestroy();
        if (!this.f2567b || getHost() == null) {
            return;
        }
        i.a(getContext(), getView());
    }
}
