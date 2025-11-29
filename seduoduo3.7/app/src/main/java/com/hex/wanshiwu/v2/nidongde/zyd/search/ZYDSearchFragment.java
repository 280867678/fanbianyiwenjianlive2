package com.hex.wanshiwu.v2.nidongde.zyd.search;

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
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSearchRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDHotWord;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.hex.wanshiwu.v2.nidongde.zyd.video.ZYDVideosAdapter;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p176U.p180d.C1634c;
import p013c.p059c.p060a.p072g.p077c.p176U.p180d.C1635d;
import p013c.p059c.p060a.p072g.p077c.p176U.p180d.C1641j;
import p013c.p059c.p060a.p072g.p077c.p176U.p180d.C1643l;
import us.ljj.vip01.C5413R;

/* compiled from: ZYDSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.search.ZYDSearchFragment */
/* loaded from: classes2.dex */
public final class ZYDSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32200ea = new Companion(null);

    /* renamed from: ga */
    public ZYDVideosAdapter f32202ga;

    /* renamed from: ha */
    public int f32203ha;

    /* renamed from: ja */
    public TextView f32205ja;
    @NotNull

    /* renamed from: fa */
    public final ZYDSearchAdapter f32201fa = new ZYDSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);
    @NotNull

    /* renamed from: ia */
    public String f32204ia = "";

    /* compiled from: ZYDSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.search.ZYDSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZYDSearchFragment m9187a() {
            return new ZYDSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m9188d(ZYDSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9220Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.zyd_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9212Va();
        m9211Wa();
        m9213Ua();
        m9218Pa();
    }

    /* renamed from: Na */
    public final void m9220Na() {
        ZYDApi a = ZYDApi.f32171a.m9268a();
        if (a != null) {
            this.f32203ha++;
            this.f29027ca.mo5602b(a.m9273a(new ZYDSearchRequest(this.f32204ia, String.valueOf(this.f32203ha), null, 4, null)).m5665a(C1643l.f7674a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.d.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDSearchFragment.m9196a(ZYDSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.U.d.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDSearchFragment.m9197a(ZYDSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9219Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f32203ha = 0;
        this.f32204ia = obj;
        m9220Na();
        m9214Ta();
        m9209Ya();
    }

    /* renamed from: Pa */
    public final void m9218Pa() {
        if (ZYDApi.f32171a.m9268a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            ZYDApi a = ZYDApi.f32171a.m9268a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m9277a().m5665a(C1634c.f7665a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.d.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDSearchFragment.m9198a(ZYDSearchFragment.this, (ZYDSearchHotResponse) obj);
                }
            }, C1635d.f7666a));
        }
    }

    /* renamed from: Qa */
    public final View m9217Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f32205ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9216Ra() {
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
    public final void m9215Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9214Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9213Ua() {
        this.f32202ga = new ZYDVideosAdapter(this, R.layout.lt_gc_video_item);
        ZYDVideosAdapter zYDVideosAdapter = this.f32202ga;
        if (zYDVideosAdapter != null) {
            zYDVideosAdapter.m31943r().m31815c(true);
            ZYDVideosAdapter zYDVideosAdapter2 = this.f32202ga;
            if (zYDVideosAdapter2 != null) {
                zYDVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.U.d.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        ZYDSearchFragment.m9188d(ZYDSearchFragment.this);
                    }
                });
                ZYDVideosAdapter zYDVideosAdapter3 = this.f32202ga;
                if (zYDVideosAdapter3 != null) {
                    zYDVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.U.d.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            ZYDSearchFragment.m9199a(ZYDSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), false, 0, 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    ZYDVideosAdapter zYDVideosAdapter4 = this.f32202ga;
                    if (zYDVideosAdapter4 != null) {
                        recyclerView.setAdapter(zYDVideosAdapter4);
                        ZYDVideosAdapter zYDVideosAdapter5 = this.f32202ga;
                        if (zYDVideosAdapter5 != null) {
                            zYDVideosAdapter5.m31983b(m9217Qa());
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
    public final void m9212Va() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.zyd_search_container)).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((ConstraintLayout) (R2 == null ? null : R2.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R5 = m38794R();
        ((TextView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.U.d.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ZYDSearchFragment.m9202a(ZYDSearchFragment.this, view2);
            }
        });
        View R6 = m38794R();
        ((EditText) (R6 == null ? null : R6.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.U.d.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ZYDSearchFragment.m9201a(ZYDSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R7 = m38794R();
        if (R7 != null) {
            view = R7.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.zyd.search.ZYDSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    ZYDSearchFragment zYDSearchFragment = ZYDSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        zYDSearchFragment.m9215Sa();
                        zYDSearchFragment.m9208Za();
                        zYDSearchFragment.m9216Ra();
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
    public final void m9211Wa() {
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
        ((RecyclerView) view).setAdapter(this.f32201fa);
        this.f32201fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.U.d.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                ZYDSearchFragment.m9191b(ZYDSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m9210Xa() {
        String str = "没有找到与" + this.f32204ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f32204ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f32204ia.length() + a, 33);
        TextView textView = this.f32205ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f32205ja;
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
    public final void m9209Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9208Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m9198a(ZYDSearchFragment this$0, ZYDSearchHotResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m9190c(it);
    }

    /* renamed from: b */
    public static final ZYDSearchHotResponse m9194b(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return (ZYDSearchHotResponse) it.getData();
    }

    /* renamed from: c */
    public final void m9190c(ZYDSearchHotResponse zYDSearchHotResponse) {
        m9193b(zYDSearchHotResponse);
        m9204a(zYDSearchHotResponse);
    }

    /* renamed from: a */
    public static final void m9195a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "热词获取失败");
    }

    /* renamed from: b */
    public final void m9193b(ZYDSearchHotResponse zYDSearchHotResponse) {
        List<ZYDVideo> videoList = zYDSearchHotResponse.getVideoList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
        for (ZYDVideo zYDVideo : videoList) {
            arrayList.add(new CommonIndexSectionModel(false, zYDVideo));
        }
        this.f32201fa.m31976b(arrayList);
    }

    /* renamed from: a */
    public final void m9204a(ZYDSearchHotResponse zYDSearchHotResponse) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(zYDSearchHotResponse.getHot(), C1641j.f7672a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.U.d.e
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                ZYDSearchFragment.m9200a(ZYDSearchFragment.this, textView, obj, i);
            }
        });
        ZYDSearchAdapter zYDSearchAdapter = this.f32201fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(zYDSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m9191b(ZYDSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            ZYDVideo zYDVideo = c instanceof ZYDVideo ? (ZYDVideo) c : null;
            if (zYDVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", Platform.ZYD.f31562va, String.valueOf(zYDVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final CharSequence m9206a(TextView textView, int i, ZYDHotWord zYDHotWord) {
        return zYDHotWord.getName();
    }

    /* renamed from: a */
    public static final void m9200a(ZYDSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((ZYDHotWord) obj).getName());
            this$0.m9219Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDHotWord");
    }

    /* renamed from: a */
    public static final void m9199a(ZYDSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ZYDVideo zYDVideo = obj instanceof ZYDVideo ? (ZYDVideo) obj : null;
        if (zYDVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", Platform.ZYD.f31562va, String.valueOf(zYDVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9202a(ZYDSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9201a(ZYDSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9216Ra();
        this$0.m9219Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9205a(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCommonResponse) it.getData()).getVideoList();
    }

    /* renamed from: a */
    public static final void m9196a(ZYDSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        ZYDVideosAdapter zYDVideosAdapter = this$0.f32202ga;
        if (zYDVideosAdapter != null) {
            zYDVideosAdapter.m31943r().m31810h();
            int i = this$0.f32203ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9207a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9197a(ZYDSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ZYDVideosAdapter zYDVideosAdapter = this$0.f32202ga;
        if (zYDVideosAdapter != null) {
            zYDVideosAdapter.m31943r().m31810h();
            ZYDVideosAdapter zYDVideosAdapter2 = this$0.f32202ga;
            if (zYDVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zYDVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9207a(int i, List<ZYDVideo> list) {
        if (list.isEmpty()) {
            ZYDVideosAdapter zYDVideosAdapter = this.f32202ga;
            if (zYDVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(zYDVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            ZYDVideosAdapter zYDVideosAdapter2 = this.f32202ga;
            if (zYDVideosAdapter2 != null) {
                zYDVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            ZYDVideosAdapter zYDVideosAdapter3 = this.f32202ga;
            if (zYDVideosAdapter3 != null) {
                zYDVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9210Xa();
        }
    }
}
