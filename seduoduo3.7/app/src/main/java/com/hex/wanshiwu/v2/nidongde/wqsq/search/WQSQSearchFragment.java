package com.hex.wanshiwu.v2.nidongde.wqsq.search;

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
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HQSearchTuiJianAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQSearchRequest;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.v2.nidongde.wqsq.util.WQSQRequestUtil;
import com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideosAdapter;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.GsonUtil;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p114I.p119e.C1272b;
import p013c.p059c.p060a.p072g.p077c.p114I.p119e.C1276f;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.search.WQSQSearchFragment */
/* loaded from: classes2.dex */
public final class WQSQSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31673ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f31674fa;

    /* renamed from: ha */
    public WQSQVideosAdapter f31676ha;

    /* renamed from: ia */
    public int f31677ia;

    /* renamed from: ka */
    public TextView f31679ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f31675ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f31678ja = "";

    /* compiled from: WQSQSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.search.WQSQSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQSearchFragment m10470a() {
            return new WQSQSearchFragment();
        }
    }

    public WQSQSearchFragment() {
        String simpleName = WQSQSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "WQSQSearchFragment::class.java.simpleName");
        this.f31674fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m10483a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m10471d(WQSQSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10497Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10489Va();
        m10488Wa();
        m10490Ua();
        m10495Pa();
    }

    /* renamed from: Na */
    public final void m10497Na() {
        WQSQApi a = WQSQApi.f31645a.m10544a();
        if (a != null) {
            this.f31677ia++;
            CompositeDisposable compositeDisposable = this.f29027ca;
            String a2 = WQSQRequestUtil.m10468a(GsonUtil.m14696a(new WQSQSearchRequest(String.valueOf(this.f31677ia), this.f31678ja, null, 4, null)));
            Intrinsics.m3926b(a2, "encrypt(\n                        GsonUtil.toJson(\n                            WQSQSearchRequest(\n                                currentPage.toString(),\n                                kw\n                            )\n                        )\n                    )");
            compositeDisposable.mo5602b(a.search(a2).m5665a(C1276f.f7270a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.I.e.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQSearchFragment.m10475a(WQSQSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.I.e.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQSearchFragment.m10476a(WQSQSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10496Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31677ia = 0;
        this.f31678ja = obj;
        m10497Na();
        m10491Ta();
        m10486Ya();
    }

    /* renamed from: Pa */
    public final void m10495Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m10474a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m10494Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31679ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10493Ra() {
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
    public final void m10492Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10491Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10490Ua() {
        this.f31676ha = new WQSQVideosAdapter(this, R.layout.lt_gc_video_item);
        WQSQVideosAdapter wQSQVideosAdapter = this.f31676ha;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31815c(true);
            WQSQVideosAdapter wQSQVideosAdapter2 = this.f31676ha;
            if (wQSQVideosAdapter2 != null) {
                wQSQVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.I.e.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        WQSQSearchFragment.m10471d(WQSQSearchFragment.this);
                    }
                });
                WQSQVideosAdapter wQSQVideosAdapter3 = this.f31676ha;
                if (wQSQVideosAdapter3 != null) {
                    wQSQVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.I.e.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            WQSQSearchFragment.m10477a(WQSQSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(4.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    WQSQVideosAdapter wQSQVideosAdapter4 = this.f31676ha;
                    if (wQSQVideosAdapter4 != null) {
                        recyclerView.setAdapter(wQSQVideosAdapter4);
                        WQSQVideosAdapter wQSQVideosAdapter5 = this.f31676ha;
                        if (wQSQVideosAdapter5 != null) {
                            wQSQVideosAdapter5.m31983b(m10494Qa());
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
    public final void m10489Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.I.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WQSQSearchFragment.m10480a(WQSQSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.I.e.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return WQSQSearchFragment.m10479a(WQSQSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.wqsq.search.WQSQSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    WQSQSearchFragment wQSQSearchFragment = WQSQSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        wQSQSearchFragment.m10492Sa();
                        wQSQSearchFragment.m10485Za();
                        wQSQSearchFragment.m10493Ra();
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
    public final void m10488Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31675ga);
    }

    /* renamed from: Xa */
    public final View m10487Xa() {
        String str = "没有找到与" + this.f31678ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31678ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31678ja.length() + a, 33);
        TextView textView = this.f31679ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31679ka;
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
    public final void m10486Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10485Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m10474a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1272b.f7266a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.I.e.c
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                WQSQSearchFragment.m10478a(WQSQSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f31675ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10478a(WQSQSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10496Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m10477a(WQSQSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        WQSQVideo wQSQVideo = obj instanceof WQSQVideo ? (WQSQVideo) obj : null;
        if (wQSQVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(wQSQVideo.getId()), wQSQVideo.getName(), wQSQVideo.getLogo(), wQSQVideo.getVideo_url(), Platform.WQSQ.f31562va, String.valueOf(wQSQVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m10480a(WQSQSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10479a(WQSQSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10493Ra();
        this$0.m10496Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10482a(WQSQResponse it) {
        Intrinsics.m3923c(it, "it");
        List<WQSQVideo> lists = ((WQSQCommonVideoResponse) it.getData()).getLists();
        ArrayList arrayList = new ArrayList();
        for (Object obj : lists) {
            if (((WQSQVideo) obj).getNick_name() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10475a(WQSQSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        WQSQVideosAdapter wQSQVideosAdapter = this$0.f31676ha;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31810h();
            int i = this$0.f31677ia;
            Intrinsics.m3926b(it, "it");
            this$0.m10484a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10476a(WQSQSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f31674fa, "search error", th);
        WQSQVideosAdapter wQSQVideosAdapter = this$0.f31676ha;
        if (wQSQVideosAdapter != null) {
            wQSQVideosAdapter.m31943r().m31810h();
            WQSQVideosAdapter wQSQVideosAdapter2 = this$0.f31676ha;
            if (wQSQVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(wQSQVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m10484a(int i, List<WQSQVideo> list) {
        if (list.isEmpty()) {
            WQSQVideosAdapter wQSQVideosAdapter = this.f31676ha;
            if (wQSQVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(wQSQVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            WQSQVideosAdapter wQSQVideosAdapter2 = this.f31676ha;
            if (wQSQVideosAdapter2 != null) {
                wQSQVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            WQSQVideosAdapter wQSQVideosAdapter3 = this.f31676ha;
            if (wQSQVideosAdapter3 != null) {
                wQSQVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10487Xa();
        }
    }
}
