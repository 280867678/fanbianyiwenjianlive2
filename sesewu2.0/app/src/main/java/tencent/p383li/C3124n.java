package tencent.p383li;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuCategory;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuNovelFragment.kt */
/* renamed from: tencent.li.n */
/* loaded from: classes.dex */
public final class C3124n extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f13428m0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f13430i0;

    /* renamed from: h0 */
    public Map<Integer, View> f13429h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final int f13431j0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: k0 */
    public final int f13432k0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: l0 */
    public final List<ManManLuCategory> f13433l0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        View e1 = m7147e1(R.id.app_bar);
        C5964j.m2154d(e1, "app_bar");
        TextView textView = (TextView) m7147e1(R.id.nav_title);
        C5964j.m2154d(textView, "nav_title");
        ImageView imageView = (ImageView) m7147e1(R.id.nav_back);
        C5964j.m2154d(imageView, "nav_back");
        e1.setBackgroundColor(m939Q().getColor(R.color.novel_tool_bar_color));
        textView.setTextColor(m939Q().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
        textView.setText("慢慢撸小说");
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.li.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C3124n nVar = C3124n.this;
                int i = C3124n.f13428m0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        ((SmartRefreshLayout) m7147e1(R.id.refreshLayout)).m11341A(materialHeader);
        ((SmartRefreshLayout) m7147e1(R.id.refreshLayout)).setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        if (aVar != null) {
            this.f9200e0.mo1729c(aVar.m8413e().m3712c(C3115d.f13420a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.li.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3124n nVar = C3124n.this;
                    List list = (List) obj;
                    int i = C3124n.f13428m0;
                    C5964j.m2153e(nVar, "this$0");
                    ((SmartRefreshLayout) nVar.m7147e1(R.id.refreshLayout)).m11329q();
                    ((SmartRefreshLayout) nVar.m7147e1(R.id.refreshLayout)).f3268B = false;
                    C5964j.m2154d(list, "it");
                    nVar.f13433l0.clear();
                    nVar.f13433l0.addAll(list);
                    ManManLuCategory manManLuCategory = (ManManLuCategory) list.get(0);
                    RadioGroup radioGroup = (RadioGroup) nVar.m7147e1(R.id.labels);
                    C5964j.m2154d(radioGroup, "labels");
                    Iterator a0 = outline.m3638a0((RadioGroup) nVar.m7147e1(R.id.labels), nVar.m7146f1(radioGroup, manManLuCategory.getName(), manManLuCategory, new C3122l(nVar)), list, 1);
                    while (a0.hasNext()) {
                        ManManLuCategory manManLuCategory2 = (ManManLuCategory) a0.next();
                        RadioGroup radioGroup2 = (RadioGroup) nVar.m7147e1(R.id.labels);
                        C5964j.m2154d(radioGroup2, "labels");
                        nVar.m7146f1(radioGroup2, manManLuCategory2.getName(), manManLuCategory2, new C3123m(nVar));
                    }
                    ViewPager2 viewPager2 = (ViewPager2) nVar.m7147e1(R.id.novel_container);
                    viewPager2.setOffscreenPageLimit(nVar.f13433l0.size());
                    viewPager2.setUserInputEnabled(false);
                    nVar.f13430i0 = new ManManLuNovelFragment(nVar);
                    ViewPager2 viewPager22 = (ViewPager2) nVar.m7147e1(R.id.novel_container);
                    FragmentStateAdapter fragmentStateAdapter = nVar.f13430i0;
                    if (fragmentStateAdapter != null) {
                        viewPager22.setAdapter(fragmentStateAdapter);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.li.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3124n nVar = C3124n.this;
                    Throwable th = (Throwable) obj;
                    int i = C3124n.f13428m0;
                    C5964j.m2153e(nVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取分类失败");
                    ((SmartRefreshLayout) nVar.m7147e1(R.id.refreshLayout)).m11329q();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_man_man_lu_novel;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13429h0.clear();
    }

    /* renamed from: e1 */
    public View m7147e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13429h0;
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
    public final int m7146f1(RadioGroup radioGroup, String str, final ManManLuCategory manManLuCategory, final AbstractC5675l<? super ManManLuCategory, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.mm_novel_left_menu_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(16.0f);
        radioButton.setTextColor(m939Q().getColorStateList(R.color.mm_novel_left_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) OkHttpUtils.m3769z(100), (int) OkHttpUtils.m3769z(50)));
        int i = this.f13431j0;
        int i2 = this.f13432k0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.li.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                ManManLuCategory manManLuCategory2 = manManLuCategory;
                int i3 = C3124n.f13428m0;
                C5964j.m2153e(lVar2, "$onRBClick");
                C5964j.m2153e(manManLuCategory2, "$category");
                lVar2.mo49a(manManLuCategory2);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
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
        this.f13429h0.clear();
    }
}
