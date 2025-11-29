package e.t.a.h.f.b;

import android.view.View;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;

/* compiled from: GuardOpenContentDialog.java */
/* loaded from: classes2.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GuardOpenContentDialog f12980b;

    public y3(GuardOpenContentDialog guardOpenContentDialog) {
        this.f12980b = guardOpenContentDialog;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.a(com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog, com.slzhibo.library.model.GuardItemEntity):void
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 2
        	at java.util.ArrayList.add(ArrayList.java:463)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:82)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:157)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r2) {
        /*
            r1 = this;
            com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog r2 = r1.f12980b
            com.slzhibo.library.model.GuardItemEntity r0 = com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.f(r2)
            com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.a(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.b.y3.onClick(android.view.View):void");
    }
}
