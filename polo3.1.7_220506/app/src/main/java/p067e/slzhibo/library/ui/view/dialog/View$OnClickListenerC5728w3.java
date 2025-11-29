package p067e.slzhibo.library.ui.view.dialog;

import android.view.View;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;

/* compiled from: GuardOpenContentDialog.java */
/* renamed from: e.t.a.h.f.b.w3 */
/* loaded from: classes2.dex */
public class View$OnClickListenerC5728w3 implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ GuardOpenContentDialog f18801b;

    public View$OnClickListenerC5728w3(GuardOpenContentDialog guardOpenContentDialog) {
        this.f18801b = guardOpenContentDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        GuardItemEntity guardItemEntity;
        GuardOpenContentDialog guardOpenContentDialog = this.f18801b;
        guardItemEntity = guardOpenContentDialog.f6797C;
        guardOpenContentDialog.m15641d(guardItemEntity);
    }
}
