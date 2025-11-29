package tencent.p381lg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.p012ks.search.KSSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: KSMainTabFragment.kt */
/* renamed from: tencent.lg.f */
/* loaded from: classes.dex */
public final class C3107f extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f13319l0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f13321i0;

    /* renamed from: j0 */
    public ArrayList<KSTab> f13322j0;

    /* renamed from: h0 */
    public Map<Integer, View> f13320h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public int f13323k0 = EnumC4689a.KS.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m7175e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m7175e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3107f fVar = C3107f.this;
                int i = C3107f.f13319l0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((ImageView) m7175e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3107f fVar = C3107f.this;
                int i = C3107f.f13319l0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                fVar.m926W0(new Intent(K0, KSSearchActivity.class));
            }
        });
        this.f13321i0 = new KSMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m7175e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f13321i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f13321i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m7175e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C3106e(this));
                ((MagicIndicator) m7175e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m7175e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m7175e1(R.id.view_pager);
                C5964j.m2154d(viewPager22, "view_pager");
                OkHttpUtils.m3785j(magicIndicator, viewPager22);
                return;
            }
            C5964j.m2147k("pagerAdapter");
            throw null;
        }
        C5964j.m2147k("pagerAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13320h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Object obj;
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            ArrayList<KSTab> parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList(A…t.KEY_ACTIVITY_PARAM_1)!!");
            this.f13322j0 = parcelableArrayList;
            this.f13323k0 = bundle.getInt("key_activity_param_2");
        }
        ArrayList<KSTab> arrayList = this.f13322j0;
        if (arrayList == null) {
            C5964j.m2147k("navInfoData");
            throw null;
        } else if (arrayList.isEmpty()) {
            AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
            m950K0().finish();
        } else {
            ArrayList<KSTab> arrayList2 = this.f13322j0;
            if (arrayList2 != null) {
                Iterator<T> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (C5964j.m2157a(((KSTab) obj).getName(), "关注")) {
                        break;
                    }
                }
                KSTab kSTab = (KSTab) obj;
                ArrayList<KSTab> arrayList3 = this.f13322j0;
                if (arrayList3 != null) {
                    arrayList3.remove(kSTab);
                } else {
                    C5964j.m2147k("navInfoData");
                    throw null;
                }
            } else {
                C5964j.m2147k("navInfoData");
                throw null;
            }
        }
    }

    /* renamed from: e1 */
    public View m7175e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13320h0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13320h0.clear();
    }
}
