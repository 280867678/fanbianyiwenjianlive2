package com.cleveroad.fanlayoutmanager;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.cleveroad.fanlayoutmanager.j */
/* loaded from: classes.dex */
class ViewAnimationInfoGenerator {
    ViewAnimationInfoGenerator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Collection<ViewAnimationInfo> m26755a(int i, boolean z, @NonNull RecyclerView.AbstractC0938f fVar, int i2, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (i2 == -1) {
            return arrayList;
        }
        int childCount = fVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = fVar.getChildAt(i3);
            int position = fVar.getPosition(childAt);
            if (position != i2) {
                ViewAnimationInfo iVar = new ViewAnimationInfo();
                iVar.f14656g = childAt;
                iVar.f14650a = fVar.getDecoratedLeft(childAt);
                iVar.f14652c = fVar.getDecoratedRight(childAt);
                iVar.f14654e = fVar.getDecoratedTop(childAt);
                iVar.f14655f = fVar.getDecoratedBottom(childAt);
                int i4 = 1;
                if (position < i2) {
                    int i5 = z ? -1 : 1;
                    if (z2) {
                        i4 = i2 - position;
                    }
                    int i6 = i5 * i * i4;
                    iVar.f14651b = iVar.f14650a + i6;
                    iVar.f14653d = iVar.f14652c + i6;
                } else {
                    int i7 = z ? 1 : -1;
                    if (z2) {
                        i4 = position - i2;
                    }
                    int i8 = i7 * i * i4;
                    iVar.f14651b = iVar.f14650a + i8;
                    iVar.f14653d = iVar.f14652c + i8;
                }
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }
}
