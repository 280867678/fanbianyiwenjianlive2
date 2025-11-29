package com.hex.wanshiwu.v2.nidongde.yabo.search;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.v2.nidongde.yabo.YaBoVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.yabo.api.YaBoApi;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSearchResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideo;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p154O.p155a.C1491a;
import p013c.p059c.p060a.p072g.p077c.p154O.p155a.C1496f;
import p013c.p059c.p060a.p072g.p077c.p154O.p155a.C1497g;
import us.ljj.vip01.C5413R;

/* compiled from: YaBoSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchFragment */
/* loaded from: classes2.dex */
public final class YaBoSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32004ea = new Companion(null);

    /* renamed from: ga */
    public YaBoVideosAdapter f32006ga;

    /* renamed from: ha */
    public int f32007ha;

    /* renamed from: ja */
    public TextView f32009ja;
    @NotNull

    /* renamed from: fa */
    public final YaBoSearchAdapter f32005fa = new YaBoSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f32008ia = "";
    @NotNull

    /* renamed from: ka */
    public String f32010ka = "1";
    @NotNull

    /* renamed from: la */
    public Platform f32011la = Platform.Huang_Gua_Shi_Pin;

    /* compiled from: YaBoSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YaBoSearchFragment m9666a(int i) {
            YaBoSearchFragment yaBoSearchFragment = new YaBoSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            yaBoSearchFragment.m38703m(bundle);
            return yaBoSearchFragment;
        }
    }

    /* compiled from: YaBoSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchFragment$WhenMappings */
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32012a;

        static {
            int[] iArr = new int[Platform.values().length];
            iArr[Platform.Huang_Gua_Shi_Pin.ordinal()] = 1;
            f32012a = iArr;
        }
    }

    /* renamed from: d */
    public static final void m9667d(YaBoSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9696Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ya_bo_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9688Va();
        m9687Wa();
        m9689Ua();
        m9694Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String str;
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform"));
            Intrinsics.m3926b(a, "of(platformId)");
            this.f32011la = a;
        }
        if (WhenMappings.f32012a[this.f32011la.ordinal()] == 1) {
            YaBoYuLeParser.f29693a = "9";
            str = YaBoYuLeParser.f29693a;
            Intrinsics.m3926b(str, "{\n                YaBoYuLeParser.siteID = \"9\"\n                YaBoYuLeParser.siteID\n            }");
        } else {
            YaBoYuLeParser.f29693a = "8";
            str = YaBoYuLeParser.f29693a;
            Intrinsics.m3926b(str, "{\n                YaBoYuLeParser.siteID = \"8\"\n                YaBoYuLeParser.siteID\n            }");
        }
        this.f32010ka = str;
    }

    /* renamed from: Na */
    public final void m9696Na() {
        YaBoApi a = YaBoApi.f31992a.m9702a();
        if (a != null) {
            this.f32007ha++;
            CompositeDisposable compositeDisposable = this.f29027ca;
            TreeMap<String, String> commonHeaders = YaBoYuLeParser.f29694b;
            Intrinsics.m3926b(commonHeaders, "commonHeaders");
            String str = this.f32008ia;
            String valueOf = String.valueOf(this.f32007ha);
            String JWT_TOKEN = AppConst.YaBoYuLeConfig.f28987g;
            Intrinsics.m3926b(JWT_TOKEN, "JWT_TOKEN");
            compositeDisposable.mo5602b(a.m9704a(commonHeaders, str, valueOf, JWT_TOKEN, this.f32010ka).m5665a(C1496f.f7512a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.O.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoSearchFragment.m9674a(YaBoSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.O.a.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoSearchFragment.m9675a(YaBoSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9695Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f32007ha = 0;
        this.f32008ia = obj;
        m9696Na();
        m9690Ta();
        m9685Ya();
    }

    /* renamed from: Pa */
    public final void m9694Pa() {
        if (YaBoApi.f31992a.m9702a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            YaBoApi a = YaBoApi.f31992a.m9702a();
            Intrinsics.m3934a(a);
            TreeMap<String, String> commonHeaders = YaBoYuLeParser.f29694b;
            Intrinsics.m3926b(commonHeaders, "commonHeaders");
            compositeDisposable.mo5602b(a.m9707a(commonHeaders).m5665a(C1497g.f7513a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.c.O.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YaBoSearchFragment.m9669b(YaBoSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m9693Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f32009ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9692Ra() {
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
    public final void m9691Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9690Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9689Ua() {
        this.f32006ga = new YaBoVideosAdapter(this, R.layout.yabo_video_item);
        YaBoVideosAdapter yaBoVideosAdapter = this.f32006ga;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31815c(true);
            YaBoVideosAdapter yaBoVideosAdapter2 = this.f32006ga;
            if (yaBoVideosAdapter2 != null) {
                yaBoVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.O.a.k
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YaBoSearchFragment.m9667d(YaBoSearchFragment.this);
                    }
                });
                YaBoVideosAdapter yaBoVideosAdapter3 = this.f32006ga;
                if (yaBoVideosAdapter3 != null) {
                    yaBoVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.O.a.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YaBoSearchFragment.m9676a(YaBoSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    YaBoVideosAdapter yaBoVideosAdapter4 = this.f32006ga;
                    if (yaBoVideosAdapter4 != null) {
                        recyclerView.setAdapter(yaBoVideosAdapter4);
                        YaBoVideosAdapter yaBoVideosAdapter5 = this.f32006ga;
                        if (yaBoVideosAdapter5 != null) {
                            yaBoVideosAdapter5.m31983b(m9693Qa());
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
    public final void m9688Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.O.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YaBoSearchFragment.m9679a(YaBoSearchFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((EditText) (R3 == null ? null : R3.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.O.a.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return YaBoSearchFragment.m9678a(YaBoSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    YaBoSearchFragment yaBoSearchFragment = YaBoSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        yaBoSearchFragment.m9691Sa();
                        yaBoSearchFragment.m9684Za();
                        yaBoSearchFragment.m9692Ra();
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
    public final void m9687Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f32005fa);
        this.f32005fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.O.a.h
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                YaBoSearchFragment.m9670b(YaBoSearchFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: Xa */
    public final View m9686Xa() {
        String str = "没有找到与" + this.f32008ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f32008ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f32008ia.length() + a, 33);
        TextView textView = this.f32009ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f32009ja;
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
    public final void m9685Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9684Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m9672b(YaBoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YaBoHotWordsResponse) it.getResult()).getHot();
    }

    /* renamed from: a */
    public final void m9673a(List<YaBoHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        ((TextView) view.findViewById(R.id.hot_word_tips)).setTextColor(m38807G().getColor(R.color.black));
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(list, C1491a.f7507a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.O.a.l
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                YaBoSearchFragment.m9677a(YaBoSearchFragment.this, textView, obj, i);
            }
        });
        YaBoSearchAdapter yaBoSearchAdapter = this.f32005fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(yaBoSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m9669b(YaBoSearchFragment this$0, List words) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(words, "words");
        this$0.m9673a(words);
    }

    /* renamed from: b */
    public static final void m9670b(YaBoSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            XJVideoModel xJVideoModel = c instanceof XJVideoModel ? (XJVideoModel) c : null;
            if (xJVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final CharSequence m9682a(TextView textView, int i, YaBoHotWord yaBoHotWord) {
        return yaBoHotWord.getTitle();
    }

    /* renamed from: a */
    public static final void m9677a(YaBoSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((YaBoHotWord) obj).getTitle());
            this$0.m9695Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoHotWord");
    }

    /* renamed from: a */
    public static final void m9676a(YaBoSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YaBoVideo yaBoVideo = obj instanceof YaBoVideo ? (YaBoVideo) obj : null;
        if (yaBoVideo != null) {
            if (yaBoVideo.getTag().length() > 0) {
                Object[] array = StringsKt__StringsKt.m3686a((CharSequence) yaBoVideo.getTag(), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    if (true ^ (strArr.length == 0)) {
                        str = strArr[0];
                        VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), yaBoVideo.getUrl(), this$0.f32011la.f31562va, str), false, null);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            str = "";
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), yaBoVideo.getUrl(), this$0.f32011la.f31562va, str), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9679a(YaBoSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9678a(YaBoSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9692Ra();
        this$0.m9695Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9681a(YaBoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YaBoSearchResponse) it.getResult()).getData();
    }

    /* renamed from: a */
    public static final void m9674a(YaBoSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        YaBoVideosAdapter yaBoVideosAdapter = this$0.f32006ga;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31810h();
            int i = this$0.f32007ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9683a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9675a(YaBoSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        YaBoVideosAdapter yaBoVideosAdapter = this$0.f32006ga;
        if (yaBoVideosAdapter != null) {
            yaBoVideosAdapter.m31943r().m31810h();
            YaBoVideosAdapter yaBoVideosAdapter2 = this$0.f32006ga;
            if (yaBoVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yaBoVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9683a(int i, List<YaBoVideo> list) {
        if (list.isEmpty()) {
            YaBoVideosAdapter yaBoVideosAdapter = this.f32006ga;
            if (yaBoVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(yaBoVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            YaBoVideosAdapter yaBoVideosAdapter2 = this.f32006ga;
            if (yaBoVideosAdapter2 != null) {
                yaBoVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            YaBoVideosAdapter yaBoVideosAdapter3 = this.f32006ga;
            if (yaBoVideosAdapter3 != null) {
                yaBoVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9686Xa();
        }
    }
}
