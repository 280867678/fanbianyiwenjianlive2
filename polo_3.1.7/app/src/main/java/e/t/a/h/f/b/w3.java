package e.t.a.h.f.b;

import android.view.View;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;

/* compiled from: GuardOpenContentDialog.java */
/* loaded from: classes2.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuardOpenContentDialog f12970b;

    public w3(GuardOpenContentDialog guardOpenContentDialog) {
        this.f12970b = guardOpenContentDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        GuardItemEntity guardItemEntity;
        GuardOpenContentDialog guardOpenContentDialog = this.f12970b;
        guardItemEntity = guardOpenContentDialog.C;
        guardOpenContentDialog.d(guardItemEntity);
    }
}
