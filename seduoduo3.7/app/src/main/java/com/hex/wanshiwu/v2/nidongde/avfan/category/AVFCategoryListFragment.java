package com.hex.wanshiwu.v2.nidongde.avfan.category;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.google.android.material.appbar.AppBarLayout;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.avfan.api.AVFApi;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFNavInfo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFNavInfoResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFTag;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFTagResponse;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFTagResponseType;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections._Collections;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p189b.p190a.C1691b;
import p013c.p059c.p060a.p072g.p077c.p189b.p190a.C1693d;
import p013c.p059c.p060a.p072g.p077c.p189b.p190a.C1702m;
import us.ljj.vip01.C5413R;

/* compiled from: AVFCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.category.AVFCategoryListFragment */
/* loaded from: classes2.dex */
public final class AVFCategoryListFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29321ea = new Companion(null);

    /* renamed from: fa */
    public AVFVideoAdapter f29322fa;

    /* renamed from: ga */
    public int f29323ga;

    /* renamed from: ha */
    public final int f29324ha = (int) SizeUtil.m14510a(16);

    /* renamed from: ia */
    public final int f29325ia = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ja */
    public String f29326ja = "";
    @NotNull

    /* renamed from: ka */
    public String f29327ka = "";
    @NotNull

    /* renamed from: la */
    public String f29328la = "1";
    @NotNull

    /* renamed from: ma */
    public final List<AVFNavInfo> f29329ma = new ArrayList();
    @NotNull

    /* renamed from: na */
    public final List<AVFTag> f29330na = new ArrayList();

    /* compiled from: AVFCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.category.AVFCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AVFCategoryListFragment m14202a() {
            return new AVFCategoryListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_three_selection_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((CoordinatorLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundResource(R.color.avf_bg);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        ((AppBarLayout) view).setBackgroundResource(R.color.avf_bg);
        m14236Ra();
        m14233Ua();
        m14232Va();
        m14239Oa();
    }

    /* renamed from: Na */
    public final void m14240Na() {
        this.f29323ga = 0;
        m14231Wa();
    }

    /* renamed from: Oa */
    public final void m14239Oa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m14249c().m5665a(C1693d.f7729a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.a.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14220a(AVFCategoryListFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.a.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14221a(AVFCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Pa */
    public final void m14238Pa() {
        if (this.f29329ma.isEmpty()) {
            m14234Ta();
            return;
        }
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m14261a(this.f29329ma.get(0).getClassifyId()).m5665a(C1691b.f7727a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.a.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14224a(AVFCategoryListFragment.this, (AVFTagResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14216b(AVFCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final void m14237Qa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Ra */
    public final void m14236Ra() {
        this.f29322fa = new AVFVideoAdapter(this, R.layout.avf_video_item, null, 4, null);
        AVFVideoAdapter aVFVideoAdapter = this.f29322fa;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31815c(true);
            AVFVideoAdapter aVFVideoAdapter2 = this.f29322fa;
            if (aVFVideoAdapter2 != null) {
                aVFVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.b.a.l
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AVFCategoryListFragment.m14227a(AVFCategoryListFragment.this);
                    }
                });
                AVFVideoAdapter aVFVideoAdapter3 = this.f29322fa;
                if (aVFVideoAdapter3 != null) {
                    aVFVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.b.a.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AVFCategoryListFragment.m14225a(AVFCategoryListFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Sa */
    public final void m14235Sa() {
        this.f29327ka = String.valueOf(this.f29329ma.get(0).getClassifyId());
        View R = m38794R();
        View third_categories = null;
        View first_categories = R == null ? null : R.findViewById(C5413R.C5417id.first_categories);
        Intrinsics.m3926b(first_categories, "first_categories");
        int a = m14229a((RadioGroup) first_categories, this.f29329ma.get(0).getClassifyTitle(), String.valueOf(this.f29329ma.get(0).getClassifyId()), new AVFCategoryListFragment$initCategory$1(this));
        View R2 = m38794R();
        ((RadioGroup) (R2 == null ? null : R2.findViewById(C5413R.C5417id.first_categories))).check(a);
        List<AVFNavInfo> list = this.f29329ma;
        for (AVFNavInfo aVFNavInfo : list.subList(1, list.size())) {
            View R3 = m38794R();
            View first_categories2 = R3 == null ? null : R3.findViewById(C5413R.C5417id.first_categories);
            Intrinsics.m3926b(first_categories2, "first_categories");
            m14229a((RadioGroup) first_categories2, aVFNavInfo.getClassifyTitle(), String.valueOf(aVFNavInfo.getClassifyId()), new AVFCategoryListFragment$initCategory$3$1(this));
        }
        this.f29326ja = "";
        View R4 = m38794R();
        View second_categories = R4 == null ? null : R4.findViewById(C5413R.C5417id.second_categories);
        Intrinsics.m3926b(second_categories, "second_categories");
        int a2 = m14229a((RadioGroup) second_categories, "全部", "", new AVFCategoryListFragment$initCategory$4(this));
        View R5 = m38794R();
        ((RadioGroup) (R5 == null ? null : R5.findViewById(C5413R.C5417id.second_categories))).check(a2);
        for (AVFTag aVFTag : this.f29330na) {
            View R6 = m38794R();
            View second_categories2 = R6 == null ? null : R6.findViewById(C5413R.C5417id.second_categories);
            Intrinsics.m3926b(second_categories2, "second_categories");
            m14229a((RadioGroup) second_categories2, aVFTag.getTagsTitle(), String.valueOf(aVFTag.getTagsId()), new AVFCategoryListFragment$initCategory$6$1(this));
        }
        this.f29328la = "1";
        View R7 = m38794R();
        View third_categories2 = R7 == null ? null : R7.findViewById(C5413R.C5417id.third_categories);
        Intrinsics.m3926b(third_categories2, "third_categories");
        int a3 = m14229a((RadioGroup) third_categories2, "最新", "1", new AVFCategoryListFragment$initCategory$7(this));
        View R8 = m38794R();
        ((RadioGroup) (R8 == null ? null : R8.findViewById(C5413R.C5417id.third_categories))).check(a3);
        View R9 = m38794R();
        View third_categories3 = R9 == null ? null : R9.findViewById(C5413R.C5417id.third_categories);
        Intrinsics.m3926b(third_categories3, "third_categories");
        m14229a((RadioGroup) third_categories3, "最热", "2", new AVFCategoryListFragment$initCategory$9(this));
        View R10 = m38794R();
        if (R10 != null) {
            third_categories = R10.findViewById(C5413R.C5417id.third_categories);
        }
        Intrinsics.m3926b(third_categories, "third_categories");
        m14229a((RadioGroup) third_categories, "好评", "3", new AVFCategoryListFragment$initCategory$10(this));
    }

    /* renamed from: Ta */
    public final void m14234Ta() {
        ToastUtils.m8718a((CharSequence) "分类获取失败,请稍后重试");
    }

    /* renamed from: Ua */
    public final void m14233Ua() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setBackgroundResource(R.color.avf_bg);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(6), (int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4)));
        View R4 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.rv_content));
        AVFVideoAdapter aVFVideoAdapter = this.f29322fa;
        if (aVFVideoAdapter != null) {
            recyclerView.setAdapter(aVFVideoAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m14232Va() {
        View R = m38794R();
        View view = null;
        ((ClassicsHeader) (R == null ? null : R.findViewById(C5413R.C5417id.refreshHeader))).m8580d(R.color.avf_bg);
        View R2 = m38794R();
        ((ClassicsHeader) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshHeader))).m8582b(R.color.white);
        View R3 = m38794R();
        ((SmartRefreshLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.swipe_refresh_layout))).setBackgroundResource(R.color.avf_bg);
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.swipe_refresh_layout);
        }
        ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.b.a.k
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                AVFCategoryListFragment.m14223a(AVFCategoryListFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Wa */
    public final void m14231Wa() {
        int i;
        AVFApi a = AVFApi.f29312a.m14248a();
        if (a != null) {
            final int i2 = this.f29323ga + 1;
            int parseInt = Integer.parseInt(this.f29327ka);
            if (i2 == 1) {
                i = 0;
            } else {
                AVFVideoAdapter aVFVideoAdapter = this.f29322fa;
                if (aVFVideoAdapter != null) {
                    i = ((AVFVideo) _Collections.m4183f((List<? extends Object>) aVFVideoAdapter.m31952j())).getVideoId();
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            }
            this.f29027ca.mo5602b(a.m14257a(new AVFFetchCategoryVideoRequest(parseInt, i, 0, Integer.parseInt(this.f29328la), this.f29326ja.length() == 0 ? new ArrayList() : CollectionsKt__CollectionsKt.m4210a((Object[]) new Integer[]{Integer.valueOf(Integer.parseInt(this.f29326ja))}), 4, null)).m5665a(C1702m.f7740a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.b.a.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14226a(AVFCategoryListFragment.this, i2, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.b.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AVFCategoryListFragment.m14213c(AVFCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final void m14211d(String str) {
        this.f29326ja = str;
        m14240Na();
    }

    /* renamed from: e */
    public final void m14210e(String str) {
        this.f29328la = str;
        m14240Na();
    }

    /* renamed from: a */
    public static final List m14228a(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.deserialization(new AVFNavInfoResponseType())) {
            if (((AVFNavInfo) obj).getType() == 2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final AVFTagResponse m14218b(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return (AVFTagResponse) it.deserialization(new AVFTagResponseType());
    }

    /* renamed from: c */
    public static final List m14215c(AVFEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((AVFCommonVideosResponse) it.deserialization(new AVFCommonVideosResponseType())).getData();
    }

    /* renamed from: b */
    public static final void m14216b(AVFCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14234Ta();
    }

    /* renamed from: c */
    public static final void m14213c(AVFCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14237Qa();
        AVFVideoAdapter aVFVideoAdapter = this$0.f29322fa;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31810h();
            AVFVideoAdapter aVFVideoAdapter2 = this$0.f29322fa;
            if (aVFVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aVFVideoAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14220a(AVFCategoryListFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.f29329ma.clear();
        List<AVFNavInfo> list = this$0.f29329ma;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        this$0.m14238Pa();
    }

    /* renamed from: a */
    public static final void m14221a(AVFCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14234Ta();
    }

    /* renamed from: c */
    public final void m14212c(String str) {
        this.f29327ka = str;
        m14240Na();
    }

    /* renamed from: a */
    public static final void m14224a(AVFCategoryListFragment this$0, AVFTagResponse aVFTagResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.f29330na.clear();
        this$0.f29330na.addAll(aVFTagResponse.getData());
        this$0.m14235Sa();
        this$0.m14240Na();
    }

    /* renamed from: a */
    public static final void m14227a(AVFCategoryListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14231Wa();
    }

    /* renamed from: a */
    public static final void m14225a(AVFCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
        if (aVFVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), Platform.AVF.f31562va, aVFVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m14223a(AVFCategoryListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m14240Na();
    }

    /* renamed from: a */
    public static final void m14226a(AVFCategoryListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14237Qa();
        AVFVideoAdapter aVFVideoAdapter = this$0.f29322fa;
        if (aVFVideoAdapter != null) {
            aVFVideoAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m14230a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public final void m14230a(int i, List<AVFVideo> list) {
        if (list.isEmpty()) {
            AVFVideoAdapter aVFVideoAdapter = this.f29322fa;
            if (aVFVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(aVFVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            if (i == 1) {
                AVFVideoAdapter aVFVideoAdapter2 = this.f29322fa;
                if (aVFVideoAdapter2 != null) {
                    aVFVideoAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                AVFVideoAdapter aVFVideoAdapter3 = this.f29322fa;
                if (aVFVideoAdapter3 != null) {
                    aVFVideoAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            }
            this.f29323ga = i;
        }
    }

    /* renamed from: a */
    public final int m14229a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.avf_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColor(R.color.avf_bottom_tab_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f29324ha;
        int i2 = this.f29325ia;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.b.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AVFCategoryListFragment.m14219a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m14219a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }
}
