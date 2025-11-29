package p067e.p304t.p305a.p316h.p317a.p318a;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback;

/* renamed from: e.t.a.h.a.a.j0 */
/* loaded from: classes2.dex */
public class RankingActivity extends SimpleUserCardCallback {

    /* renamed from: a */
    public final /* synthetic */ com.slzhibo.library.p018ui.activity.home.RankingActivity f17682a;

    public RankingActivity(com.slzhibo.library.p018ui.activity.home.RankingActivity rankingActivity) {
        this.f17682a = rankingActivity;
    }

    @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
    /* renamed from: a */
    public void mo4233a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            if (this.f17682a.f4710A == 5) {
                this.f17682a.m18311d(anchorEntity);
            } else {
                this.f17682a.m18307e(anchorEntity);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleUserCardCallback, p067e.p304t.p305a.p316h.p325d.OnUserCardCallback
    /* renamed from: a */
    public void mo4234a(View view, AnchorEntity anchorEntity) {
        Context context;
        context = this.f17682a.f4601c;
        if (AppUtils.isAttentionUser(context, anchorEntity.userId) && this.f17682a.f4710A != 5) {
            this.f17682a.m18328a(anchorEntity, view);
        }
    }
}
