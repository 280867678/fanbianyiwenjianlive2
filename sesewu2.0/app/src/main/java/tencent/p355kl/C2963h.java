package tencent.p355kl;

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
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p417ml.C3272c;
import tencent.p417ml.C3273d;
import tencent.p417ml.C3274e;
import tencent.p417ml.C3276g;
import tencent.p417ml.SGHandler;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p627te.Channel;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: SGMainFragment.kt */
/* renamed from: tencent.kl.h */
/* loaded from: classes.dex */
public final class C2963h extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f12909n0 = 0;

    /* renamed from: i0 */
    public final String f12911i0;

    /* renamed from: k0 */
    public FragmentStateAdapter f12913k0;

    /* renamed from: l0 */
    public int f12914l0;

    /* renamed from: h0 */
    public Map<Integer, View> f12910h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<Channel> f12912j0 = new ArrayList();

    /* renamed from: m0 */
    public String f12915m0 = "";

    public C2963h() {
        String simpleName = C2963h.class.getSimpleName();
        C5964j.m2154d(simpleName, "SGMainFragment::class.java.simpleName");
        this.f12911i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xfb_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Single kVar;
        m7344e1(R.id.xfb_tool_bar).setBackgroundResource(R.color.wowo_toolbar);
        ((ImageView) m7344e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.kl.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2963h hVar = C2963h.this;
                int i = C2963h.f12909n0;
                C5964j.m2153e(hVar, "this$0");
                hVar.m950K0().finish();
            }
        });
        ((TextView) m7344e1(R.id.nav_title)).setText(this.f12915m0);
        ((TextView) m7344e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m7344e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ImageView imageView = (ImageView) m7344e1(R.id.nav_search);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.kl.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2963h hVar = C2963h.this;
                int i = C2963h.f12909n0;
                C5964j.m2153e(hVar, "this$0");
                SGSearchActivity.C0511a aVar = SGSearchActivity.f2954p;
                ActivityC6903p K0 = hVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                hVar.m926W0(SGSearchActivity.C0511a.m11466a(aVar, K0, 0, 2));
            }
        });
        CompositeDisposable aVar = this.f9200e0;
        SGHandler iVar = SGHandler.f13909a;
        int ordinal = SGHandler.f13910b.ordinal();
        if (ordinal == 28) {
            kVar = AbstractApplicationC3661k.m6427g().mo8098g().m3712c(C3274e.f13905a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchAllXRK…          }\n            }");
        } else if (ordinal == 30) {
            kVar = AbstractApplicationC3661k.m6427g().mo8099f().m3712c(C3272c.f13903a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchAllQKS…          }\n            }");
        } else if (ordinal != 33) {
            kVar = AbstractApplicationC3661k.m6427g().mo8100e().m3712c(C3276g.f13907a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchAllSGS…          }\n            }");
        } else {
            kVar = AbstractApplicationC3661k.m6427g().mo8104a().m3712c(C3273d.f13904a);
            C5964j.m2154d(kVar, "fetchSGDao().fetchAllYTB…      }\n                }");
        }
        aVar.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kl.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C2963h hVar = C2963h.this;
                List list = (List) obj;
                int i = C2963h.f12909n0;
                C5964j.m2153e(hVar, "this$0");
                if (list.isEmpty()) {
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    hVar.m950K0().finish();
                    return;
                }
                hVar.f12912j0.clear();
                List<Channel> list2 = hVar.f12912j0;
                C5964j.m2154d(list, "it");
                list2.addAll(list);
                hVar.f12913k0 = new SGMainFragment(hVar);
                ViewPager2 viewPager2 = (ViewPager2) hVar.m7344e1(R.id.view_pager);
                FragmentStateAdapter fragmentStateAdapter = hVar.f12913k0;
                if (fragmentStateAdapter != null) {
                    viewPager2.setAdapter(fragmentStateAdapter);
                    FragmentStateAdapter fragmentStateAdapter2 = hVar.f12913k0;
                    if (fragmentStateAdapter2 != null) {
                        viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                        CommonNavigator commonNavigator = new CommonNavigator(hVar.m946M0());
                        commonNavigator.setAdapter(new C2962g(hVar));
                        ((MagicIndicator) hVar.m7344e1(R.id.title_indicator)).setNavigator(commonNavigator);
                        MagicIndicator magicIndicator = (MagicIndicator) hVar.m7344e1(R.id.title_indicator);
                        C5964j.m2154d(magicIndicator, "title_indicator");
                        ViewPager2 viewPager22 = (ViewPager2) hVar.m7344e1(R.id.view_pager);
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
        }, new AbstractC5960c() { // from class: tencent.kl.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C2963h hVar = C2963h.this;
                int i = C2963h.f12909n0;
                C5964j.m2153e(hVar, "this$0");
                Log.e(hVar.f12911i0, "fetch channel failed", (Throwable) obj);
                AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                hVar.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12910h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f12914l0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f12915m0 = string;
        }
    }

    /* renamed from: e1 */
    public View m7344e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12910h0;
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
        this.f12910h0.clear();
    }
}
