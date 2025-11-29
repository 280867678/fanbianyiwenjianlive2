package com.hex.wanshiwu.v2.nidongde.qiyou.search;

import android.content.res.ColorStateList;
import android.os.Build;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.nidongde.qiyou.video.QiYouVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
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
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p295x.p298c.C2389c;
import p013c.p059c.p060a.p072g.p077c.p295x.p298c.C2391e;
import p013c.p059c.p060a.p072g.p077c.p295x.p298c.C2396j;
import p013c.p059c.p060a.p072g.p077c.p295x.p298c.C2397k;
import us.ljj.vip01.C5413R;

/* compiled from: QiYouSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.search.QiYouSearchFragment */
/* loaded from: classes2.dex */
public final class QiYouSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31152ea = new Companion(null);

    /* renamed from: ga */
    public QiYouVideosAdapter f31154ga;

    /* renamed from: ha */
    public int f31155ha;

    /* renamed from: ja */
    public TextView f31157ja;
    @NotNull

    /* renamed from: fa */
    public final QiYouSearchRecommendAdapter f31153fa = new QiYouSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.qi_you_index_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31156ia = "";

    /* compiled from: QiYouSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.search.QiYouSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiYouSearchFragment m11525a() {
            return new QiYouSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m11543a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11526d(QiYouSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11558Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11549Wa();
        m11548Xa();
        m11550Va();
        m11551Ua();
        m11556Pa();
    }

    /* renamed from: Na */
    public final void m11558Na() {
        QiYouApi a = QiYouApi.f31126a.m11604a();
        if (a != null) {
            this.f31155ha++;
            QiYouRequest a2 = QiYouHandler.f31159a.m11521a(this.f31155ha, this.f31156ia);
            this.f29027ca.mo5602b(a.m11607a(a2.getTimestamp(), a2.getData(), a2.getSign()).m5665a(C2391e.f8504a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.x.c.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouSearchFragment.m11535a(QiYouSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.x.c.m
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouSearchFragment.m11536a(QiYouSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11557Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31155ha = 0;
        this.f31156ia = obj;
        m11558Na();
        m11552Ta();
        m11546Za();
    }

    /* renamed from: Pa */
    public final void m11556Pa() {
        if (QiYouApi.f31126a.m11604a() != null) {
            QiYouRequest b = QiYouHandler.f31159a.m11516b();
            CompositeDisposable compositeDisposable = this.f29027ca;
            QiYouApi a = QiYouApi.f31126a.m11604a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11607a(b.getTimestamp(), b.getData(), b.getSign()).m5665a(C2397k.f8510a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.x.c.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouSearchFragment.m11529b(QiYouSearchFragment.this, (List) obj);
                }
            }, C2389c.f8502a));
        }
    }

    /* renamed from: Qa */
    public final View m11555Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31157ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11554Ra() {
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
    public final void m11553Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11552Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11551Ua() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m11533a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Va */
    public final void m11550Va() {
        this.f31154ga = new QiYouVideosAdapter(this, R.layout.qi_you_index_video_item);
        QiYouVideosAdapter qiYouVideosAdapter = this.f31154ga;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31815c(true);
            QiYouVideosAdapter qiYouVideosAdapter2 = this.f31154ga;
            if (qiYouVideosAdapter2 != null) {
                qiYouVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.x.c.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        QiYouSearchFragment.m11526d(QiYouSearchFragment.this);
                    }
                });
                QiYouVideosAdapter qiYouVideosAdapter3 = this.f31154ga;
                if (qiYouVideosAdapter3 != null) {
                    qiYouVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.x.c.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            QiYouSearchFragment.m11537a(QiYouSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    QiYouVideosAdapter qiYouVideosAdapter4 = this.f31154ga;
                    if (qiYouVideosAdapter4 != null) {
                        recyclerView.setAdapter(qiYouVideosAdapter4);
                        QiYouVideosAdapter qiYouVideosAdapter5 = this.f31154ga;
                        if (qiYouVideosAdapter5 != null) {
                            qiYouVideosAdapter5.m31983b(m11555Qa());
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

    /* renamed from: Wa */
    public final void m11549Wa() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.x.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiYouSearchFragment.m11540a(QiYouSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.qiyou_bg);
        View R3 = m38794R();
        ((RelativeLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.xj_search_container))).setBackgroundResource(R.color.qiyou_bg);
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setBackgroundResource(R.drawable.lsg_shape_search_video);
        if (Build.VERSION.SDK_INT >= 23) {
            View R5 = m38794R();
            ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setCompoundDrawableTintList(ColorStateList.valueOf(m38807G().getColor(R.color.qiyou_indication_selected)));
        }
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.x.c.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return QiYouSearchFragment.m11539a(QiYouSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.qiyou.search.QiYouSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    QiYouSearchFragment qiYouSearchFragment = QiYouSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        qiYouSearchFragment.m11553Sa();
                        qiYouSearchFragment.m11545_a();
                        qiYouSearchFragment.m11554Ra();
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

    /* renamed from: Xa */
    public final void m11548Xa() {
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
        ((RecyclerView) view).setAdapter(this.f31153fa);
        this.f31153fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.x.c.f
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                QiYouSearchFragment.m11530b(QiYouSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Ya */
    public final View m11547Ya() {
        String str = "没有找到与" + this.f31156ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31156ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31156ia.length() + a, 33);
        TextView textView = this.f31157ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31157ja;
            if (textView2 != null) {
                return textView2;
            }
            Intrinsics.m3918f("emptyViewContentUI");
            throw null;
        }
        Intrinsics.m3918f("emptyViewContentUI");
        throw null;
    }

    /* renamed from: Za */
    public final void m11546Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: _a */
    public final void m11545_a() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m11534a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "推荐视频获取失败");
    }

    /* renamed from: b */
    public static final List m11532b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((QiYouVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11533a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        TextView textView = (TextView) view.findViewById(R.id.hot_word_tips);
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
        }
        labelsView.m31649a(list, C2396j.f8509a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.x.c.h
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView2, Object obj, int i) {
                QiYouSearchFragment.m11538a(QiYouSearchFragment.this, textView2, obj, i);
            }
        });
        QiYouSearchRecommendAdapter qiYouSearchRecommendAdapter = this.f31153fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(qiYouSearchRecommendAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m11529b(QiYouSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11528b(it);
    }

    /* renamed from: b */
    public final void m11528b(List<QiYouVideo> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (QiYouVideo qiYouVideo : list) {
                arrayList.add(new CommonIndexSectionModel(false, qiYouVideo));
            }
            this.f31153fa.m31976b(arrayList);
        }
    }

    /* renamed from: b */
    public static final void m11530b(QiYouSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            QiYouVideo qiYouVideo = c instanceof QiYouVideo ? (QiYouVideo) c : null;
            if (qiYouVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", Platform.QiYou.f31562va, String.valueOf(qiYouVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m11538a(QiYouSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m11557Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m11537a(QiYouSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        QiYouVideo qiYouVideo = obj instanceof QiYouVideo ? (QiYouVideo) obj : null;
        if (qiYouVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", Platform.QiYou.f31562va, String.valueOf(qiYouVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11540a(QiYouSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11539a(QiYouSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11554Ra();
        this$0.m11557Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11542a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((QiYouVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11535a(QiYouSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        QiYouVideosAdapter qiYouVideosAdapter = this$0.f31154ga;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31810h();
            int i = this$0.f31155ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11544a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11536a(QiYouSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        QiYouVideosAdapter qiYouVideosAdapter = this$0.f31154ga;
        if (qiYouVideosAdapter != null) {
            qiYouVideosAdapter.m31943r().m31810h();
            QiYouVideosAdapter qiYouVideosAdapter2 = this$0.f31154ga;
            if (qiYouVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(qiYouVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11544a(int i, List<QiYouVideo> list) {
        if (list.isEmpty()) {
            QiYouVideosAdapter qiYouVideosAdapter = this.f31154ga;
            if (qiYouVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(qiYouVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            QiYouVideosAdapter qiYouVideosAdapter2 = this.f31154ga;
            if (qiYouVideosAdapter2 != null) {
                qiYouVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            QiYouVideosAdapter qiYouVideosAdapter3 = this.f31154ga;
            if (qiYouVideosAdapter3 != null) {
                qiYouVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11547Ya();
        }
    }
}
