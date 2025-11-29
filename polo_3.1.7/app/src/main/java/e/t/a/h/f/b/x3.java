package e.t.a.h.f.b;

import android.view.View;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;

/* compiled from: GuardOpenContentDialog.java */
/* loaded from: classes2.dex */
public class x3 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuardOpenContentDialog f12975b;

    public x3(GuardOpenContentDialog guardOpenContentDialog) {
        this.f12975b = guardOpenContentDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        GuardItemEntity guardItemEntity;
        GuardOpenContentDialog guardOpenContentDialog = this.f12975b;
        guardItemEntity = guardOpenContentDialog.C;
        guardOpenContentDialog.d(guardItemEntity);
    }
}
