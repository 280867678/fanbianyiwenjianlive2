package com.hex.wanshiwu.v2.nidongde.riye.search;

import android.content.res.ColorStateList;
import android.os.Build;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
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
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideo;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoResponse;
import com.hex.wanshiwu.v2.nidongde.riye.video.RiYeVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import p013c.p059c.p060a.p072g.p077c.p300y.p304d.C2427a;
import p013c.p059c.p060a.p072g.p077c.p300y.p304d.C2428b;
import p013c.p059c.p060a.p072g.p077c.p300y.p304d.C2429c;
import p013c.p059c.p060a.p072g.p077c.p300y.p304d.C2434h;
import us.ljj.vip01.C5413R;

/* compiled from: RiYeSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.search.RiYeSearchFragment */
/* loaded from: classes2.dex */
public final class RiYeSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31195ea = new Companion(null);

    /* renamed from: ga */
    public RiYeVideoAdapter f31197ga;

    /* renamed from: ha */
    public int f31198ha;

    /* renamed from: ja */
    public TextView f31200ja;
    @NotNull

    /* renamed from: fa */
    public final RiYeSearchRecommendAdapter f31196fa = new RiYeSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31199ia = "";

    /* compiled from: RiYeSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.search.RiYeSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RiYeSearchFragment m11411a() {
            return new RiYeSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m11429a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11412d(RiYeSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11444Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11435Wa();
        m11434Xa();
        m11436Va();
        m11437Ua();
        m11442Pa();
    }

    /* renamed from: Na */
    public final void m11444Na() {
        RiYeApi a = RiYeApi.f31168a.m11492a();
        if (a != null) {
            this.f31198ha++;
            this.f29027ca.mo5602b(a.m11495a(this.f31199ia, this.f31198ha).m5665a(C2429c.f8548a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.d.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeSearchFragment.m11421a(RiYeSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.y.d.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeSearchFragment.m11422a(RiYeSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11443Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31198ha = 0;
        this.f31199ia = obj;
        m11444Na();
        m11438Ta();
        m11432Za();
    }

    /* renamed from: Pa */
    public final void m11442Pa() {
        if (RiYeApi.f31168a.m11492a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            RiYeApi a = RiYeApi.f31168a.m11492a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11498a().m5665a(C2427a.f8546a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.d.m
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeSearchFragment.m11415b(RiYeSearchFragment.this, (List) obj);
                }
            }, C2434h.f8553a));
        }
    }

    /* renamed from: Qa */
    public final View m11441Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31200ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11440Ra() {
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
    public final void m11439Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11438Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11437Ua() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m11419a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Va */
    public final void m11436Va() {
        this.f31197ga = new RiYeVideoAdapter(this, R.layout.you_shou_video_item);
        RiYeVideoAdapter riYeVideoAdapter = this.f31197ga;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31815c(true);
            RiYeVideoAdapter riYeVideoAdapter2 = this.f31197ga;
            if (riYeVideoAdapter2 != null) {
                riYeVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.y.d.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        RiYeSearchFragment.m11412d(RiYeSearchFragment.this);
                    }
                });
                RiYeVideoAdapter riYeVideoAdapter3 = this.f31197ga;
                if (riYeVideoAdapter3 != null) {
                    riYeVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.y.d.k
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            RiYeSearchFragment.m11423a(RiYeSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    RiYeVideoAdapter riYeVideoAdapter4 = this.f31197ga;
                    if (riYeVideoAdapter4 != null) {
                        recyclerView.setAdapter(riYeVideoAdapter4);
                        RiYeVideoAdapter riYeVideoAdapter5 = this.f31197ga;
                        if (riYeVideoAdapter5 != null) {
                            riYeVideoAdapter5.m31983b(m11441Qa());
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

    /* renamed from: Wa */
    public final void m11435Wa() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.y.d.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RiYeSearchFragment.m11426a(RiYeSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.you_shou_bg);
        View R3 = m38794R();
        ((RelativeLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.xj_search_container))).setBackgroundResource(R.color.you_shou_bg);
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setBackgroundResource(R.drawable.lsg_shape_search_video);
        if (Build.VERSION.SDK_INT >= 23) {
            View R5 = m38794R();
            ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setCompoundDrawableTintList(ColorStateList.valueOf(m38807G().getColor(R.color.qiyou_indication_selected)));
        }
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.y.d.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return RiYeSearchFragment.m11425a(RiYeSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.riye.search.RiYeSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    RiYeSearchFragment riYeSearchFragment = RiYeSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        riYeSearchFragment.m11439Sa();
                        riYeSearchFragment.m11431_a();
                        riYeSearchFragment.m11440Ra();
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

    /* renamed from: Xa */
    public final void m11434Xa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31196fa);
        this.f31196fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.y.d.d
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                RiYeSearchFragment.m11416b(RiYeSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Ya */
    public final View m11433Ya() {
        String str = "没有找到与" + this.f31199ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31199ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31199ia.length() + a, 33);
        TextView textView = this.f31200ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31200ja;
            if (textView2 != null) {
                return textView2;
            }
            Intrinsics.m3918f("emptyViewContentUI");
            throw null;
        }
        Intrinsics.m3918f("emptyViewContentUI");
        throw null;
    }

    /* renamed from: Za */
    public final void m11432Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: _a */
    public final void m11431_a() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m11420a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "推荐视频获取失败");
    }

    /* renamed from: b */
    public static final List m11418b(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((RiYeVideoResponse) it.getData()).getList();
    }

    /* renamed from: b */
    public static final void m11415b(RiYeSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11414b(it);
    }

    /* renamed from: a */
    public final void m11419a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        TextView textView = (TextView) view.findViewById(R.id.hot_word_tips);
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
        }
        labelsView.m31649a(list, C2428b.f8547a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.y.d.g
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView2, Object obj, int i) {
                RiYeSearchFragment.m11424a(RiYeSearchFragment.this, textView2, obj, i);
            }
        });
        RiYeSearchRecommendAdapter riYeSearchRecommendAdapter = this.f31196fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(riYeSearchRecommendAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public final void m11414b(List<RiYeVideo> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (RiYeVideo riYeVideo : list) {
                arrayList.add(new CommonIndexSectionModel(false, riYeVideo));
            }
            this.f31196fa.m31976b(arrayList);
        }
    }

    /* renamed from: b */
    public static final void m11416b(RiYeSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            RiYeVideo riYeVideo = c instanceof RiYeVideo ? (RiYeVideo) c : null;
            if (riYeVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", Platform.RiYe.f31562va, ""), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m11424a(RiYeSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m11443Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m11423a(RiYeSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        RiYeVideo riYeVideo = obj instanceof RiYeVideo ? (RiYeVideo) obj : null;
        if (riYeVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", Platform.RiYe.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11426a(RiYeSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11425a(RiYeSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11440Ra();
        this$0.m11443Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11428a(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((RiYeVideoResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m11421a(RiYeSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        RiYeVideoAdapter riYeVideoAdapter = this$0.f31197ga;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31810h();
            int i = this$0.f31198ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11430a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11422a(RiYeSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        RiYeVideoAdapter riYeVideoAdapter = this$0.f31197ga;
        if (riYeVideoAdapter != null) {
            riYeVideoAdapter.m31943r().m31810h();
            RiYeVideoAdapter riYeVideoAdapter2 = this$0.f31197ga;
            if (riYeVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(riYeVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m11430a(int i, List<RiYeVideo> list) {
        if (list.isEmpty()) {
            RiYeVideoAdapter riYeVideoAdapter = this.f31197ga;
            if (riYeVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(riYeVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            RiYeVideoAdapter riYeVideoAdapter2 = this.f31197ga;
            if (riYeVideoAdapter2 != null) {
                riYeVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            RiYeVideoAdapter riYeVideoAdapter3 = this.f31197ga;
            if (riYeVideoAdapter3 != null) {
                riYeVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11433Ya();
        }
    }
}
