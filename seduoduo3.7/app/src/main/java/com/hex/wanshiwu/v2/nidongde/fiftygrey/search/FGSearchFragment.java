package com.hex.wanshiwu.v2.nidongde.fiftygrey.search;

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
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSearchResult;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSearchResultType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSingleStyle;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStyle;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGHomeVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder;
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
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p209h.p212c.C1829a;
import p013c.p059c.p060a.p072g.p077c.p209h.p212c.C1832d;
import p013c.p059c.p060a.p072g.p077c.p209h.p212c.C1838j;
import us.ljj.vip01.C5413R;

/* compiled from: FGSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchFragment */
/* loaded from: classes2.dex */
public final class FGSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29838ea = new Companion(null);

    /* renamed from: ga */
    public FGHomeVideosAdapter f29840ga;

    /* renamed from: ha */
    public int f29841ha;

    /* renamed from: ja */
    public TextView f29843ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f29839fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f29842ia = "";

    /* compiled from: FGSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FGSearchFragment m13617a() {
            return new FGSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m13618d(FGSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13646Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13638Va();
        m13637Wa();
        m13639Ua();
        m13644Pa();
    }

    /* renamed from: Na */
    public final void m13646Na() {
        FGApi a = FGApi.f29707a.m13733a();
        if (a != null) {
            this.f29841ha++;
            this.f29027ca.mo5602b(a.m13734b(FGRequestBuilder.f29854a.m13566f(), FGRequestBuilder.f29854a.m13571b(this.f29841ha, this.f29842ia)).m5665a(C1829a.f7883a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.h.c.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGSearchFragment.m13624a(FGSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.h.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGSearchFragment.m13625a(FGSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m13645Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29841ha = 0;
        this.f29842ia = obj;
        m13646Na();
        m13640Ta();
        m13635Ya();
    }

    /* renamed from: Pa */
    public final void m13644Pa() {
        if (FGApi.f29707a.m13733a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            FGApi a = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13734b(FGRequestBuilder.f29854a.m13570c(), FGRequestBuilder.f29854a.m13577a()).m5665a(C1838j.f7892a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.c.h.c.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGSearchFragment.m13620b(FGSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m13643Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29843ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m13642Ra() {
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
    public final void m13641Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m13640Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m13639Ua() {
        this.f29840ga = new FGHomeVideosAdapter(this, R.layout.fg_home_video_item);
        FGHomeVideosAdapter fGHomeVideosAdapter = this.f29840ga;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31815c(true);
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this.f29840ga;
            if (fGHomeVideosAdapter2 != null) {
                fGHomeVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.h.c.i
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        FGSearchFragment.m13618d(FGSearchFragment.this);
                    }
                });
                FGHomeVideosAdapter fGHomeVideosAdapter3 = this.f29840ga;
                if (fGHomeVideosAdapter3 != null) {
                    fGHomeVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.h.c.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            FGSearchFragment.m13626a(FGSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    FGHomeVideosAdapter fGHomeVideosAdapter4 = this.f29840ga;
                    if (fGHomeVideosAdapter4 != null) {
                        recyclerView.setAdapter(fGHomeVideosAdapter4);
                        FGHomeVideosAdapter fGHomeVideosAdapter5 = this.f29840ga;
                        if (fGHomeVideosAdapter5 != null) {
                            fGHomeVideosAdapter5.m31983b(m13643Qa());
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
    public final void m13638Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.h.c.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FGSearchFragment.m13629a(FGSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.h.c.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return FGSearchFragment.m13628a(FGSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    FGSearchFragment fGSearchFragment = FGSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        fGSearchFragment.m13641Sa();
                        fGSearchFragment.m13634Za();
                        fGSearchFragment.m13642Ra();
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
    public final void m13637Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f29839fa);
    }

    /* renamed from: Xa */
    public final View m13636Xa() {
        String str = "没有找到与" + this.f29842ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29842ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29842ia.length() + a, 33);
        TextView textView = this.f29843ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29843ja;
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
    public final void m13635Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m13634Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m13622b(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        Iterable<FGStyle> iterable = (Iterable) ((FGDecryptResponse) it.deserialization(new FGSingleStyle())).getData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(iterable, 10));
        for (FGStyle fGStyle : iterable) {
            arrayList.add(new YaBoHotWord(fGStyle.getName()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m13623a(List<YaBoHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C1832d.f7886a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.h.c.k
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                FGSearchFragment.m13627a(FGSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f29839fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m13620b(FGSearchFragment this$0, List words) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(words, "words");
        this$0.m13623a(words);
    }

    /* renamed from: a */
    public static final CharSequence m13632a(TextView textView, int i, YaBoHotWord yaBoHotWord) {
        return yaBoHotWord.getTitle();
    }

    /* renamed from: a */
    public static final void m13627a(FGSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((YaBoHotWord) obj).getTitle());
            this$0.m13645Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord");
    }

    /* renamed from: a */
    public static final void m13626a(FGSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        FGVideo fGVideo = obj instanceof FGVideo ? (FGVideo) obj : null;
        if (fGVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(fGVideo.getId()), fGVideo.getTitle(), fGVideo.getThumb_cover(), fGVideo.getSource_240(), Platform.FiftyGrey.f31562va, fGVideo.fetchKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m13629a(FGSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m13628a(FGSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m13642Ra();
        this$0.m13645Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m13631a(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        List<FGVideo> list = ((FGSearchResult) ((FGDecryptResponse) it.deserialization(new FGSearchResultType())).getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            boolean z = true;
            if (((FGVideo) obj).getIsfree() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13624a(FGSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        FGHomeVideosAdapter fGHomeVideosAdapter = this$0.f29840ga;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31810h();
            int i = this$0.f29841ha;
            Intrinsics.m3926b(it, "it");
            this$0.m13633a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13625a(FGSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        FGHomeVideosAdapter fGHomeVideosAdapter = this$0.f29840ga;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31810h();
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this$0.f29840ga;
            if (fGHomeVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(fGHomeVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m13633a(int i, List<FGVideo> list) {
        if (list.isEmpty()) {
            FGHomeVideosAdapter fGHomeVideosAdapter = this.f29840ga;
            if (fGHomeVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(fGHomeVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this.f29840ga;
            if (fGHomeVideosAdapter2 != null) {
                fGHomeVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            FGHomeVideosAdapter fGHomeVideosAdapter3 = this.f29840ga;
            if (fGHomeVideosAdapter3 != null) {
                fGHomeVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m13636Xa();
        }
    }
}
