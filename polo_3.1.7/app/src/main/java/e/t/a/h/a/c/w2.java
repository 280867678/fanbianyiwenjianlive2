package e.t.a.h.a.c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.activity.mylive.AppealDetailActivity;
import com.slzhibo.library.ui.activity.mylive.AwardDetailActivity;
import com.slzhibo.library.ui.activity.mylive.SubmitAppealActivity;
import com.slzhibo.library.utils.ConstantUtils;

/* compiled from: AwardDetailActivity.java */
/* loaded from: classes2.dex */
public class w2 implements ResultCallBack<AppealInfoEntity> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12176a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AwardDetailActivity f12177b;

    public w2(AwardDetailActivity awardDetailActivity, String str) {
        this.f12177b = awardDetailActivity;
        this.f12176a = str;
    }

    /* renamed from: a */
    public void onSuccess(AppealInfoEntity appealInfoEntity) {
        boolean j0;
        Context context;
        if (appealInfoEntity == null || TextUtils.isEmpty(appealInfoEntity.getPrizeName())) {
            j0 = this.f12177b.j0();
            if (!j0) {
                this.f12177b.j(R$string.fq_hd_winning_days_appeal_tips);
                return;
            }
            Intent intent = new Intent(this.f12177b, SubmitAppealActivity.class);
            intent.putExtra(ConstantUtils.KEY_ANCHOR_NAME, this.f12176a);
            intent.putExtra(ConstantUtils.KEY_ANCHOR_ID, this.f12177b.t.getAnchorOpenId());
            intent.putExtra(ConstantUtils.KEY_WINNING_TIME, this.f12177b.t.getWinningTime());
            intent.putExtra(ConstantUtils.KEY_DRAW_TYPE, this.f12177b.t.getDrawType());
            intent.putExtra(ConstantUtils.KEY_LIVE_ID, this.f12177b.t.getLiveId());
            intent.putExtra(ConstantUtils.KEY_PRIZE_NAME, this.f12177b.t.getPrizeName());
            intent.putExtra(ConstantUtils.KEY_RECORD_ID, this.f12177b.t.getWinningRecordId());
            intent.putExtra(ConstantUtils.KEY_DRAW_ID, this.f12177b.t.getDrawId());
            this.f12177b.startActivity(intent);
            return;
        }
        context = this.f12177b.f3100c;
        Intent intent2 = new Intent(context, AppealDetailActivity.class);
        intent2.putExtra(ConstantUtils.RESULT_ID, appealInfoEntity.getId());
        intent2.putExtra(ConstantUtils.RESULT_FLAG, appealInfoEntity.getAppealStatus());
        this.f12177b.startActivity(intent2);
    }

    @Override // com.slzhibo.library.http.ResultCallBack
    public void onError(int i2, String str) {
    }
}
