package tencent.p123d8;

import android.annotation.TargetApi;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: tencent.d8.a */
/* loaded from: classes.dex */
public class Chip extends ViewOutlineProvider {
    public final /* synthetic */ com.google.android.material.chip.Chip this$0;

    public Chip(com.google.android.material.chip.Chip chip) {
        this.this$0 = chip;
    }

    @Override // android.view.ViewOutlineProvider
    @TargetApi(21)
    public void getOutline(View view, Outline outline) {
        ChipDrawable bVar = this.this$0.f2155d;
        if (bVar != null) {
            bVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
