package tencent.p354kk;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.qq.ssw.v2.nidongde.qiyou.search.QiYouSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p127dc.C1520c0;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p261hk.QiYouApi;
import tencent.p292ik.QiYouUserExpiredEvent;
import tencent.p362ks.Schedulers;
import tencent.p416mk.QiYouHandler;
import tencent.p562rb.OkHttpUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p768y0.ActivityC6903p;

/* compiled from: QiYouMainTabFragment.kt */
/* renamed from: tencent.kk.r */
/* loaded from: classes.dex */
public final class C2956r extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f12892k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f12893h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public FragmentStateAdapter f12894i0;

    /* renamed from: j0 */
    public ArrayList<QiYouNavInfo> f12895j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m7346e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m7346e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.kk.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2956r rVar = C2956r.this;
                int i = C2956r.f12892k0;
                C5964j.m2153e(rVar, "this$0");
                rVar.m950K0().finish();
            }
        });
        ((ImageView) m7346e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.kk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2956r rVar = C2956r.this;
                int i = C2956r.f12892k0;
                C5964j.m2153e(rVar, "this$0");
                ActivityC6903p K0 = rVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                rVar.m926W0(new Intent(K0, QiYouSearchActivity.class));
            }
        });
        ((ImageView) m7346e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ((ImageView) m7346e1(R.id.nav_search)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        this.f12894i0 = new QiYouMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m7346e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f12894i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f12894i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m7346e1(R.id.title_indicator)).setBackgroundResource(R.color.qiyou_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C2955q(this));
                ((MagicIndicator) m7346e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m7346e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m7346e1(R.id.view_pager);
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
        this.f12893h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            ArrayList<QiYouNavInfo> parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList(c…t.KEY_ACTIVITY_PARAM_1)!!");
            this.f12895j0 = parcelableArrayList;
        }
        ArrayList<QiYouNavInfo> arrayList = this.f12895j0;
        if (arrayList == null) {
            C5964j.m2147k("navInfoData");
            throw null;
        } else if (arrayList.isEmpty()) {
            AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m7346e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12893h0;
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
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: k0 */
    public void mo913k0() {
        C6308c.m1725b().m1715l(this);
        this.f25992D = true;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12893h0.clear();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onReceiveQiYouUserExpireEvent(QiYouUserExpiredEvent aVar) {
        C5964j.m2153e(aVar, "event");
        C1520c0.f7537d = OkHttpUtils.m3789f(UUID.randomUUID().toString().replace("-", "") + System.currentTimeMillis());
        Objects.requireNonNull(QiYouApi.f10354a);
        QiYouApi aVar2 = QiYouApi.C2318a.f10356b;
        if (aVar2 != null) {
            QiYouRequest a = QiYouHandler.f13900a.m7008a();
            this.f9200e0.mo1729c(aVar2.m8244c(a.getTimestamp(), a.getData(), a.getSign()).m3707h(Schedulers.f12965b).m3709f(C2941b.f12876a, C2942c.f12877a));
        }
    }
}
