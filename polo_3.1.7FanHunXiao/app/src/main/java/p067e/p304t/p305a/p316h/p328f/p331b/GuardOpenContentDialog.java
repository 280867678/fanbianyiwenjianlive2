package p067e.p304t.p305a.p316h.p328f.p331b;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;

/* renamed from: e.t.a.h.f.b.v3 */
/* loaded from: classes2.dex */
public class GuardOpenContentDialog implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ com.slzhibo.library.p018ui.view.dialog.GuardOpenContentDialog f18796b;

    public GuardOpenContentDialog(com.slzhibo.library.p018ui.view.dialog.GuardOpenContentDialog guardOpenContentDialog) {
        this.f18796b = guardOpenContentDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        context = this.f18796b.mContext;
        AppUtils.onRechargeListener(context);
        LogEventUtils.m1158d(this.f18796b.getString(R$string.fq_open_guard_recharge_entrance));
    }
}
