package com.fanchen.imovie.util;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CustomTabLayout extends TabLayout {

    /* renamed from: S */
    public List<TabLayout.Tab> f12858S = new ArrayList();

    public CustomTabLayout(Context context) {
        super(context);
    }

    @Override // com.google.android.material.tabs.TabLayout
    /* renamed from: a */
    public void mo19811a(@NonNull TabLayout.Tab tab) {
        super.mo19811a(tab);
        this.f12858S.add(tab);
    }

    public List<TabLayout.Tab> getTabs() {
        return this.f12858S;
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
