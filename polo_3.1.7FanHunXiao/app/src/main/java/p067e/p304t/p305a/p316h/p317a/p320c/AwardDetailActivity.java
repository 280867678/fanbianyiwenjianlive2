package p067e.p304t.p305a.p316h.p317a.p320c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.p018ui.activity.mylive.AppealDetailActivity;
import com.slzhibo.library.p018ui.activity.mylive.SubmitAppealActivity;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: e.t.a.h.a.c.w2 */
/* loaded from: classes2.dex */
public class AwardDetailActivity implements ResultCallBack<AppealInfoEntity> {

    /* renamed from: a */
    public final /* synthetic */ String f17968a;

    /* renamed from: b */
    public final /* synthetic */ com.slzhibo.library.p018ui.activity.mylive.AwardDetailActivity f17969b;

    public AwardDetailActivity(com.slzhibo.library.p018ui.activity.mylive.AwardDetailActivity awardDetailActivity, String str) {
        this.f17969b = awardDetailActivity;
        this.f17968a = str;
    }

    /* renamed from: a */
    public void onSuccess(AppealInfoEntity appealInfoEntity) {
        boolean j0;
        Context context;
        if (appealInfoEntity == null || TextUtils.isEmpty(appealInfoEntity.getPrizeName())) {
            j0 = this.f17969b.m17603j0();
            if (!j0) {
                this.f17969b.m18393j(R$string.fq_hd_winning_days_appeal_tips);
                return;
            }
            Intent intent = new Intent(this.f17969b, SubmitAppealActivity.class);
            intent.putExtra(ConstantUtils.KEY_ANCHOR_NAME, this.f17968a);
            intent.putExtra(ConstantUtils.KEY_ANCHOR_ID, this.f17969b.f5211t.getAnchorOpenId());
            intent.putExtra(ConstantUtils.KEY_WINNING_TIME, this.f17969b.f5211t.getWinningTime());
            intent.putExtra(ConstantUtils.KEY_DRAW_TYPE, this.f17969b.f5211t.getDrawType());
            intent.putExtra(ConstantUtils.KEY_LIVE_ID, this.f17969b.f5211t.getLiveId());
            intent.putExtra(ConstantUtils.KEY_PRIZE_NAME, this.f17969b.f5211t.getPrizeName());
            intent.putExtra(ConstantUtils.KEY_RECORD_ID, this.f17969b.f5211t.getWinningRecordId());
            intent.putExtra(ConstantUtils.KEY_DRAW_ID, this.f17969b.f5211t.getDrawId());
            this.f17969b.startActivity(intent);
            return;
        }
        context = this.f17969b.f4601c;
        Intent intent2 = new Intent(context, AppealDetailActivity.class);
        intent2.putExtra(ConstantUtils.RESULT_ID, appealInfoEntity.getId());
        intent2.putExtra(ConstantUtils.RESULT_FLAG, appealInfoEntity.getAppealStatus());
        this.f17969b.startActivity(intent2);
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i, String str) {
    }
}
