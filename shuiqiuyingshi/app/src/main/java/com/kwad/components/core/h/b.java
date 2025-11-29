package com.kwad.components.core.h;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kwad.components.core.l.i;
import com.kwad.components.core.l.l;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.api.proxy.IFragmentActivityProxy;

/* loaded from: classes6.dex */
public abstract class b extends IFragmentActivityProxy {
    private final com.kwad.components.core.h.kwai.a mPageMonitor = new com.kwad.components.core.h.kwai.a();
    private final com.kwad.sdk.h.kwai.a mBackPressDelete = new com.kwad.sdk.h.kwai.a();
    private boolean enableDestroyer = true;

    public void addBackPressable(com.kwad.sdk.h.kwai.b bVar) {
        this.mBackPressDelete.a(bVar);
    }

    public void addBackPressable(com.kwad.sdk.h.kwai.b bVar, int i) {
        this.mBackPressDelete.a(bVar, i);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public Intent getIntent() {
        Intent intent = super.getIntent();
        l.a(intent);
        return intent;
    }

    protected abstract String getPageName();

    public boolean isEnableDestroyer() {
        return this.enableDestroyer;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        if (!this.mBackPressDelete.a()) {
            super.onBackPressed();
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        long j = 0;
        if (intent != null) {
            j = intent.getLongExtra("key_start_time", 0L);
        }
        this.mPageMonitor.a(getClass().getSimpleName());
        this.mPageMonitor.a(j);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        super.onDestroy();
        if (this.enableDestroyer) {
            i.a(getActivity(), getWindow());
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        com.kwad.components.core.h.kwai.a aVar = this.mPageMonitor;
        getActivity();
        aVar.a();
    }

    public void removeBackPressable(com.kwad.sdk.h.kwai.b bVar) {
        this.mBackPressDelete.b(bVar);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void setContentView(int i) {
        super.setContentView(View.inflate(Wrapper.wrapContextIfNeed(getActivity()), i, null));
    }

    public void setEnableDestroyer(boolean z) {
        this.enableDestroyer = z;
    }
}
