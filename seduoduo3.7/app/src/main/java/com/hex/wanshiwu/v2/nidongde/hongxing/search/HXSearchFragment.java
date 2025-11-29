package com.hex.wanshiwu.v2.nidongde.hongxing.search;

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
import android.widget.TextView;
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
import com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.v2.nidongde.hongxing.category.HXCategoryListAdapter;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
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
import p013c.p059c.p060a.p072g.p077c.p220j.p224d.C1898a;
import p013c.p059c.p060a.p072g.p077c.p220j.p224d.C1899b;
import p013c.p059c.p060a.p072g.p077c.p220j.p224d.C1906i;
import us.ljj.vip01.C5413R;

/* compiled from: HXSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.search.HXSearchFragment */
/* loaded from: classes2.dex */
public final class HXSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29953ea = new Companion(null);

    /* renamed from: ga */
    public HXCategoryListAdapter f29955ga;

    /* renamed from: ha */
    public int f29956ha;

    /* renamed from: ja */
    public TextView f29958ja;
    @NotNull

    /* renamed from: fa */
    public final HXSearchAdapter f29954fa = new HXSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f29957ia = "";

    /* compiled from: HXSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.search.HXSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXSearchFragment m13330a() {
            return new HXSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m13348a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m13331d(HXSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13362Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13354Va();
        m13353Wa();
        m13355Ua();
        m13360Pa();
    }

    /* renamed from: Na */
    public final void m13362Na() {
        HXApi a = HXApi.f29912a.m13434a();
        if (a != null) {
            this.f29956ha++;
            this.f29027ca.mo5602b(a.m13437a(new HXSearchRequest(this.f29957ia, String.valueOf(this.f29956ha), null, 4, null)).m5687b(C1899b.f7960a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.j.d.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXSearchFragment.m13338a(HXSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.j.d.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXSearchFragment.m13339a(HXSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m13361Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29956ha = 0;
        this.f29957ia = obj;
        m13362Na();
        m13356Ta();
        m13351Ya();
    }

    /* renamed from: Pa */
    public final void m13360Pa() {
        if (HXApi.f29912a.m13434a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            HXApi a = HXApi.f29912a.m13434a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13436b().m5687b(C1898a.f7959a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.j.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXSearchFragment.m13340a(HXSearchFragment.this, (HXSearchTuiJianResponse) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m13359Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29958ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m13358Ra() {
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
    public final void m13357Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m13356Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m13355Ua() {
        this.f29955ga = new HXCategoryListAdapter(this, R.layout.xj_video_item);
        HXCategoryListAdapter hXCategoryListAdapter = this.f29955ga;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31815c(true);
            HXCategoryListAdapter hXCategoryListAdapter2 = this.f29955ga;
            if (hXCategoryListAdapter2 != null) {
                hXCategoryListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.j.d.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HXSearchFragment.m13331d(HXSearchFragment.this);
                    }
                });
                HXCategoryListAdapter hXCategoryListAdapter3 = this.f29955ga;
                if (hXCategoryListAdapter3 != null) {
                    hXCategoryListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.d.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HXSearchFragment.m13341a(HXSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    HXCategoryListAdapter hXCategoryListAdapter4 = this.f29955ga;
                    if (hXCategoryListAdapter4 != null) {
                        recyclerView.setAdapter(hXCategoryListAdapter4);
                        HXCategoryListAdapter hXCategoryListAdapter5 = this.f29955ga;
                        if (hXCategoryListAdapter5 != null) {
                            hXCategoryListAdapter5.m31983b(m13359Qa());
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
    public final void m13354Va() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.j.d.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HXSearchFragment.m13344a(HXSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((EditText) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.j.d.l
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return HXSearchFragment.m13343a(HXSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.search.HXSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    HXSearchFragment hXSearchFragment = HXSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        hXSearchFragment.m13357Sa();
                        hXSearchFragment.m13350Za();
                        hXSearchFragment.m13358Ra();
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
    public final void m13353Wa() {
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
        ((RecyclerView) view).setAdapter(this.f29954fa);
        this.f29954fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.d.d
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HXSearchFragment.m13334b(HXSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m13352Xa() {
        String str = "没有找到与" + this.f29957ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29957ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29957ia.length() + a, 33);
        TextView textView = this.f29958ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29958ja;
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
    public final void m13351Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m13350Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m13340a(HXSearchFragment this$0, HXSearchTuiJianResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13333c(it);
    }

    /* renamed from: b */
    public static final HXSearchTuiJianResponse m13337b(HXResponse it) {
        Intrinsics.m3923c(it, "it");
        return (HXSearchTuiJianResponse) it.getData();
    }

    /* renamed from: c */
    public final void m13333c(HXSearchTuiJianResponse hXSearchTuiJianResponse) {
        m13336b(hXSearchTuiJianResponse);
        m13346a(hXSearchTuiJianResponse);
    }

    /* renamed from: a */
    public final void m13346a(HXSearchTuiJianResponse hXSearchTuiJianResponse) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(hXSearchTuiJianResponse.getKey_words(), C1906i.f7967a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.j.d.e
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                HXSearchFragment.m13342a(HXSearchFragment.this, textView, obj, i);
            }
        });
        HXSearchAdapter hXSearchAdapter = this.f29954fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hXSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public final void m13336b(HXSearchTuiJianResponse hXSearchTuiJianResponse) {
        List<HXVideo> hot_list = hXSearchTuiJianResponse.getHot_list();
        if (!hot_list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (HXVideo hXVideo : hot_list) {
                arrayList.add(new CommonIndexSectionModel(false, hXVideo));
            }
            this.f29954fa.m31976b(arrayList);
        }
    }

    /* renamed from: a */
    public static final void m13342a(HXSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m13361Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: b */
    public static final void m13334b(HXSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            HXVideo hXVideo = c instanceof HXVideo ? (HXVideo) c : null;
            if (hXVideo != null) {
                String b = RandomKeywords.m14654b();
                List<String> video_tag = hXVideo.getVideo_tag();
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, (video_tag == null || (str = (String) _Collections.m4186e((List<? extends Object>) video_tag)) == null) ? b : str), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m13341a(HXSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
        if (hXVideo != null) {
            String b = RandomKeywords.m14654b();
            List<String> video_tag = hXVideo.getVideo_tag();
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, (video_tag == null || (str = (String) _Collections.m4186e((List<? extends Object>) video_tag)) == null) ? b : str), false, null);
        }
    }

    /* renamed from: a */
    public static final void m13344a(HXSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m13343a(HXSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m13358Ra();
        this$0.m13361Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m13347a(HXResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m13338a(HXSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        HXCategoryListAdapter hXCategoryListAdapter = this$0.f29955ga;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31810h();
            int i = this$0.f29956ha;
            Intrinsics.m3926b(it, "it");
            this$0.m13349a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13339a(HXSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        HXCategoryListAdapter hXCategoryListAdapter = this$0.f29955ga;
        if (hXCategoryListAdapter != null) {
            hXCategoryListAdapter.m31943r().m31810h();
            HXCategoryListAdapter hXCategoryListAdapter2 = this$0.f29955ga;
            if (hXCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hXCategoryListAdapter2.m31943r(), false, 1, null);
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
    public final void m13349a(int i, List<HXVideo> list) {
        if (list.isEmpty()) {
            HXCategoryListAdapter hXCategoryListAdapter = this.f29955ga;
            if (hXCategoryListAdapter != null) {
                BaseLoadMoreModule.m31824a(hXCategoryListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            HXCategoryListAdapter hXCategoryListAdapter2 = this.f29955ga;
            if (hXCategoryListAdapter2 != null) {
                hXCategoryListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            HXCategoryListAdapter hXCategoryListAdapter3 = this.f29955ga;
            if (hXCategoryListAdapter3 != null) {
                hXCategoryListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m13352Xa();
        }
    }
}
