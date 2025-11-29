package com.hex.wanshiwu.v2.nidongde.lailiao.search;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoHotWord;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.hex.wanshiwu.v2.nidongde.lailiao.video_list.LaiLiaoDSPVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p246n.p249c.C2062b;
import p013c.p059c.p060a.p072g.p077c.p246n.p249c.C2066f;
import p013c.p059c.p060a.p072g.p077c.p246n.p249c.C2069i;
import p013c.p059c.p060a.p072g.p077c.p246n.p249c.C2073m;
import p013c.p059c.p060a.p072g.p077c.p246n.p249c.C2074n;
import us.ljj.vip01.C5413R;

/* compiled from: LaiLiaoDSPSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.search.LaiLiaoDSPSearchFragment */
/* loaded from: classes2.dex */
public final class LaiLiaoDSPSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30396ea = new Companion(null);

    /* renamed from: ga */
    public LaiLiaoDSPVideosListAdapter f30398ga;

    /* renamed from: ha */
    public int f30399ha;

    /* renamed from: ja */
    public TextView f30401ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f30397fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f30400ia = "";

    /* compiled from: LaiLiaoDSPSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.search.LaiLiaoDSPSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LaiLiaoDSPSearchFragment m12675a() {
            return new LaiLiaoDSPSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m12693a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m12676d(LaiLiaoDSPSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12707Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m12699Va();
        m12698Wa();
        m12700Ua();
        m12705Pa();
    }

    /* renamed from: Na */
    public final void m12707Na() {
        LaiLiaoApi a = LaiLiaoApi.f30356a.m12770a();
        if (a != null) {
            this.f30399ha++;
            this.f29027ca.mo5602b(LaiLiaoApi.DefaultImpls.m12765a(a, (String) null, (String) null, (String) null, this.f30400ia, this.f30399ha, 7, (Object) null).m5665a(C2074n.f8151a).m5665a(new Function() { // from class: c.c.a.g.c.n.c.c
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    LaiLiaoDSPSearchFragment.m12685a(LaiLiaoDSPSearchFragment.this, list);
                    return list;
                }
            }).m5665a(C2062b.f8139a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.n.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoDSPSearchFragment.m12680b(LaiLiaoDSPSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.n.c.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoDSPSearchFragment.m12686a(LaiLiaoDSPSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12706Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() == 0) {
            ToastUtils.m8718a((CharSequence) "请输入搜索内容");
            return;
        }
        this.f30399ha = 0;
        this.f30400ia = obj;
        m12707Na();
        m12701Ta();
        m12696Ya();
    }

    /* renamed from: Pa */
    public final void m12705Pa() {
        LaiLiaoApi a = LaiLiaoApi.f30356a.m12770a();
        if (a != null) {
            this.f29027ca.m5645a(LaiLiaoApi.DefaultImpls.m12767a(a, null, 0, 3, null).m5665a(C2073m.f8150a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.n.c.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LaiLiaoDSPSearchFragment.m12677c(LaiLiaoDSPSearchFragment.this, (List) obj);
                }
            }, C2069i.f8146a));
        }
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m12679b(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m12704Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30401ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12703Ra() {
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
    public final void m12702Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12701Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12700Ua() {
        this.f30398ga = new LaiLiaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this.f30398ga;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31815c(true);
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this.f30398ga;
            if (laiLiaoDSPVideosListAdapter2 != null) {
                laiLiaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.n.c.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        LaiLiaoDSPSearchFragment.m12676d(LaiLiaoDSPSearchFragment.this);
                    }
                });
                LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter3 = this.f30398ga;
                if (laiLiaoDSPVideosListAdapter3 != null) {
                    laiLiaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.n.c.l
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            LaiLiaoDSPSearchFragment.m12687a(LaiLiaoDSPSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14510a(2), false, 0, 0, 12, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter4 = this.f30398ga;
                    if (laiLiaoDSPVideosListAdapter4 != null) {
                        recyclerView.setAdapter(laiLiaoDSPVideosListAdapter4);
                        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter5 = this.f30398ga;
                        if (laiLiaoDSPVideosListAdapter5 != null) {
                            laiLiaoDSPVideosListAdapter5.m31983b(m12704Qa());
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
    public final void m12699Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.n.c.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LaiLiaoDSPSearchFragment.m12690a(LaiLiaoDSPSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.n.c.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return LaiLiaoDSPSearchFragment.m12689a(LaiLiaoDSPSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.lailiao.search.LaiLiaoDSPSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    LaiLiaoDSPSearchFragment laiLiaoDSPSearchFragment = LaiLiaoDSPSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        laiLiaoDSPSearchFragment.m12702Sa();
                        laiLiaoDSPSearchFragment.m12695Za();
                        laiLiaoDSPSearchFragment.m12703Ra();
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
    public final void m12698Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f30397fa);
    }

    /* renamed from: Xa */
    public final View m12697Xa() {
        String str = "没有找到与" + this.f30400ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30400ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30400ia.length() + a, 33);
        TextView textView = this.f30401ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30401ja;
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
    public final void m12696Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12695Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m12684a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "获取热词失败");
    }

    /* renamed from: b */
    public static final List m12682b(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        List<LaiLiaoHotWord> info = it.getData().getInfo();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(info, 10));
        for (LaiLiaoHotWord laiLiaoHotWord : info) {
            arrayList.add(laiLiaoHotWord.getTitle());
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final void m12677c(LaiLiaoDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12679b(it);
    }

    /* renamed from: a */
    public static final void m12688a(LaiLiaoDSPSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m12706Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m12687a(LaiLiaoDSPSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LaiLiaoVideo laiLiaoVideo = obj instanceof LaiLiaoVideo ? (LaiLiaoVideo) obj : null;
        if (laiLiaoVideo != null) {
            LaiLiaoDSPActivity.Companion companion = LaiLiaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m12750a(Ca, Platform.LAI_LIAO.f31561ua, 3, this$0.f30400ia, laiLiaoVideo.getId(), laiLiaoVideo.getVideoPage()));
        }
    }

    /* renamed from: b */
    public final void m12679b(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C2066f.f8143a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.n.c.h
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                LaiLiaoDSPSearchFragment.m12688a(LaiLiaoDSPSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f30397fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m12690a(LaiLiaoDSPSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m12680b(LaiLiaoDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this$0.f30398ga;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31810h();
            int i = this$0.f30399ha;
            Intrinsics.m3926b(it, "it");
            this$0.m12694a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final boolean m12689a(LaiLiaoDSPSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12703Ra();
        this$0.m12706Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12692a(LaiLiaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData().getInfo();
    }

    /* renamed from: a */
    public static final void m12686a(LaiLiaoDSPSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this$0.f30398ga;
        if (laiLiaoDSPVideosListAdapter != null) {
            laiLiaoDSPVideosListAdapter.m31943r().m31810h();
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this$0.f30398ga;
            if (laiLiaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(laiLiaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12694a(int i, List<LaiLiaoVideo> list) {
        if (list.isEmpty()) {
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter = this.f30398ga;
            if (laiLiaoDSPVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(laiLiaoDSPVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i == 1) {
            LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter2 = this.f30398ga;
            if (laiLiaoDSPVideosListAdapter2 != null) {
                laiLiaoDSPVideosListAdapter2.m31976b(list);
                if (list.isEmpty()) {
                    m12697Xa();
                    return;
                }
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        LaiLiaoDSPVideosListAdapter laiLiaoDSPVideosListAdapter3 = this.f30398ga;
        if (laiLiaoDSPVideosListAdapter3 != null) {
            laiLiaoDSPVideosListAdapter3.m31986a((Collection) list);
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }

    /* renamed from: a */
    public static final List m12685a(LaiLiaoDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((LaiLiaoVideo) it2.next()).setVideoPage(this$0.f30399ha);
        }
        return it;
    }

    /* renamed from: a */
    public static final List m12683a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (Intrinsics.m3933a((Object) ((LaiLiaoVideo) obj).is_ad(), (Object) "0")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
