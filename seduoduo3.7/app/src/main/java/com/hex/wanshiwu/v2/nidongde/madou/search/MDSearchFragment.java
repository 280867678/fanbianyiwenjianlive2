package com.hex.wanshiwu.v2.nidongde.madou.search;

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
import com.hex.wanshiwu.v2.nidongde.madou.api.MDApi;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDSearchRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.madou.video.MDVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HQSearchTuiJianAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.util.ExtentionFunc;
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
import p013c.p059c.p060a.p072g.p077c.p266r.p270d.C2214d;
import p013c.p059c.p060a.p072g.p077c.p266r.p270d.C2215e;
import us.ljj.vip01.C5413R;

/* compiled from: MDSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.search.MDSearchFragment */
/* loaded from: classes2.dex */
public final class MDSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30893ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f30894fa;

    /* renamed from: ha */
    public MDVideosListAdapter f30896ha;

    /* renamed from: ia */
    public int f30897ia;

    /* renamed from: ka */
    public TextView f30899ka;
    @NotNull

    /* renamed from: ga */
    public final HQSearchTuiJianAdapter f30895ga = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ja */
    public String f30898ja = "";

    /* compiled from: MDSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.search.MDSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDSearchFragment m12095a() {
            return new MDSearchFragment();
        }
    }

    public MDSearchFragment() {
        String simpleName = MDSearchFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "MDSearchFragment::class.java.simpleName");
        this.f30894fa = simpleName;
    }

    /* renamed from: a */
    public static final CharSequence m12108a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m12096d(MDSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12122Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m12114Va();
        m12113Wa();
        m12115Ua();
        m12120Pa();
    }

    /* renamed from: Na */
    public final void m12122Na() {
        MDApi a = MDApi.f30786a.m12212a();
        if (a != null) {
            this.f30897ia++;
            this.f29027ca.mo5602b(a.search(MDHandler.f30900a.m12088d(), ExtentionFunc.m14710a(new MDSearchRequest(this.f30898ja, this.f30897ia, 0, 4, null))).m5665a(C2214d.f8309a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.d.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDSearchFragment.m12100a(MDSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.r.d.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MDSearchFragment.m12101a(MDSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m12121Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f30897ia = 0;
        this.f30898ja = obj;
        m12122Na();
        m12116Ta();
        m12111Ya();
    }

    /* renamed from: Pa */
    public final void m12120Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m12099a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m12119Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f30899ka = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m12118Ra() {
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
    public final void m12117Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m12116Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m12115Ua() {
        this.f30896ha = new MDVideosListAdapter(this, R.layout.hg_index_video_item);
        MDVideosListAdapter mDVideosListAdapter = this.f30896ha;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31815c(true);
            MDVideosListAdapter mDVideosListAdapter2 = this.f30896ha;
            if (mDVideosListAdapter2 != null) {
                mDVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.r.d.h
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MDSearchFragment.m12096d(MDSearchFragment.this);
                    }
                });
                MDVideosListAdapter mDVideosListAdapter3 = this.f30896ha;
                if (mDVideosListAdapter3 != null) {
                    mDVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.r.d.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MDSearchFragment.m12102a(MDSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(4.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    MDVideosListAdapter mDVideosListAdapter4 = this.f30896ha;
                    if (mDVideosListAdapter4 != null) {
                        recyclerView.setAdapter(mDVideosListAdapter4);
                        MDVideosListAdapter mDVideosListAdapter5 = this.f30896ha;
                        if (mDVideosListAdapter5 != null) {
                            mDVideosListAdapter5.m31983b(m12119Qa());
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
    public final void m12114Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.r.d.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MDSearchFragment.m12105a(MDSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.r.d.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MDSearchFragment.m12104a(MDSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.madou.search.MDSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    MDSearchFragment mDSearchFragment = MDSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        mDSearchFragment.m12117Sa();
                        mDSearchFragment.m12110Za();
                        mDSearchFragment.m12118Ra();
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
    public final void m12113Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f30895ga);
    }

    /* renamed from: Xa */
    public final View m12112Xa() {
        String str = "没有找到与" + this.f30898ja + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f30898ja, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f30898ja.length() + a, 33);
        TextView textView = this.f30899ka;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f30899ka;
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
    public final void m12111Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m12110Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m12099a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C2215e.f8310a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.r.d.a
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                MDSearchFragment.m12103a(MDSearchFragment.this, textView, obj, i);
            }
        });
        HQSearchTuiJianAdapter hQSearchTuiJianAdapter = this.f30895ga;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(hQSearchTuiJianAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m12103a(MDSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m12121Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m12102a(MDSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
        if (mDVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), Platform.MD.f31562va, mDVideo.getKeyword()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m12105a(MDSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m12104a(MDSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m12118Ra();
        this$0.m12121Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m12107a(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m12100a(MDSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        MDVideosListAdapter mDVideosListAdapter = this$0.f30896ha;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            int i = this$0.f30897ia;
            Intrinsics.m3926b(it, "it");
            this$0.m12109a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12101a(MDSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f30894fa, "search error", th);
        MDVideosListAdapter mDVideosListAdapter = this$0.f30896ha;
        if (mDVideosListAdapter != null) {
            mDVideosListAdapter.m31943r().m31810h();
            MDVideosListAdapter mDVideosListAdapter2 = this$0.f30896ha;
            if (mDVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(mDVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m12109a(int i, List<MDVideo> list) {
        if (list.isEmpty()) {
            MDVideosListAdapter mDVideosListAdapter = this.f30896ha;
            if (mDVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(mDVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            MDVideosListAdapter mDVideosListAdapter2 = this.f30896ha;
            if (mDVideosListAdapter2 != null) {
                mDVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            MDVideosListAdapter mDVideosListAdapter3 = this.f30896ha;
            if (mDVideosListAdapter3 != null) {
                mDVideosListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m12112Xa();
        }
    }
}
