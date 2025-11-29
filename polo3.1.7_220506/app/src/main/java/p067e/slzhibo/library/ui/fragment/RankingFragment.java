package p067e.slzhibo.library.ui.fragment;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;

/* renamed from: e.t.a.h.c.m1 */
/* loaded from: classes2.dex */
public class RankingFragment extends SimpleUserCardCallback {

    /* renamed from: a */
    public final /* synthetic */ com.slzhibo.library.ui.fragment.RankingFragment f18076a;

    public RankingFragment(com.slzhibo.library.ui.fragment.RankingFragment rankingFragment) {
        this.f18076a = rankingFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
    /* renamed from: a */
    public void mo4233a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            if (this.f18076a.f5807h == 5) {
                this.f18076a.m16730c(anchorEntity);
            } else {
                this.f18076a.m16725e(anchorEntity);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
    /* renamed from: a */
    public void mo4234a(View view, AnchorEntity anchorEntity) {
        Context context;
        context = this.f18076a.mContext;
        if (AppUtils.isAttentionUser(context, anchorEntity.userId) && this.f18076a.f5807h != 5) {
            this.f18076a.m16743a(anchorEntity, view);
        }
    }
}
