package tencent.p192fd;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.api.model.InviteUser;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p077bq.TimeUtil;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fd.g0 */
/* loaded from: classes.dex */
public final class InviteUserListAdapter extends BaseQuickAdapter<InviteUser, BaseViewHolder> implements AbstractC0809c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteUserListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, InviteUser inviteUser) {
        InviteUser inviteUser2 = inviteUser;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(inviteUser2, "inviteUser");
        baseViewHolder.setText(R.id.invite_user_id, String.valueOf(inviteUser2.getUserId()));
        TimeUtil eVar = TimeUtil.f6192a;
        baseViewHolder.setText(R.id.invite_time, TimeUtil.m9643a(inviteUser2.getCreate()));
    }
}
