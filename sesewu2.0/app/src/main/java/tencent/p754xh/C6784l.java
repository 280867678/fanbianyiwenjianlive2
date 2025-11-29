package tencent.p754xh;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p444nh.LSJUtil;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p627te.Channel;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* compiled from: LTVideosMainFragment.kt */
/* renamed from: tencent.xh.l */
/* loaded from: classes.dex */
public final class C6784l extends BaseNiDongDeFragment {

    /* renamed from: h0 */
    public Map<Integer, View> f25457h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Channel> f25458i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f25459j0;

    /* renamed from: k0 */
    public int f25460k0;

    /* renamed from: f1 */
    public static final C6784l m1234f1(int i, List<Channel> list) {
        C5964j.m2153e(list, "channels");
        C6784l lVar = new C6784l();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        for (Channel aVar : list) {
            arrayList.add(aVar);
        }
        bundle.putParcelableArrayList("key_activity_param_1", arrayList);
        lVar.m936R0(bundle);
        return lVar;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f25459j0 = new LTVideosMainFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m1235e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f25459j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f25459j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                if (LSJUtil.m6763C()) {
                    ((MagicIndicator) m1235e1(R.id.title_indicator)).setBackgroundResource(R.color.nana_action_bar_bg);
                    ((ConstraintLayout) m1235e1(R.id.root_container)).setBackgroundResource(R.color.nana_action_bar_bg);
                }
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C6783k(this));
                ((MagicIndicator) m1235e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m1235e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m1235e1(R.id.view_pager);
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
        this.f25457h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Object obj;
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f25460k0 = bundle.getInt("key_activity_param_platform");
            ArrayList<Channel> parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            if (parcelableArrayList != null) {
                for (Channel aVar : parcelableArrayList) {
                    List<Channel> list = this.f25458i0;
                    C5964j.m2154d(aVar, "it");
                    list.add(aVar);
                }
            }
            LutubeHandler bVar = LutubeHandler.f23749a;
            if (LutubeHandler.f23750b.type == EnumC4689a.LuTubeAv.type) {
                Iterator<T> it = this.f25458i0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (C5964j.m2157a(((Channel) obj).f20630a, "国产")) {
                        break;
                    }
                }
                Channel aVar2 = (Channel) obj;
                if (aVar2 != null) {
                    this.f25458i0.remove(aVar2);
                }
            }
        }
        if (this.f25458i0.size() == 0) {
            AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m1235e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25457h0;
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
        this.f25457h0.clear();
    }
}
