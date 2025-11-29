package com.hex.wanshiwu.v2.nidongde.youshou.search;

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
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideoAdapter;
import com.hex.wanshiwu.v2.util.PadUtil;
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
import p013c.p059c.p060a.p072g.p077c.p164R.p167c.C1560b;
import p013c.p059c.p060a.p072g.p077c.p164R.p167c.C1561c;
import p013c.p059c.p060a.p072g.p077c.p164R.p167c.C1564f;
import p013c.p059c.p060a.p072g.p077c.p164R.p167c.C1565g;
import us.ljj.vip01.C5413R;

/* compiled from: YouShouSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchFragment */
/* loaded from: classes2.dex */
public final class YouShouSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32096ea = new Companion(null);

    /* renamed from: ga */
    public YouShouVideoAdapter f32098ga;

    /* renamed from: ha */
    public int f32099ha;

    /* renamed from: ja */
    public TextView f32101ja;
    @NotNull

    /* renamed from: fa */
    public final YouShouSearchRecommendAdapter f32097fa = new YouShouSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);
    @NotNull

    /* renamed from: ia */
    public String f32100ia = "";

    /* compiled from: YouShouSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YouShouSearchFragment m9459a() {
            return new YouShouSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m9477a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m9460d(YouShouSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9492Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9483Wa();
        m9482Xa();
        m9484Va();
        m9485Ua();
        m9490Pa();
    }

    /* renamed from: Na */
    public final void m9492Na() {
        YouShouApi a = YouShouApi.f32072a.m9531a();
        if (a != null) {
            this.f32099ha++;
            this.f29027ca.mo5602b(YouShouApi.DefaultImpls.m9526a(a, null, this.f32099ha, 0, this.f32100ia, 5, null).m5665a(C1564f.f7589a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.R.c.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouSearchFragment.m9469a(YouShouSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.R.c.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouSearchFragment.m9470a(YouShouSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9491Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f32099ha = 0;
        this.f32100ia = obj;
        m9492Na();
        m9486Ta();
        m9480Za();
    }

    /* renamed from: Pa */
    public final void m9490Pa() {
        if (YouShouApi.f32072a.m9531a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            YouShouApi a = YouShouApi.f32072a.m9531a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(YouShouApi.DefaultImpls.m9524a(a, null, null, 3, null).m5665a(C1565g.f7590a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.R.c.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouSearchFragment.m9463b(YouShouSearchFragment.this, (List) obj);
                }
            }, C1561c.f7586a));
        }
    }

    /* renamed from: Qa */
    public final View m9489Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f32101ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9488Ra() {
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
    public final void m9487Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9486Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9485Ua() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m9467a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Va */
    public final void m9484Va() {
        this.f32098ga = new YouShouVideoAdapter(this, R.layout.you_shou_video_item);
        YouShouVideoAdapter youShouVideoAdapter = this.f32098ga;
        if (youShouVideoAdapter != null) {
            youShouVideoAdapter.m31943r().m31815c(true);
            YouShouVideoAdapter youShouVideoAdapter2 = this.f32098ga;
            if (youShouVideoAdapter2 != null) {
                youShouVideoAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.R.c.m
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YouShouSearchFragment.m9460d(YouShouSearchFragment.this);
                    }
                });
                YouShouVideoAdapter youShouVideoAdapter3 = this.f32098ga;
                if (youShouVideoAdapter3 != null) {
                    youShouVideoAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.R.c.j
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            YouShouSearchFragment.m9471a(YouShouSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    YouShouVideoAdapter youShouVideoAdapter4 = this.f32098ga;
                    if (youShouVideoAdapter4 != null) {
                        recyclerView.setAdapter(youShouVideoAdapter4);
                        YouShouVideoAdapter youShouVideoAdapter5 = this.f32098ga;
                        if (youShouVideoAdapter5 != null) {
                            youShouVideoAdapter5.m31983b(m9489Qa());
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
    public final void m9483Wa() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.R.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YouShouSearchFragment.m9474a(YouShouSearchFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.you_shou_bg);
        View R3 = m38794R();
        ((RelativeLayout) (R3 == null ? null : R3.findViewById(C5413R.C5417id.xj_search_container))).setBackgroundResource(R.color.you_shou_bg);
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setBackgroundResource(R.drawable.lsg_shape_search_video);
        if (Build.VERSION.SDK_INT >= 23) {
            View R5 = m38794R();
            ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setCompoundDrawableTintList(ColorStateList.valueOf(m38807G().getColor(R.color.qiyou_indication_selected)));
        }
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.R.c.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return YouShouSearchFragment.m9473a(YouShouSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    YouShouSearchFragment youShouSearchFragment = YouShouSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        youShouSearchFragment.m9487Sa();
                        youShouSearchFragment.m9479_a();
                        youShouSearchFragment.m9488Ra();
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
    public final void m9482Xa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f32097fa);
        this.f32097fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.R.c.i
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                YouShouSearchFragment.m9464b(YouShouSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Ya */
    public final View m9481Ya() {
        String str = "没有找到与" + this.f32100ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f32100ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f32100ia.length() + a, 33);
        TextView textView = this.f32101ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f32101ja;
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
    public final void m9480Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: _a */
    public final void m9479_a() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m9468a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "推荐视频获取失败");
    }

    /* renamed from: b */
    public static final List m9466b(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((YouShouVideo) obj).isNotAd()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m9467a(List<String> list) {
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
        labelsView.m31649a(list, C1560b.f7585a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.R.c.a
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView2, Object obj, int i) {
                YouShouSearchFragment.m9472a(YouShouSearchFragment.this, textView2, obj, i);
            }
        });
        YouShouSearchRecommendAdapter youShouSearchRecommendAdapter = this.f32097fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(youShouSearchRecommendAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m9463b(YouShouSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9462b(it);
    }

    /* renamed from: b */
    public final void m9462b(List<YouShouVideo> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
            for (YouShouVideo youShouVideo : list) {
                arrayList.add(new CommonIndexSectionModel(false, youShouVideo));
            }
            this.f32097fa.m31976b(arrayList);
        }
    }

    /* renamed from: b */
    public static final void m9464b(YouShouSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            YouShouVideo youShouVideo = c instanceof YouShouVideo ? (YouShouVideo) c : null;
            if (youShouVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", Platform.YouShou.f31562va, youShouVideo.getVid()), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final void m9472a(YouShouSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m9491Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m9471a(YouShouSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YouShouVideo youShouVideo = obj instanceof YouShouVideo ? (YouShouVideo) obj : null;
        if (youShouVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", Platform.YouShou.f31562va, youShouVideo.getVid()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9474a(YouShouSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9473a(YouShouSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9488Ra();
        this$0.m9491Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9476a(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        List<YouShouVideo> content = ((YouShouTuiJianVideoBlock) it.getData()).getContent();
        ArrayList arrayList = new ArrayList();
        for (Object obj : content) {
            if (((YouShouVideo) obj).isNotAd()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9469a(YouShouSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        YouShouVideoAdapter youShouVideoAdapter = this$0.f32098ga;
        if (youShouVideoAdapter != null) {
            youShouVideoAdapter.m31943r().m31810h();
            int i = this$0.f32099ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9478a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9470a(YouShouSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        YouShouVideoAdapter youShouVideoAdapter = this$0.f32098ga;
        if (youShouVideoAdapter != null) {
            youShouVideoAdapter.m31943r().m31810h();
            YouShouVideoAdapter youShouVideoAdapter2 = this$0.f32098ga;
            if (youShouVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(youShouVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m9478a(int i, List<YouShouVideo> list) {
        if (list.isEmpty()) {
            YouShouVideoAdapter youShouVideoAdapter = this.f32098ga;
            if (youShouVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(youShouVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            YouShouVideoAdapter youShouVideoAdapter2 = this.f32098ga;
            if (youShouVideoAdapter2 != null) {
                youShouVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            YouShouVideoAdapter youShouVideoAdapter3 = this.f32098ga;
            if (youShouVideoAdapter3 != null) {
                youShouVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9481Ya();
        }
    }
}
