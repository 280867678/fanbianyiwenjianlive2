package com.hex.wanshiwu.v2.nidongde.xiangjiao.search;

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
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListAdapter;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p125K.p131f.C1338f;
import p013c.p059c.p060a.p072g.p077c.p125K.p131f.C1339g;
import p013c.p059c.p060a.p072g.p077c.p125K.p131f.C1340h;
import us.ljj.vip01.C5413R;

/* compiled from: XJSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchFragment */
/* loaded from: classes2.dex */
public final class XJSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31769ea = new Companion(null);

    /* renamed from: ga */
    public XJCategoryListAdapter f31771ga;

    /* renamed from: ha */
    public int f31772ha;

    /* renamed from: ja */
    public TextView f31774ja;
    @NotNull

    /* renamed from: fa */
    public final XJSearchAdapter f31770fa = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31773ia = "";

    /* compiled from: XJSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJSearchFragment m10224a() {
            return new XJSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m10225d(XJSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10256Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10248Va();
        m10247Wa();
        m10249Ua();
        m10254Pa();
    }

    /* renamed from: Na */
    public final void m10256Na() {
        XJApi a = XJApi.f31718a.m10375a();
        if (a != null) {
            this.f31772ha++;
            this.f29027ca.mo5602b(a.m10380a(String.valueOf(this.f31772ha), this.f31773ia).m5687b(C1339g.f7341a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.K.f.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJSearchFragment.m10232a(XJSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.K.f.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJSearchFragment.m10233a(XJSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10255Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31772ha = 0;
        this.f31773ia = obj;
        m10256Na();
        m10250Ta();
        m10245Ya();
    }

    /* renamed from: Pa */
    public final void m10254Pa() {
        if (XJApi.f31718a.m10375a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XJApi a = XJApi.f31718a.m10375a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10379b().m5687b(C1340h.f7342a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.K.f.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJSearchFragment.m10234a(XJSearchFragment.this, (XJTuiJianListModel) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m10253Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31774ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10252Ra() {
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
    public final void m10251Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10250Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10249Ua() {
        this.f31771ga = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        XJCategoryListAdapter xJCategoryListAdapter = this.f31771ga;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31815c(true);
            XJCategoryListAdapter xJCategoryListAdapter2 = this.f31771ga;
            if (xJCategoryListAdapter2 != null) {
                xJCategoryListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.K.f.j
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XJSearchFragment.m10225d(XJSearchFragment.this);
                    }
                });
                XJCategoryListAdapter xJCategoryListAdapter3 = this.f31771ga;
                if (xJCategoryListAdapter3 != null) {
                    xJCategoryListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.f.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XJSearchFragment.m10235a(XJSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XJCategoryListAdapter xJCategoryListAdapter4 = this.f31771ga;
                    if (xJCategoryListAdapter4 != null) {
                        recyclerView.setAdapter(xJCategoryListAdapter4);
                        XJCategoryListAdapter xJCategoryListAdapter5 = this.f31771ga;
                        if (xJCategoryListAdapter5 != null) {
                            xJCategoryListAdapter5.m31983b(m10253Qa());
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
    public final void m10248Va() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.K.f.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XJSearchFragment.m10238a(XJSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((EditText) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.K.f.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XJSearchFragment.m10237a(XJSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XJSearchFragment xJSearchFragment = XJSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xJSearchFragment.m10251Sa();
                        xJSearchFragment.m10244Za();
                        xJSearchFragment.m10252Ra();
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
    public final void m10247Wa() {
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
        ((RecyclerView) view).setAdapter(this.f31770fa);
        this.f31770fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.f.i
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                XJSearchFragment.m10228b(XJSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m10246Xa() {
        String str = "没有找到与" + this.f31773ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31773ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31773ia.length() + a, 33);
        TextView textView = this.f31774ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31774ja;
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
    public final void m10245Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10244Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m10234a(XJSearchFragment this$0, XJTuiJianListModel it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10227c(it);
    }

    /* renamed from: b */
    public static final XJTuiJianListModel m10231b(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XJTuiJianListModel) it.getData();
    }

    /* renamed from: c */
    public final void m10227c(XJTuiJianListModel xJTuiJianListModel) {
        m10230b(xJTuiJianListModel);
        m10240a(xJTuiJianListModel);
    }

    /* renamed from: a */
    public final void m10240a(XJTuiJianListModel xJTuiJianListModel) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(xJTuiJianListModel.getHotwords(), C1338f.f7340a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.K.f.c
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XJSearchFragment.m10236a(XJSearchFragment.this, textView, obj, i);
            }
        });
        XJSearchAdapter xJSearchAdapter = this.f31770fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xJSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public final void m10230b(XJTuiJianListModel xJTuiJianListModel) {
        List<XJVideoModel> hotrows = xJTuiJianListModel.getHotrows();
        ArrayList<XJVideoModel> arrayList = new ArrayList();
        for (Object obj : hotrows) {
            if (true ^ XJUtil.m10219c((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (XJVideoModel xJVideoModel : arrayList) {
                arrayList2.add(new CommonIndexSectionModel(false, xJVideoModel));
            }
            this.f31770fa.m31976b(arrayList2);
        }
    }

    /* renamed from: a */
    public static final CharSequence m10242a(TextView textView, int i, XJTuiJianHotWordModel xJTuiJianHotWordModel) {
        return xJTuiJianHotWordModel.getSchwd();
    }

    /* renamed from: a */
    public static final void m10236a(XJSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((XJTuiJianHotWordModel) obj).getSchwd());
            this$0.m10255Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel");
    }

    /* renamed from: a */
    public static final void m10235a(XJSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
        if (xJVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, null);
        }
    }

    /* renamed from: b */
    public static final void m10228b(XJSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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
    public static final void m10238a(XJSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10237a(XJSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10252Ra();
        this$0.m10255Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10241a(XJResponse it) {
        Intrinsics.m3923c(it, "it");
        List<XJVideoModel> vodrows = ((XJHotListModel) it.getData()).getVodrows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vodrows) {
            if (!XJUtil.m10219c((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10232a(XJSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XJCategoryListAdapter xJCategoryListAdapter = this$0.f31771ga;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31810h();
            int i = this$0.f31772ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10243a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10233a(XJSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XJCategoryListAdapter xJCategoryListAdapter = this$0.f31771ga;
        if (xJCategoryListAdapter != null) {
            xJCategoryListAdapter.m31943r().m31810h();
            XJCategoryListAdapter xJCategoryListAdapter2 = this$0.f31771ga;
            if (xJCategoryListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xJCategoryListAdapter2.m31943r(), false, 1, null);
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
    public final void m10243a(int i, List<XJVideoModel> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ XJUtil.m10219c((XJVideoModel) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            XJCategoryListAdapter xJCategoryListAdapter = this.f31771ga;
            if (xJCategoryListAdapter != null) {
                BaseLoadMoreModule.m31824a(xJCategoryListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            XJCategoryListAdapter xJCategoryListAdapter2 = this.f31771ga;
            if (xJCategoryListAdapter2 != null) {
                xJCategoryListAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!arrayList.isEmpty()) {
            XJCategoryListAdapter xJCategoryListAdapter3 = this.f31771ga;
            if (xJCategoryListAdapter3 != null) {
                xJCategoryListAdapter3.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10246Xa();
        }
    }
}
