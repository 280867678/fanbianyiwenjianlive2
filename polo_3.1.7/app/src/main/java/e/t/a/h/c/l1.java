package e.t.a.h.c;

import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.ui.fragment.NobilityOpenFragment;

/* compiled from: NobilityOpenFragment.java */
/* loaded from: classes2.dex */
public class l1 implements ResultCallBack<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NobilityOpenFragment f12281a;

    public l1(NobilityOpenFragment nobilityOpenFragment) {
        this.f12281a = nobilityOpenFragment;
    }

    /* renamed from: a */
    public void onSuccess(String str) {
        this.f12281a.q();
        this.f12281a.w();
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i2, String str) {
        this.f12281a.q();
        this.f12281a.showToast(R$string.fq_nobility_open_loading_fail_tips);
    }
}
