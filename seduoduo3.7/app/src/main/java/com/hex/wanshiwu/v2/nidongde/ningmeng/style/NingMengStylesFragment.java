package com.hex.wanshiwu.v2.nidongde.ningmeng.style;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p284v.p288d.C2333e;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengStylesFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStylesFragment */
/* loaded from: classes2.dex */
public final class NingMengStylesFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31079ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31080fa;

    /* renamed from: ga */
    public final int f31081ga = (int) SizeUtil.m14510a(16);

    /* renamed from: ha */
    public final int f31082ha = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ia */
    public final List<NingMengStyle> f31083ia = new ArrayList();

    /* compiled from: NingMengStylesFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStylesFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengStylesFragment m11722a() {
            return new NingMengStylesFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_fg_styles;
    }

    /* renamed from: Na */
    public final void m11739Na() {
        NingMengApi a = NingMengApi.f31044a.m11818a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m11819b().m5665a(C2333e.f8441a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.v.d.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengStylesFragment.m11727a(NingMengStylesFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.v.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengStylesFragment.m11728a(NingMengStylesFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11738Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Pa */
    public final void m11737Pa() {
        this.f31080fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStylesFragment$initAdapter$1
            {
                super(NingMengStylesFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = NingMengStylesFragment.this.f31083ia;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                NingMengStyleContentFragment.Companion companion = NingMengStyleContentFragment.f31074fa;
                list = NingMengStylesFragment.this.f31083ia;
                return companion.m11741a(((NingMengStyle) list.get(i)).getVlList());
            }
        };
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container));
        FragmentStateAdapter fragmentStateAdapter = this.f31080fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m11736Qa() {
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.fg_action_bar_bg);
        View R = m38794R();
        View view = null;
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8541a(classicsHeader);
        View R2 = m38794R();
        ((SmartRefreshLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshLayout))).setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
        View R3 = m38794R();
        ((SmartRefreshLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.refreshLayout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.v.d.f
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                NingMengStylesFragment.m11729a(NingMengStylesFragment.this, refreshLayout);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.refreshLayout);
        }
        ((SmartRefreshLayout) view).m8551a();
    }

    /* renamed from: Ra */
    public final void m11735Ra() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container));
        viewPager2.setOffscreenPageLimit(this.f31083ia.size());
        viewPager2.setUserInputEnabled(false);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        this.f29027ca.mo124a();
        super.mo10742ja();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        m11736Qa();
        m11739Na();
    }

    /* renamed from: a */
    public static final void m11729a(NingMengStylesFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11739Na();
    }

    /* renamed from: a */
    public static final List m11733a(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m11727a(NingMengStylesFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11738Oa();
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
        Intrinsics.m3926b(it, "it");
        this$0.m11726a(it);
    }

    /* renamed from: a */
    public static final void m11728a(NingMengStylesFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ToastUtils.m8718a((CharSequence) "获取分类失败");
        this$0.m11738Oa();
    }

    /* renamed from: a */
    public final void m11726a(List<NingMengStyle> list) {
        this.f31083ia.clear();
        this.f31083ia.addAll(list);
        NingMengStyle ningMengStyle = list.get(0);
        View R = m38794R();
        View labels = R == null ? null : R.findViewById(C5413R.C5417id.labels);
        Intrinsics.m3926b(labels, "labels");
        int a = m11734a((RadioGroup) labels, ningMengStyle.getVltName(), ningMengStyle, new NingMengStylesFragment$initLabels$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.labels))).check(a);
        for (NingMengStyle ningMengStyle2 : list.subList(1, list.size())) {
            View R3 = m38794R();
            View labels2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.labels);
            Intrinsics.m3926b(labels2, "labels");
            m11734a((RadioGroup) labels2, ningMengStyle2.getVltName(), ningMengStyle2, new NingMengStylesFragment$initLabels$3$1(this));
        }
        m11735Ra();
        m11737Pa();
    }

    /* renamed from: a */
    public final void m11732a(NingMengStyle ningMengStyle) {
        View R = m38794R();
        ((ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container))).m36162a(this.f31083ia.indexOf(ningMengStyle), false);
    }

    /* renamed from: a */
    public final int m11734a(RadioGroup radioGroup, String str, final NingMengStyle ningMengStyle, final Function1<? super NingMengStyle, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.fg_style_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(16.0f);
        radioButton.setTextColor(m38807G().getColorStateList(R.color.fg_style_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) SizeUtil.m14510a(100), (int) SizeUtil.m14510a(50)));
        int i = this.f31081ga;
        int i2 = this.f31082ha;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.v.d.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NingMengStylesFragment.m11725a(Function1.this, ningMengStyle, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m11725a(Function1 onRBClick, NingMengStyle label, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(label, "$label");
        onRBClick.mo238a(label);
    }
}
