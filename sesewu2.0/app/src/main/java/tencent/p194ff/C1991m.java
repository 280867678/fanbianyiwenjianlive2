package tencent.p194ff;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyles;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p035af.FGApi;
import tencent.p127dc.C1533i;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p225gf.FGRequestBuilder;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: FGStylesFragment.kt */
/* renamed from: tencent.ff.m */
/* loaded from: classes.dex */
public final class C1991m extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f9272m0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f9274i0;

    /* renamed from: h0 */
    public Map<Integer, View> f9273h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final int f9275j0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: k0 */
    public final int f9276k0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: l0 */
    public final List<FGStyles> f9277l0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.fg_action_bar_bg);
        ((SmartRefreshLayout) m8572e1(R.id.refreshLayout)).m11341A(classicsHeader);
        ((SmartRefreshLayout) m8572e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        ((SmartRefreshLayout) m8572e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.ff.c
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                C1991m mVar = C1991m.this;
                int i = C1991m.f9272m0;
                C5964j.m2153e(mVar, "this$0");
                C5964j.m2153e(fVar, "it");
                mVar.m8570g1();
            }
        };
        ((SmartRefreshLayout) m8572e1(R.id.refreshLayout)).m11331l();
        m8570g1();
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_styles;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f9273h0.clear();
    }

    /* renamed from: e1 */
    public View m8572e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9273h0;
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

    /* renamed from: f1 */
    public final int m8571f1(RadioGroup radioGroup, String str, final FGStyles fGStyleCollection, final AbstractC5675l<? super FGStyles, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.fg_style_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(16.0f);
        radioButton.setTextColor(m939Q().getColorStateList(R.color.fg_style_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) OkHttpUtils.m3769z(100), (int) OkHttpUtils.m3769z(50)));
        int i = this.f9275j0;
        int i2 = this.f9276k0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.ff.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                FGStyles fGStyleCollection2 = fGStyleCollection;
                int i3 = C1991m.f9272m0;
                C5964j.m2153e(lVar2, "$onRBClick");
                C5964j.m2153e(fGStyleCollection2, "$label");
                lVar2.mo49a(fGStyleCollection2);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m8570g1() {
        Objects.requireNonNull(FGApi.f5497a);
        FGApi eVar = FGApi.C0889a.f5499b;
        if (eVar != null) {
            this.f9200e0.mo1729c(eVar.m9883b(C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvSearch/getStyle"), FGRequestBuilder.m8432a()).m3712c(C1988g.f9267a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ff.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1991m mVar = C1991m.this;
                    List list = (List) obj;
                    int i = C1991m.f9272m0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.m8572e1(R.id.refreshLayout)).m11329q();
                    ((SmartRefreshLayout) mVar.m8572e1(R.id.refreshLayout)).f3268B = false;
                    C5964j.m2154d(list, "it");
                    mVar.f9277l0.clear();
                    mVar.f9277l0.addAll(list);
                    FGStyles fGStyleCollection = (FGStyles) list.get(0);
                    RadioGroup radioGroup = (RadioGroup) mVar.m8572e1(R.id.labels);
                    C5964j.m2154d(radioGroup, "labels");
                    Iterator a0 = outline.m3638a0((RadioGroup) mVar.m8572e1(R.id.labels), mVar.m8571f1(radioGroup, fGStyleCollection.getName(), fGStyleCollection, new C1989k(mVar)), list, 1);
                    while (a0.hasNext()) {
                        FGStyles fGStyleCollection2 = (FGStyles) a0.next();
                        RadioGroup radioGroup2 = (RadioGroup) mVar.m8572e1(R.id.labels);
                        C5964j.m2154d(radioGroup2, "labels");
                        mVar.m8571f1(radioGroup2, fGStyleCollection2.getName(), fGStyleCollection2, new C1990l(mVar));
                    }
                    ViewPager2 viewPager2 = (ViewPager2) mVar.m8572e1(R.id.novel_container);
                    viewPager2.setOffscreenPageLimit(mVar.f9277l0.size());
                    viewPager2.setUserInputEnabled(false);
                    mVar.f9274i0 = new FGStylesFragment(mVar);
                    ViewPager2 viewPager22 = (ViewPager2) mVar.m8572e1(R.id.novel_container);
                    FragmentStateAdapter fragmentStateAdapter = mVar.f9274i0;
                    if (fragmentStateAdapter != null) {
                        viewPager22.setAdapter(fragmentStateAdapter);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ff.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1991m mVar = C1991m.this;
                    Throwable th = (Throwable) obj;
                    int i = C1991m.f9272m0;
                    C5964j.m2153e(mVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取分类失败");
                    ((SmartRefreshLayout) mVar.m8572e1(R.id.refreshLayout)).m11329q();
                }
            }));
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: k0 */
    public void mo913k0() {
        this.f9200e0.mo21f();
        this.f25992D = true;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9273h0.clear();
    }
}
