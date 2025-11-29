package com.hex.wanshiwu.v2.nidongde.tom.search;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.tom.api.TomApi;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideo;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tom.util.TomHandler;
import com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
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
import p013c.p059c.p060a.p072g.p077c.p103E.p105b.C1211a;
import p013c.p059c.p060a.p072g.p077c.p103E.p105b.C1213c;
import us.ljj.vip01.C5413R;

/* compiled from: TomSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.search.TomSearchFragment */
/* loaded from: classes2.dex */
public final class TomSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31466ea = new Companion(null);

    /* renamed from: ga */
    public TomVideosAdapter f31468ga;

    /* renamed from: ha */
    public int f31469ha;

    /* renamed from: ja */
    public TextView f31471ja;
    @NotNull

    /* renamed from: fa */
    public final XiaoZhuSearchAdapter f31467fa = new XiaoZhuSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31470ia = "";

    /* compiled from: TomSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.search.TomSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TomSearchFragment m10817a() {
            return new TomSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m10830a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m10818d(TomSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10844Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.zyd_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10836Va();
        m10835Wa();
        m10837Ua();
        m10842Pa();
    }

    /* renamed from: Na */
    public final void m10844Na() {
        TomApi a = TomApi.f31447a.m10862a();
        if (a != null) {
            this.f31469ha++;
            this.f29027ca.mo5602b(a.m10865c(TomHandler.f31472a.m10808a(this.f31470ia, this.f31469ha)).m5665a(C1211a.f7199a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.E.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomSearchFragment.m10823a(TomSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.E.b.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomSearchFragment.m10824a(TomSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10843Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31469ha = 0;
        this.f31470ia = obj;
        m10844Na();
        m10838Ta();
        m10833Ya();
    }

    /* renamed from: Pa */
    public final void m10842Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m10821a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m10841Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31471ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10840Ra() {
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
    public final void m10839Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10838Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10837Ua() {
        this.f31468ga = new TomVideosAdapter(this, R.layout.lt_gc_video_item);
        TomVideosAdapter tomVideosAdapter = this.f31468ga;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31815c(true);
            TomVideosAdapter tomVideosAdapter2 = this.f31468ga;
            if (tomVideosAdapter2 != null) {
                tomVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.E.b.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        TomSearchFragment.m10818d(TomSearchFragment.this);
                    }
                });
                TomVideosAdapter tomVideosAdapter3 = this.f31468ga;
                if (tomVideosAdapter3 != null) {
                    tomVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.E.b.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            TomSearchFragment.m10825a(TomSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    TomVideosAdapter tomVideosAdapter4 = this.f31468ga;
                    if (tomVideosAdapter4 != null) {
                        recyclerView.setAdapter(tomVideosAdapter4);
                        TomVideosAdapter tomVideosAdapter5 = this.f31468ga;
                        if (tomVideosAdapter5 != null) {
                            tomVideosAdapter5.m31983b(m10841Qa());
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
    public final void m10836Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.zyd_search_container)).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        ((TextView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.E.b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TomSearchFragment.m10828a(TomSearchFragment.this, view2);
            }
        });
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.E.b.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return TomSearchFragment.m10827a(TomSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.tom.search.TomSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    TomSearchFragment tomSearchFragment = TomSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        tomSearchFragment.m10839Sa();
                        tomSearchFragment.m10832Za();
                        tomSearchFragment.m10840Ra();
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
    public final void m10835Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31467fa);
    }

    /* renamed from: Xa */
    public final View m10834Xa() {
        String str = "没有找到与" + this.f31470ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31470ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31470ia.length() + a, 33);
        TextView textView = this.f31471ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31471ja;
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
    public final void m10833Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10832Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m10821a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1213c.f7201a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.E.b.g
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                TomSearchFragment.m10826a(TomSearchFragment.this, textView, obj, i);
            }
        });
        XiaoZhuSearchAdapter xiaoZhuSearchAdapter = this.f31467fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xiaoZhuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10826a(TomSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10843Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m10825a(TomSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TomVideo tomVideo = obj instanceof TomVideo ? (TomVideo) obj : null;
        if (tomVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(tomVideo.getId()), tomVideo.getTitle(), tomVideo.getTitlepic(), "", Platform.TOM.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m10828a(TomSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10827a(TomSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10840Ra();
        this$0.m10843Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10822a(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TomVideosResponse) it.getData()).getCurrentMovies();
    }

    /* renamed from: a */
    public static final void m10823a(TomSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        TomVideosAdapter tomVideosAdapter = this$0.f31468ga;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31810h();
            int i = this$0.f31469ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10831a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10824a(TomSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        TomVideosAdapter tomVideosAdapter = this$0.f31468ga;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31810h();
            TomVideosAdapter tomVideosAdapter2 = this$0.f31468ga;
            if (tomVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tomVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m10831a(int i, List<TomVideo> list) {
        if (list.isEmpty()) {
            TomVideosAdapter tomVideosAdapter = this.f31468ga;
            if (tomVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(tomVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (i != 1) {
            TomVideosAdapter tomVideosAdapter2 = this.f31468ga;
            if (tomVideosAdapter2 != null) {
                tomVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            TomVideosAdapter tomVideosAdapter3 = this.f31468ga;
            if (tomVideosAdapter3 != null) {
                tomVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10834Xa();
        }
    }
}
