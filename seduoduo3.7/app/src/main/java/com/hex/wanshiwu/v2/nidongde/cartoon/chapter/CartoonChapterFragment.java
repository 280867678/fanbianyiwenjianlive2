package com.hex.wanshiwu.v2.nidongde.cartoon.chapter;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonCategoryRequest;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.Data;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.image.ImageListActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: CartoonChapterFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterFragment */
/* loaded from: classes2.dex */
public final class CartoonChapterFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29525da = new Companion(null);

    /* renamed from: ea */
    public String f29526ea;

    /* renamed from: fa */
    public String f29527fa;

    /* renamed from: ga */
    public RetrofitManager f29528ga;
    @NotNull

    /* renamed from: ha */
    public final String f29529ha;
    @NotNull

    /* renamed from: ia */
    public final CartoonCategoryListAdapter f29530ia = new CartoonCategoryListAdapter(new ImageLoaderHelper() { // from class: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterFragment$adapter$1
        @Override // com.hex.wanshiwu.p345v2.util.ImageLoaderHelper
        /* renamed from: a */
        public void mo8925a(@NotNull ImageView imageView, @NotNull String url) {
            Intrinsics.m3923c(imageView, "imageView");
            Intrinsics.m3923c(url, "url");
            GlideUtil.m14702a(CartoonChapterFragment.this, imageView, url);
        }
    });
    @NotNull

    /* renamed from: ja */
    public final Gson f29531ja = new Gson();
    @NotNull

    /* renamed from: ka */
    public final RefreshCallback<MaoMiCartoonCategoryResponse> f29532ka = new RefreshCallback<MaoMiCartoonCategoryResponse>() { // from class: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterFragment$callback$1
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        /* renamed from: a */
        public void mo10687a(int i, @Nullable MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse) {
            if (CartoonChapterFragment.this.m38790V() && !CartoonChapterFragment.this.m38789W()) {
                if (maoMiCartoonCategoryResponse != null) {
                    CartoonChapterFragment.this.m13954a(maoMiCartoonCategoryResponse);
                } else {
                    mo10686a(i, "");
                }
            }
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, @Nullable String str) {
            if (CartoonChapterFragment.this.m38790V() && !CartoonChapterFragment.this.m38789W()) {
                View R = CartoonChapterFragment.this.m38794R();
                ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
                ToastUtil.m8893a("信息获取失败");
            }
        }
    };

    /* compiled from: CartoonChapterFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cartoon.chapter.CartoonChapterFragment$Companion */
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
        public final CartoonChapterFragment m13952a(@NotNull String id, @NotNull String title) {
            Intrinsics.m3923c(id, "id");
            Intrinsics.m3923c(title, "title");
            CartoonChapterFragment cartoonChapterFragment = new CartoonChapterFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VUserManagerService.ATTR_ID, id);
            bundle.putString(NiDongDeListActivity.TITLE, title);
            cartoonChapterFragment.m38703m(bundle);
            return cartoonChapterFragment;
        }
    }

    public CartoonChapterFragment() {
        String simpleName = CartoonChapterFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "CartoonChapterFragment::class.java.simpleName");
        this.f29529ha = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_cartoon_category;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setColorSchemeColors(Color.rgb(47, (int) TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 189));
        View R2 = m38794R();
        ((FrameLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.tool_bar_container))).setBackgroundColor(m38807G().getColor(R.color.colorPrimary));
        View R3 = m38794R();
        TextView textView = (TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title));
        String str = this.f29527fa;
        if (str != null) {
            textView.setText(str);
            View R4 = m38794R();
            ((ImageView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.d.a.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CartoonChapterFragment.m13957a(CartoonChapterFragment.this, view2);
                }
            });
            this.f29530ia.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.d.a.a
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                    CartoonChapterFragment.m13956a(CartoonChapterFragment.this, baseQuickAdapter, view2, i);
                }
            });
            this.f29530ia.m31975b(true);
            View R5 = m38794R();
            ((RecyclerView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.recycle))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
            View R6 = m38794R();
            ((RecyclerView) (R6 == null ? null : R6.findViewById(C5413R.C5417id.recycle))).setAdapter(this.f29530ia);
            View R7 = m38794R();
            if (R7 != null) {
                view = R7.findViewById(C5413R.C5417id.swipe_refresh_layout);
            }
            ((SwipeRefreshLayout) view).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: c.c.a.g.c.d.a.c
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                /* renamed from: a */
                public final void mo10727a() {
                    CartoonChapterFragment.m13958a(CartoonChapterFragment.this);
                }
            });
            m13960La();
            return;
        }
        Intrinsics.m3918f(NiDongDeListActivity.TITLE);
        throw null;
    }

    /* renamed from: La */
    public final void m13960La() {
        View R = m38794R();
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(true);
        String str = this.f29526ea;
        if (str != null) {
            MaoMiCartoonCategoryRequest maoMiCartoonCategoryRequest = new MaoMiCartoonCategoryRequest(1, 1, str);
            String str2 = AppConst.MaoMiConfig.m14667a() + "/api/comic/lists?params=" + ((Object) MaoMi.m13759b(this.f29531ja.m15437a(maoMiCartoonCategoryRequest)));
            RetrofitManager retrofitManager = this.f29528ga;
            if (retrofitManager != null) {
                retrofitManager.m31543a(MaoMiCartoonService.class.getName(), this.f29532ka, "categoryList", str2);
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
    public final void m13959Ma() {
        String string = m38812Da().getString(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(CARTOON_CHAPTER_ID)!!");
        this.f29526ea = string;
        String string2 = m38812Da().getString(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(CARTOON_CHAPTER_TITLE)!!");
        this.f29527fa = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        RetrofitManager a = RetrofitManager.m31547a(m38810Ea());
        Intrinsics.m3926b(a, "with(requireContext())");
        this.f29528ga = a;
        m13959Ma();
    }

    /* renamed from: a */
    public static final void m13957a(CartoonChapterFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m13956a(CartoonChapterFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        if (obj != null) {
            DataX dataX = (DataX) obj;
            ImageListActivity.Companion companion = ImageListActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(ImageListActivity.Companion.m13290a(companion, Ca, dataX.getName(), String.valueOf(dataX.getId()), null, 8, null));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.DataX");
    }

    /* renamed from: a */
    public static final void m13958a(CartoonChapterFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13960La();
    }

    /* renamed from: a */
    public final void m13954a(MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse) {
        View R = m38794R();
        List<DataX> list = null;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
        Data data = maoMiCartoonCategoryResponse.getData();
        if (data != null) {
            list = data.getData();
        }
        if (list != null) {
            this.f29530ia.m31976b(data.getData());
        }
    }
}
