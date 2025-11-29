package com.app.hubert.guide.lifecycle;

import android.app.Fragment;
import com.app.hubert.guide.p094b.C3206a;

/* loaded from: classes2.dex */
public class ListenerFragment extends Fragment {

    /* renamed from: a */
    AbstractC3221a f9646a;

    /* renamed from: a */
    public void m61354a(AbstractC3221a aVar) {
        this.f9646a = aVar;
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        C3206a.m61409b("onStart: ");
        AbstractC3221a aVar = this.f9646a;
        if (aVar != null) {
            aVar.mo61351b();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        AbstractC3221a aVar = this.f9646a;
        if (aVar != null) {
            aVar.mo61350c();
        }
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC3221a aVar = this.f9646a;
        if (aVar != null) {
            aVar.mo61352a();
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C3206a.m61409b("onDestroy: ");
        AbstractC3221a aVar = this.f9646a;
        if (aVar != null) {
            aVar.mo61349d();
        }
    }
}
