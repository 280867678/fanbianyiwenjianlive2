package com.zackratos.ultimatebarx.ultimatebarx.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RelativeLayoutCreator.kt */
/* loaded from: classes2.dex */
public final class RelativeLayoutCreator extends BaseCreator {

    /* renamed from: c */
    public final RelativeLayout f35093c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelativeLayoutCreator(@NotNull RelativeLayout relativeLayout, @NotNull Tag tag, boolean z) {
        super(tag, z);
        Intrinsics.m3921d(relativeLayout, "relativeLayout");
        Intrinsics.m3921d(tag, "tag");
        this.f35093c = relativeLayout;
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Creator
    @NotNull
    /* renamed from: a */
    public View mo6142a(@NotNull Context context, boolean z) {
        int i;
        int i2;
        Intrinsics.m3921d(context, "context");
        View findViewWithTag = this.f35093c.findViewWithTag(m6145b().mo6140a());
        int i3 = -1;
        if (m6146a()) {
            i2 = UltimateBarX.m6270a();
            i = 11;
        } else {
            i = 12;
            i3 = UltimateBarX.m6270a();
            i2 = -1;
        }
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i3);
            layoutParams.addRule(i);
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(m6145b().mo6140a());
            this.f35093c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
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
        throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Creator
    @NotNull
    /* renamed from: b */
    public View mo6141b(@NotNull Context context, boolean z) {
        Intrinsics.m3921d(context, "context");
        View findViewWithTag = this.f35093c.findViewWithTag(m6145b().mo6139b());
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, UltimateBarX.m6262b());
            layoutParams.addRule(10);
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(m6145b().mo6139b());
            this.f35093c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
            layoutParams3.topMargin = z ? -UltimateBarX.m6262b() : 0;
            findViewWithTag.setLayoutParams(layoutParams3);
            return findViewWithTag;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }
}
