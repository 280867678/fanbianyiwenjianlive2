package tencent.p570rj;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p415mj.NingMengApi;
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

/* compiled from: NingMengStylesFragment.kt */
/* renamed from: tencent.rj.m */
/* loaded from: classes.dex */
public final class C5187m extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f19964m0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f19966i0;

    /* renamed from: h0 */
    public Map<Integer, View> f19965h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final int f19967j0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: k0 */
    public final int f19968k0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: l0 */
    public final List<NingMengStyle> f19969l0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.fg_action_bar_bg);
        ((SmartRefreshLayout) m3749e1(R.id.refreshLayout)).m11341A(classicsHeader);
        ((SmartRefreshLayout) m3749e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        ((SmartRefreshLayout) m3749e1(R.id.refreshLayout)).f3321l0 = new OnRefreshListener() { // from class: tencent.rj.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                C5187m mVar = C5187m.this;
                int i = C5187m.f19964m0;
                C5964j.m2153e(mVar, "this$0");
                C5964j.m2153e(fVar, "it");
                mVar.m3747g1();
            }
        };
        ((SmartRefreshLayout) m3749e1(R.id.refreshLayout)).m11331l();
        m3747g1();
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_styles;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19965h0.clear();
    }

    /* renamed from: e1 */
    public View m3749e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19965h0;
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
    public final int m3748f1(RadioGroup radioGroup, String str, final NingMengStyle ningMengStyle, final AbstractC5675l<? super NingMengStyle, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.fg_style_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(16.0f);
        radioButton.setTextColor(m939Q().getColorStateList(R.color.fg_style_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) OkHttpUtils.m3769z(100), (int) OkHttpUtils.m3769z(50)));
        int i = this.f19967j0;
        int i2 = this.f19968k0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.rj.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                NingMengStyle ningMengStyle2 = ningMengStyle;
                int i3 = C5187m.f19964m0;
                C5964j.m2153e(lVar2, "$onRBClick");
                C5964j.m2153e(ningMengStyle2, "$label");
                lVar2.mo49a(ningMengStyle2);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m3747g1() {
        Objects.requireNonNull(NingMengApi.f13895a);
        NingMengApi iVar = NingMengApi.C3268a.f13897b;
        if (iVar != null) {
            this.f9200e0.mo1729c(iVar.m7017b().m3712c(C5180c.f19954a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.rj.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5187m mVar = C5187m.this;
                    List list = (List) obj;
                    int i = C5187m.f19964m0;
                    C5964j.m2153e(mVar, "this$0");
                    ((SmartRefreshLayout) mVar.m3749e1(R.id.refreshLayout)).m11329q();
                    ((SmartRefreshLayout) mVar.m3749e1(R.id.refreshLayout)).f3268B = false;
                    C5964j.m2154d(list, "it");
                    mVar.f19969l0.clear();
                    mVar.f19969l0.addAll(list);
                    NingMengStyle ningMengStyle = (NingMengStyle) list.get(0);
                    RadioGroup radioGroup = (RadioGroup) mVar.m3749e1(R.id.labels);
                    C5964j.m2154d(radioGroup, "labels");
                    Iterator a0 = outline.m3638a0((RadioGroup) mVar.m3749e1(R.id.labels), mVar.m3748f1(radioGroup, ningMengStyle.getVltName(), ningMengStyle, new C5185k(mVar)), list, 1);
                    while (a0.hasNext()) {
                        NingMengStyle ningMengStyle2 = (NingMengStyle) a0.next();
                        RadioGroup radioGroup2 = (RadioGroup) mVar.m3749e1(R.id.labels);
                        C5964j.m2154d(radioGroup2, "labels");
                        mVar.m3748f1(radioGroup2, ningMengStyle2.getVltName(), ningMengStyle2, new C5186l(mVar));
                    }
                    ViewPager2 viewPager2 = (ViewPager2) mVar.m3749e1(R.id.novel_container);
                    viewPager2.setOffscreenPageLimit(mVar.f19969l0.size());
                    viewPager2.setUserInputEnabled(false);
                    mVar.f19966i0 = new NingMengStylesFragment(mVar);
                    ViewPager2 viewPager22 = (ViewPager2) mVar.m3749e1(R.id.novel_container);
                    FragmentStateAdapter fragmentStateAdapter = mVar.f19966i0;
                    if (fragmentStateAdapter != null) {
                        viewPager22.setAdapter(fragmentStateAdapter);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.rj.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5187m mVar = C5187m.this;
                    Throwable th = (Throwable) obj;
                    int i = C5187m.f19964m0;
                    C5964j.m2153e(mVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取分类失败");
                    ((SmartRefreshLayout) mVar.m3749e1(R.id.refreshLayout)).m11329q();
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
        this.f19965h0.clear();
    }
}
