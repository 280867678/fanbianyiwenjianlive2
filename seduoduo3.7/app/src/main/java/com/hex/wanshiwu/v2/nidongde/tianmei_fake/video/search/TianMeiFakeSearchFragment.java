package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.search;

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
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.riye.search.RiYeSearchRecommendAdapter;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p089C.p092c.p095c.C1174e;
import p013c.p059c.p060a.p072g.p077c.p089C.p092c.p095c.C1178i;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiFakeSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.search.TianMeiFakeSearchFragment */
/* loaded from: classes2.dex */
public final class TianMeiFakeSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31415ea = new Companion(null);

    /* renamed from: ga */
    public TianMeiFakeVideoAdapter f31417ga;

    /* renamed from: ha */
    public int f31418ha;

    /* renamed from: ja */
    public TextView f31420ja;
    @NotNull

    /* renamed from: fa */
    public final RiYeSearchRecommendAdapter f31416fa = new RiYeSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31419ia = "";

    /* compiled from: TianMeiFakeSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.search.TianMeiFakeSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiFakeSearchFragment m10924a() {
            return new TianMeiFakeSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m10937a(TextView textView, int i, String str) {
        return str;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10943Va();
        m10942Wa();
        m10944Ua();
        m10945Ta();
    }

    /* renamed from: Na */
    public final void m10951Na() {
        TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
        if (a != null) {
            this.f31418ha++;
            this.f29027ca.mo5602b(TianMeiFakeApi.DefaultImpls.m11029a(a, this.f31419ia, (String) null, 2, (Object) null).m5665a(C1178i.f7162a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.c.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeSearchFragment.m10929a(TianMeiFakeSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.C.c.c.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiFakeSearchFragment.m10930a(TianMeiFakeSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10950Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31418ha = 0;
        this.f31419ia = obj;
        m10951Na();
        m10946Sa();
        m10940Ya();
    }

    /* renamed from: Pa */
    public final View m10949Pa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31420ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Qa */
    public final void m10948Qa() {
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

    /* renamed from: Ra */
    public final void m10947Ra() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Sa */
    public final void m10946Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10945Ta() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m10928a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Ua */
    public final void m10944Ua() {
        this.f31417ga = new TianMeiFakeVideoAdapter(this, R.layout.you_shou_video_item);
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this.f31417ga;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.C.c.c.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TianMeiFakeSearchFragment.m10931a(TianMeiFakeSearchFragment.this, baseQuickAdapter, view, i);
                }
            });
            int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
            View R = m38794R();
            ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
            View R2 = m38794R();
            ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
            View R3 = m38794R();
            RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this.f31417ga;
            if (tianMeiFakeVideoAdapter2 != null) {
                recyclerView.setAdapter(tianMeiFakeVideoAdapter2);
                TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter3 = this.f31417ga;
                if (tianMeiFakeVideoAdapter3 != null) {
                    tianMeiFakeVideoAdapter3.m31983b(m10949Pa());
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
    public final void m10943Va() {
        View R = m38794R();
        View view = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.C.c.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TianMeiFakeSearchFragment.m10934a(TianMeiFakeSearchFragment.this, view2);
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
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.C.c.c.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return TianMeiFakeSearchFragment.m10933a(TianMeiFakeSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.search.TianMeiFakeSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    TianMeiFakeSearchFragment tianMeiFakeSearchFragment = TianMeiFakeSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        tianMeiFakeSearchFragment.m10947Ra();
                        tianMeiFakeSearchFragment.m10939Za();
                        tianMeiFakeSearchFragment.m10948Qa();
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
    public final void m10942Wa() {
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
        ((RecyclerView) view).setAdapter(this.f31416fa);
        this.f31416fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.C.c.c.g
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                TianMeiFakeSearchFragment.m10926b(TianMeiFakeSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m10941Xa() {
        String str = "没有找到与" + this.f31419ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31419ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31419ia.length() + a, 33);
        TextView textView = this.f31420ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31420ja;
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
    public final void m10940Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10939Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final void m10926b(TianMeiFakeSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            TianMeiFakeVideo tianMeiFakeVideo = c instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) c : null;
            if (tianMeiFakeVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), tianMeiFakeVideo.getLink(), Platform.TianMeiFake.f31562va, ""), false, null);
            }
        }
    }

    /* renamed from: a */
    public final void m10928a(List<String> list) {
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
        labelsView.m31649a(list, C1174e.f7158a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.C.c.c.f
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView2, Object obj, int i) {
                TianMeiFakeSearchFragment.m10932a(TianMeiFakeSearchFragment.this, textView2, obj, i);
            }
        });
        RiYeSearchRecommendAdapter riYeSearchRecommendAdapter = this.f31416fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(riYeSearchRecommendAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10932a(TianMeiFakeSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10950Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m10931a(TianMeiFakeSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TianMeiFakeVideo tianMeiFakeVideo = obj instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) obj : null;
        if (tianMeiFakeVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), tianMeiFakeVideo.getLink(), Platform.TianMeiFake.f31562va, ""), false, null);
        }
    }

    /* renamed from: a */
    public static final void m10934a(TianMeiFakeSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10933a(TianMeiFakeSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10948Qa();
        this$0.m10950Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10936a(TianMeiFakeResponse it) {
        Intrinsics.m3923c(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TianMeiFakeVideo tianMeiFakeVideo : ((TianMeiVideoDetailRecommendResponse) it.getData()).getVideos()) {
            linkedHashMap.put(tianMeiFakeVideo.getTitle(), tianMeiFakeVideo);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10929a(TianMeiFakeSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this$0.f31417ga;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31943r().m31810h();
            int i = this$0.f31418ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10938a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10930a(TianMeiFakeSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this$0.f31417ga;
        if (tianMeiFakeVideoAdapter != null) {
            tianMeiFakeVideoAdapter.m31943r().m31810h();
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this$0.f31417ga;
            if (tianMeiFakeVideoAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tianMeiFakeVideoAdapter2.m31943r(), false, 1, null);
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
    public final void m10938a(int i, List<TianMeiFakeVideo> list) {
        if (list.isEmpty()) {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter = this.f31417ga;
            if (tianMeiFakeVideoAdapter != null) {
                BaseLoadMoreModule.m31824a(tianMeiFakeVideoAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter2 = this.f31417ga;
            if (tianMeiFakeVideoAdapter2 != null) {
                tianMeiFakeVideoAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            TianMeiFakeVideoAdapter tianMeiFakeVideoAdapter3 = this.f31417ga;
            if (tianMeiFakeVideoAdapter3 != null) {
                tianMeiFakeVideoAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10941Xa();
        }
    }
}
