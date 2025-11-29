package com.cxw.comment.ext.util;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.p40;
import com.google.android.exoplayer2.util.q40;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

/* loaded from: classes3.dex */
public final class CustomViewExtKt {

    /* loaded from: classes3.dex */
    public static final class OooO00o implements TabLayout.OnTabSelectedListener {
        public final /* synthetic */ AbstractC2015wv OooO00o;

        public OooO00o(AbstractC2015wv wvVar) {
            this.OooO00o = wvVar;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
            C1907tw.OooO0o0(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            C1907tw.OooO0o0(tab, "tab");
            this.OooO00o.invoke(Integer.valueOf(tab.getPosition()));
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            C1907tw.OooO0o0(tab, "tab");
        }
    }

    public static final void OooO00o(TabLayout tabLayout, AbstractC2015wv<? super Integer, C2122zs> wvVar) {
        C1907tw.OooO0o0(tabLayout, "$this$addOnTabSelectedListener");
        C1907tw.OooO0o0(wvVar, "block");
        tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new OooO00o(wvVar));
    }

    public static final RecyclerView OooO0O0(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager, RecyclerView.Adapter<?> adapter, boolean z) {
        C1907tw.OooO0o0(recyclerView, "$this$init");
        C1907tw.OooO0o0(layoutManager, "layoutManger");
        C1907tw.OooO0o0(adapter, "bindAdapter");
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(adapter);
        recyclerView.setNestedScrollingEnabled(z);
        return recyclerView;
    }

    public static final ViewPager2 OooO0OO(ViewPager2 viewPager2, final Fragment fragment, final List<Fragment> list, boolean z) {
        C1907tw.OooO0o0(viewPager2, "$this$init");
        C1907tw.OooO0o0(fragment, "fragment");
        C1907tw.OooO0o0(list, "fragments");
        viewPager2.setUserInputEnabled(z);
        viewPager2.setAdapter(new FragmentStateAdapter(list, fragment, fragment) { // from class: com.cxw.comment.ext.util.CustomViewExtKt$init$1
            public final /* synthetic */ List OooO00o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                return (Fragment) this.OooO00o.get(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO00o.size();
            }
        });
        return viewPager2;
    }

    public static /* synthetic */ RecyclerView OooO0Oo(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager, RecyclerView.Adapter adapter, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        OooO0O0(recyclerView, layoutManager, adapter, z);
        return recyclerView;
    }

    public static final p40 OooO0o(Context context, int i, int i2, String str, int i3, int i4) {
        C1907tw.OooO0o0(context, "context");
        C1907tw.OooO0o0(str, "text");
        q40 q40Var = new q40(context);
        q40Var.OooO0O0(i, i2, str);
        q40Var.setTextDefaultColor(i3);
        q40Var.setTextCheckedColor(i4);
        return q40Var;
    }

    public static /* synthetic */ ViewPager2 OooO0o0(ViewPager2 viewPager2, Fragment fragment, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        OooO0OO(viewPager2, fragment, list, z);
        return viewPager2;
    }
}
