package com.hex.wanshiwu.v2.nidongde.aiqu.search;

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
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuSearchRequest;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuVideoAdapter;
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
import java.util.Iterator;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p182a.p188f.C1681a;
import p013c.p059c.p060a.p072g.p077c.p182a.p188f.C1686f;
import us.ljj.vip01.C5413R;

/* compiled from: AiQuSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchFragment */
/* loaded from: classes2.dex */
public final class AiQuSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29306ea = new Companion(null);

    /* renamed from: ga */
    public AiQuVideoAdapter f29308ga;

    /* renamed from: ha */
    public int f29309ha;

    /* renamed from: ja */
    public TextView f29311ja;
    @NotNull

    /* renamed from: fa */
    public final AiQuSearchAdapter f29307fa = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f29310ia = "";

    /* compiled from: AiQuSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AiQuSearchFragment m14262a() {
            return new AiQuSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m14275a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m14263d(AiQuSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14289Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14281Va();
        m14280Wa();
        m14282Ua();
        m14287Pa();
    }

    /* renamed from: Na */
    public final void m14289Na() {
        AiQuApi a = AiQuApi.f29269a.m14368a();
        if (a != null) {
            this.f29309ha++;
            this.f29027ca.mo5602b(a.m14370a(new AiQuSearchRequest(this.f29310ia, this.f29309ha, null, 0, 12, null)).m5687b(C1681a.f7717a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.a.f.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuSearchFragment.m14267a(AiQuSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.a.f.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuSearchFragment.m14268a(AiQuSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m14288Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f29309ha = 0;
        this.f29310ia = obj;
        m14289Na();
        m14283Ta();
        m14278Ya();
    }

    /* renamed from: Pa */
    public final void m14287Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m14266a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m14286Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f29311ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m14285Ra() {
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
    public final void m14284Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m14283Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m14282Ua() {
        this.f29308ga = new AiQuVideoAdapter(this, R.layout.ai_qu_video_item);
        AiQuVideoAdapter aiQuVideoAdapter = this.f29308ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31815c(true);
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29308ga;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.a.f.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        AiQuSearchFragment.m14263d(AiQuSearchFragment.this);
                    }
                });
                AiQuVideoAdapter aiQuVideoAdapter3 = this.f29308ga;
                if (aiQuVideoAdapter3 != null) {
                    aiQuVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.a.f.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            AiQuSearchFragment.m14269a(AiQuSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    AiQuVideoAdapter aiQuVideoAdapter4 = this.f29308ga;
                    if (aiQuVideoAdapter4 != null) {
                        recyclerView.setAdapter(aiQuVideoAdapter4);
                        AiQuVideoAdapter aiQuVideoAdapter5 = this.f29308ga;
                        if (aiQuVideoAdapter5 != null) {
                            aiQuVideoAdapter5.m31983b(m14286Qa());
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
    public final void m14281Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.aq_navigator_text_color));
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.a.f.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AiQuSearchFragment.m14272a(AiQuSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.a.f.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AiQuSearchFragment.m14271a(AiQuSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    AiQuSearchFragment aiQuSearchFragment = AiQuSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        aiQuSearchFragment.m14284Sa();
                        aiQuSearchFragment.m14277Za();
                        aiQuSearchFragment.m14285Ra();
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
    public final void m14280Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f29307fa);
    }

    /* renamed from: Xa */
    public final View m14279Xa() {
        String str = "没有找到与" + this.f29310ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29310ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f29310ia.length() + a, 33);
        TextView textView = this.f29311ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f29311ja;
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
    public final void m14278Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m14277Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m14266a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        ((TextView) view.findViewById(R.id.hot_word_tips)).setTextColor(m38807G().getColor(R.color.aq_navigator_text_color));
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1686f.f7722a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.a.f.h
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                AiQuSearchFragment.m14270a(AiQuSearchFragment.this, textView, obj, i);
            }
        });
        AiQuSearchAdapter aiQuSearchAdapter = this.f29307fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(aiQuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m14270a(AiQuSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m14288Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m14269a(AiQuSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
        if (aiQuVideoModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), Platform.AI_QU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m14272a(AiQuSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m14271a(AiQuSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m14285Ra();
        this$0.m14288Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m14274a(AiQuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m14267a(AiQuSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29308ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            int i = this$0.f29309ha;
            Intrinsics.m3926b(it, "it");
            this$0.m14276a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m14268a(AiQuSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        AiQuVideoAdapter aiQuVideoAdapter = this$0.f29308ga;
        if (aiQuVideoAdapter != null) {
            aiQuVideoAdapter.m31943r().m31810h();
            AiQuVideoAdapter aiQuVideoAdapter2 = this$0.f29308ga;
            if (aiQuVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(aiQuVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m14276a(int i, List<AiQuVideoModel> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AiQuVideoModel) next).getVideo_url() != null) {
                z = true;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            AiQuVideoAdapter aiQuVideoAdapter = this.f29308ga;
            if (aiQuVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(aiQuVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            AiQuVideoAdapter aiQuVideoAdapter2 = this.f29308ga;
            if (aiQuVideoAdapter2 != null) {
                aiQuVideoAdapter2.m31986a((Collection) arrayList);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!arrayList.isEmpty()) {
            AiQuVideoAdapter aiQuVideoAdapter3 = this.f29308ga;
            if (aiQuVideoAdapter3 != null) {
                aiQuVideoAdapter3.m31976b(arrayList);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m14279Xa();
        }
    }
}
