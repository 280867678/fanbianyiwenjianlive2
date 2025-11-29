package p067e.slzhibo.library.ui.fragment;

import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;

/* renamed from: e.t.a.h.c.l1 */
/* loaded from: classes2.dex */
public class NobilityOpenFragment implements ResultCallBack<String> {

    /* renamed from: a */
    public final /* synthetic */ com.slzhibo.library.ui.fragment.NobilityOpenFragment f18073a;

    public NobilityOpenFragment(com.slzhibo.library.ui.fragment.NobilityOpenFragment nobilityOpenFragment) {
        this.f18073a = nobilityOpenFragment;
    }

    /* renamed from: a */
    public void onSuccess(String str) {
        this.f18073a.m16750q();
        this.f18073a.m16746w();
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i, String str) {
        this.f18073a.m16750q();
        this.f18073a.showToast(R$string.fq_nobility_open_loading_fail_tips);
    }
}
