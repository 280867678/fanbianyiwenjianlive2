package e.t.a.h.a.b;

import android.view.View;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
import e.t.a.e.a;
import e.t.a.h.e.c1;

/* compiled from: SLLiveFragment.java */
/* loaded from: classes2.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SLLiveFragment f12041b;

    public v2(SLLiveFragment sLLiveFragment) {
        this.f12041b = sLLiveFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        aVar = this.f12041b.mPresenter;
        ((c1) aVar).a(this.f12041b.v0(), this.f12041b.o2, this.f12041b.p2, (ResultCallBack<Object>) null);
        this.f12041b.R0();
    }
}
