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
    public static Collection<ViewAnimationInfo> m24072a(int i, boolean z, @NonNull RecyclerView.AbstractC0811g gVar, int i2, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (i2 == -1) {
            return arrayList;
        }
        int G = gVar.m32825G();
        for (int i3 = 0; i3 < G; i3++) {
            View j = gVar.m32732j(i3);
            int e = gVar.m32746e(j);
            if (e != i2) {
                ViewAnimationInfo iVar = new ViewAnimationInfo();
                iVar.f12718g = j;
                iVar.f12712a = gVar.m32726o(j);
                iVar.f12714c = gVar.m32724q(j);
                iVar.f12716e = gVar.m32725p(j);
                iVar.f12717f = gVar.m32723r(j);
                int i4 = 1;
                if (e < i2) {
                    int i5 = z ? -1 : 1;
                    if (z2) {
                        i4 = i2 - e;
                    }
                    int i6 = i5 * i * i4;
                    iVar.f12713b = iVar.f12712a + i6;
                    iVar.f12715d = iVar.f12714c + i6;
                } else {
                    int i7 = z ? 1 : -1;
                    if (z2) {
                        i4 = e - i2;
                    }
                    int i8 = i7 * i * i4;
                    iVar.f12713b = iVar.f12712a + i8;
                    iVar.f12715d = iVar.f12714c + i8;
                }
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }
}
