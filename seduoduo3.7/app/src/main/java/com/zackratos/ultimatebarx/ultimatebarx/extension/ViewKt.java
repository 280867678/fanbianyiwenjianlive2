package com.zackratos.ultimatebarx.ultimatebarx.extension;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class ViewKt {
    @NotNull
    /* renamed from: a */
    public static final List<View> m6152a(@NotNull View children) {
        Intrinsics.m3921d(children, "$this$children");
        ArrayList arrayList = new ArrayList();
        if (children instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) children;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View child = viewGroup.getChildAt(i);
                arrayList.add(child);
                Intrinsics.m3932a((Object) child, "child");
                arrayList.addAll(m6152a(child));
            }
        }
        return arrayList;
    }
}
