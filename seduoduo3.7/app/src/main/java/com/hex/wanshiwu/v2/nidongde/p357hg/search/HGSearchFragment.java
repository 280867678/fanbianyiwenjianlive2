package com.hex.wanshiwu.v2.nidongde.p357hg.search;

import android.os.IBinder;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p214i.p217c.C1856a;
import p013c.p059c.p060a.p072g.p077c.p214i.p217c.C1859d;
import us.ljj.vip01.C5413R;

/* compiled from: HGSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.search.HGSearchFragment */
/* loaded from: classes2.dex */
public final class HGSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29879ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f29880fa;

    /* renamed from: ha */
    public HGSearchVideoAdapter f29882ha;

    /* renamed from: ia */
    public int f29883ia;

    /* renamed from: ka */
    public TextView f29885ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f29881ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f29884ja = "";

    /* compiled from: HGSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.search.HGSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGSearchFragment m13493a() {
            return new HGSearchFragment();
        }
    }

    public HGSearchFragment() {
        String simpleName = HGSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "HGSearchFragment::class.java.simpleName");
        this.f29880fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m13506a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m13494d(HGSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13520Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13512Va();
        m13511Wa();
        m13513Ua();
        m13518Pa();
    }

    /* renamed from: Na */
    public final void m13520Na() {
        HGApi a = HGApi.f29856a.m13543a();
        if (a != null) {
            this.f29883ia++;
            TreeMap params = new TreeMap();
            String encode = URLEncoder.encode(this.f29884ja);
            Intrinsics.m3926b(encode, "encode(kw)");
            params.put("q", encode);
            params.put("pageNo", String.valueOf(this.f29883ia));
            params.put("pageSize", "10");
            HGUtil.m13463a(HGRequestType.HG_GET, "/es/mov/search", params);
            CompositeDisposable compositeDisposable = this.f29027ca;
            String str = this.f29884ja;
            int i = this.f29883ia;
            Intrinsics.m3926b(params, "params");
            compositeDisposable.mo5602b(a.m13548a(str, i, 10, params).m5665a(C1856a.f7912a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.i.c.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGSearchFragment.m13498a(HGSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.i.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGSearchFragment.m13499a(HGSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m13519Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29883ia = 0;
        this.f29884ja = obj;
        m13520Na();
        m13514Ta();
        m13509Ya();
    }

    /* renamed from: Pa */
    public final void m13518Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m13497a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m13517Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29885ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m13516Ra() {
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
    public final void m13515Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m13514Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m13513Ua() {
        this.f29882ha = new HGSearchVideoAdapter(this, R.layout.hg_index_video_item);
        HGSearchVideoAdapter hGSearchVideoAdapter = this.f29882ha;
        if (hGSearchVideoAdapter != null) {
            hGSearchVideoAdapter.m31943r().m31815c(true);
            HGSearchVideoAdapter hGSearchVideoAdapter2 = this.f29882ha;
            if (hGSearchVideoAdapter2 != null) {
                hGSearchVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.i.c.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HGSearchFragment.m13494d(HGSearchFragment.this);
                    }
                });
                HGSearchVideoAdapter hGSearchVideoAdapter3 = this.f29882ha;
                if (hGSearchVideoAdapter3 != null) {
                    hGSearchVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.i.c.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HGSearchFragment.m13500a(HGSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(4.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    HGSearchVideoAdapter hGSearchVideoAdapter4 = this.f29882ha;
                    if (hGSearchVideoAdapter4 != null) {
                        recyclerView.setAdapter(hGSearchVideoAdapter4);
                        HGSearchVideoAdapter hGSearchVideoAdapter5 = this.f29882ha;
                        if (hGSearchVideoAdapter5 != null) {
                            hGSearchVideoAdapter5.m31983b(m13517Qa());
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
    public final void m13512Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.i.c.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HGSearchFragment.m13503a(HGSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.i.c.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return HGSearchFragment.m13502a(HGSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.hg.search.HGSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    HGSearchFragment hGSearchFragment = HGSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        hGSearchFragment.m13515Sa();
                        hGSearchFragment.m13508Za();
                        hGSearchFragment.m13516Ra();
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
    public final void m13511Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f29881ga);
    }

    /* renamed from: Xa */
    public final View m13510Xa() {
        String str = "没有找到与" + this.f29884ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29884ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29884ja.length() + a, 33);
        TextView textView = this.f29885ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29885ka;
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
    public final void m13509Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m13508Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m13497a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1859d.f7915a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.i.c.f
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                HGSearchFragment.m13501a(HGSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f29881ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m13501a(HGSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m13519Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m13500a(HGSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
        if (hGVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", Platform.HG_OFFICIAL.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m13503a(HGSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m13502a(HGSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m13516Ra();
        this$0.m13519Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m13505a(HGResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            boolean z = true;
            if (((HGVideo) obj).getMovPackageId() == 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13498a(HGSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        HGSearchVideoAdapter hGSearchVideoAdapter = this$0.f29882ha;
        if (hGSearchVideoAdapter != null) {
            hGSearchVideoAdapter.m31943r().m31810h();
            int i = this$0.f29883ia;
            Intrinsics.m3926b(it, "it");
            this$0.m13507a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13499a(HGSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f29880fa, "search error", th);
        HGSearchVideoAdapter hGSearchVideoAdapter = this$0.f29882ha;
        if (hGSearchVideoAdapter != null) {
            hGSearchVideoAdapter.m31943r().m31810h();
            HGSearchVideoAdapter hGSearchVideoAdapter2 = this$0.f29882ha;
            if (hGSearchVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hGSearchVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m13507a(int i, List<HGVideo> list) {
        if (list.isEmpty()) {
            HGSearchVideoAdapter hGSearchVideoAdapter = this.f29882ha;
            if (hGSearchVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(hGSearchVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            HGSearchVideoAdapter hGSearchVideoAdapter2 = this.f29882ha;
            if (hGSearchVideoAdapter2 != null) {
                hGSearchVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            HGSearchVideoAdapter hGSearchVideoAdapter3 = this.f29882ha;
            if (hGSearchVideoAdapter3 != null) {
                hGSearchVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m13510Xa();
        }
    }
}
