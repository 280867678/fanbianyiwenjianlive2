package e.t.a.h.a.a;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.activity.home.RankingActivity;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.d.q.k;

/* compiled from: RankingActivity.java */
/* loaded from: classes2.dex */
public class j0 extends k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankingActivity f11890a;

    public j0(RankingActivity rankingActivity) {
        this.f11890a = rankingActivity;
    }

    @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
    public void a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            if (this.f11890a.A == 5) {
                this.f11890a.d(anchorEntity);
            } else {
                this.f11890a.e(anchorEntity);
            }
        }
    }

    @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
    public void a(View view, AnchorEntity anchorEntity) {
        Context context;
        context = this.f11890a.f3100c;
        if (AppUtils.isAttentionUser(context, anchorEntity.userId) && this.f11890a.A != 5) {
            this.f11890a.a(anchorEntity, view);
        }
    }
}
