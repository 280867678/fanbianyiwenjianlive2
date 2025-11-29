package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.search;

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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.play.KSDSPActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.dsp.videos.KSDSPVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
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
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p240b.C2006e;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p240b.C2011j;
import us.ljj.vip01.C5413R;

/* compiled from: KSDSPSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.search.KSDSPSearchFragment */
/* loaded from: classes2.dex */
public final class KSDSPSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30206ea = new Companion(null);

    /* renamed from: ga */
    public KSDSPVideosListAdapter f30208ga;

    /* renamed from: ha */
    public int f30209ha;

    /* renamed from: ja */
    public TextView f30211ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f30207fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f30210ia = "";

    /* compiled from: KSDSPSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.search.KSDSPSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSDSPSearchFragment m12954a() {
            return new KSDSPSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m12968a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m12955d(KSDSPSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12982Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m12974Va();
        m12973Wa();
        m12975Ua();
        m12980Pa();
    }

    /* renamed from: Na */
    public final void m12982Na() {
        KSApi a = KSApi.f30158a.m13039a();
        if (a != null) {
            this.f30209ha++;
            KSRequest a2 = KSHandler.f30347a.m12818a(this.f30210ia, this.f30209ha);
            this.f29027ca.mo5602b(a.m13047a(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C2006e.f8077a).m5665a(new Function() { // from class: c.c.a.g.c.m.a.b.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    List list = (List) obj;
                    KSDSPSearchFragment.m12957b(KSDSPSearchFragment.this, list);
                    return list;
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.a.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSDSPSearchFragment.m12960a(KSDSPSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.m.a.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSDSPSearchFragment.m12961a(KSDSPSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12981Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() == 0) {
            ToastUtils.m8718a((CharSequence) "请输入搜索内容");
            return;
        }
        this.f30209ha = 0;
        this.f30210ia = obj;
        m12982Na();
        m12976Ta();
        m12971Ya();
    }

    /* renamed from: Pa */
    public final void m12980Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m12959a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m12979Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30211ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12978Ra() {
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
    public final void m12977Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12976Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12975Ua() {
        this.f30208ga = new KSDSPVideosListAdapter(this, R.layout.ks_dsp_video_list_item);
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this.f30208ga;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31815c(true);
            KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this.f30208ga;
            if (kSDSPVideosListAdapter2 != null) {
                kSDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.m.a.b.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KSDSPSearchFragment.m12955d(KSDSPSearchFragment.this);
                    }
                });
                KSDSPVideosListAdapter kSDSPVideosListAdapter3 = this.f30208ga;
                if (kSDSPVideosListAdapter3 != null) {
                    kSDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.m.a.b.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KSDSPSearchFragment.m12962a(KSDSPSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14510a(2), false, 0, 0, 12, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    KSDSPVideosListAdapter kSDSPVideosListAdapter4 = this.f30208ga;
                    if (kSDSPVideosListAdapter4 != null) {
                        recyclerView.setAdapter(kSDSPVideosListAdapter4);
                        KSDSPVideosListAdapter kSDSPVideosListAdapter5 = this.f30208ga;
                        if (kSDSPVideosListAdapter5 != null) {
                            kSDSPVideosListAdapter5.m31983b(m12979Qa());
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
    public final void m12974Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.b.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KSDSPSearchFragment.m12965a(KSDSPSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.m.a.b.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return KSDSPSearchFragment.m12964a(KSDSPSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.ks.dsp.search.KSDSPSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    KSDSPSearchFragment kSDSPSearchFragment = KSDSPSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        kSDSPSearchFragment.m12977Sa();
                        kSDSPSearchFragment.m12970Za();
                        kSDSPSearchFragment.m12978Ra();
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
    public final void m12973Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f30207fa);
    }

    /* renamed from: Xa */
    public final View m12972Xa() {
        String str = "没有找到与" + this.f30210ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30210ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30210ia.length() + a, 33);
        TextView textView = this.f30211ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30211ja;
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
    public final void m12971Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12970Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m12957b(KSDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((KSVideo) it2.next()).setVideoPage(this$0.f30209ha);
        }
        return it;
    }

    /* renamed from: a */
    public final void m12959a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C2011j.f8082a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.m.a.b.h
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                KSDSPSearchFragment.m12963a(KSDSPSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f30207fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m12963a(KSDSPSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m12981Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m12962a(KSDSPSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
        if (kSVideo != null) {
            KSDSPActivity.Companion companion = KSDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m13033a(Ca, Platform.KS_DSP.f31561ua, 3, this$0.f30210ia, kSVideo.getId(), kSVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final void m12965a(KSDSPSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m12964a(KSDSPSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12978Ra();
        this$0.m12981Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12967a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m12960a(KSDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this$0.f30208ga;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31810h();
            int i = this$0.f30209ha;
            Intrinsics.m3926b(it, "it");
            this$0.m12969a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12961a(KSDSPSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        KSDSPVideosListAdapter kSDSPVideosListAdapter = this$0.f30208ga;
        if (kSDSPVideosListAdapter != null) {
            kSDSPVideosListAdapter.m31943r().m31810h();
            KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this$0.f30208ga;
            if (kSDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kSDSPVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12969a(int i, List<KSVideo> list) {
        if (list.isEmpty()) {
            KSDSPVideosListAdapter kSDSPVideosListAdapter = this.f30208ga;
            if (kSDSPVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(kSDSPVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i == 1) {
            KSDSPVideosListAdapter kSDSPVideosListAdapter2 = this.f30208ga;
            if (kSDSPVideosListAdapter2 != null) {
                kSDSPVideosListAdapter2.m31976b(list);
                if (list.isEmpty()) {
                    m12972Xa();
                    return;
                }
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        KSDSPVideosListAdapter kSDSPVideosListAdapter3 = this.f30208ga;
        if (kSDSPVideosListAdapter3 != null) {
            kSDSPVideosListAdapter3.m31986a((Collection) list);
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }
}
