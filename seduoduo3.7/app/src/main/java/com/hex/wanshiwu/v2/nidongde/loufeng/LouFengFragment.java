package com.hex.wanshiwu.v2.nidongde.loufeng;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengService;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.Loufeng;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.Data;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.LouFengDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.Pic;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: LouFengFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengFragment */
/* loaded from: classes2.dex */
public final class LouFengFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f30416da = new Companion(null);

    /* renamed from: ea */
    public String f30417ea;

    /* renamed from: fa */
    public String f30418fa;

    /* renamed from: ga */
    public RetrofitManager f30419ga;
    @NotNull

    /* renamed from: ha */
    public final String f30420ha;
    @NotNull

    /* renamed from: ia */
    public final LouFengListAdapter f30421ia = new LouFengListAdapter();
    @NotNull

    /* renamed from: ja */
    public final RefreshCallback<LouFengDetailResponse> f30422ja = new RefreshCallback<LouFengDetailResponse>() { // from class: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengFragment$callback$1
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        /* renamed from: a */
        public void mo10687a(int i, @NotNull LouFengDetailResponse response) {
            String str;
            Intrinsics.m3923c(response, "response");
            if (LouFengFragment.this.m38790V() && !LouFengFragment.this.m38789W()) {
                str = LouFengFragment.this.f30420ha;
                Log.d(str, response.getData().getVerif_live());
                LouFengFragment.this.m12649a(response);
            }
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, @Nullable String str) {
            if (LouFengFragment.this.m38790V() && !LouFengFragment.this.m38789W()) {
                View R = LouFengFragment.this.m38794R();
                ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
                ToastUtil.m8893a("信息获取失败");
            }
        }
    };

    /* compiled from: LouFengFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengFragment$Companion */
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
        public final LouFengFragment m12643a(@NotNull String title, @NotNull String id) {
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            LouFengFragment louFengFragment = new LouFengFragment();
            Bundle bundle = new Bundle();
            bundle.putString(NiDongDeListActivity.TITLE, title);
            bundle.putString(VUserManagerService.ATTR_ID, id);
            louFengFragment.m38703m(bundle);
            return louFengFragment;
        }
    }

    public LouFengFragment() {
        String simpleName = LouFengFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "LouFengFragment::class.java.simpleName");
        this.f30420ha = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_loufeng;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(true);
        View R2 = m38794R();
        ((SwipeRefreshLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.swipe_refresh_layout))).setColorSchemeColors(Color.rgb(47, (int) TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 189));
        View R3 = m38794R();
        ((FrameLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.tool_bar_container))).setBackgroundColor(m38807G().getColor(R.color.colorPrimary));
        View R4 = m38794R();
        TextView textView = (TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title));
        String str = this.f30417ea;
        if (str != null) {
            textView.setText(str);
            View R5 = m38794R();
            ((ImageView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.o.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LouFengFragment.m12647a(LouFengFragment.this, view2);
                }
            });
            this.f30421ia.m31975b(true);
            View R6 = m38794R();
            ((RecyclerView) (R6 == null ? null : R6.findViewById(C5413R.C5417id.recycle))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
            View R7 = m38794R();
            if (R7 != null) {
                view = R7.findViewById(C5413R.C5417id.recycle);
            }
            ((RecyclerView) view).setAdapter(this.f30421ia);
            m12651La();
            return;
        }
        Intrinsics.m3918f(NiDongDeListActivity.TITLE);
        throw null;
    }

    /* renamed from: La */
    public final void m12651La() {
        String str = this.f30418fa;
        if (str != null) {
            String a = Loufeng.m13792a(str);
            String str2 = AppConst.LouFengConfig.f28831a + "/apiv286.php?" + System.currentTimeMillis();
            RetrofitManager retrofitManager = this.f30419ga;
            if (retrofitManager != null) {
                retrofitManager.m31543a(LouFengService.class.getName(), this.f30422ja, "details", str2, a);
            } else {
                Intrinsics.m3918f("mRetrofitManager");
                throw null;
            }
        } else {
            Intrinsics.m3918f(VUserManagerService.ATTR_ID);
            throw null;
        }
    }

    /* renamed from: Ma */
    public final void m12650Ma() {
        String string = m38812Da().getString(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LOU_FENG_TITLE)!!");
        this.f30417ea = string;
        String string2 = m38812Da().getString(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(LOU_FENG_ID)!!");
        this.f30418fa = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        RetrofitManager a = RetrofitManager.m31547a(m38810Ea());
        Intrinsics.m3926b(a, "with(requireContext())");
        this.f30419ga = a;
        m12650Ma();
    }

    /* renamed from: a */
    public static final void m12647a(LouFengFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public final void m12649a(LouFengDetailResponse louFengDetailResponse) {
        View R = m38794R();
        View view = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.swipe_refresh_layout);
        }
        ((SwipeRefreshLayout) view).setEnabled(false);
        Data data = louFengDetailResponse.getData();
        for (Pic pic : data.getPic()) {
            BaseQuickAdapter.m31995a(this.f30421ia, m12645c(pic.getPic()), 0, 0, 6, null);
        }
        this.f30421ia.m31976b(CollectionsKt__CollectionsKt.m4207b(data.getArea_name() + " | " + data.getCity_name() + " | " + data.getAge(), Intrinsics.m3930a("更新时间: ", (Object) data.getDate()), Intrinsics.m3930a("验证次数: ", (Object) data.getServer_num()), Intrinsics.m3930a("价格: ", (Object) data.getPrice()), Intrinsics.m3930a("qq: ", (Object) data.getQq()), Intrinsics.m3930a("微信: ", (Object) data.getWechat()), data.getVerif_live()));
    }

    /* renamed from: c */
    public final View m12645c(String str) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.lou_feng_shows_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.recycle)), false);
        View findViewById = view.findViewById(R.id.lou_feng_show_img);
        if (findViewById != null) {
            GlideUtil.m14702a(this, (ImageView) findViewById, str);
            Intrinsics.m3926b(view, "view");
            return view;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }
}
