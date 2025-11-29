package p067e.slzhibo.library.ui.activity.live;

import android.view.View;
import com.slzhibo.library.http.ResultCallBack;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.presenter.SLLivePresenter;

/* renamed from: e.t.a.h.a.b.v2 */
/* loaded from: classes2.dex */
public class SLLiveFragment implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ com.slzhibo.library.ui.activity.live.SLLiveFragment f17833b;

    public SLLiveFragment(com.slzhibo.library.ui.activity.live.SLLiveFragment sLLiveFragment) {
        this.f17833b = sLLiveFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BasePresenter aVar;
        aVar = this.f17833b.mPresenter;
        ((SLLivePresenter) aVar).m4089a(this.f17833b.m17693v0(), this.f17833b.f4986o2, this.f17833b.f4990p2, (ResultCallBack<Object>) null);
        this.f17833b.m18085R0();
    }
}
