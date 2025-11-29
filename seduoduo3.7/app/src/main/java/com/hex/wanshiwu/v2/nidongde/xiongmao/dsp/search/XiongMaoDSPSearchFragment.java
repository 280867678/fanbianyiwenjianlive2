package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search;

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
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p151b.C1466e;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p151b.C1467f;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoDSPSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchFragment */
/* loaded from: classes2.dex */
public final class XiongMaoDSPSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31954ea = new Companion(null);

    /* renamed from: ga */
    public XiongMaoDSPVideosListAdapter f31956ga;

    /* renamed from: ha */
    public int f31957ha;

    /* renamed from: ja */
    public TextView f31959ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f31955fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31958ia = "";

    /* compiled from: XiongMaoDSPSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoDSPSearchFragment m9799a() {
            return new XiongMaoDSPSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m9800d(XiongMaoDSPSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9828Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9820Va();
        m9819Wa();
        m9821Ua();
        m9826Pa();
    }

    /* renamed from: Na */
    public final void m9828Na() {
        XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
        if (a != null) {
            this.f31957ha++;
            this.f29027ca.mo5602b(a.m9988a(this.f31957ha, 1, this.f31958ia).m5665a(new Function() { // from class: c.c.a.g.c.N.b.b.j
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return XiongMaoDSPSearchFragment.m9807a(XiongMaoDSPSearchFragment.this, (XiongMaoResponse) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.b.b.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoDSPSearchFragment.m9805a(XiongMaoDSPSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.b.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoDSPSearchFragment.m9806a(XiongMaoDSPSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9827Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() == 0) {
            ToastUtils.m8718a((CharSequence) "请输入搜索内容");
            return;
        }
        this.f31957ha = 0;
        this.f31958ia = obj;
        m9828Na();
        m9822Ta();
        m9817Ya();
    }

    /* renamed from: Pa */
    public final void m9826Pa() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(XiongMaoApi.DefaultImpls.m9976a(a, 0, 1, null).m5665a(C1467f.f7482a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.c.N.b.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoDSPSearchFragment.m9802b(XiongMaoDSPSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m9825Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31959ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9824Ra() {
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
    public final void m9823Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9822Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9821Ua() {
        this.f31956ga = new XiongMaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this.f31956ga;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31815c(true);
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this.f31956ga;
            if (xiongMaoDSPVideosListAdapter2 != null) {
                xiongMaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.N.b.b.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiongMaoDSPSearchFragment.m9800d(XiongMaoDSPSearchFragment.this);
                    }
                });
                XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter3 = this.f31956ga;
                if (xiongMaoDSPVideosListAdapter3 != null) {
                    xiongMaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.b.b.k
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiongMaoDSPSearchFragment.m9808a(XiongMaoDSPSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14510a(2), false, 0, 0, 12, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter4 = this.f31956ga;
                    if (xiongMaoDSPVideosListAdapter4 != null) {
                        recyclerView.setAdapter(xiongMaoDSPVideosListAdapter4);
                        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter5 = this.f31956ga;
                        if (xiongMaoDSPVideosListAdapter5 != null) {
                            xiongMaoDSPVideosListAdapter5.m31983b(m9825Qa());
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
    public final void m9820Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.b.b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiongMaoDSPSearchFragment.m9811a(XiongMaoDSPSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.N.b.b.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XiongMaoDSPSearchFragment.m9810a(XiongMaoDSPSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XiongMaoDSPSearchFragment xiongMaoDSPSearchFragment = XiongMaoDSPSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xiongMaoDSPSearchFragment.m9823Sa();
                        xiongMaoDSPSearchFragment.m9816Za();
                        xiongMaoDSPSearchFragment.m9824Ra();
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
    public final void m9819Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31955fa);
    }

    /* renamed from: Xa */
    public final View m9818Xa() {
        String str = "没有找到与" + this.f31958ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31958ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31958ia.length() + a, 33);
        TextView textView = this.f31959ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31959ja;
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
    public final void m9817Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9816Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final List m9813a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        List<XiongMaoHotWord> words = ((XiongMaoHotWordsResponse) it.getData()).getWords();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(words, 10));
        for (XiongMaoHotWord xiongMaoHotWord : words) {
            arrayList.add(new YaBoHotWord(xiongMaoHotWord.getContent()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final void m9802b(XiongMaoDSPSearchFragment this$0, List words) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(words, "words");
        this$0.m9804a(words);
    }

    /* renamed from: a */
    public final void m9804a(List<YaBoHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C1466e.f7481a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.N.b.b.b
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XiongMaoDSPSearchFragment.m9809a(XiongMaoDSPSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f31955fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final CharSequence m9814a(TextView textView, int i, YaBoHotWord yaBoHotWord) {
        return yaBoHotWord.getTitle();
    }

    /* renamed from: a */
    public static final void m9809a(XiongMaoDSPSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((YaBoHotWord) obj).getTitle());
            this$0.m9827Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord");
    }

    /* renamed from: a */
    public static final void m9808a(XiongMaoDSPSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
        if (xiongMaoVideo != null) {
            XiongMaoDSPActivity.Companion companion = XiongMaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m9878a(Ca, Platform.XiongMaoDSP.f31561ua, 3, this$0.f31958ia, xiongMaoVideo.getId(), xiongMaoVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final void m9811a(XiongMaoDSPSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9810a(XiongMaoDSPSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9824Ra();
        this$0.m9827Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9807a(XiongMaoDSPSearchFragment this$0, XiongMaoResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        for (XiongMaoVideo xiongMaoVideo : (Iterable) it.getData()) {
            xiongMaoVideo.setVideoPage(this$0.f31957ha);
        }
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m9805a(XiongMaoDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this$0.f31956ga;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31810h();
            int i = this$0.f31957ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9815a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9806a(XiongMaoDSPSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this$0.f31956ga;
        if (xiongMaoDSPVideosListAdapter != null) {
            xiongMaoDSPVideosListAdapter.m31943r().m31810h();
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this$0.f31956ga;
            if (xiongMaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiongMaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m9815a(int i, List<XiongMaoVideo> list) {
        if (list.isEmpty()) {
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter = this.f31956ga;
            if (xiongMaoDSPVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(xiongMaoDSPVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i == 1) {
            XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter2 = this.f31956ga;
            if (xiongMaoDSPVideosListAdapter2 != null) {
                xiongMaoDSPVideosListAdapter2.m31976b(list);
                if (list.isEmpty()) {
                    m9818Xa();
                    return;
                }
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        XiongMaoDSPVideosListAdapter xiongMaoDSPVideosListAdapter3 = this.f31956ga;
        if (xiongMaoDSPVideosListAdapter3 != null) {
            xiongMaoDSPVideosListAdapter3.m31986a((Collection) list);
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }
}
