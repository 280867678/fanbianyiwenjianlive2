package com.hex.wanshiwu.v2.nidongde.p363mt.search;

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
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.donkingliang.labels.LabelsView;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTApi;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Video;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2VideoListResponse;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTVideo;
import com.hex.wanshiwu.v2.nidongde.p363mt.video.MTVideosAdapter;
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
import p013c.p059c.p060a.p072g.p077c.p280u.p282b.C2283b;
import p013c.p059c.p060a.p072g.p077c.p280u.p282b.C2290i;
import us.ljj.vip01.C5413R;

/* compiled from: MTSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.search.MTSearchFragment */
/* loaded from: classes2.dex */
public final class MTSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31026ea = new Companion(null);

    /* renamed from: fa */
    public MTSearchAdapter f31027fa;

    /* renamed from: ga */
    public MTVideosAdapter f31028ga;

    /* renamed from: ha */
    public int f31029ha;
    @NotNull

    /* renamed from: ia */
    public String f31030ia = "";

    /* renamed from: ja */
    public TextView f31031ja;

    /* renamed from: ka */
    public TextView f31032ka;

    /* renamed from: la */
    public EditText f31033la;

    /* compiled from: MTSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.search.MTSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MTSearchFragment m11852a() {
            return new MTSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m11866a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m11853d(MTSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11880Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.lt_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11872Va();
        m11871Wa();
        m11873Ua();
        m11878Pa();
    }

    /* renamed from: Na */
    public final void m11880Na() {
        MTApi a = MTApi.f31015a.m11888a();
        if (a != null) {
            this.f31029ha++;
            this.f29027ca.mo5602b(a.search(AppConst.MTConfig.f28850a + "/api.php//provide/vod/search/?ac=detail&wd=" + this.f31030ia + "&pg=" + this.f31029ha).m5665a(C2290i.f8393a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.u.b.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTSearchFragment.m11858a(MTSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.u.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTSearchFragment.m11859a(MTSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11879Oa() {
        EditText editText = this.f31033la;
        if (editText != null) {
            String obj = editText.getText().toString();
            if (obj.length() < 2) {
                ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
                return;
            }
            this.f31029ha = 0;
            this.f31030ia = obj;
            m11880Na();
            m11874Ta();
            m11869Ya();
            return;
        }
        Intrinsics.m3918f("search_input");
        throw null;
    }

    /* renamed from: Pa */
    public final void m11878Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m11857a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m11877Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31031ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m11876Ra() {
        EditText editText = this.f31033la;
        IBinder iBinder = null;
        if (editText != null) {
            Object systemService = editText.getContext().getSystemService("input_method");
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
        Intrinsics.m3918f("search_input");
        throw null;
    }

    /* renamed from: Sa */
    public final void m11875Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m11874Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m11873Ua() {
        this.f31028ga = new MTVideosAdapter(this, R.layout.lt_av_video_item);
        MTVideosAdapter mTVideosAdapter = this.f31028ga;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31815c(true);
            MTVideosAdapter mTVideosAdapter2 = this.f31028ga;
            if (mTVideosAdapter2 != null) {
                mTVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.u.b.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        MTSearchFragment.m11853d(MTSearchFragment.this);
                    }
                });
                MTVideosAdapter mTVideosAdapter3 = this.f31028ga;
                if (mTVideosAdapter3 != null) {
                    mTVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.u.b.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            MTSearchFragment.m11860a(MTSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(10.0f), true, (int) SizeUtil.m14510a(8), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    MTVideosAdapter mTVideosAdapter4 = this.f31028ga;
                    if (mTVideosAdapter4 != null) {
                        recyclerView.setAdapter(mTVideosAdapter4);
                        MTVideosAdapter mTVideosAdapter5 = this.f31028ga;
                        if (mTVideosAdapter5 != null) {
                            mTVideosAdapter5.m31983b(m11877Qa());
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
    public final void m11872Va() {
        View R = m38794R();
        View findViewById = R == null ? null : R.findViewById(C5413R.C5417id.lt_search_container);
        View findViewById2 = findViewById.findViewById(R.id.cancel_btn);
        Intrinsics.m3926b(findViewById2, "searchContainer.findViewById(R.id.cancel_btn)");
        this.f31032ka = (TextView) findViewById2;
        View findViewById3 = findViewById.findViewById(R.id.search_input);
        Intrinsics.m3926b(findViewById3, "searchContainer.findViewById(R.id.search_input)");
        this.f31033la = (EditText) findViewById3;
        TextView textView = this.f31032ka;
        if (textView != null) {
            textView.setVisibility(0);
            TextView textView2 = this.f31032ka;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.u.b.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MTSearchFragment.m11863a(MTSearchFragment.this, view);
                    }
                });
                EditText editText = this.f31033la;
                if (editText != null) {
                    editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.u.b.a
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                            return MTSearchFragment.m11862a(MTSearchFragment.this, textView3, i, keyEvent);
                        }
                    });
                    EditText editText2 = this.f31033la;
                    if (editText2 != null) {
                        editText2.addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.mt.search.MTSearchFragment$initSearchContainer$3
                            @Override // android.text.TextWatcher
                            public void afterTextChanged(@Nullable Editable editable) {
                                if (editable != null) {
                                    MTSearchFragment mTSearchFragment = MTSearchFragment.this;
                                    if (editable.toString().length() == 0) {
                                        mTSearchFragment.m11875Sa();
                                        mTSearchFragment.m11868Za();
                                        mTSearchFragment.m11876Ra();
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
                    } else {
                        Intrinsics.m3918f("search_input");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("search_input");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("cancel_btn");
                throw null;
            }
        } else {
            Intrinsics.m3918f("cancel_btn");
            throw null;
        }
    }

    /* renamed from: Wa */
    public final void m11871Wa() {
        this.f31027fa = new MTSearchAdapter(this, R.layout.xj_index_item_header, R.layout.lt_av_video_item);
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian));
        MTSearchAdapter mTSearchAdapter = this.f31027fa;
        if (mTSearchAdapter != null) {
            recyclerView.setAdapter(mTSearchAdapter);
            MTSearchAdapter mTSearchAdapter2 = this.f31027fa;
            if (mTSearchAdapter2 != null) {
                mTSearchAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.u.b.j
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        MTSearchFragment.m11855b(MTSearchFragment.this, baseQuickAdapter, view, i);
                    }
                });
            } else {
                Intrinsics.m3918f("searchTuiJianAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("searchTuiJianAdapter");
            throw null;
        }
    }

    /* renamed from: Xa */
    public final View m11870Xa() {
        String str = "没有找到与" + this.f31030ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31030ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31030ia.length() + a, 33);
        TextView textView = this.f31031ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31031ja;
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
    public final void m11869Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m11868Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: b */
    public static final void m11855b(MTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            MTVideo mTVideo = c instanceof MTVideo ? (MTVideo) c : null;
            if (mTVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mTVideo.getVid()), mTVideo.getTitle(), mTVideo.getPic(), "", Platform.MT_AV.f31562va, ""), false, null);
            }
        }
    }

    /* renamed from: a */
    public final void m11857a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C2283b.f8386a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.u.b.f
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                MTSearchFragment.m11861a(MTSearchFragment.this, textView, obj, i);
            }
        });
        MTSearchAdapter mTSearchAdapter = this.f31027fa;
        if (mTSearchAdapter != null) {
            Intrinsics.m3926b(view, "view");
            BaseQuickAdapter.m31977b(mTSearchAdapter, view, 0, 0, 6, null);
            return;
        }
        Intrinsics.m3918f("searchTuiJianAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11861a(MTSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        EditText editText = this$0.f31033la;
        if (editText == null) {
            Intrinsics.m3918f("search_input");
            throw null;
        } else if (obj != null) {
            editText.setText((String) obj);
            this$0.m11879Oa();
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    /* renamed from: a */
    public static final void m11860a(MTSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MTV2Video mTV2Video = obj instanceof MTV2Video ? (MTV2Video) obj : null;
        if (mTV2Video != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_name(), mTV2Video.getVod_pic(), mTV2Video.getVod_play_url(), Platform.MT_AV.f31562va, mTV2Video.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final void m11863a(MTSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m11862a(MTSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m11876Ra();
        this$0.m11879Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m11865a(MTV2VideoListResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getList();
    }

    /* renamed from: a */
    public static final void m11858a(MTSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        MTVideosAdapter mTVideosAdapter = this$0.f31028ga;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31810h();
            int i = this$0.f31029ha;
            Intrinsics.m3926b(it, "it");
            this$0.m11867a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11859a(MTSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        MTVideosAdapter mTVideosAdapter = this$0.f31028ga;
        if (mTVideosAdapter != null) {
            mTVideosAdapter.m31943r().m31810h();
            MTVideosAdapter mTVideosAdapter2 = this$0.f31028ga;
            if (mTVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(mTVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11867a(int i, List<MTV2Video> list) {
        if (list.isEmpty()) {
            MTVideosAdapter mTVideosAdapter = this.f31028ga;
            if (mTVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(mTVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            MTVideosAdapter mTVideosAdapter2 = this.f31028ga;
            if (mTVideosAdapter2 != null) {
                mTVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            MTVideosAdapter mTVideosAdapter3 = this.f31028ga;
            if (mTVideosAdapter3 != null) {
                mTVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m11870Xa();
        }
    }
}
