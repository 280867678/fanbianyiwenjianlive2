package com.hex.wanshiwu.v2.nidongde.smt.search;

import android.os.IBinder;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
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
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HQSearchTuiJianAdapter;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTHotWordItem;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTHotWordResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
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
import p013c.p059c.p060a.p072g.p077c.p082B.p086d.C1122a;
import p013c.p059c.p060a.p072g.p077c.p082B.p086d.C1124c;
import p013c.p059c.p060a.p072g.p077c.p082B.p086d.C1132k;
import p013c.p059c.p060a.p072g.p077c.p082B.p086d.C1133l;
import us.ljj.vip01.C5413R;

/* compiled from: SMTSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.search.SMTSearchFragment */
/* loaded from: classes2.dex */
public final class SMTSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31332ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f31333fa;

    /* renamed from: ha */
    public SMTVideosListAdapter f31335ha;

    /* renamed from: ia */
    public int f31336ia;

    /* renamed from: ka */
    public TextView f31338ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f31334ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f31337ja = "";

    /* compiled from: SMTSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.search.SMTSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTSearchFragment m11106a() {
            return new SMTSearchFragment();
        }
    }

    public SMTSearchFragment() {
        String simpleName = SMTSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "SMTSearchFragment::class.java.simpleName");
        this.f31333fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m11122a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11107d(SMTSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11136Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11128Va();
        m11127Wa();
        m11129Ua();
        m11134Pa();
    }

    /* renamed from: Na */
    public final void m11136Na() {
        SMTApi a = SMTApi.f31310a.m11173a();
        if (a != null) {
            this.f31336ia++;
            KSRequest a2 = SMTHandler.f31349a.m11069a(this.f31337ja, this.f31336ia);
            this.f29027ca.mo5602b(a.m11183a(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C1133l.f7108a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTSearchFragment.m11114a(SMTSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.d.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTSearchFragment.m11115a(SMTSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11135Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31336ia = 0;
        this.f31337ja = obj;
        m11136Na();
        m11130Ta();
        m11125Ya();
    }

    /* renamed from: Pa */
    public final void m11134Pa() {
        if (SMTApi.f31310a.m11173a() != null) {
            KSRequest a = SMTHandler.f31349a.m11075a();
            CompositeDisposable compositeDisposable = this.f29027ca;
            SMTApi a2 = SMTApi.f31310a.m11173a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m11175h(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C1132k.f7107a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.d.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTSearchFragment.m11109b(SMTSearchFragment.this, (List) obj);
                }
            }, C1124c.f7099a));
        }
    }

    /* renamed from: Qa */
    public final View m11133Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31338ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11132Ra() {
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
    public final void m11131Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11130Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11129Ua() {
        this.f31335ha = new SMTVideosListAdapter(this, R.layout.smt_video_item);
        SMTVideosListAdapter sMTVideosListAdapter = this.f31335ha;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31815c(true);
            SMTVideosListAdapter sMTVideosListAdapter2 = this.f31335ha;
            if (sMTVideosListAdapter2 != null) {
                sMTVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.B.d.j
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        SMTSearchFragment.m11107d(SMTSearchFragment.this);
                    }
                });
                SMTVideosListAdapter sMTVideosListAdapter3 = this.f31335ha;
                if (sMTVideosListAdapter3 != null) {
                    sMTVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.B.d.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            SMTSearchFragment.m11116a(SMTSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new LinearLayoutManager(m38810Ea()));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4), 0, 4, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    SMTVideosListAdapter sMTVideosListAdapter4 = this.f31335ha;
                    if (sMTVideosListAdapter4 != null) {
                        recyclerView.setAdapter(sMTVideosListAdapter4);
                        SMTVideosListAdapter sMTVideosListAdapter5 = this.f31335ha;
                        if (sMTVideosListAdapter5 != null) {
                            sMTVideosListAdapter5.m31983b(m11133Qa());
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
    public final void m11128Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.B.d.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SMTSearchFragment.m11119a(SMTSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.B.d.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SMTSearchFragment.m11118a(SMTSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.smt.search.SMTSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    SMTSearchFragment sMTSearchFragment = SMTSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        sMTSearchFragment.m11131Sa();
                        sMTSearchFragment.m11124Za();
                        sMTSearchFragment.m11132Ra();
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
    public final void m11127Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31334ga);
    }

    /* renamed from: Xa */
    public final View m11126Xa() {
        String str = "没有找到与" + this.f31337ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31337ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31337ja.length() + a, 33);
        TextView textView = this.f31338ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31338ka;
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
    public final void m11125Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m11124Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m11113a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热词获取失败");
    }

    /* renamed from: b */
    public static final List m11111b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (SMTHotWordItem sMTHotWordItem : ((SMTHotWordResponse) it.getData()).getList()) {
            for (String str : sMTHotWordItem.getData()) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11112a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1122a.f7097a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.B.d.b
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                SMTSearchFragment.m11117a(SMTSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f31334ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m11117a(SMTSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m11135Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: b */
    public static final void m11109b(SMTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11112a(it);
    }

    /* renamed from: a */
    public static final void m11116a(SMTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
        if (sMTVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", Platform.SMT.f31562va, String.valueOf(sMTVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11119a(SMTSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11118a(SMTSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11132Ra();
        this$0.m11135Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11121a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        List<SMTVideo> list = ((SMTVideosResponse) it.getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SMTVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11114a(SMTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        SMTVideosListAdapter sMTVideosListAdapter = this$0.f31335ha;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31810h();
            int i = this$0.f31336ia;
            Intrinsics.m3926b(it, "it");
            this$0.m11123a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11115a(SMTSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f31333fa, "search error", th);
        SMTVideosListAdapter sMTVideosListAdapter = this$0.f31335ha;
        if (sMTVideosListAdapter != null) {
            sMTVideosListAdapter.m31943r().m31810h();
            SMTVideosListAdapter sMTVideosListAdapter2 = this$0.f31335ha;
            if (sMTVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(sMTVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m11123a(int i, List<SMTVideo> list) {
        if (list.isEmpty()) {
            SMTVideosListAdapter sMTVideosListAdapter = this.f31335ha;
            if (sMTVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(sMTVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            SMTVideosListAdapter sMTVideosListAdapter2 = this.f31335ha;
            if (sMTVideosListAdapter2 != null) {
                sMTVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            SMTVideosListAdapter sMTVideosListAdapter3 = this.f31335ha;
            if (sMTVideosListAdapter3 != null) {
                sMTVideosListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11126Xa();
        }
    }
}
