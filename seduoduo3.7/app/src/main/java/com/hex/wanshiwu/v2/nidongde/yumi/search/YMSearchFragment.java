package com.hex.wanshiwu.v2.nidongde.yumi.search;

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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi;
import com.hex.wanshiwu.v2.nidongde.yumi.category.YuMiCategoryVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.yumi.util.YuMiHandler;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p169S.p171b.C1592d;
import p013c.p059c.p060a.p072g.p077c.p169S.p171b.C1598j;
import p013c.p059c.p060a.p072g.p077c.p169S.p171b.C1600l;
import us.ljj.vip01.C5413R;

/* compiled from: YMSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.search.YMSearchFragment */
/* loaded from: classes2.dex */
public final class YMSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32135ea = new Companion(null);

    /* renamed from: ga */
    public YuMiCategoryVideosAdapter f32137ga;

    /* renamed from: ha */
    public int f32138ha;

    /* renamed from: ja */
    public TextView f32140ja;
    @NotNull

    /* renamed from: fa */
    public final XJSearchAdapter f32136fa = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f32139ia = "";

    /* compiled from: YMSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.search.YMSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YMSearchFragment m9332a() {
            return new YMSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m9333d(YMSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9364Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9356Va();
        m9355Wa();
        m9357Ua();
        m9362Pa();
    }

    /* renamed from: Na */
    public final void m9364Na() {
        YuMiApi a = YuMiApi.f32113a.m9418a();
        if (a != null) {
            this.f32138ha++;
            this.f29027ca.mo5602b(a.m9421a(String.valueOf(this.f32138ha), this.f32139ia, "40b90322", "c9f7717eee8c7869").m5687b(C1598j.f7626a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.S.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YMSearchFragment.m9340a(YMSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.S.b.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YMSearchFragment.m9341a(YMSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9363Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f32138ha = 0;
        this.f32139ia = obj;
        m9364Na();
        m9358Ta();
        m9353Ya();
    }

    /* renamed from: Pa */
    public final void m9362Pa() {
        if (YuMiApi.f32113a.m9418a() != null) {
            String a = Intrinsics.m3930a(AppConst.YuMiConfig.f28997a, (Object) "/search?page=1&serial=40b90322&s_device_id=c9f7717eee8c7869");
            CompositeDisposable compositeDisposable = this.f29027ca;
            YuMiApi a2 = YuMiApi.f32113a.m9418a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m9419c(a).m5687b(C1600l.f7628a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.S.b.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YMSearchFragment.m9342a(YMSearchFragment.this, (XJTuiJianListModel) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m9361Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f32140ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9360Ra() {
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
    public final void m9359Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9358Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9357Ua() {
        this.f32137ga = new YuMiCategoryVideosAdapter(this, R.layout.ym_video_item);
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this.f32137ga;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31815c(true);
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this.f32137ga;
            if (yuMiCategoryVideosAdapter2 != null) {
                yuMiCategoryVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.S.b.k
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YMSearchFragment.m9333d(YMSearchFragment.this);
                    }
                });
                YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter3 = this.f32137ga;
                if (yuMiCategoryVideosAdapter3 != null) {
                    yuMiCategoryVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.S.b.f
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YMSearchFragment.m9343a(YMSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter4 = this.f32137ga;
                    if (yuMiCategoryVideosAdapter4 != null) {
                        recyclerView.setAdapter(yuMiCategoryVideosAdapter4);
                        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter5 = this.f32137ga;
                        if (yuMiCategoryVideosAdapter5 != null) {
                            yuMiCategoryVideosAdapter5.m31983b(m9361Qa());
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
    public final void m9356Va() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.b.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YMSearchFragment.m9346a(YMSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((EditText) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.S.b.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return YMSearchFragment.m9345a(YMSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.yumi.search.YMSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    YMSearchFragment yMSearchFragment = YMSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        yMSearchFragment.m9359Sa();
                        yMSearchFragment.m9352Za();
                        yMSearchFragment.m9360Ra();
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
    public final void m9355Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f32136fa);
        this.f32136fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.S.b.e
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                YMSearchFragment.m9336b(YMSearchFragment.this, baseQuickAdapter, view2, i);
            }
        });
    }

    /* renamed from: Xa */
    public final View m9354Xa() {
        String str = "没有找到与" + this.f32139ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f32139ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f32139ia.length() + a, 33);
        TextView textView = this.f32140ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f32140ja;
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
    public final void m9353Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9352Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m9342a(YMSearchFragment this$0, XJTuiJianListModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9335c(it);
    }

    /* renamed from: b */
    public static final XJTuiJianListModel m9339b(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XJTuiJianListModel) it.getData();
    }

    /* renamed from: c */
    public final void m9335c(XJTuiJianListModel xJTuiJianListModel) {
        m9338b(xJTuiJianListModel);
        m9348a(xJTuiJianListModel);
    }

    /* renamed from: a */
    public final void m9348a(XJTuiJianListModel xJTuiJianListModel) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(xJTuiJianListModel.getHotwords(), C1592d.f7620a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.S.b.a
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                YMSearchFragment.m9344a(YMSearchFragment.this, textView, obj, i);
            }
        });
        XJSearchAdapter xJSearchAdapter = this.f32136fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xJSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public final void m9338b(XJTuiJianListModel xJTuiJianListModel) {
        List<XJVideoModel> hotrows = xJTuiJianListModel.getHotrows();
        if (!hotrows.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (XJVideoModel xJVideoModel : hotrows) {
                arrayList.add(new CommonIndexSectionModel(false, xJVideoModel));
            }
            this.f32136fa.m31976b(arrayList);
        }
    }

    /* renamed from: a */
    public static final CharSequence m9350a(TextView textView, int i, XJTuiJianHotWordModel xJTuiJianHotWordModel) {
        return xJTuiJianHotWordModel.getSchwd();
    }

    /* renamed from: a */
    public static final void m9344a(YMSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((XJTuiJianHotWordModel) obj).getSchwd());
            this$0.m9363Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel");
    }

    /* renamed from: b */
    public static final void m9336b(YMSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            XJVideoModel xJVideoModel = c instanceof XJVideoModel ? (XJVideoModel) c : null;
            if (xJVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(YuMiHandler.f32141a.m9331a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.YU_MI_SHI_PIN.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m9343a(YMSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(YuMiHandler.f32141a.m9331a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.YU_MI_SHI_PIN.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9346a(YMSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9345a(YMSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9360Ra();
        this$0.m9363Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9349a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XJHotListModel) it.getData()).getVodrows();
    }

    /* renamed from: a */
    public static final void m9340a(YMSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this$0.f32137ga;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31810h();
            int i = this$0.f32138ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9351a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9341a(YMSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this$0.f32137ga;
        if (yuMiCategoryVideosAdapter != null) {
            yuMiCategoryVideosAdapter.m31943r().m31810h();
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this$0.f32137ga;
            if (yuMiCategoryVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(yuMiCategoryVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9351a(int i, List<XJVideoModel> list) {
        if (list.isEmpty()) {
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter = this.f32137ga;
            if (yuMiCategoryVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(yuMiCategoryVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter2 = this.f32137ga;
            if (yuMiCategoryVideosAdapter2 != null) {
                yuMiCategoryVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            YuMiCategoryVideosAdapter yuMiCategoryVideosAdapter3 = this.f32137ga;
            if (yuMiCategoryVideosAdapter3 != null) {
                yuMiCategoryVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9354Xa();
        }
    }
}
