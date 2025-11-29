package com.hex.wanshiwu.v2.nidongde.shanque.search;

import android.content.Context;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueApi;
import com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideoListAdapter;
import com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideosActivity;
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
import p013c.p059c.p060a.p072g.p077c.p078A.p080b.C1095f;
import p013c.p059c.p060a.p072g.p077c.p078A.p080b.C1097h;
import us.ljj.vip01.C5413R;

/* compiled from: ShanQueSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchFragment */
/* loaded from: classes2.dex */
public final class ShanQueSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31294ea = new Companion(null);

    /* renamed from: ga */
    public ShanQueVideoListAdapter f31296ga;

    /* renamed from: ha */
    public int f31297ha;

    /* renamed from: ja */
    public TextView f31299ja;
    @NotNull

    /* renamed from: fa */
    public final AiQuSearchAdapter f31295fa = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31298ia = "";

    /* compiled from: ShanQueSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ShanQueSearchFragment m11201a() {
            return new ShanQueSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m11215a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11202d(ShanQueSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11229Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11221Va();
        m11220Wa();
        m11222Ua();
        m11227Pa();
    }

    /* renamed from: Na */
    public final void m11229Na() {
        ShanQueApi a = ShanQueApi.f31281a.m11245a();
        if (a != null) {
            this.f31297ha++;
            this.f29027ca.mo5602b(a.m11246a(AppConst.ShanQueConfig.f28914a + "/api/public/?service=Home.videoSearch&uid=-1&key=" + this.f31298ia + "&p=" + this.f31297ha).m5665a(C1095f.f7068a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.A.b.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ShanQueSearchFragment.m11207a(ShanQueSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.A.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ShanQueSearchFragment.m11208a(ShanQueSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11228Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31297ha = 0;
        this.f31298ia = obj;
        m11229Na();
        m11223Ta();
        m11218Ya();
    }

    /* renamed from: Pa */
    public final void m11227Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m11206a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m11226Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31299ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11225Ra() {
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
    public final void m11224Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11223Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11222Ua() {
        this.f31296ga = new ShanQueVideoListAdapter(this, R.layout.shan_que_video_item);
        ShanQueVideoListAdapter shanQueVideoListAdapter = this.f31296ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31815c(true);
            ShanQueVideoListAdapter shanQueVideoListAdapter2 = this.f31296ga;
            if (shanQueVideoListAdapter2 != null) {
                shanQueVideoListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.A.b.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        ShanQueSearchFragment.m11202d(ShanQueSearchFragment.this);
                    }
                });
                ShanQueVideoListAdapter shanQueVideoListAdapter3 = this.f31296ga;
                if (shanQueVideoListAdapter3 != null) {
                    shanQueVideoListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.A.b.j
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            ShanQueSearchFragment.m11209a(ShanQueSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    ShanQueVideoListAdapter shanQueVideoListAdapter4 = this.f31296ga;
                    if (shanQueVideoListAdapter4 != null) {
                        shanQueVideoListAdapter4.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.A.b.a
                            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                            /* renamed from: a */
                            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                                ShanQueSearchFragment.m11204b(ShanQueSearchFragment.this, baseQuickAdapter, view, i);
                            }
                        });
                        View R = m38794R();
                        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                        View R2 = m38794R();
                        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                        View R3 = m38794R();
                        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                        ShanQueVideoListAdapter shanQueVideoListAdapter5 = this.f31296ga;
                        if (shanQueVideoListAdapter5 != null) {
                            recyclerView.setAdapter(shanQueVideoListAdapter5);
                            ShanQueVideoListAdapter shanQueVideoListAdapter6 = this.f31296ga;
                            if (shanQueVideoListAdapter6 != null) {
                                shanQueVideoListAdapter6.m31983b(m11226Qa());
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
        } else {
            Intrinsics.m3918f("searchResultAdapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m11221Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.A.b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShanQueSearchFragment.m11212a(ShanQueSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.A.b.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ShanQueSearchFragment.m11211a(ShanQueSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    ShanQueSearchFragment shanQueSearchFragment = ShanQueSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        shanQueSearchFragment.m11224Sa();
                        shanQueSearchFragment.m11217Za();
                        shanQueSearchFragment.m11225Ra();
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
    public final void m11220Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31295fa);
    }

    /* renamed from: Xa */
    public final View m11219Xa() {
        String str = "没有找到与" + this.f31298ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31298ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31298ia.length() + a, 33);
        TextView textView = this.f31299ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31299ja;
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
    public final void m11218Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m11217Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final void m11204b(ShanQueSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
        if (shanQueVideoInfo != null) {
            ShanQueVideosActivity.Companion companion = ShanQueVideosActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m11184a(Ea, "SHAN_QUE_DATE_FROM_USER_INFO", shanQueVideoInfo.getUserinfo().getId(), shanQueVideoInfo.getUserinfo().getUser_nicename()));
        }
    }

    /* renamed from: a */
    public final void m11206a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1097h.f7070a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.A.b.b
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                ShanQueSearchFragment.m11210a(ShanQueSearchFragment.this, textView, obj, i);
            }
        });
        AiQuSearchAdapter aiQuSearchAdapter = this.f31295fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(aiQuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m11210a(ShanQueSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m11228Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m11209a(ShanQueSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
        if (shanQueVideoInfo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(shanQueVideoInfo.getPlayUrl(), shanQueVideoInfo.getTitle(), shanQueVideoInfo.getThumb(), shanQueVideoInfo.getPlayUrl(), Platform.SHAN_QUE.f31562va, shanQueVideoInfo.getUserinfo().getId()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11212a(ShanQueSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11211a(ShanQueSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11225Ra();
        this$0.m11228Oa();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        if ((r2.getTitle().length() > 0) != false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List m11214a(com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse r6) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.m3923c(r6, r0)
            com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueData r6 = r6.getData()
            java.util.List r6 = r6.getInfo()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L16:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r6.next()
            r2 = r1
            com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo r2 = (com.hex.wanshiwu.p345v2.nidongde.shanque.api.model.ShanQueVideoInfo) r2
            java.lang.String r3 = r2.is_ad()
            java.lang.String r4 = "0"
            boolean r3 = kotlin.jvm.internal.Intrinsics.m3933a(r3, r4)
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L41
            java.lang.String r2 = r2.getTitle()
            int r2 = r2.length()
            if (r2 <= 0) goto L3d
            r2 = 1
            goto L3e
        L3d:
            r2 = 0
        L3e:
            if (r2 == 0) goto L41
            goto L42
        L41:
            r4 = 0
        L42:
            if (r4 == 0) goto L16
            r0.add(r1)
            goto L16
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.shanque.search.ShanQueSearchFragment.m11214a(com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse):java.util.List");
    }

    /* renamed from: a */
    public static final void m11207a(ShanQueSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        ShanQueVideoListAdapter shanQueVideoListAdapter = this$0.f31296ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31810h();
            int i = this$0.f31297ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11216a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11208a(ShanQueSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ShanQueVideoListAdapter shanQueVideoListAdapter = this$0.f31296ga;
        if (shanQueVideoListAdapter != null) {
            shanQueVideoListAdapter.m31943r().m31810h();
            ShanQueVideoListAdapter shanQueVideoListAdapter2 = this$0.f31296ga;
            if (shanQueVideoListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(shanQueVideoListAdapter2.m31943r(), false, 1, null);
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
    public final void m11216a(int i, List<ShanQueVideoInfo> list) {
        if (list.isEmpty()) {
            ShanQueVideoListAdapter shanQueVideoListAdapter = this.f31296ga;
            if (shanQueVideoListAdapter != null) {
                BaseLoadMoreModule.m31824a(shanQueVideoListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            ShanQueVideoListAdapter shanQueVideoListAdapter2 = this.f31296ga;
            if (shanQueVideoListAdapter2 != null) {
                shanQueVideoListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            ShanQueVideoListAdapter shanQueVideoListAdapter3 = this.f31296ga;
            if (shanQueVideoListAdapter3 != null) {
                shanQueVideoListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11219Xa();
        }
    }
}
