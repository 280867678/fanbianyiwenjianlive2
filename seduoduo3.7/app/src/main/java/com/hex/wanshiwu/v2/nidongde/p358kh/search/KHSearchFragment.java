package com.hex.wanshiwu.v2.nidongde.p358kh.search;

import android.os.IBinder;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HQSearchTuiJianAdapter;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHHotWord;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHSearchedVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p227l.p236i.C1975a;
import p013c.p059c.p060a.p072g.p077c.p227l.p236i.C1976b;
import p013c.p059c.p060a.p072g.p077c.p227l.p236i.C1978d;
import p013c.p059c.p060a.p072g.p077c.p227l.p236i.C1983i;
import us.ljj.vip01.C5413R;

/* compiled from: KHSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.search.KHSearchFragment */
/* loaded from: classes2.dex */
public final class KHSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30139ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f30140fa;

    /* renamed from: ha */
    public KHVideosListAdapter f30142ha;

    /* renamed from: ia */
    public int f30143ia;

    /* renamed from: ka */
    public TextView f30145ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f30141ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f30144ja = "";

    /* compiled from: KHSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.search.KHSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHSearchFragment m13087a() {
            return new KHSearchFragment();
        }
    }

    public KHSearchFragment() {
        String simpleName = KHSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "KHSearchFragment::class.java.simpleName");
        this.f30140fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m13103a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m13088d(KHSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13117Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13109Va();
        m13108Wa();
        m13110Ua();
        m13115Pa();
    }

    /* renamed from: Na */
    public final void m13117Na() {
        KHApi a = KHApi.f29992a.m13265a();
        if (a != null) {
            this.f30143ia++;
            String a2 = Intrinsics.m3930a(AppConst.KHConfig.f28803e, (Object) "/search");
            Map<String, String> headers = KHUtil.m13048c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("keyWord", this.f30144ja);
            treeMap.put("operationType", "1");
            treeMap.put("pageNo", String.valueOf(this.f30143ia));
            treeMap.put("pageSize", "12");
            treeMap.put("type", "2");
            treeMap.put("channelId", "");
            KHCommonRequest a3 = KHUtil.m13050a(treeMap);
            Intrinsics.m3934a(a3);
            Intrinsics.m3926b(a3, "buildRequestParams(extraParam)!!");
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a.m13278a(a2, headers, a3).m5665a(C1976b.f8044a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.i.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHSearchFragment.m13095a(KHSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.i.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHSearchFragment.m13096a(KHSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m13116Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f30143ia = 0;
        this.f30144ja = obj;
        m13117Na();
        m13111Ta();
        m13106Ya();
    }

    /* renamed from: Pa */
    public final void m13115Pa() {
        KHApi a = KHApi.f29992a.m13265a();
        if (a != null) {
            String a2 = Intrinsics.m3930a(AppConst.KHConfig.f28803e, (Object) "/rank/hotSearch?pageNo=1&pageSize=15");
            CompositeDisposable compositeDisposable = this.f29027ca;
            Map<String, String> c = KHUtil.m13048c();
            Intrinsics.m3926b(c, "generateKHLoginedHeaders()");
            compositeDisposable.mo5602b(a.m13279a(a2, c).m5665a(C1978d.f8046a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.i.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHSearchFragment.m13090b(KHSearchFragment.this, (List) obj);
                }
            }, C1975a.f8043a));
        }
    }

    /* renamed from: Qa */
    public final View m13114Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30145ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m13113Ra() {
        View R = m38794R();
        IBinder iBinder = null;
        Object systemService = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getContext().getSystemService("input_method");
        if (systemService != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View currentFocus = m38814Ca().getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    /* renamed from: Sa */
    public final void m13112Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m13111Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m13110Ua() {
        this.f30142ha = new KHVideosListAdapter(this, R.layout.kh_video_item);
        KHVideosListAdapter kHVideosListAdapter = this.f30142ha;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31815c(true);
            KHVideosListAdapter kHVideosListAdapter2 = this.f30142ha;
            if (kHVideosListAdapter2 != null) {
                kHVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.l.i.h
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KHSearchFragment.m13088d(KHSearchFragment.this);
                    }
                });
                KHVideosListAdapter kHVideosListAdapter3 = this.f30142ha;
                if (kHVideosListAdapter3 != null) {
                    kHVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.i.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KHSearchFragment.m13097a(KHSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(4.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    KHVideosListAdapter kHVideosListAdapter4 = this.f30142ha;
                    if (kHVideosListAdapter4 != null) {
                        recyclerView.setAdapter(kHVideosListAdapter4);
                        KHVideosListAdapter kHVideosListAdapter5 = this.f30142ha;
                        if (kHVideosListAdapter5 != null) {
                            kHVideosListAdapter5.m31983b(m13114Qa());
                        } else {
                            Intrinsics.m3918f("searchResultAdapter");
                            throw null;
                        }
                    } else {
                        Intrinsics.m3918f("searchResultAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("searchResultAdapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m13109Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.i.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHSearchFragment.m13100a(KHSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.l.i.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return KHSearchFragment.m13099a(KHSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.kh.search.KHSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    KHSearchFragment kHSearchFragment = KHSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        kHSearchFragment.m13112Sa();
                        kHSearchFragment.m13105Za();
                        kHSearchFragment.m13113Ra();
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    /* renamed from: Wa */
    public final void m13108Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f30141ga);
    }

    /* renamed from: Xa */
    public final View m13107Xa() {
        String str = "没有找到与" + this.f30144ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30144ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30144ja.length() + a, 33);
        TextView textView = this.f30145ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30145ka;
            if (textView2 != null) {
                return textView2;
            }
            Intrinsics.m3918f("emptyViewContentUI");
            throw null;
        }
        Intrinsics.m3918f("emptyViewContentUI");
        throw null;
    }

    /* renamed from: Ya */
    public final void m13106Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m13105Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m13094a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "关键词获取失败,请稍后");
    }

    /* renamed from: b */
    public static final List m13092b(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        Iterable<KHHotWord> iterable = (Iterable) it.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(iterable, 10));
        for (KHHotWord kHHotWord : iterable) {
            arrayList.add(kHHotWord.getKeyWord());
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m13093a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1983i.f8051a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.l.i.f
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                KHSearchFragment.m13098a(KHSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f30141ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m13090b(KHSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13093a(it);
    }

    /* renamed from: a */
    public static final void m13098a(KHSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m13116Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m13097a(KHSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
        if (kHVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", Platform.KH.f31562va, ""), false, new Report.VideoTrackingModel(Platform.KH.f31561ua, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", ""));
        }
    }

    /* renamed from: a */
    public static final void m13100a(KHSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m13099a(KHSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m13113Ra();
        this$0.m13116Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m13102a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        Iterable<KHSearchedVideo> iterable = (Iterable) it.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(iterable, 10));
        for (KHSearchedVideo kHSearchedVideo : iterable) {
            arrayList.add(new KHVideo("", kHSearchedVideo.getProductCover(), "", kHSearchedVideo.getProductId(), kHSearchedVideo.getTimes(), kHSearchedVideo.getProductTitle(), String.valueOf(kHSearchedVideo.getVisits()), "", null));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13095a(KHSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        KHVideosListAdapter kHVideosListAdapter = this$0.f30142ha;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            int i = this$0.f30143ia;
            Intrinsics.m3926b(it, "it");
            this$0.m13104a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13096a(KHSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        KHVideosListAdapter kHVideosListAdapter = this$0.f30142ha;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            KHVideosListAdapter kHVideosListAdapter2 = this$0.f30142ha;
            if (kHVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kHVideosListAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public final void m13104a(int i, List<KHVideo> list) {
        if (list.isEmpty()) {
            KHVideosListAdapter kHVideosListAdapter = this.f30142ha;
            if (kHVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(kHVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            KHVideosListAdapter kHVideosListAdapter2 = this.f30142ha;
            if (kHVideosListAdapter2 != null) {
                kHVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            KHVideosListAdapter kHVideosListAdapter3 = this.f30142ha;
            if (kHVideosListAdapter3 != null) {
                kHVideosListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m13107Xa();
        }
    }
}
