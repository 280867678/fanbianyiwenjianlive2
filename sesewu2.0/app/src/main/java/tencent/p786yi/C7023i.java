package tencent.p786yi;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p016sg.search.SGSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p627te.Channel;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: MieHuoGuanMainFragment.kt */
/* renamed from: tencent.yi.i */
/* loaded from: classes.dex */
public final class C7023i extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f26546n0 = 0;

    /* renamed from: i0 */
    public final String f26548i0;

    /* renamed from: k0 */
    public FragmentStateAdapter f26550k0;

    /* renamed from: l0 */
    public int f26551l0;

    /* renamed from: h0 */
    public Map<Integer, View> f26547h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<Channel> f26549j0 = new ArrayList();

    /* renamed from: m0 */
    public String f26552m0 = "";

    public C7023i() {
        String simpleName = C7023i.class.getSimpleName();
        C5964j.m2154d(simpleName, "MieHuoGuanMainFragment::class.java.simpleName");
        this.f26548i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xfb_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m529e1(R.id.xfb_tool_bar).setBackgroundResource(R.color.wowo_toolbar);
        ((ImageView) m529e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yi.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7023i iVar = C7023i.this;
                int i = C7023i.f26546n0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((TextView) m529e1(R.id.nav_title)).setText(this.f26552m0);
        ((TextView) m529e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m529e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ImageView imageView = (ImageView) m529e1(R.id.nav_search);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.yi.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7023i iVar = C7023i.this;
                int i = C7023i.f26546n0;
                C5964j.m2153e(iVar, "this$0");
                SGSearchActivity.C0511a aVar = SGSearchActivity.f2954p;
                ActivityC6903p K0 = iVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                iVar.m926W0(SGSearchActivity.C0511a.m11466a(aVar, K0, 0, 2));
            }
        });
        this.f9200e0.mo1729c(new SingleFromCallable(CallableC7016a.f26539a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yi.d
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C7023i iVar = C7023i.this;
                List list = (List) obj;
                int i = C7023i.f26546n0;
                C5964j.m2153e(iVar, "this$0");
                if (list.isEmpty()) {
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    iVar.m950K0().finish();
                    return;
                }
                iVar.f26549j0.clear();
                List<Channel> list2 = iVar.f26549j0;
                C5964j.m2154d(list, "it");
                list2.addAll(list);
                iVar.f26550k0 = new MieHuoGuanMainFragment(iVar);
                ViewPager2 viewPager2 = (ViewPager2) iVar.m529e1(R.id.view_pager);
                FragmentStateAdapter fragmentStateAdapter = iVar.f26550k0;
                if (fragmentStateAdapter != null) {
                    viewPager2.setAdapter(fragmentStateAdapter);
                    FragmentStateAdapter fragmentStateAdapter2 = iVar.f26550k0;
                    if (fragmentStateAdapter2 != null) {
                        viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                        CommonNavigator commonNavigator = new CommonNavigator(iVar.m946M0());
                        commonNavigator.setAdapter(new C7022h(iVar));
                        ((MagicIndicator) iVar.m529e1(R.id.title_indicator)).setNavigator(commonNavigator);
                        MagicIndicator magicIndicator = (MagicIndicator) iVar.m529e1(R.id.title_indicator);
                        C5964j.m2154d(magicIndicator, "title_indicator");
                        ViewPager2 viewPager22 = (ViewPager2) iVar.m529e1(R.id.view_pager);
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
        }, new AbstractC5960c() { // from class: tencent.yi.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C7023i iVar = C7023i.this;
                int i = C7023i.f26546n0;
                C5964j.m2153e(iVar, "this$0");
                Log.e(iVar.f26548i0, "fetch channel failed", (Throwable) obj);
                AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                iVar.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f26547h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f26551l0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f26552m0 = string;
        }
    }

    /* renamed from: e1 */
    public View m529e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26547h0;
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
        this.f26547h0.clear();
    }
}
