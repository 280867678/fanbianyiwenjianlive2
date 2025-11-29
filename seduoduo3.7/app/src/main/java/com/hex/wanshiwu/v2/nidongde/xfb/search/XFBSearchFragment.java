package com.hex.wanshiwu.v2.nidongde.xfb.search;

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
import com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xfb.api.XFBApi;
import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideo;
import com.hex.wanshiwu.v2.nidongde.xfb.api.model.XFBVideosResponse;
import com.hex.wanshiwu.v2.nidongde.xfb.video.XFBVideoAdapter;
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
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p121J.p123b.C1290c;
import p013c.p059c.p060a.p072g.p077c.p121J.p123b.C1295h;
import us.ljj.vip01.C5413R;

/* compiled from: XFBSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.search.XFBSearchFragment */
/* loaded from: classes2.dex */
public final class XFBSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31705ea = new Companion(null);

    /* renamed from: ga */
    public XFBVideoAdapter f31707ga;

    /* renamed from: ha */
    public int f31708ha;

    /* renamed from: ja */
    public TextView f31710ja;
    @NotNull

    /* renamed from: fa */
    public final AiQuSearchAdapter f31706fa = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31709ia = "";

    /* compiled from: XFBSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.search.XFBSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XFBSearchFragment m10392a() {
            return new XFBSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m10405a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m10393d(XFBSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10419Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.wo_wo_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10411Va();
        m10410Wa();
        m10412Ua();
        m10417Pa();
    }

    /* renamed from: Na */
    public final void m10419Na() {
        XFBApi a = XFBApi.f31690a.m10436a();
        if (a != null) {
            this.f31708ha++;
            String url = XFBHandler.m13743b(this.f31709ia, this.f31708ha);
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(url, "url");
            Map<String, String> a2 = XFBHandler.m13746a(url);
            Intrinsics.m3926b(a2, "fetchCommonRequestHeader(url)");
            compositeDisposable.mo5602b(a.m10437b(url, a2).m5687b(C1295h.f7291a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.J.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XFBSearchFragment.m10397a(XFBSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.J.b.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XFBSearchFragment.m10398a(XFBSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10418Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31708ha = 0;
        this.f31709ia = obj;
        m10419Na();
        m10413Ta();
        m10408Ya();
    }

    /* renamed from: Pa */
    public final void m10417Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m10396a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m10416Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31710ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10415Ra() {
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
    public final void m10414Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10413Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10412Ua() {
        this.f31707ga = new XFBVideoAdapter(this, R.layout.wowo_video_item);
        XFBVideoAdapter xFBVideoAdapter = this.f31707ga;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31815c(true);
            XFBVideoAdapter xFBVideoAdapter2 = this.f31707ga;
            if (xFBVideoAdapter2 != null) {
                xFBVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.J.b.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XFBSearchFragment.m10393d(XFBSearchFragment.this);
                    }
                });
                XFBVideoAdapter xFBVideoAdapter3 = this.f31707ga;
                if (xFBVideoAdapter3 != null) {
                    xFBVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.J.b.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XFBSearchFragment.m10399a(XFBSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XFBVideoAdapter xFBVideoAdapter4 = this.f31707ga;
                    if (xFBVideoAdapter4 != null) {
                        recyclerView.setAdapter(xFBVideoAdapter4);
                        XFBVideoAdapter xFBVideoAdapter5 = this.f31707ga;
                        if (xFBVideoAdapter5 != null) {
                            xFBVideoAdapter5.m31983b(m10416Qa());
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
    public final void m10411Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.search_container)).setBackgroundResource(R.color.wowo_toolbar);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.J.b.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XFBSearchFragment.m10402a(XFBSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.J.b.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XFBSearchFragment.m10401a(XFBSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xfb.search.XFBSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XFBSearchFragment xFBSearchFragment = XFBSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xFBSearchFragment.m10414Sa();
                        xFBSearchFragment.m10407Za();
                        xFBSearchFragment.m10415Ra();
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
    public final void m10410Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31706fa);
    }

    /* renamed from: Xa */
    public final View m10409Xa() {
        String str = "没有找到与" + this.f31709ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31709ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31709ia.length() + a, 33);
        TextView textView = this.f31710ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31710ja;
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
    public final void m10408Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10407Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m10396a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        ((TextView) view.findViewById(R.id.hot_word_tips)).setTextColor(m38807G().getColor(R.color.black));
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1290c.f7286a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.J.b.g
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XFBSearchFragment.m10400a(XFBSearchFragment.this, textView, obj, i);
            }
        });
        AiQuSearchAdapter aiQuSearchAdapter = this.f31706fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(aiQuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10400a(XFBSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10418Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m10399a(XFBSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XFBVideo xFBVideo = obj instanceof XFBVideo ? (XFBVideo) obj : null;
        if (xFBVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(xFBVideo.getId(), xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getDizhi(), XFBHandler.f29686a.f31562va, xFBVideo.getLeixing()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m10402a(XFBSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10401a(XFBSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10415Ra();
        this$0.m10418Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10404a(XFBVideosResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData();
    }

    /* renamed from: a */
    public static final void m10397a(XFBSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XFBVideoAdapter xFBVideoAdapter = this$0.f31707ga;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31810h();
            int i = this$0.f31708ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10406a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10398a(XFBSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XFBVideoAdapter xFBVideoAdapter = this$0.f31707ga;
        if (xFBVideoAdapter != null) {
            xFBVideoAdapter.m31943r().m31810h();
            XFBVideoAdapter xFBVideoAdapter2 = this$0.f31707ga;
            if (xFBVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xFBVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m10406a(int i, List<XFBVideo> list) {
        if (list.isEmpty()) {
            XFBVideoAdapter xFBVideoAdapter = this.f31707ga;
            if (xFBVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(xFBVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            XFBVideoAdapter xFBVideoAdapter2 = this.f31707ga;
            if (xFBVideoAdapter2 != null) {
                xFBVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            XFBVideoAdapter xFBVideoAdapter3 = this.f31707ga;
            if (xFBVideoAdapter3 != null) {
                xFBVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10409Xa();
        }
    }
}
