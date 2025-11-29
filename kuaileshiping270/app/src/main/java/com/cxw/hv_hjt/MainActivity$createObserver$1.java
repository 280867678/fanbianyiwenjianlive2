package com.cxw.hv_hjt;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_hjt.ActorFragment;
import com.cxw.hv_hjt.bean.UserEntity;
import com.cxw.hv_hjt.databinding.HjtActivityMainBinding;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* loaded from: classes4.dex */
public final class MainActivity$createObserver$1<T> implements Observer<AbstractC1948v0<? extends UserEntity>> {
    public final /* synthetic */ MainActivity OooO00o;

    /* renamed from: com.cxw.hv_hjt.MainActivity$createObserver$1$1 */
    /* loaded from: classes4.dex */
    public static final class C10021 extends AbstractC1943uw implements AbstractC2015wv<UserEntity, C2122zs> {

        /* renamed from: com.cxw.hv_hjt.MainActivity$createObserver$1$1$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
            public OooO00o() {
            }

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                String[] strArr;
                C1907tw.OooO0o0(tab, "tab");
                strArr = MainActivity$createObserver$1.this.OooO00o.OooO0oo;
                tab.setText(strArr[i]);
            }
        }

        public C10021() {
            super(1);
        }

        public final void OooO0O0(UserEntity userEntity) {
            HjtActivityMainBinding OooO0Oo;
            C1907tw.OooO0o0(userEntity, WebvttCueParser.TAG_UNDERLINE);
            C1450h1.OooO0O0.OooO0o0("LLMToken", userEntity.getToken());
            C1450h1.OooO0O0.OooO0o0("HjtImgUrl", userEntity.getImgDomain());
            OooO0Oo = MainActivity$createObserver$1.this.OooO00o.OooO0Oo();
            TabLayout tabLayout = OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(tabLayout, "tabLayout");
            Object newInstance = C1367ep.class.newInstance();
            C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
            C1367ep epVar = (C1367ep) newInstance;
            epVar.OooO0O0(tabLayout);
            epVar.OooO00o();
            ViewPager2 viewPager2 = OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(viewPager2, "vp2");
            final MainActivity mainActivity = MainActivity$createObserver$1.this.OooO00o;
            viewPager2.setAdapter(new FragmentStateAdapter(mainActivity) { // from class: com.cxw.hv_hjt.MainActivity$createObserver$1$1$$special$$inlined$with$lambda$1
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int i) {
                    String[] strArr;
                    ActorFragment.OooO00o oooO00o = ActorFragment.OooOOO0;
                    strArr = MainActivity$createObserver$1.this.OooO00o.OooO0oo;
                    return oooO00o.OooO00o(strArr[i]);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public int getItemCount() {
                    String[] strArr;
                    strArr = MainActivity$createObserver$1.this.OooO00o.OooO0oo;
                    return strArr.length;
                }
            });
            new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o0, new OooO00o()).attach();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(UserEntity userEntity) {
            OooO0O0(userEntity);
            return C2122zs.OooO00o;
        }
    }

    public MainActivity$createObserver$1(MainActivity mainActivity) {
        this.OooO00o = mainActivity;
    }

    /* renamed from: OooO00o */
    public final void onChanged(AbstractC1948v0<UserEntity> v0Var) {
        MainActivity mainActivity = this.OooO00o;
        C1907tw.OooO0Oo(v0Var, "resultState");
        C1268c.OooO0OO(mainActivity, v0Var, new C10021(), null, null, 12, null);
    }
}
