package com.hex.wanshiwu.v2.nidongde.image;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.retrofit.RetrofitManager;
import com.fanchen.imovie.retrofit.callback.RefreshCallback;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonService;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonDetailRequest;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.Data;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.GlideUtil;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: ImageListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListFragment */
/* loaded from: classes2.dex */
public final class ImageListFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f29983da = new Companion(null);

    /* renamed from: ea */
    public String f29984ea;

    /* renamed from: fa */
    public String f29985fa;

    /* renamed from: ga */
    public String f29986ga;

    /* renamed from: ha */
    public RetrofitManager f29987ha;
    @NotNull

    /* renamed from: ia */
    public final ImageListAdapter f29988ia = new ImageListAdapter(new ImageLoaderHelper() { // from class: com.hex.wanshiwu.v2.nidongde.image.ImageListFragment$adapter$1
        @Override // com.hex.wanshiwu.p345v2.util.ImageLoaderHelper
        /* renamed from: a */
        public void mo8925a(@NotNull ImageView imageView, @NotNull String url) {
            Intrinsics.m3923c(imageView, "imageView");
            Intrinsics.m3923c(url, "url");
            GlideUtil.m14702a(ImageListFragment.this, imageView, url);
        }
    });
    @NotNull

    /* renamed from: ja */
    public final Gson f29989ja = new Gson();
    @NotNull

    /* renamed from: ka */
    public final List<String> f29990ka = new ArrayList();
    @NotNull

    /* renamed from: la */
    public final RefreshCallback<MaoMiCartoonDetailResponse> f29991la = new RefreshCallback<MaoMiCartoonDetailResponse>() { // from class: com.hex.wanshiwu.v2.nidongde.image.ImageListFragment$callback$1
        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10689a(int i) {
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: b */
        public void mo10685b(int i) {
        }

        /* renamed from: a */
        public void mo10687a(int i, @Nullable MaoMiCartoonDetailResponse maoMiCartoonDetailResponse) {
            List list;
            if (ImageListFragment.this.m38790V() && !ImageListFragment.this.m38789W()) {
                if (maoMiCartoonDetailResponse == null) {
                    mo10686a(i, "");
                } else if (maoMiCartoonDetailResponse.getData() == null) {
                    mo10686a(i, "");
                } else {
                    List<Data> data = maoMiCartoonDetailResponse.getData();
                    ImageListFragment imageListFragment = ImageListFragment.this;
                    for (Data data2 : data) {
                        list = imageListFragment.f29990ka;
                        list.add(data2.getImage());
                    }
                    ImageListFragment.this.m13286Na();
                }
            }
        }

        @Override // com.fanchen.imovie.retrofit.callback.RefreshCallback
        /* renamed from: a */
        public void mo10686a(int i, @Nullable String str) {
            if (ImageListFragment.this.m38790V() && !ImageListFragment.this.m38789W()) {
                View R = ImageListFragment.this.m38794R();
                ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
                ToastUtil.m8893a("信息获取失败");
            }
        }
    };

    /* compiled from: ImageListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.image.ImageListFragment$Companion */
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
        public final ImageListFragment m13280a(@NotNull String id, @NotNull String title, @NotNull String contents) {
            Intrinsics.m3923c(id, "id");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(contents, "contents");
            ImageListFragment imageListFragment = new ImageListFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VUserManagerService.ATTR_ID, id);
            bundle.putString(NiDongDeListActivity.TITLE, title);
            bundle.putString("image_contents", contents);
            imageListFragment.m38703m(bundle);
            return imageListFragment;
        }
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
        boolean z = true;
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setColorSchemeColors(Color.rgb(47, (int) TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 189));
        View R2 = m38794R();
        ((SwipeRefreshLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.swipe_refresh_layout))).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: c.c.a.g.c.k.b
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            /* renamed from: a */
            public final void mo10727a() {
                ImageListFragment.m13282c(ImageListFragment.this);
            }
        });
        View R3 = m38794R();
        ((FrameLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.tool_bar_container))).setBackgroundColor(m38807G().getColor(R.color.colorPrimary));
        View R4 = m38794R();
        TextView textView = (TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title));
        String str = this.f29985fa;
        if (str != null) {
            textView.setText(str);
            View R5 = m38794R();
            ((ImageView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.k.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageListFragment.m13284a(ImageListFragment.this, view);
                }
            });
            this.f29988ia.m31975b(true);
            View R6 = m38794R();
            ((RecyclerView) (R6 == null ? null : R6.findViewById(C5413R.C5417id.recycle))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
            View R7 = m38794R();
            ((RecyclerView) (R7 == null ? null : R7.findViewById(C5413R.C5417id.recycle))).setAdapter(this.f29988ia);
            String str2 = this.f29986ga;
            if (str2 != null) {
                if (str2.length() != 0) {
                    z = false;
                }
                if (z) {
                    m13288La();
                    return;
                }
                String str3 = this.f29986ga;
                if (str3 != null) {
                    for (String str4 : StringsKt__StringsKt.m3686a((CharSequence) str3, new String[]{","}, false, 0, 6, (Object) null)) {
                        this.f29990ka.add(str4);
                    }
                    m13286Na();
                    return;
                }
                Intrinsics.m3918f("contents");
                throw null;
            }
            Intrinsics.m3918f("contents");
            throw null;
        }
        Intrinsics.m3918f(NiDongDeListActivity.TITLE);
        throw null;
    }

    /* renamed from: La */
    public final void m13288La() {
        View R = m38794R();
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(true);
        String str = this.f29984ea;
        if (str != null) {
            MaoMiCartoonDetailRequest maoMiCartoonDetailRequest = new MaoMiCartoonDetailRequest(str);
            String str2 = AppConst.MaoMiConfig.m14667a() + "/api/comic/watch?params=" + ((Object) MaoMi.m13759b(this.f29989ja.m15437a(maoMiCartoonDetailRequest)));
            RetrofitManager retrofitManager = this.f29987ha;
            if (retrofitManager != null) {
                retrofitManager.m31543a(MaoMiCartoonService.class.getName(), this.f29991la, "cartoonDetail", str2);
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
    public final void m13287Ma() {
        String string = m38812Da().getString(VUserManagerService.ATTR_ID);
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(IMAGE_DETAIL_ID)!!");
        this.f29984ea = string;
        String string2 = m38812Da().getString(NiDongDeListActivity.TITLE);
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(IMAGE_DETAIL_TITLE)!!");
        this.f29985fa = string2;
        String string3 = m38812Da().getString("image_contents", "");
        Intrinsics.m3926b(string3, "requireArguments().getString(IMAGE_CONTENTS, \"\")");
        this.f29986ga = string3;
    }

    /* renamed from: Na */
    public final void m13286Na() {
        View R = m38794R();
        ((SwipeRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).setRefreshing(false);
        this.f29988ia.m31976b(this.f29990ka);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        RetrofitManager a = RetrofitManager.m31547a(m38810Ea());
        Intrinsics.m3926b(a, "with(requireContext())");
        this.f29987ha = a;
        m13287Ma();
    }

    /* renamed from: a */
    public static final void m13284a(ImageListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: c */
    public static final void m13282c(ImageListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13286Na();
    }
}
