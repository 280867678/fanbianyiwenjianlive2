package com.hex.wanshiwu.v2.nidongde.smt.selection;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTLableCategory;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p082B.p087e.C1139f;
import us.ljj.vip01.C5413R;

/* compiled from: SMTSelectionVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.selection.SMTSelectionVideoFragment */
/* loaded from: classes2.dex */
public final class SMTSelectionVideoFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31340ea = new Companion(null);

    /* renamed from: fa */
    public SMTSelectionListAdapter f31341fa;

    /* renamed from: ga */
    public int f31342ga;

    /* renamed from: ha */
    public boolean f31343ha;

    /* renamed from: ia */
    public final int f31344ia = (int) SizeUtil.m14510a(16);

    /* renamed from: ja */
    public final int f31345ja = (int) SizeUtil.m14510a(4);
    @NotNull

    /* renamed from: ka */
    public String f31346ka = "";
    @NotNull

    /* renamed from: la */
    public String f31347la = "";
    @NotNull

    /* renamed from: ma */
    public String f31348ma = "";

    /* compiled from: SMTSelectionVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.selection.SMTSelectionVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTSelectionVideoFragment m11076a() {
            return new SMTSelectionVideoFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_smt_selection_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11103Oa();
        m11102Pa();
        m11101Qa();
        m11080n(true);
    }

    /* renamed from: Na */
    public final void m11104Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8531c();
    }

    /* renamed from: Oa */
    public final void m11103Oa() {
        this.f31341fa = new SMTSelectionListAdapter(this, R.layout.smt_index_video_item);
        SMTSelectionListAdapter sMTSelectionListAdapter = this.f31341fa;
        if (sMTSelectionListAdapter != null) {
            sMTSelectionListAdapter.m31943r().m31815c(true);
            SMTSelectionListAdapter sMTSelectionListAdapter2 = this.f31341fa;
            if (sMTSelectionListAdapter2 != null) {
                sMTSelectionListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.B.e.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        SMTSelectionVideoFragment.m11093a(SMTSelectionVideoFragment.this);
                    }
                });
                SMTSelectionListAdapter sMTSelectionListAdapter3 = this.f31341fa;
                if (sMTSelectionListAdapter3 != null) {
                    sMTSelectionListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.B.e.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            SMTSelectionVideoFragment.m11091a(SMTSelectionVideoFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Pa */
    public final void m11102Pa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.rv_content))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, 0, 0, 12, null));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.rv_content));
        SMTSelectionListAdapter sMTSelectionListAdapter = this.f31341fa;
        if (sMTSelectionListAdapter != null) {
            recyclerView.setAdapter(sMTSelectionListAdapter);
        } else {
            Intrinsics.m3918f("categoryAdapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m11101Qa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.B.e.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                SMTSelectionVideoFragment.m11090a(SMTSelectionVideoFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Ra */
    public final void m11100Ra() {
        SMTApi a = SMTApi.f31310a.m11173a();
        if (a != null) {
            final int i = this.f31342ga + 1;
            KSRequest a2 = SMTHandler.f31349a.m11071a(i, this.f31347la, this.f31346ka, this.f31348ma);
            this.f29027ca.mo5602b(a.m11174i(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C1139f.f7115a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.e.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTSelectionVideoFragment.m11092a(SMTSelectionVideoFragment.this, i, (SMTFilterAVResponse) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.e.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTSelectionVideoFragment.m11088a(SMTSelectionVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Sa */
    public final void m11099Sa() {
        this.f31342ga = 0;
        m11100Ra();
    }

    /* renamed from: d */
    public final void m11082d(String str) {
        this.f31346ka = str;
        m11099Sa();
    }

    /* renamed from: e */
    public final void m11081e(String str) {
        this.f31348ma = str;
        m11099Sa();
    }

    /* renamed from: n */
    public final void m11080n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m11099Sa();
    }

    /* renamed from: a */
    public static final void m11093a(SMTSelectionVideoFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11100Ra();
    }

    /* renamed from: b */
    public final void m11086b(SMTFilterAVResponse sMTFilterAVResponse) {
        if (!this.f31343ha) {
            m11094a(sMTFilterAVResponse);
            this.f31343ha = true;
        }
    }

    /* renamed from: c */
    public final void m11083c(String str) {
        this.f31347la = str;
        m11099Sa();
    }

    /* renamed from: a */
    public static final void m11091a(SMTSelectionVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
        if (sMTVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", Platform.SMT.f31562va, String.valueOf(sMTVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11090a(SMTSelectionVideoFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11099Sa();
    }

    /* renamed from: a */
    public static final SMTFilterAVResponse m11095a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return (SMTFilterAVResponse) it.getData();
    }

    /* renamed from: a */
    public static final void m11092a(SMTSelectionVideoFragment this$0, int i, SMTFilterAVResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11104Na();
        SMTSelectionListAdapter sMTSelectionListAdapter = this$0.f31341fa;
        if (sMTSelectionListAdapter != null) {
            sMTSelectionListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11098a(i, it);
            return;
        }
        Intrinsics.m3918f("categoryAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11088a(SMTSelectionVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11104Na();
        SMTSelectionListAdapter sMTSelectionListAdapter = this$0.f31341fa;
        if (sMTSelectionListAdapter != null) {
            sMTSelectionListAdapter.m31943r().m31810h();
            SMTSelectionListAdapter sMTSelectionListAdapter2 = this$0.f31341fa;
            if (sMTSelectionListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(sMTSelectionListAdapter2.m31943r(), false, 1, null);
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
    public final void m11098a(int i, SMTFilterAVResponse sMTFilterAVResponse) {
        m11086b(sMTFilterAVResponse);
        m11097a(i, sMTFilterAVResponse.getList());
    }

    /* renamed from: a */
    public final void m11094a(SMTFilterAVResponse sMTFilterAVResponse) {
        int i = 0;
        Iterator<T> it = sMTFilterAVResponse.getCategory().get(0).getItems().iterator();
        int i2 = 0;
        while (true) {
            View view = null;
            if (it.hasNext()) {
                Object next = it.next();
                i2++;
                if (i2 >= 0) {
                    SMTLableCategory sMTLabel = (SMTLableCategory) next;
                    View R = m38794R();
                    View rg_leixing = R == null ? null : R.findViewById(C5413R.C5417id.rg_leixing);
                    Intrinsics.m3926b(rg_leixing, "rg_leixing");
                    int a = m11096a((RadioGroup) rg_leixing, sMTLabel.getLabel(), sMTLabel.getValue(), new SMTSelectionVideoFragment$initCategory$1$1(this));
                    if (i2 == 0) {
                        View R2 = m38794R();
                        if (R2 != null) {
                            view = R2.findViewById(C5413R.C5417id.rg_leixing);
                        }
                        ((RadioGroup) view).check(a);
                    }
                } else {
                    CollectionsKt__CollectionsKt.m4206c();
                    throw null;
                }
            } else {
                List<SMTLableCategory> items = sMTFilterAVResponse.getCategory().get(1).getItems();
                ArrayList arrayList = new ArrayList();
                for (Object obj : items) {
                    if (!StringsKt__StringsKt.m3696a((CharSequence) ((SMTLableCategory) obj).getLabel(), (CharSequence) "91", false, 2, (Object) null)) {
                        arrayList.add(obj);
                    }
                }
                int i3 = 0;
                for (Object obj2 : arrayList) {
                    i3++;
                    if (i3 >= 0) {
                        SMTLableCategory sMTLabel2 = (SMTLableCategory) obj2;
                        View R3 = m38794R();
                        View rg_diqu = R3 == null ? null : R3.findViewById(C5413R.C5417id.rg_diqu);
                        Intrinsics.m3926b(rg_diqu, "rg_diqu");
                        int a2 = m11096a((RadioGroup) rg_diqu, sMTLabel2.getLabel(), sMTLabel2.getValue(), new SMTSelectionVideoFragment$initCategory$3$1(this));
                        if (i3 == 0) {
                            View R4 = m38794R();
                            ((RadioGroup) (R4 == null ? null : R4.findViewById(C5413R.C5417id.rg_diqu))).check(a2);
                        }
                    } else {
                        CollectionsKt__CollectionsKt.m4206c();
                        throw null;
                    }
                }
                for (Object obj3 : sMTFilterAVResponse.getCategory().get(2).getItems()) {
                    i++;
                    if (i >= 0) {
                        SMTLableCategory sMTLabel3 = (SMTLableCategory) obj3;
                        View R5 = m38794R();
                        View rg_nianfen = R5 == null ? null : R5.findViewById(C5413R.C5417id.rg_nianfen);
                        Intrinsics.m3926b(rg_nianfen, "rg_nianfen");
                        int a3 = m11096a((RadioGroup) rg_nianfen, sMTLabel3.getLabel(), sMTLabel3.getValue(), new SMTSelectionVideoFragment$initCategory$4$1(this));
                        if (i == 0) {
                            View R6 = m38794R();
                            ((RadioGroup) (R6 == null ? null : R6.findViewById(C5413R.C5417id.rg_nianfen))).check(a3);
                        }
                    } else {
                        CollectionsKt__CollectionsKt.m4206c();
                        throw null;
                    }
                }
                return;
            }
        }
    }

    /* renamed from: a */
    public final int m11096a(RadioGroup radioGroup, String str, final String str2, final Function1<? super String, Unit> function1) {
        RadioButton radioButton = new RadioButton(m38810Ea());
        radioButton.setBackgroundResource(R.drawable.smt_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m38807G().getColorStateList(R.color.smt_category_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f31344ia;
        int i2 = this.f31345ja;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.B.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SMTSelectionVideoFragment.m11087a(Function1.this, str2, view);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: a */
    public static final void m11087a(Function1 onRBClick, String actionId, View view) {
        Intrinsics.m3923c(onRBClick, "$onRBClick");
        Intrinsics.m3923c(actionId, "$actionId");
        onRBClick.mo238a(actionId);
    }

    /* renamed from: a */
    public final void m11097a(int i, List<SMTVideo> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SMTVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            SMTSelectionListAdapter sMTSelectionListAdapter = this.f31341fa;
            if (sMTSelectionListAdapter != null) {
                BaseLoadMoreModule.m31824a(sMTSelectionListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("categoryAdapter");
                throw null;
            }
        } else {
            if (i == 1) {
                SMTSelectionListAdapter sMTSelectionListAdapter2 = this.f31341fa;
                if (sMTSelectionListAdapter2 != null) {
                    sMTSelectionListAdapter2.m31976b(arrayList);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            } else {
                SMTSelectionListAdapter sMTSelectionListAdapter3 = this.f31341fa;
                if (sMTSelectionListAdapter3 != null) {
                    sMTSelectionListAdapter3.m31986a((Collection) arrayList);
                } else {
                    Intrinsics.m3918f("categoryAdapter");
                    throw null;
                }
            }
            this.f31342ga = i;
        }
    }
}
