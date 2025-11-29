package com.hex.wanshiwu.v2.nidongde.xiangyao.search;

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
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoApi;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPActivity;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideosListAdapter;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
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
import p013c.p059c.p060a.p072g.p077c.p132L.p134b.C1356f;
import p013c.p059c.p060a.p072g.p077c.p132L.p134b.C1357g;
import us.ljj.vip01.C5413R;

/* compiled from: XiangYaoDSPSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.search.XiangYaoDSPSearchFragment */
/* loaded from: classes2.dex */
public final class XiangYaoDSPSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31789ea = new Companion(null);

    /* renamed from: ga */
    public XiangYaoDSPVideosListAdapter f31791ga;

    /* renamed from: ha */
    public int f31792ha;

    /* renamed from: ja */
    public TextView f31794ja;
    @NotNull

    /* renamed from: fa */
    public final FGSearchAdapter f31790fa = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31793ia = "";

    /* compiled from: XiangYaoDSPSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.search.XiangYaoDSPSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiangYaoDSPSearchFragment m10159a() {
            return new XiangYaoDSPSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m10172a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m10160d(XiangYaoDSPSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10186Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fg_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10178Va();
        m10177Wa();
        m10179Ua();
        m10184Pa();
    }

    /* renamed from: Na */
    public final void m10186Na() {
        XiangYaoApi a = XiangYaoApi.f31775a.m10213a();
        if (a != null) {
            this.f31792ha++;
            this.f29027ca.mo5602b(XiangYaoApi.DefaultImpls.m10208a(a, (String) null, this.f31793ia, this.f31792ha, (String) null, 9, (Object) null).m5665a(C1356f.f7360a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.L.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiangYaoDSPSearchFragment.m10164a(XiangYaoDSPSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.L.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiangYaoDSPSearchFragment.m10165a(XiangYaoDSPSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10185Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() == 0) {
            ToastUtils.m8718a((CharSequence) "请输入搜索内容");
            return;
        }
        this.f31792ha = 0;
        this.f31793ia = obj;
        m10186Na();
        m10180Ta();
        m10175Ya();
    }

    /* renamed from: Pa */
    public final void m10184Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m10163a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m10183Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31794ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10182Ra() {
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
    public final void m10181Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10180Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10179Ua() {
        this.f31791ga = new XiangYaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this.f31791ga;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31815c(true);
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this.f31791ga;
            if (xiangYaoDSPVideosListAdapter2 != null) {
                xiangYaoDSPVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.L.b.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiangYaoDSPSearchFragment.m10160d(XiangYaoDSPSearchFragment.this);
                    }
                });
                XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter3 = this.f31791ga;
                if (xiangYaoDSPVideosListAdapter3 != null) {
                    xiangYaoDSPVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.L.b.h
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiangYaoDSPSearchFragment.m10166a(XiangYaoDSPSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14510a(2), false, 0, 0, 12, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter4 = this.f31791ga;
                    if (xiangYaoDSPVideosListAdapter4 != null) {
                        recyclerView.setAdapter(xiangYaoDSPVideosListAdapter4);
                        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter5 = this.f31791ga;
                        if (xiangYaoDSPVideosListAdapter5 != null) {
                            xiangYaoDSPVideosListAdapter5.m31983b(m10183Qa());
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
    public final void m10178Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(ResUtil.m8910a(R.color.white));
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.L.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiangYaoDSPSearchFragment.m10169a(XiangYaoDSPSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.L.b.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XiangYaoDSPSearchFragment.m10168a(XiangYaoDSPSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xiangyao.search.XiangYaoDSPSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XiangYaoDSPSearchFragment xiangYaoDSPSearchFragment = XiangYaoDSPSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xiangYaoDSPSearchFragment.m10181Sa();
                        xiangYaoDSPSearchFragment.m10174Za();
                        xiangYaoDSPSearchFragment.m10182Ra();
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
    public final void m10177Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8)));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31790fa);
    }

    /* renamed from: Xa */
    public final View m10176Xa() {
        String str = "没有找到与" + this.f31793ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31793ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31793ia.length() + a, 33);
        TextView textView = this.f31794ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31794ja;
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
    public final void m10175Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10174Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m10163a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(list, C1357g.f7361a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.L.b.b
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XiangYaoDSPSearchFragment.m10167a(XiangYaoDSPSearchFragment.this, textView, obj, i);
            }
        });
        FGSearchAdapter fGSearchAdapter = this.f31790fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(fGSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10167a(XiangYaoDSPSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10185Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m10166a(XiangYaoDSPSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiangYaoVideo xiangYaoVideo = obj instanceof XiangYaoVideo ? (XiangYaoVideo) obj : null;
        if (xiangYaoVideo != null) {
            XiangYaoDSPActivity.Companion companion = XiangYaoDSPActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m10151a(Ca, Platform.XiangYao.f31561ua, 3, this$0.f31793ia, xiangYaoVideo.getId(), xiangYaoVideo.getVideoPage()));
        }
    }

    /* renamed from: a */
    public static final void m10169a(XiangYaoDSPSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10168a(XiangYaoDSPSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10182Ra();
        this$0.m10185Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10171a(XiangYaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiangYaoRecommendVideosResponse) it.getData()).getData();
    }

    /* renamed from: a */
    public static final void m10164a(XiangYaoDSPSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this$0.f31791ga;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31810h();
            int i = this$0.f31792ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10173a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10165a(XiangYaoDSPSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this$0.f31791ga;
        if (xiangYaoDSPVideosListAdapter != null) {
            xiangYaoDSPVideosListAdapter.m31943r().m31810h();
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this$0.f31791ga;
            if (xiangYaoDSPVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiangYaoDSPVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m10173a(int i, List<XiangYaoVideo> list) {
        if (list.isEmpty()) {
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter = this.f31791ga;
            if (xiangYaoDSPVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(xiangYaoDSPVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i == 1) {
            XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter2 = this.f31791ga;
            if (xiangYaoDSPVideosListAdapter2 != null) {
                xiangYaoDSPVideosListAdapter2.m31976b(list);
                if (list.isEmpty()) {
                    m10176Xa();
                    return;
                }
                return;
            }
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
        XiangYaoDSPVideosListAdapter xiangYaoDSPVideosListAdapter3 = this.f31791ga;
        if (xiangYaoDSPVideosListAdapter3 != null) {
            xiangYaoDSPVideosListAdapter3.m31986a((Collection) list);
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }
}
