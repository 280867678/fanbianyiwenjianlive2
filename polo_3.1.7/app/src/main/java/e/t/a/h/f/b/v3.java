package e.t.a.h.f.b;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.i.o;

/* compiled from: GuardOpenContentDialog.java */
/* loaded from: classes2.dex */
public class v3 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuardOpenContentDialog f12965b;

    public v3(GuardOpenContentDialog guardOpenContentDialog) {
        this.f12965b = guardOpenContentDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        context = this.f12965b.mContext;
        AppUtils.onRechargeListener(context);
        o.d(this.f12965b.getString(R$string.fq_open_guard_recharge_entrance));
    }
}
