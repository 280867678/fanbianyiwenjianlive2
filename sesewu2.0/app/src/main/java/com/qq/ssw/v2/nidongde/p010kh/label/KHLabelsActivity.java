package com.qq.ssw.v2.nidongde.p010kh.label;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabel;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p112ct.SwipeBackActivity;
import tencent.p195fg.KHUtil;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p672us.AbstractC5675l;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p814zf.C7218h;
import tencent.p814zf.C7219i;

/* compiled from: KHLabelsActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.label.KHLabelsActivity */
/* loaded from: classes.dex */
public final class KHLabelsActivity extends SwipeBackActivity {

    /* renamed from: w */
    public static final /* synthetic */ int f2775w = 0;

    /* renamed from: q */
    public FragmentStateAdapter f2778q;

    /* renamed from: o */
    public Map<Integer, View> f2776o = new LinkedHashMap();

    /* renamed from: p */
    public final CompositeDisposable f2777p = new CompositeDisposable();

    /* renamed from: r */
    public int f2779r = 1;

    /* renamed from: s */
    public String f2780s = "";

    /* renamed from: t */
    public final int f2781t = (int) OkHttpUtils.m3769z(16);

    /* renamed from: u */
    public final int f2782u = (int) OkHttpUtils.m3769z(4);

    /* renamed from: v */
    public final List<KHZQLabel> f2783v = new ArrayList();

    /* renamed from: A */
    public final int m11573A(RadioGroup radioGroup, String str, final KHZQLabel kHZQLabel, final AbstractC5675l<? super KHZQLabel, Unit> lVar) {
        RadioButton radioButton = new RadioButton(this);
        radioButton.setBackgroundResource(R.drawable.mm_novel_left_menu_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(getResources().getColorStateList(R.color.mm_novel_left_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) OkHttpUtils.m3769z(85), (int) OkHttpUtils.m3769z(50)));
        int i = this.f2781t;
        int i2 = this.f2782u;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.zf.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                KHZQLabel kHZQLabel2 = kHZQLabel;
                int i3 = KHLabelsActivity.f2775w;
                C5964j.m2153e(lVar2, "$onRBClick");
                C5964j.m2153e(kHZQLabel2, "$label");
                lVar2.mo49a(kHZQLabel2);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    @Override // tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("key_activity_param_1", 1);
        this.f2779r = intExtra;
        this.f2780s = intExtra != 1 ? intExtra != 2 ? "人物" : "频道" : "专区";
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        getWindow().setStatusBarColor(getColor(R.color.novel_tool_bar_color));
        setContentView(R.layout.activity_kh_labels);
        View z = m11572z(R.id.app_bar);
        C5964j.m2154d(z, "app_bar");
        TextView textView = (TextView) m11572z(R.id.nav_title);
        C5964j.m2154d(textView, "nav_title");
        ImageView imageView = (ImageView) m11572z(R.id.nav_back);
        C5964j.m2154d(imageView, "nav_back");
        z.setBackgroundColor(getResources().getColor(R.color.novel_tool_bar_color));
        textView.setTextColor(getResources().getColor(R.color.black));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
        textView.setText(this.f2780s);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.zf.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KHLabelsActivity kHLabelsActivity = KHLabelsActivity.this;
                int i = KHLabelsActivity.f2775w;
                C5964j.m2153e(kHLabelsActivity, "this$0");
                kHLabelsActivity.finish();
            }
        });
        Objects.requireNonNull(KHApi.f22597a);
        KHApi aVar = KHApi.C5871a.f22599b;
        if (aVar != null) {
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("flag", "0");
            treeMap.put("pageIndex", "1");
            treeMap.put("pageSize", "30");
            KHCommonRequest a = KHUtil.m8565a(treeMap);
            C5964j.m2155c(a);
            C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable aVar2 = this.f2777p;
            C5964j.m2154d(c, "headers");
            aVar2.mo1729c(aVar.m2210l(c, a).m3712c(C7218h.f27472a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zf.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KHLabelsActivity kHLabelsActivity = KHLabelsActivity.this;
                    List list = (List) obj;
                    int i = KHLabelsActivity.f2775w;
                    C5964j.m2153e(kHLabelsActivity, "this$0");
                    C5964j.m2154d(list, "it");
                    kHLabelsActivity.f2783v.clear();
                    kHLabelsActivity.f2783v.addAll(list);
                    KHZQLabel kHZQLabel = (KHZQLabel) list.get(0);
                    RadioGroup radioGroup = (RadioGroup) kHLabelsActivity.m11572z(R.id.labels);
                    C5964j.m2154d(radioGroup, "labels");
                    Iterator a0 = outline.m3638a0((RadioGroup) kHLabelsActivity.m11572z(R.id.labels), kHLabelsActivity.m11573A(radioGroup, kHZQLabel.getLabelClassifyName(), kHZQLabel, new C7221n(kHLabelsActivity)), list, 1);
                    while (a0.hasNext()) {
                        KHZQLabel kHZQLabel2 = (KHZQLabel) a0.next();
                        RadioGroup radioGroup2 = (RadioGroup) kHLabelsActivity.m11572z(R.id.labels);
                        C5964j.m2154d(radioGroup2, "labels");
                        kHLabelsActivity.m11573A(radioGroup2, kHZQLabel2.getLabelClassifyName(), kHZQLabel2, new C7222o(kHLabelsActivity));
                    }
                    ViewPager2 viewPager2 = (ViewPager2) kHLabelsActivity.m11572z(R.id.novel_container);
                    viewPager2.setOffscreenPageLimit(kHLabelsActivity.f2783v.size());
                    viewPager2.setUserInputEnabled(false);
                    kHLabelsActivity.f2778q = new KHLabelsActivity(kHLabelsActivity);
                    ViewPager2 viewPager22 = (ViewPager2) kHLabelsActivity.m11572z(R.id.novel_container);
                    FragmentStateAdapter fragmentStateAdapter = kHLabelsActivity.f2778q;
                    if (fragmentStateAdapter != null) {
                        viewPager22.setAdapter(fragmentStateAdapter);
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, C7219i.f27473a));
        }
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        this.f2777p.mo21f();
        super.onDestroy();
    }

    /* renamed from: z */
    public View m11572z(int i) {
        Map<Integer, View> map = this.f2776o;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
