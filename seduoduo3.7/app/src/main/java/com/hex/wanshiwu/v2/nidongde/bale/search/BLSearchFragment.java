package com.hex.wanshiwu.v2.nidongde.bale.search;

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
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWord;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideoListResponse;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchAdapter;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p195c.p198c.C1757b;
import p013c.p059c.p060a.p072g.p077c.p195c.p198c.C1759d;
import p013c.p059c.p060a.p072g.p077c.p195c.p198c.C1763h;
import p013c.p059c.p060a.p072g.p077c.p195c.p198c.C1767l;
import us.ljj.vip01.C5413R;

/* compiled from: BLSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.search.BLSearchFragment */
/* loaded from: classes2.dex */
public final class BLSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29505ea = new Companion(null);

    /* renamed from: ga */
    public BLSearchListAdapter f29507ga;

    /* renamed from: ha */
    public int f29508ha;

    /* renamed from: ja */
    public TextView f29510ja;
    @NotNull

    /* renamed from: fa */
    public final XJSearchAdapter f29506fa = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f29509ia = "";

    /* compiled from: BLSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.search.BLSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLSearchFragment m13982a() {
            return new BLSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m13983d(BLSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14012Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.bl_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14004Va();
        m14003Wa();
        m14005Ua();
        m14010Pa();
    }

    /* renamed from: Na */
    public final void m14012Na() {
        BLApi a = BLApi.f29470a.m14062a();
        if (a != null) {
            this.f29508ha++;
            this.f29027ca.mo5602b(a.m14066a(this.f29509ia, this.f29508ha).m5687b(C1757b.f7800a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.c.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLSearchFragment.m13989a(BLSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.c.c.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLSearchFragment.m13990a(BLSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m14011Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29508ha = 0;
        this.f29509ia = obj;
        m14012Na();
        m14006Ta();
        m14001Ya();
    }

    /* renamed from: Pa */
    public final void m14010Pa() {
        if (BLApi.f29470a.m14062a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            BLApi a = BLApi.f29470a.m14062a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14065b().m5687b(C1767l.f7810a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.c.c.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLSearchFragment.m13988a(BLSearchFragment.this, (Set) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m14009Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29510ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m14008Ra() {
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
    public final void m14007Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m14006Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m14005Ua() {
        this.f29507ga = new BLSearchListAdapter(this, R.layout.bl_video_item);
        BLSearchListAdapter bLSearchListAdapter = this.f29507ga;
        if (bLSearchListAdapter != null) {
            bLSearchListAdapter.m31943r().m31815c(true);
            BLSearchListAdapter bLSearchListAdapter2 = this.f29507ga;
            if (bLSearchListAdapter2 != null) {
                bLSearchListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.c.c.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        BLSearchFragment.m13983d(BLSearchFragment.this);
                    }
                });
                BLSearchListAdapter bLSearchListAdapter3 = this.f29507ga;
                if (bLSearchListAdapter3 != null) {
                    bLSearchListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.c.c.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            BLSearchFragment.m13991a(BLSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    BLSearchListAdapter bLSearchListAdapter4 = this.f29507ga;
                    if (bLSearchListAdapter4 != null) {
                        recyclerView.setAdapter(bLSearchListAdapter4);
                        BLSearchListAdapter bLSearchListAdapter5 = this.f29507ga;
                        if (bLSearchListAdapter5 != null) {
                            bLSearchListAdapter5.m31983b(m14009Qa());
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
    public final void m14004Va() {
        View R = m38794R();
        View view = null;
        TextView textView = (TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn));
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.c.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BLSearchFragment.m13994a(BLSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((EditText) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.c.c.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return BLSearchFragment.m13993a(BLSearchFragment.this, textView2, i, keyEvent);
            }
        });
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.bale.search.BLSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    BLSearchFragment bLSearchFragment = BLSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        bLSearchFragment.m14007Sa();
                        bLSearchFragment.m14000Za();
                        bLSearchFragment.m14008Ra();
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
    public final void m14003Wa() {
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
        ((RecyclerView) view).setAdapter(this.f29506fa);
        this.f29506fa.m31992a(C1763h.f7806a);
    }

    /* renamed from: Xa */
    public final View m14002Xa() {
        String str = "没有找到与" + this.f29509ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29509ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29509ia.length() + a, 33);
        TextView textView = this.f29510ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29510ja;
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
    public final void m14001Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m14000Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m13988a(BLSearchFragment this$0, Set it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13987a(_Collections.m4189c((Collection) it));
    }

    /* renamed from: b */
    public static final Set m13986b(BLResponse it) {
        Intrinsics.m3923c(it, "it");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(((BLHotWordsResponse) it.getResult()).getHot());
        linkedHashSet.addAll(((BLHotWordsResponse) it.getResult()).getRecommend());
        return linkedHashSet;
    }

    /* renamed from: a */
    public final void m13987a(List<BLHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setBackgroundResource(R.color.bl_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C1759d.f7802a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.c.c.k
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                BLSearchFragment.m13992a(BLSearchFragment.this, textView, obj, i);
            }
        });
        XJSearchAdapter xJSearchAdapter = this.f29506fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xJSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final CharSequence m13998a(TextView textView, int i, BLHotWord bLHotWord) {
        return bLHotWord.getTitle();
    }

    /* renamed from: a */
    public static final void m13992a(BLSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((BLHotWord) obj).getTitle());
            this$0.m14011Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.bale.api.model.BLHotWord");
    }

    /* renamed from: a */
    public static final void m13997a(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof XJVideoModel) {
                xJVideoModel = (XJVideoModel) c;
            }
            if (xJVideoModel == null) {
            }
        }
    }

    /* renamed from: a */
    public static final void m13991a(BLSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
        if (bLVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", Platform.Bala.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m13994a(BLSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m13993a(BLSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m14008Ra();
        this$0.m14011Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m13996a(BLResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((BLVideoListResponse) it.getResult()).getData();
    }

    /* renamed from: a */
    public static final void m13989a(BLSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        BLSearchListAdapter bLSearchListAdapter = this$0.f29507ga;
        if (bLSearchListAdapter != null) {
            bLSearchListAdapter.m31943r().m31810h();
            int i = this$0.f29508ha;
            Intrinsics.m3926b(it, "it");
            this$0.m13999a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13990a(BLSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        BLSearchListAdapter bLSearchListAdapter = this$0.f29507ga;
        if (bLSearchListAdapter != null) {
            bLSearchListAdapter.m31943r().m31810h();
            BLSearchListAdapter bLSearchListAdapter2 = this$0.f29507ga;
            if (bLSearchListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(bLSearchListAdapter2.m31943r(), false, 1, null);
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
    public final void m13999a(int i, List<BLVideo> list) {
        if (list.isEmpty()) {
            BLSearchListAdapter bLSearchListAdapter = this.f29507ga;
            if (bLSearchListAdapter != null) {
                BaseLoadMoreModule.m31824a(bLSearchListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            BLSearchListAdapter bLSearchListAdapter2 = this.f29507ga;
            if (bLSearchListAdapter2 != null) {
                bLSearchListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            BLSearchListAdapter bLSearchListAdapter3 = this.f29507ga;
            if (bLSearchListAdapter3 != null) {
                bLSearchListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m14002Xa();
        }
    }
}
