package com.hex.wanshiwu.v2.nidongde.qiukui.search;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchAdapter;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiVideoAdapter;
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
import p013c.p059c.p060a.p072g.p077c.p289w.p294e.C2361d;
import p013c.p059c.p060a.p072g.p077c.p289w.p294e.C2364g;
import p013c.p059c.p060a.p072g.p077c.p289w.p294e.C2365h;
import us.ljj.vip01.C5413R;

/* compiled from: QiuKuiSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchFragment */
/* loaded from: classes2.dex */
public final class QiuKuiSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31119ea = new Companion(null);

    /* renamed from: ga */
    public QiuKuiVideoAdapter f31121ga;

    /* renamed from: ha */
    public int f31122ha;

    /* renamed from: ja */
    public TextView f31124ja;

    /* renamed from: ka */
    public Platform f31125ka;
    @NotNull

    /* renamed from: fa */
    public final AiQuSearchAdapter f31120fa = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31123ia = "";

    /* compiled from: QiuKuiSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiuKuiSearchFragment m11610a(@NotNull Platform currentPlatform) {
            Intrinsics.m3923c(currentPlatform, "currentPlatform");
            QiuKuiSearchFragment qiuKuiSearchFragment = new QiuKuiSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", currentPlatform.f31561ua);
            qiuKuiSearchFragment.m38703m(bundle);
            return qiuKuiSearchFragment;
        }
    }

    /* renamed from: a */
    public static final CharSequence m11625a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11611d(QiuKuiSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11639Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.qk_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11631Va();
        m11630Wa();
        m11632Ua();
        m11637Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform", Platform.CM.f31561ua));
            Intrinsics.m3926b(a, "of(getInt(AppConst.KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
            this.f31125ka = a;
        }
    }

    /* renamed from: Na */
    public final void m11639Na() {
        QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
        if (a != null) {
            this.f31122ha++;
            this.f29027ca.mo5602b(a.m11708a(this.f31122ha, this.f31123ia).m5687b(C2361d.f8472a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.w.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiSearchFragment.m11617a(QiuKuiSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.w.e.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiSearchFragment.m11618a(QiuKuiSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11638Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31122ha = 0;
        this.f31123ia = obj;
        m11639Na();
        m11633Ta();
        m11628Ya();
    }

    /* renamed from: Pa */
    public final void m11637Pa() {
        QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m11706b().m5687b(C2364g.f8475a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.w.e.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiSearchFragment.m11613b(QiuKuiSearchFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Qa */
    public final View m11636Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31124ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11635Ra() {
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
    public final void m11634Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11633Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11632Ua() {
        this.f31121ga = new QiuKuiVideoAdapter(this, R.layout.ai_qu_video_item);
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31121ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31815c(true);
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31121ga;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.w.e.k
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        QiuKuiSearchFragment.m11611d(QiuKuiSearchFragment.this);
                    }
                });
                QiuKuiVideoAdapter qiuKuiVideoAdapter3 = this.f31121ga;
                if (qiuKuiVideoAdapter3 != null) {
                    qiuKuiVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.w.e.i
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            QiuKuiSearchFragment.m11619a(QiuKuiSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setBackgroundResource(R.color.qk_bg);
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R3 = m38794R();
                    ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R4 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.lt_rv_search_result));
                    QiuKuiVideoAdapter qiuKuiVideoAdapter4 = this.f31121ga;
                    if (qiuKuiVideoAdapter4 != null) {
                        recyclerView.setAdapter(qiuKuiVideoAdapter4);
                        QiuKuiVideoAdapter qiuKuiVideoAdapter5 = this.f31121ga;
                        if (qiuKuiVideoAdapter5 != null) {
                            qiuKuiVideoAdapter5.m31983b(m11636Qa());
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
    public final void m11631Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.search_container)).setBackgroundResource(R.color.qk_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.aq_navigator_text_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.w.e.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiuKuiSearchFragment.m11622a(QiuKuiSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.w.e.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return QiuKuiSearchFragment.m11621a(QiuKuiSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    QiuKuiSearchFragment qiuKuiSearchFragment = QiuKuiSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        qiuKuiSearchFragment.m11634Sa();
                        qiuKuiSearchFragment.m11627Za();
                        qiuKuiSearchFragment.m11635Ra();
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
    public final void m11630Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setBackgroundResource(R.color.qk_bg);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31120fa);
    }

    /* renamed from: Xa */
    public final View m11629Xa() {
        String str = "没有找到与" + this.f31123ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31123ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31123ia.length() + a, 33);
        TextView textView = this.f31124ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31124ja;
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
    public final void m11628Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m11627Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final List m11615b(QiuKuiResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (QiuKuiHotWordResponse qiuKuiHotWordResponse : (Iterable) it.getRescont()) {
            arrayList.addAll(qiuKuiHotWordResponse.getLists());
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11616a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        ((TextView) view.findViewById(R.id.hot_word_tips)).setTextColor(m38807G().getColor(R.color.aq_navigator_text_color));
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C2365h.f8476a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.w.e.e
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                QiuKuiSearchFragment.m11620a(QiuKuiSearchFragment.this, textView, obj, i);
            }
        });
        AiQuSearchAdapter aiQuSearchAdapter = this.f31120fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(aiQuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m11613b(QiuKuiSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11616a(it);
    }

    /* renamed from: a */
    public static final void m11620a(QiuKuiSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m11638Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m11619a(QiuKuiSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
        if (qiuKuiVideo != null) {
            String b = RandomKeywords.m14654b();
            String valueOf = String.valueOf(qiuKuiVideo.getId());
            String title = qiuKuiVideo.getTitle();
            String img = qiuKuiVideo.getImg();
            Platform platform = this$0.f31125ka;
            if (platform != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(valueOf, title, img, "", platform.f31562va, b), false, null);
            } else {
                Intrinsics.m3918f("currentPlatform");
                throw null;
            }
        }
    }

    /* renamed from: a */
    public static final void m11622a(QiuKuiSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11621a(QiuKuiSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11635Ra();
        this$0.m11638Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11624a(QiuKuiResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((QiuKuiTuiJianResponse) it.getRescont()).getData();
    }

    /* renamed from: a */
    public static final void m11617a(QiuKuiSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31121ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            int i = this$0.f31122ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11626a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11618a(QiuKuiSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        QiuKuiVideoAdapter qiuKuiVideoAdapter = this$0.f31121ga;
        if (qiuKuiVideoAdapter != null) {
            qiuKuiVideoAdapter.m31943r().m31810h();
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this$0.f31121ga;
            if (qiuKuiVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(qiuKuiVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m11626a(int i, List<QiuKuiVideo> list) {
        if (list.isEmpty()) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter = this.f31121ga;
            if (qiuKuiVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(qiuKuiVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter2 = this.f31121ga;
            if (qiuKuiVideoAdapter2 != null) {
                qiuKuiVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            QiuKuiVideoAdapter qiuKuiVideoAdapter3 = this.f31121ga;
            if (qiuKuiVideoAdapter3 != null) {
                qiuKuiVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11629Xa();
        }
    }
}
