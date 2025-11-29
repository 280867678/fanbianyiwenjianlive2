package com.hex.wanshiwu.v2.recharge;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.util.SystemUtil;
import com.google.gson.JsonObject;
import com.hex.entity.Banner;
import com.hex.entity.PayParam;
import com.hex.entity.PayParamList;
import com.hex.entity.PayParamStates;
import com.hex.entity.PayPlatform;
import com.hex.entity.UserLogin;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.recharge.model.PayChannel;
import com.hex.wanshiwu.v2.util.AccountUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.jude.rollviewpager.RollPagerView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: RechargeFragmentV2Fragment.kt */
/* renamed from: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment */
/* loaded from: classes2.dex */
public final class RechargeFragmentV2Fragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f32248da = new Companion(null);
    @NotNull

    /* renamed from: ea */
    public final String f32249ea;

    /* renamed from: fa */
    public ImageLoopViewPagerAdapter f32250fa;

    /* renamed from: ga */
    public ChargeItemAdapter f32251ga;
    @Nullable

    /* renamed from: ha */
    public PayParam f32252ha;
    @Nullable

    /* renamed from: ia */
    public PayParamList f32253ia;
    @Nullable

    /* renamed from: ja */
    public ChargeItemAdapter.OnChargeItemSelectListener f32254ja;
    @NotNull

    /* renamed from: ka */
    public final Map<Integer, Integer> f32255ka = new LinkedHashMap();
    @NotNull

    /* renamed from: la */
    public final Map<Integer, Integer> f32256la = new LinkedHashMap();
    @NotNull

    /* renamed from: ma */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f32257ma = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$listener$1
        @Override // com.jude.rollviewpager.OnItemClickListener
        /* renamed from: a */
        public void mo8697a(int i) {
        }

        @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter.OnAutoViewPagerItemClickListener
        /* renamed from: a */
        public void mo9086a(int i, @NotNull Object o) {
            Intrinsics.m3923c(o, "o");
            Banner banner = (Banner) o;
            String url = banner.href;
            Intrinsics.m3926b(url, "url");
            int length = url.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.m3936a(url.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (!Intrinsics.m3933a((Object) url.subSequence(i2, length + 1).toString(), (Object) "")) {
                if (banner.linktype == 2) {
                    SystemUtil.m31506a(RechargeFragmentV2Fragment.this.m38814Ca(), banner.href);
                } else {
                    RouterUtil.m14687a(RechargeFragmentV2Fragment.this.m38814Ca(), banner.href);
                }
            }
        }
    };

    /* compiled from: RechargeFragmentV2Fragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final RechargeFragmentV2Fragment m9083a() {
            return new RechargeFragmentV2Fragment();
        }
    }

    public RechargeFragmentV2Fragment() {
        String simpleName = RechargeFragmentV2Fragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "RechargeFragmentV2Fragment::class.java.simpleName");
        this.f32249ea = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.recharge_fragment_v2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9110Ta();
        m9111Sa();
        m9112Ra();
        m9117Ma();
    }

    /* renamed from: La */
    public final void m9118La() {
        List<Banner> adData = InMemoryRepo.m14647c().m14651a();
        if (adData.size() != 0) {
            Intrinsics.m3926b(adData, "adData");
            m9099a(adData);
        }
        BDHttpApi.m14816a((RetrofitResultObserver<List<Banner>>) new RetrofitResultObserver<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$fetchAD$1
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver, io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                super.mo119a(d);
                compositeDisposable = RechargeFragmentV2Fragment.this.f29027ca;
                compositeDisposable.mo5602b(d);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, @NotNull Result<List<? extends Banner>> result) {
                Intrinsics.m3923c(result, "result");
                if (i == 200) {
                    List<? extends Banner> list = result.f28655c;
                    if (list != null) {
                        List<? extends Banner> list2 = list;
                        if (!list2.isEmpty()) {
                            InMemoryRepo.m14647c().m14649a(list2);
                            RechargeFragmentV2Fragment.this.m9099a(list2);
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.hex.entity.Banner>");
                }
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9088a(@NotNull RetrofitResultObserver.RetrofitResultException e) {
                Intrinsics.m3923c(e, "e");
                super.mo9088a(e);
            }
        }, SpecificConfig.f28518k);
    }

    /* renamed from: Ma */
    public final void m9117Ma() {
        m9118La();
        m9116Na();
    }

    /* renamed from: Na */
    public final void m9116Na() {
        int i;
        String str;
        UserLogin userLogin;
        if (!AccountUtil.m8929a() || (userLogin = RouterUtil.f28741e) == null) {
            i = 0;
            str = "";
        } else {
            i = userLogin.userid;
            str = userLogin.token;
            Intrinsics.m3926b(str, "mUserLogin.token");
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.m15405a("uid", Integer.valueOf(i));
        jsonObject.m15404a("token", str);
        BDHttpApi.m14809c(new RetrofitResultObserver<PayParamList>() { // from class: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$fetchPayInfo$1
            /* renamed from: a */
            public void mo9087b(@NotNull PayParamList data) {
                Intrinsics.m3923c(data, "data");
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver, io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NotNull Disposable d) {
                CompositeDisposable compositeDisposable;
                Intrinsics.m3923c(d, "d");
                super.mo119a(d);
                compositeDisposable = RechargeFragmentV2Fragment.this.f29027ca;
                compositeDisposable.mo5602b(d);
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i2, @NotNull Result<PayParamList> result) {
                Intrinsics.m3923c(result, "result");
                super.mo9090a(i2, result);
                if (i2 == 200) {
                    PayParamList payParamList = result.f28655c;
                    if (payParamList != null) {
                        RechargeFragmentV2Fragment.this.f32253ia = payParamList;
                        RechargeFragmentV2Fragment.this.m9106Xa();
                        RechargeFragmentV2Fragment.this.m9108Va();
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.hex.entity.PayParamList");
                }
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9088a(@NotNull RetrofitResultObserver.RetrofitResultException e) {
                Intrinsics.m3923c(e, "e");
                super.mo9088a(e);
            }
        }, jsonObject, i, str);
    }

    /* renamed from: Oa */
    public final Collection<PayChannel> m9115Oa() {
        ArrayList arrayList = new ArrayList();
        PayParam payParam = this.f32252ha;
        Intrinsics.m3934a(payParam);
        int i = payParam.price;
        PayParamList payParamList = this.f32253ia;
        Intrinsics.m3934a(payParamList);
        for (Integer aliPayThirdPayChannel : payParamList.enabled3pay) {
            if (this.f32255ka.containsKey(aliPayThirdPayChannel)) {
                Integer num = this.f32255ka.get(aliPayThirdPayChannel);
                Intrinsics.m3934a(num);
                if (i >= num.intValue()) {
                    Intrinsics.m3926b(aliPayThirdPayChannel, "aliPayThirdPayChannel");
                    arrayList.add(new PayChannel(aliPayThirdPayChannel.intValue()));
                }
            } else {
                Intrinsics.m3926b(aliPayThirdPayChannel, "aliPayThirdPayChannel");
                arrayList.add(new PayChannel(aliPayThirdPayChannel.intValue()));
            }
        }
        return arrayList;
    }

    /* renamed from: Pa */
    public final ArrayList<PayChannel> m9114Pa() {
        ArrayList<PayChannel> arrayList = new ArrayList<>();
        PayParamList payParamList = this.f32253ia;
        if (payParamList != null) {
            List<PayParamStates> list = payParamList.states;
            Intrinsics.m3926b(list, "it.states");
            ArrayList<PayParamStates> arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PayParamStates payParamStates = (PayParamStates) next;
                if (!payParamStates.isenable || payParamStates.payway == 4) {
                    z = false;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            for (PayParamStates payParamStates2 : arrayList2) {
                int i = payParamStates2.payway;
                if (i == 1) {
                    arrayList.addAll(m9115Oa());
                } else if (i == 2) {
                    arrayList.addAll(m9113Qa());
                } else if (i == 3) {
                    arrayList.add(new PayChannel(3));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Qa */
    public final Collection<PayChannel> m9113Qa() {
        ArrayList arrayList = new ArrayList();
        PayParam payParam = this.f32252ha;
        Intrinsics.m3934a(payParam);
        int i = payParam.price;
        PayParamList payParamList = this.f32253ia;
        Intrinsics.m3934a(payParamList);
        for (PayPlatform payPlatform : payParamList.wxPayPlatforms) {
            if (this.f32256la.containsKey(Integer.valueOf(payPlatform.payid))) {
                Integer num = this.f32256la.get(Integer.valueOf(payPlatform.payid));
                Intrinsics.m3934a(num);
                if (i >= num.intValue()) {
                    arrayList.add(new PayChannel(WXPlatformRechargeUtil.m9080c(payPlatform.payid)));
                }
            } else {
                arrayList.add(new PayChannel(WXPlatformRechargeUtil.m9080c(payPlatform.payid)));
            }
        }
        return arrayList;
    }

    /* renamed from: Ra */
    public final void m9112Ra() {
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.current_selected_pay_item_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeFragmentV2Fragment.m9103a(RechargeFragmentV2Fragment.this, view);
            }
        });
    }

    /* renamed from: Sa */
    public final void m9111Sa() {
        this.f32251ga = new ChargeItemAdapter(m38810Ea(), new ChargeItemAdapter.OnChargeItemSelectListener() { // from class: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$initRechargeItemsUI$1
            @Override // com.hex.wanshiwu.p345v2.recharge.ChargeItemAdapter.OnChargeItemSelectListener
            public void onSelect(@NotNull PayParam selectedItem) {
                ChargeItemAdapter.OnChargeItemSelectListener onChargeItemSelectListener;
                PayParam payParam;
                Intrinsics.m3923c(selectedItem, "selectedItem");
                RechargeFragmentV2Fragment.this.f32252ha = selectedItem;
                onChargeItemSelectListener = RechargeFragmentV2Fragment.this.f32254ja;
                if (onChargeItemSelectListener != null) {
                    payParam = RechargeFragmentV2Fragment.this.f32252ha;
                    onChargeItemSelectListener.onSelect(payParam);
                }
                RechargeFragmentV2Fragment.this.m9109Ua();
            }
        });
        View R = m38794R();
        View view = null;
        RecyclerView recyclerView = (RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recharge_items));
        ChargeItemAdapter chargeItemAdapter = this.f32251ga;
        if (chargeItemAdapter != null) {
            recyclerView.setAdapter(chargeItemAdapter);
            View R2 = m38794R();
            ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recharge_items))).setLayoutManager(new StaggeredGridLayoutManager(3, 1));
            View R3 = m38794R();
            if (R3 != null) {
                view = R3.findViewById(C5413R.C5417id.recharge_items);
            }
            ((RecyclerView) view).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), false, 0, 0, 14, null));
            return;
        }
        Intrinsics.m3918f("chargeItemAdapter");
        throw null;
    }

    /* renamed from: Ta */
    public final void m9110Ta() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText("开通 vip ");
        View R2 = m38794R();
        (R2 == null ? null : R2.findViewById(C5413R.C5417id.navigation_bar)).setBackgroundColor(ContextCompat.m40149a(m38810Ea(), (int) R.color.dui_huan_top_bg));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.d.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeFragmentV2Fragment.m9097b(RechargeFragmentV2Fragment.this, view2);
            }
        });
    }

    /* renamed from: Ua */
    public final void m9109Ua() {
        String str;
        PayParam payParam = this.f32252ha;
        if (payParam == null) {
            str = m38759b(R.string.default_confirm_pay_item_content);
        } else {
            Intrinsics.m3934a(payParam);
            str = Intrinsics.m3930a("充值 ¥ ", (Object) Integer.valueOf(payParam.price));
        }
        Intrinsics.m3926b(str, "if (currentSelectedPayParam == null) getString(R.string.default_confirm_pay_item_content) else \"充值 ¥ ${currentSelectedPayParam!!.price}\"");
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.current_selected_pay_item_btn))).setText(str);
    }

    /* renamed from: Va */
    public final void m9108Va() {
        PayParamList payParamList = this.f32253ia;
        if (payParamList != null) {
            ChargeItemAdapter chargeItemAdapter = this.f32251ga;
            if (chargeItemAdapter != null) {
                chargeItemAdapter.m14973b(payParamList.items);
            } else {
                Intrinsics.m3918f("chargeItemAdapter");
                throw null;
            }
        }
    }

    /* renamed from: Wa */
    public final void m9107Wa() {
        FragmentManager A = m38819A();
        ChoosePayChannelFragment a = ChoosePayChannelFragment.f32220sa.m9142a(m9114Pa());
        a.m38827a(A, a.m38798N());
    }

    /* renamed from: Xa */
    public final void m9106Xa() {
        this.f32255ka.clear();
        PayParamList payParamList = this.f32253ia;
        if (payParamList != null) {
            List<PayPlatform> list = payParamList.platformMinPrices;
            Intrinsics.m3926b(list, "it.platformMinPrices");
            for (PayPlatform payPlatform : list) {
                this.f32255ka.put(Integer.valueOf(payPlatform.payid), Integer.valueOf(payPlatform.minPrice));
            }
            List<PayPlatform> list2 = payParamList.wxPayPlatforms;
            Intrinsics.m3926b(list2, "it.wxPayPlatforms");
            for (PayPlatform payPlatform2 : list2) {
                this.f32256la.put(Integer.valueOf(payPlatform2.payid), Integer.valueOf(payPlatform2.minPrice));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ma */
    public void mo9091ma() {
        this.f32254ja = null;
        super.mo9091ma();
    }

    /* renamed from: b */
    public static final void m9097b(RechargeFragmentV2Fragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(@NotNull Context context) {
        Intrinsics.m3923c(context, "context");
        super.mo9105a(context);
        if (context instanceof ChargeItemAdapter.OnChargeItemSelectListener) {
            this.f32254ja = (ChargeItemAdapter.OnChargeItemSelectListener) context;
        }
    }

    /* renamed from: a */
    public static final void m9103a(RechargeFragmentV2Fragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        if (this$0.f32252ha == null) {
            ToastUtils.m8718a((CharSequence) "请选择 vip 类型");
        } else {
            this$0.m9107Wa();
        }
    }

    /* renamed from: a */
    public final void m9099a(final List<? extends Banner> list) {
        final FragmentActivity Ca = m38814Ca();
        final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f32257ma;
        this.f32250fa = new ImageLoopViewPagerAdapter(list, Ca, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.recharge.RechargeFragmentV2Fragment$refreshADUI$1

            /* renamed from: g */
            public final /* synthetic */ List<Banner> f32258g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(Ca, list, onAutoViewPagerItemClickListener);
                this.f32258g = list;
            }

            @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
            /* renamed from: a */
            public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                Intrinsics.m3923c(view, "view");
                Intrinsics.m3923c(o, "o");
                String str = o.icon;
                Intrinsics.m3926b(str, "o.icon");
                if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                    GlideUtil.m14702a(RechargeFragmentV2Fragment.this, view, o.icon);
                } else {
                    GlideUtil.m14702a(RechargeFragmentV2Fragment.this, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                }
            }
        };
        ImageLoopViewPagerAdapter imageLoopViewPagerAdapter = this.f32250fa;
        View view = null;
        if (imageLoopViewPagerAdapter != null) {
            View R = m38794R();
            if (R != null) {
                view = R.findViewById(C5413R.C5417id.recharge_ad);
            }
            imageLoopViewPagerAdapter.m14968a((RollPagerView) view);
            return;
        }
        Intrinsics.m3918f("adAdapter");
        throw null;
    }
}
