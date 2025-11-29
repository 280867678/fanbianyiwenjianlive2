package tencent.p045ap;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p016sg.search.SGSearchActivity;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategory;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p792yo.YJApi;

/* compiled from: YJMainFragment.kt */
/* renamed from: tencent.ap.i */
/* loaded from: classes.dex */
public final class C0961i extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f5625n0 = 0;

    /* renamed from: i0 */
    public final String f5627i0;

    /* renamed from: j0 */
    public FragmentStateAdapter f5628j0;

    /* renamed from: k0 */
    public int f5629k0;

    /* renamed from: h0 */
    public Map<Integer, View> f5626h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f5630l0 = "";

    /* renamed from: m0 */
    public final List<YJCategory> f5631m0 = new ArrayList();

    public C0961i() {
        String simpleName = C0961i.class.getSimpleName();
        C5964j.m2154d(simpleName, "YJMainFragment::class.java.simpleName");
        this.f5627i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yj_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m9856e1(R.id.xfb_tool_bar).setBackgroundResource(R.color.yj_toolbar);
        ((ImageView) m9856e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ap.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0961i iVar = C0961i.this;
                int i = C0961i.f5625n0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((TextView) m9856e1(R.id.nav_title)).setText(this.f5630l0);
        ((TextView) m9856e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m9856e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ImageView imageView = (ImageView) m9856e1(R.id.nav_search);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.ap.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0961i iVar = C0961i.this;
                int i = C0961i.f5625n0;
                C5964j.m2153e(iVar, "this$0");
                SGSearchActivity.C0511a aVar = SGSearchActivity.f2954p;
                ActivityC6903p K0 = iVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = EnumC4689a.YaoJing.type;
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, SGSearchActivity.class);
                intent.putExtra("key_activity_param_1", i2);
                iVar.m926W0(intent);
            }
        });
        TreeMap treeMap = new TreeMap();
        XJUtil.m3474d(treeMap);
        Objects.requireNonNull(YJApi.f26635a);
        YJApi iVar = YJApi.C7078a.f26637b;
        if (iVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2154d(treeMap, "param");
            aVar.mo1729c(iVar.m496d(treeMap).m3712c(C0958e.f5622a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ap.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0961i iVar2 = C0961i.this;
                    List list = (List) obj;
                    int i = C0961i.f5625n0;
                    C5964j.m2153e(iVar2, "this$0");
                    if (list.isEmpty()) {
                        AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                        iVar2.m950K0().finish();
                        return;
                    }
                    iVar2.f5631m0.clear();
                    List<YJCategory> list2 = iVar2.f5631m0;
                    C5964j.m2154d(list, "it");
                    list2.addAll(list);
                    iVar2.f5628j0 = new YJMainFragment(iVar2);
                    ViewPager2 viewPager2 = (ViewPager2) iVar2.m9856e1(R.id.view_pager);
                    FragmentStateAdapter fragmentStateAdapter = iVar2.f5628j0;
                    if (fragmentStateAdapter != null) {
                        viewPager2.setAdapter(fragmentStateAdapter);
                        FragmentStateAdapter fragmentStateAdapter2 = iVar2.f5628j0;
                        if (fragmentStateAdapter2 != null) {
                            viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                            CommonNavigator commonNavigator = new CommonNavigator(iVar2.m946M0());
                            commonNavigator.setAdapter(new C0960h(iVar2));
                            ((MagicIndicator) iVar2.m9856e1(R.id.title_indicator)).setBackgroundColor(XJUtil.m3453y(R.color.yj_toolbar));
                            ((MagicIndicator) iVar2.m9856e1(R.id.title_indicator)).setNavigator(commonNavigator);
                            MagicIndicator magicIndicator = (MagicIndicator) iVar2.m9856e1(R.id.title_indicator);
                            C5964j.m2154d(magicIndicator, "title_indicator");
                            ViewPager2 viewPager22 = (ViewPager2) iVar2.m9856e1(R.id.view_pager);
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
            }, new AbstractC5960c() { // from class: tencent.ap.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0961i iVar2 = C0961i.this;
                    int i = C0961i.f5625n0;
                    C5964j.m2153e(iVar2, "this$0");
                    Log.e(iVar2.f5627i0, "fetch channel failed", (Throwable) obj);
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    iVar2.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f5626h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f5629k0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f5630l0 = string;
        }
    }

    /* renamed from: e1 */
    public View m9856e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5626h0;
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
        this.f5626h0.clear();
    }
}
