package com.hex.wanshiwu.v2.nidongde.fiftygrey.style;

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
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStyles;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStylesType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder;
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
import p013c.p059c.p060a.p072g.p077c.p209h.p213d.C1842c;
import us.ljj.vip01.C5413R;

/* compiled from: FGStylesFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStylesFragment */
/* loaded from: classes2.dex */
public final class FGStylesFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29849ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f29850fa;

    /* renamed from: ga */
    public final int f29851ga = (int) SizeUtil.m14510a(16);

    /* renamed from: ha */
    public final int f29852ha = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ia */
    public final List<FGStyles> f29853ia = new ArrayList();

    /* compiled from: FGStylesFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStylesFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FGStylesFragment m13592a() {
            return new FGStylesFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_fg_styles;
    }

    /* renamed from: Na */
    public final void m13609Na() {
        FGApi a = FGApi.f29707a.m13733a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m13734b(FGRequestBuilder.f29854a.m13564h(), FGRequestBuilder.f29854a.m13577a()).m5665a(C1842c.f7896a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.h.d.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGStylesFragment.m13597a(FGStylesFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.h.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGStylesFragment.m13598a(FGStylesFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m13608Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Pa */
    public final void m13607Pa() {
        this.f29850fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStylesFragment$initAdapter$1
            {
                super(FGStylesFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = FGStylesFragment.this.f29853ia;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                FGStyleContentFragment.Companion companion = FGStyleContentFragment.f29844fa;
                list = FGStylesFragment.this.f29853ia;
                return companion.m13611a(((FGStyles) list.get(i)).getChild());
            }
        };
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container));
        FragmentStateAdapter fragmentStateAdapter = this.f29850fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m13606Qa() {
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.fg_action_bar_bg);
        View R = m38794R();
        View view = null;
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8541a(classicsHeader);
        View R2 = m38794R();
        ((SmartRefreshLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshLayout))).setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
        View R3 = m38794R();
        ((SmartRefreshLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.refreshLayout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.h.d.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                FGStylesFragment.m13599a(FGStylesFragment.this, refreshLayout);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.refreshLayout);
        }
        ((SmartRefreshLayout) view).m8551a();
    }

    /* renamed from: Ra */
    public final void m13605Ra() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container));
        viewPager2.setOffscreenPageLimit(this.f29853ia.size());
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
        m13606Qa();
        m13609Na();
    }

    /* renamed from: a */
    public static final void m13599a(FGStylesFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13609Na();
    }

    /* renamed from: a */
    public static final List m13603a(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) ((FGDecryptResponse) it.deserialization(new FGStylesType())).getData();
    }

    /* renamed from: a */
    public static final void m13597a(FGStylesFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13608Oa();
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8524d(false);
        Intrinsics.m3926b(it, "it");
        this$0.m13596a(it);
    }

    /* renamed from: a */
    public static final void m13598a(FGStylesFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ToastUtils.m8718a((CharSequence) "获取分类失败");
        this$0.m13608Oa();
    }

    /* renamed from: a */
    public final void m13596a(List<FGStyles> list) {
        this.f29853ia.clear();
        this.f29853ia.addAll(list);
        FGStyles fGStyleCollection = list.get(0);
        View R = m38794R();
        View labels = R == null ? null : R.findViewById(C5413R.C5417id.labels);
        Intrinsics.m3926b(labels, "labels");
        int a = m13604a((RadioGroup) labels, fGStyleCollection.getName(), fGStyleCollection, new FGStylesFragment$initLabels$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.labels))).check(a);
        for (FGStyles fGStyleCollection2 : list.subList(1, list.size())) {
            View R3 = m38794R();
            View labels2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.labels);
            Intrinsics.m3926b(labels2, "labels");
            m13604a((RadioGroup) labels2, fGStyleCollection2.getName(), fGStyleCollection2, new FGStylesFragment$initLabels$3$1(this));
        }
        m13605Ra();
        m13607Pa();
    }

    /* renamed from: a */
    public final void m13602a(FGStyles fGStyleCollection) {
        View R = m38794R();
        ((ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.novel_container))).m36162a(this.f29853ia.indexOf(fGStyleCollection), false);
    }

    /* renamed from: a */
    public final int m13604a(RadioGroup radioGroup, String str, final FGStyles fGStyleCollection, final Function1<? super FGStyles, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.fg_style_bg_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(16.0f);
        radioButton.setTextColor(m38807G().getColorStateList(R.color.fg_style_menu_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams((int) SizeUtil.m14510a(100), (int) SizeUtil.m14510a(50)));
        int i = this.f29851ga;
        int i2 = this.f29852ha;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.h.d.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FGStylesFragment.m13595a(Function1.this, fGStyleCollection, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m13595a(Function1 onRBClick, FGStyles label, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(label, "$label");
        onRBClick.mo238a(label);
    }
}
