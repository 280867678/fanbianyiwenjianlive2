package tencent.p028a8;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import tencent.p489p0.AccessibilityViewCommand;

/* compiled from: BottomSheetBehavior.java */
/* renamed from: tencent.a8.c */
/* loaded from: classes.dex */
public class C0857c implements AccessibilityViewCommand {

    /* renamed from: a */
    public final /* synthetic */ int f5421a;
    public final /* synthetic */ BottomSheetBehavior this$0;

    public C0857c(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.this$0 = bottomSheetBehavior;
        this.f5421a = i;
    }

    @Override // tencent.p489p0.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.AbstractC4263a aVar) {
        this.this$0.m11839M(this.f5421a);
        return true;
    }
}
