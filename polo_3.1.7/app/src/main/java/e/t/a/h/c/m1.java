package e.t.a.h.c;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.fragment.RankingFragment;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.d.q.k;

/* compiled from: RankingFragment.java */
/* loaded from: classes2.dex */
public class m1 extends k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankingFragment f12284a;

    public m1(RankingFragment rankingFragment) {
        this.f12284a = rankingFragment;
    }

    @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
    public void a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            if (this.f12284a.f3600h == 5) {
                this.f12284a.c(anchorEntity);
            } else {
                this.f12284a.e(anchorEntity);
            }
        }
    }

    @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
    public void a(View view, AnchorEntity anchorEntity) {
        Context context;
        context = this.f12284a.mContext;
        if (AppUtils.isAttentionUser(context, anchorEntity.userId) && this.f12284a.f3600h != 5) {
            this.f12284a.a(anchorEntity, view);
        }
    }
}
