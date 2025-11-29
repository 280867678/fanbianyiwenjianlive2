package com.app.hubert.guide.lifecycle;

import android.support.p019v4.app.Fragment;
import com.app.hubert.guide.p094b.C3206a;

/* loaded from: classes2.dex */
public class V4ListenerFragment extends Fragment {

    /* renamed from: a */
    AbstractC3221a f9647a;

    /* renamed from: a */
    public void m61353a(AbstractC3221a aVar) {
        this.f9647a = aVar;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        C3206a.m61409b("onStart: ");
        AbstractC3221a aVar = this.f9647a;
        if (aVar != null) {
            aVar.mo61351b();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        AbstractC3221a aVar = this.f9647a;
        if (aVar != null) {
            aVar.mo61350c();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC3221a aVar = this.f9647a;
        if (aVar != null) {
            aVar.mo61352a();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C3206a.m61409b("onDestroy: ");
        AbstractC3221a aVar = this.f9647a;
        if (aVar != null) {
            aVar.mo61349d();
        }
    }
}
