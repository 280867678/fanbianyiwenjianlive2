package com.cxw.hv_mmmh.p018ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_mmmh.databinding.MmmhActivityBaseClassifyBinding;
import com.cxw.hv_mmmh.net.MmMhViewModel;
import com.cxw.hv_mmmh.p018ui.fragment.AnimClassifyFragment;
import com.cxw.hv_mmmh.p018ui.fragment.ComicClassifyFragment;
import com.cxw.hv_mmmh.p018ui.fragment.NovelClassifyFragment;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity */
/* loaded from: classes5.dex */
public final class BaseClassifyActivity extends BaseActivity<MmMhViewModel, MmmhActivityBaseClassifyBinding> {
    public final String[] OooO0oO = {"韩漫", "单行本", "同人", "COS", "CG图", "短篇"};
    public final String[] OooO0oo = {"日系动画", "3D动画"};
    public final String[] OooO = {"近亲乱伦", "制服诱惑", "学生校园", "强奸凌辱", "淫色人妻", "气质美女", "经典情色", "情欲武侠"};
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BaseClassifyActivity.this.getIntent(), "ClassifyId", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            BaseClassifyActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0OO() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            int OooOOOo = BaseClassifyActivity.this.OooOOOo();
            tab.setText(OooOOOo != 1 ? OooOOOo != 2 ? BaseClassifyActivity.this.OooO[i] : BaseClassifyActivity.this.OooO0oo[i] : BaseClassifyActivity.this.OooO0oO[i]);
        }
    }

    /* renamed from: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(BaseClassifyActivity.this.getIntent(), "paramIndex", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MmmhActivityBaseClassifyBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "ClassifyName", null, 2, null));
        TabLayout tabLayout = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO0oo(false);
        epVar.OooOO0(true);
        epVar.OooO(16.0f);
        epVar.OooOO0O(18.0f);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_mmmh.ui.activity.BaseClassifyActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                int OooOOo0;
                int OooOOo02;
                int OooOOo03;
                int OooOOOo = this.OooOOOo();
                if (OooOOOo == 1) {
                    ComicClassifyFragment.OooO00o oooO00o = ComicClassifyFragment.OooOOOo;
                    OooOOo0 = this.OooOOo0();
                    return oooO00o.OooO00o(i, OooOOo0);
                } else if (OooOOOo != 2) {
                    NovelClassifyFragment.OooO00o oooO00o2 = NovelClassifyFragment.OooOOOO;
                    OooOOo03 = this.OooOOo0();
                    return oooO00o2.OooO00o(i, OooOOo03);
                } else {
                    AnimClassifyFragment.OooO00o oooO00o3 = AnimClassifyFragment.OooOOOO;
                    OooOOo02 = this.OooOOo0();
                    return oooO00o3.OooO00o(i, OooOOo02);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                int OooOOOo = this.OooOOOo();
                if (OooOOOo != 1) {
                    return OooOOOo != 2 ? this.OooO.length : this.OooO0oo.length;
                }
                return this.OooO0oO.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o, new OooO0OO()).attach();
    }

    public final int OooOOOo() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final int OooOOo0() {
        return ((Number) this.OooOO0O.getValue()).intValue();
    }
}
