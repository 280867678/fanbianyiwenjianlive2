package com.zackratos.ultimatebarx.ultimatebarx.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameLayoutCreator.kt */
/* loaded from: classes2.dex */
public final class FrameLayoutCreator extends BaseCreator {

    /* renamed from: c */
    public final FrameLayout f35092c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutCreator(@NotNull FrameLayout frameLayout, @NotNull Tag tag, boolean z) {
        super(tag, z);
        Intrinsics.m3921d(frameLayout, "frameLayout");
        Intrinsics.m3921d(tag, "tag");
        this.f35092c = frameLayout;
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Creator
    @NotNull
    /* renamed from: a */
    public View mo6142a(@NotNull Context context, boolean z) {
        int i;
        int i2;
        Intrinsics.m3921d(context, "context");
        View findViewWithTag = this.f35092c.findViewWithTag(m6145b().mo6140a());
        int i3 = -1;
        if (m6146a()) {
            i2 = UltimateBarX.m6270a();
            i = 5;
        } else {
            i = 80;
            i3 = UltimateBarX.m6270a();
            i2 = -1;
        }
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
            layoutParams.gravity = i;
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(m6145b().mo6140a());
            this.f35092c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            int i4 = 0;
            if (m6146a()) {
                if (z) {
                    i4 = -UltimateBarX.m6270a();
                }
                layoutParams3.rightMargin = i4;
            } else {
                if (z) {
                    i4 = -UltimateBarX.m6270a();
                }
                layoutParams3.bottomMargin = i4;
            }
            findViewWithTag.setLayoutParams(layoutParams3);
            return findViewWithTag;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Creator
    @NotNull
    /* renamed from: b */
    public View mo6141b(@NotNull Context context, boolean z) {
        Intrinsics.m3921d(context, "context");
        View findViewWithTag = this.f35092c.findViewWithTag(m6145b().mo6139b());
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UltimateBarX.m6262b());
            layoutParams.gravity = 48;
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(m6145b().mo6139b());
            this.f35092c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.topMargin = z ? -UltimateBarX.m6262b() : 0;
            findViewWithTag.setLayoutParams(layoutParams3);
            return findViewWithTag;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }
}
