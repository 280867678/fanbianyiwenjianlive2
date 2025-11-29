package com.hex.wanshiwu.v2.nidongde.yingtao.search;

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
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.hex.wanshiwu.v2.nidongde.yingtao.video.YTVideosAdapter;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p159Q.p162c.C1534c;
import p013c.p059c.p060a.p072g.p077c.p159Q.p162c.C1536e;
import p013c.p059c.p060a.p072g.p077c.p159Q.p162c.C1543l;
import p013c.p059c.p060a.p072g.p077c.p159Q.p162c.C1544m;
import us.ljj.vip01.C5413R;

/* compiled from: YTSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.search.YTSearchFragment */
/* loaded from: classes2.dex */
public final class YTSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32061ea = new Companion(null);

    /* renamed from: ga */
    public YTVideosAdapter f32063ga;

    /* renamed from: ha */
    public int f32064ha;

    /* renamed from: ja */
    public TextView f32066ja;
    @NotNull

    /* renamed from: fa */
    public final YTSearchAdapter f32062fa = new YTSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);
    @NotNull

    /* renamed from: ia */
    public String f32065ia = "";

    /* compiled from: YTSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.search.YTSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YTSearchFragment m9555a() {
            return new YTSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m9574a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m9556d(YTSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9588Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.zyd_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9580Va();
        m9579Wa();
        m9581Ua();
        m9586Pa();
    }

    /* renamed from: Na */
    public final void m9588Na() {
        YTApi a = YTApi.f32039a.m9624a();
        if (a != null) {
            this.f32064ha++;
            this.f29027ca.mo5602b(YTApi.DefaultImpls.m9620a(a, null, null, this.f32065ia, null, null, null, null, String.valueOf(this.f32064ha), null, null, 891, null).m5665a(C1543l.f7565a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.Q.c.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YTSearchFragment.m9566a(YTSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.Q.c.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YTSearchFragment.m9567a(YTSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9587Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f32064ha = 0;
        this.f32065ia = obj;
        m9588Na();
        m9582Ta();
        m9577Ya();
    }

    /* renamed from: Pa */
    public final void m9586Pa() {
        if (YTApi.f32039a.m9624a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            YTApi a = YTApi.f32039a.m9624a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(YTApi.DefaultImpls.m9620a(a, null, null, null, null, null, "hot", null, "1", null, null, 863, null).m5665a(C1544m.f7566a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.Q.c.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YTSearchFragment.m9560b(YTSearchFragment.this, (List) obj);
                }
            }, C1536e.f7558a));
        }
    }

    /* renamed from: Qa */
    public final View m9585Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f32066ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9584Ra() {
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
    public final void m9583Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9582Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9581Ua() {
        this.f32063ga = new YTVideosAdapter(this, R.layout.lt_gc_video_item);
        YTVideosAdapter yTVideosAdapter = this.f32063ga;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31815c(true);
            YTVideosAdapter yTVideosAdapter2 = this.f32063ga;
            if (yTVideosAdapter2 != null) {
                yTVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.Q.c.k
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YTSearchFragment.m9556d(YTSearchFragment.this);
                    }
                });
                YTVideosAdapter yTVideosAdapter3 = this.f32063ga;
                if (yTVideosAdapter3 != null) {
                    yTVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.Q.c.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YTSearchFragment.m9568a(YTSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    YTVideosAdapter yTVideosAdapter4 = this.f32063ga;
                    if (yTVideosAdapter4 != null) {
                        recyclerView.setAdapter(yTVideosAdapter4);
                        YTVideosAdapter yTVideosAdapter5 = this.f32063ga;
                        if (yTVideosAdapter5 != null) {
                            yTVideosAdapter5.m31983b(m9585Qa());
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
    public final void m9580Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.zyd_search_container)).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R5 = m38794R();
        ((TextView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.Q.c.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YTSearchFragment.m9571a(YTSearchFragment.this, view2);
            }
        });
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.Q.c.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return YTSearchFragment.m9570a(YTSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.yingtao.search.YTSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    YTSearchFragment yTSearchFragment = YTSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        yTSearchFragment.m9583Sa();
                        yTSearchFragment.m9576Za();
                        yTSearchFragment.m9584Ra();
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
    public final void m9579Wa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f32062fa);
        this.f32062fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.Q.c.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                YTSearchFragment.m9561b(YTSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m9578Xa() {
        String str = "没有找到与" + this.f32065ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f32065ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f32065ia.length() + a, 33);
        TextView textView = this.f32066ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f32066ja;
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
    public final void m9577Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9576Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m9565a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热词获取失败");
    }

    /* renamed from: b */
    public static final List m9563b(YTResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: c */
    public final void m9557c(List<YTVideo> list) {
        m9559b(list);
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m9564a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: b */
    public static final void m9560b(YTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9557c(it);
    }

    /* renamed from: a */
    public final void m9564a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(list, C1534c.f7556a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.Q.c.h
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                YTSearchFragment.m9569a(YTSearchFragment.this, textView, obj, i);
            }
        });
        YTSearchAdapter yTSearchAdapter = this.f32062fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(yTSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public final void m9559b(List<YTVideo> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
        for (YTVideo yTVideo : list) {
            arrayList.add(new CommonIndexSectionModel(false, yTVideo));
        }
        this.f32062fa.m31976b(arrayList);
    }

    /* renamed from: a */
    public static final void m9569a(YTSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m9587Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: b */
    public static final void m9561b(YTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            YTVideo yTVideo = c instanceof YTVideo ? (YTVideo) c : null;
            if (yTVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", Platform.YT.f31562va, String.valueOf(yTVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m9568a(YTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YTVideo yTVideo = obj instanceof YTVideo ? (YTVideo) obj : null;
        if (yTVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", Platform.YT.f31562va, String.valueOf(yTVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9571a(YTSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9570a(YTSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9584Ra();
        this$0.m9587Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9573a(YTResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m9566a(YTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        YTVideosAdapter yTVideosAdapter = this$0.f32063ga;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31810h();
            int i = this$0.f32064ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9575a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9567a(YTSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        YTVideosAdapter yTVideosAdapter = this$0.f32063ga;
        if (yTVideosAdapter != null) {
            yTVideosAdapter.m31943r().m31810h();
            YTVideosAdapter yTVideosAdapter2 = this$0.f32063ga;
            if (yTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9575a(int i, List<YTVideo> list) {
        if (list.isEmpty()) {
            YTVideosAdapter yTVideosAdapter = this.f32063ga;
            if (yTVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(yTVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            YTVideosAdapter yTVideosAdapter2 = this.f32063ga;
            if (yTVideosAdapter2 != null) {
                yTVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            YTVideosAdapter yTVideosAdapter3 = this.f32063ga;
            if (yTVideosAdapter3 != null) {
                yTVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9578Xa();
        }
    }
}
