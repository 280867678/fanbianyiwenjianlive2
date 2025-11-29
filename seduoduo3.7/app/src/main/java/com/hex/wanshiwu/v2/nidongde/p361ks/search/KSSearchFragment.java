package com.hex.wanshiwu.v2.nidongde.p361ks.search;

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
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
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
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HQSearchTuiJianAdapter;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.KSApi;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHandler;
import com.hex.wanshiwu.v2.nidongde.p361ks.video.KSVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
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
import p013c.p059c.p060a.p072g.p077c.p237m.p244d.C2035b;
import p013c.p059c.p060a.p072g.p077c.p237m.p244d.C2041h;
import us.ljj.vip01.C5413R;

/* compiled from: KSSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.search.KSSearchFragment */
/* loaded from: classes2.dex */
public final class KSSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30340ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f30341fa;

    /* renamed from: ha */
    public KSVideosListAdapter f30343ha;

    /* renamed from: ia */
    public int f30344ia;

    /* renamed from: ka */
    public TextView f30346ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f30342ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f30345ja = "";

    /* compiled from: KSSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.search.KSSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSSearchFragment m12830a() {
            return new KSSearchFragment();
        }
    }

    public KSSearchFragment() {
        String simpleName = KSSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "KSSearchFragment::class.java.simpleName");
        this.f30341fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m12843a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m12831d(KSSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12857Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m12849Va();
        m12848Wa();
        m12850Ua();
        m12855Pa();
    }

    /* renamed from: Na */
    public final void m12857Na() {
        KSApi a = KSApi.f30158a.m13039a();
        if (a != null) {
            this.f30344ia++;
            KSRequest a2 = KSHandler.f30347a.m12818a(this.f30345ja, this.f30344ia);
            this.f29027ca.mo5602b(a.m13047a(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C2035b.f8110a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.m.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSSearchFragment.m12835a(KSSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.m.d.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KSSearchFragment.m12836a(KSSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12856Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f30344ia = 0;
        this.f30345ja = obj;
        m12857Na();
        m12851Ta();
        m12846Ya();
    }

    /* renamed from: Pa */
    public final void m12855Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m12834a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m12854Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30346ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12853Ra() {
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
    public final void m12852Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12851Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12850Ua() {
        this.f30343ha = new KSVideosListAdapter(this, R.layout.ks_video_item);
        KSVideosListAdapter kSVideosListAdapter = this.f30343ha;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31815c(true);
            KSVideosListAdapter kSVideosListAdapter2 = this.f30343ha;
            if (kSVideosListAdapter2 != null) {
                kSVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.m.d.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KSSearchFragment.m12831d(KSSearchFragment.this);
                    }
                });
                KSVideosListAdapter kSVideosListAdapter3 = this.f30343ha;
                if (kSVideosListAdapter3 != null) {
                    kSVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.m.d.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KSSearchFragment.m12837a(KSSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(4.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    KSVideosListAdapter kSVideosListAdapter4 = this.f30343ha;
                    if (kSVideosListAdapter4 != null) {
                        recyclerView.setAdapter(kSVideosListAdapter4);
                        KSVideosListAdapter kSVideosListAdapter5 = this.f30343ha;
                        if (kSVideosListAdapter5 != null) {
                            kSVideosListAdapter5.m31983b(m12854Qa());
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
    public final void m12849Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KSSearchFragment.m12840a(KSSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.m.d.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return KSSearchFragment.m12839a(KSSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.ks.search.KSSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    KSSearchFragment kSSearchFragment = KSSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        kSSearchFragment.m12852Sa();
                        kSSearchFragment.m12845Za();
                        kSSearchFragment.m12853Ra();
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
    public final void m12848Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f30342ga);
    }

    /* renamed from: Xa */
    public final View m12847Xa() {
        String str = "没有找到与" + this.f30345ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30345ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30345ja.length() + a, 33);
        TextView textView = this.f30346ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30346ka;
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
    public final void m12846Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12845Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m12834a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C2041h.f8116a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.m.d.d
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                KSSearchFragment.m12838a(KSSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f30342ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m12838a(KSSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m12856Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m12837a(KSSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
        if (kSVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), "", Platform.KS.f31562va, kSVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m12840a(KSSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m12839a(KSSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12853Ra();
        this$0.m12856Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12842a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KSVideosResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m12835a(KSSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        KSVideosListAdapter kSVideosListAdapter = this$0.f30343ha;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31810h();
            int i = this$0.f30344ia;
            Intrinsics.m3926b(it, "it");
            this$0.m12844a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12836a(KSSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f30341fa, "search error", th);
        KSVideosListAdapter kSVideosListAdapter = this$0.f30343ha;
        if (kSVideosListAdapter != null) {
            kSVideosListAdapter.m31943r().m31810h();
            KSVideosListAdapter kSVideosListAdapter2 = this$0.f30343ha;
            if (kSVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kSVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12844a(int i, List<KSVideo> list) {
        if (list.isEmpty()) {
            KSVideosListAdapter kSVideosListAdapter = this.f30343ha;
            if (kSVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(kSVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            KSVideosListAdapter kSVideosListAdapter2 = this.f30343ha;
            if (kSVideosListAdapter2 != null) {
                kSVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            KSVideosListAdapter kSVideosListAdapter3 = this.f30343ha;
            if (kSVideosListAdapter3 != null) {
                kSVideosListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m12847Xa();
        }
    }
}
