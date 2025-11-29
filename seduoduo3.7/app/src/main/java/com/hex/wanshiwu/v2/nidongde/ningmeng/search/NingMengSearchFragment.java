package com.hex.wanshiwu.v2.nidongde.ningmeng.search;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p284v.p287c.C2320c;
import p013c.p059c.p060a.p072g.p077c.p284v.p287c.C2322e;
import p013c.p059c.p060a.p072g.p077c.p284v.p287c.C2323f;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.search.NingMengSearchFragment */
/* loaded from: classes2.dex */
public final class NingMengSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31068ea = new Companion(null);

    /* renamed from: ga */
    public NingMengHomeVideosAdapter f31070ga;

    /* renamed from: ha */
    public int f31071ha;

    /* renamed from: ja */
    public TextView f31073ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f31069fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31072ia = "";

    /* compiled from: NingMengSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.search.NingMengSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengSearchFragment m11747a() {
            return new NingMengSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m11748d(NingMengSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11776Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11768Va();
        m11767Wa();
        m11769Ua();
        m11774Pa();
    }

    /* renamed from: Na */
    public final void m11776Na() {
        NingMengApi a = NingMengApi.f31044a.m11818a();
        if (a != null) {
            this.f31071ha++;
            this.f29027ca.mo5602b(a.m11821a(new NMSearchRequestPageModel(this.f31071ha, 10, this.f31072ia)).m5665a(C2323f.f8430a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.v.c.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengSearchFragment.m11754a(NingMengSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.v.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengSearchFragment.m11755a(NingMengSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11775Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31071ha = 0;
        this.f31072ia = obj;
        m11776Na();
        m11770Ta();
        m11765Ya();
    }

    /* renamed from: Pa */
    public final void m11774Pa() {
        if (NingMengApi.f31044a.m11818a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            NingMengApi a = NingMengApi.f31044a.m11818a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11824a(new NMCommonRequestPageModel(1, 10)).m5665a(C2320c.f8427a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.c.v.c.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengSearchFragment.m11750b(NingMengSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m11773Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31073ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11772Ra() {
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
    public final void m11771Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11770Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11769Ua() {
        this.f31070ga = new NingMengHomeVideosAdapter(this, R.layout.fg_home_video_item);
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31070ga;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31815c(true);
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this.f31070ga;
            if (ningMengHomeVideosAdapter2 != null) {
                ningMengHomeVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.v.c.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        NingMengSearchFragment.m11748d(NingMengSearchFragment.this);
                    }
                });
                NingMengHomeVideosAdapter ningMengHomeVideosAdapter3 = this.f31070ga;
                if (ningMengHomeVideosAdapter3 != null) {
                    ningMengHomeVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.v.c.k
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            NingMengSearchFragment.m11756a(NingMengSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    NingMengHomeVideosAdapter ningMengHomeVideosAdapter4 = this.f31070ga;
                    if (ningMengHomeVideosAdapter4 != null) {
                        recyclerView.setAdapter(ningMengHomeVideosAdapter4);
                        NingMengHomeVideosAdapter ningMengHomeVideosAdapter5 = this.f31070ga;
                        if (ningMengHomeVideosAdapter5 != null) {
                            ningMengHomeVideosAdapter5.m31983b(m11773Qa());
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
    public final void m11768Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.v.c.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NingMengSearchFragment.m11759a(NingMengSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.v.c.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return NingMengSearchFragment.m11758a(NingMengSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.search.NingMengSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    NingMengSearchFragment ningMengSearchFragment = NingMengSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        ningMengSearchFragment.m11771Sa();
                        ningMengSearchFragment.m11764Za();
                        ningMengSearchFragment.m11772Ra();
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
    public final void m11767Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31069fa);
    }

    /* renamed from: Xa */
    public final View m11766Xa() {
        String str = "没有找到与" + this.f31072ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31072ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31072ia.length() + a, 33);
        TextView textView = this.f31073ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31073ja;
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
    public final void m11765Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m11764Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m11752b(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (NingMengLabel ningMengLabel : (Iterable) it.getData()) {
            arrayList.add(new YaBoHotWord(ningMengLabel.getVlName()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11753a(List<YaBoHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C2322e.f8429a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.v.c.g
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                NingMengSearchFragment.m11757a(NingMengSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f31069fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m11750b(NingMengSearchFragment this$0, List words) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(words, "words");
        this$0.m11753a(words);
    }

    /* renamed from: a */
    public static final CharSequence m11762a(TextView textView, int i, YaBoHotWord yaBoHotWord) {
        return yaBoHotWord.getTitle();
    }

    /* renamed from: a */
    public static final void m11757a(NingMengSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((YaBoHotWord) obj).getTitle());
            this$0.m11775Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord");
    }

    /* renamed from: a */
    public static final void m11756a(NingMengSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        NingMengVideo ningMengVideo = obj instanceof NingMengVideo ? (NingMengVideo) obj : null;
        if (ningMengVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(ningMengVideo.getId(), ningMengVideo.getTitle(), ningMengVideo.getCover(), "", Platform.NingMeng.f31562va, ningMengVideo.getId()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11759a(NingMengSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11758a(NingMengSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11772Ra();
        this$0.m11775Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11761a(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((NingMengVideo) obj).getId() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11754a(NingMengSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this$0.f31070ga;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31810h();
            int i = this$0.f31071ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11763a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11755a(NingMengSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this$0.f31070ga;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31810h();
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this$0.f31070ga;
            if (ningMengHomeVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(ningMengHomeVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11763a(int i, List<NingMengVideo> list) {
        if (list.isEmpty()) {
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31070ga;
            if (ningMengHomeVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(ningMengHomeVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this.f31070ga;
            if (ningMengHomeVideosAdapter2 != null) {
                ningMengHomeVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter3 = this.f31070ga;
            if (ningMengHomeVideosAdapter3 != null) {
                ningMengHomeVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11766Xa();
        }
    }
}
