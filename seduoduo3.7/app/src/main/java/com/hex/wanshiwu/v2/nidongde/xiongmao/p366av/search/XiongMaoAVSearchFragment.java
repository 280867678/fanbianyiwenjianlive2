package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.search;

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
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.video_list.XiongMaoAVVideosAdapter;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p146c.C1426d;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p146c.C1430h;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p146c.C1432j;
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p146c.C1434l;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoAVSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.search.XiongMaoAVSearchFragment */
/* loaded from: classes2.dex */
public final class XiongMaoAVSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31907ea = new Companion(null);

    /* renamed from: ga */
    public XiongMaoAVVideosAdapter f31909ga;

    /* renamed from: ha */
    public int f31910ha;

    /* renamed from: ja */
    public TextView f31912ja;
    @NotNull

    /* renamed from: fa */
    public final XiongMaoAVSearchRecommendAdapter f31908fa = new XiongMaoAVSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31911ia = "";

    /* compiled from: XiongMaoAVSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.search.XiongMaoAVSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoAVSearchFragment m9908a() {
            return new XiongMaoAVSearchFragment();
        }
    }

    /* renamed from: d */
    public static final void m9909d(XiongMaoAVSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9940Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m9932Va();
        m9931Wa();
        m9933Ua();
        m9938Pa();
    }

    /* renamed from: Na */
    public final void m9940Na() {
        XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
        if (a != null) {
            this.f31910ha++;
            this.f29027ca.mo5602b(a.m9988a(this.f31910ha, 2, this.f31911ia).m5665a(C1430h.f7441a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.c.k
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVSearchFragment.m9917a(XiongMaoAVSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.a.c.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVSearchFragment.m9918a(XiongMaoAVSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9939Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() == 0) {
            ToastUtils.m8718a((CharSequence) "请输入搜索内容");
            return;
        }
        this.f31910ha = 0;
        this.f31911ia = obj;
        m9940Na();
        m9934Ta();
        m9929Ya();
    }

    /* renamed from: Pa */
    public final void m9938Pa() {
        if (XiongMaoApi.f31878a.m9980a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(XiongMaoApi.DefaultImpls.m9976a(a, 0, 1, null).m5665a(C1426d.f7437a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoAVSearchFragment.m9919a(XiongMaoAVSearchFragment.this, (XiongMaoHotWordsResponse) obj);
                }
            }, C1432j.f7443a));
        }
    }

    /* renamed from: Qa */
    public final View m9937Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31912ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m9936Ra() {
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
    public final void m9935Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m9934Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m9933Ua() {
        this.f31909ga = new XiongMaoAVVideosAdapter(this, R.layout.you_shou_video_item);
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this.f31909ga;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31815c(true);
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this.f31909ga;
            if (xiongMaoAVVideosAdapter2 != null) {
                xiongMaoAVVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.N.a.c.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiongMaoAVSearchFragment.m9909d(XiongMaoAVSearchFragment.this);
                    }
                });
                XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter3 = this.f31909ga;
                if (xiongMaoAVVideosAdapter3 != null) {
                    xiongMaoAVVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.a.c.a
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiongMaoAVSearchFragment.m9920a(XiongMaoAVSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), false, 0, (int) SizeUtil.m14511a(8.0f), 6, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter4 = this.f31909ga;
                    if (xiongMaoAVVideosAdapter4 != null) {
                        recyclerView.setAdapter(xiongMaoAVVideosAdapter4);
                        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter5 = this.f31909ga;
                        if (xiongMaoAVVideosAdapter5 != null) {
                            xiongMaoAVVideosAdapter5.m31983b(m9937Qa());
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
    public final void m9932Va() {
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.search_container))).setBackgroundResource(R.color.hg_bg);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.hg_text_normal_color));
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.a.c.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiongMaoAVSearchFragment.m9923a(XiongMaoAVSearchFragment.this, view2);
            }
        });
        View R5 = m38794R();
        ((EditText) (R5 == null ? null : R5.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.N.a.c.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XiongMaoAVSearchFragment.m9922a(XiongMaoAVSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.av.search.XiongMaoAVSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XiongMaoAVSearchFragment xiongMaoAVSearchFragment = XiongMaoAVSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xiongMaoAVSearchFragment.m9935Sa();
                        xiongMaoAVSearchFragment.m9928Za();
                        xiongMaoAVSearchFragment.m9936Ra();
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
    public final void m9931Wa() {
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
        ((RecyclerView) view).setAdapter(this.f31908fa);
        this.f31908fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.N.a.c.f
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                XiongMaoAVSearchFragment.m9912b(XiongMaoAVSearchFragment.this, baseQuickAdapter, view2, i2);
            }
        });
    }

    /* renamed from: Xa */
    public final View m9930Xa() {
        String str = "没有找到与" + this.f31911ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31911ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31911ia.length() + a, 33);
        TextView textView = this.f31912ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31912ja;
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
    public final void m9929Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m9928Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public static final void m9919a(XiongMaoAVSearchFragment this$0, XiongMaoHotWordsResponse xiongMaoHotWordsResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9915a(xiongMaoHotWordsResponse.getWords());
        this$0.m9911b(xiongMaoHotWordsResponse.getVideo());
    }

    /* renamed from: b */
    public static final XiongMaoHotWordsResponse m9914b(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return (XiongMaoHotWordsResponse) it.getData();
    }

    /* renamed from: b */
    public final void m9911b(List<XiongMaoVideo> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonIndexSectionModel(true, "热门推荐"));
        for (XiongMaoVideo xiongMaoVideo : list) {
            arrayList.add(new CommonIndexSectionModel(false, xiongMaoVideo));
        }
        this.f31908fa.m31976b(arrayList);
    }

    /* renamed from: a */
    public static final void m9916a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "推荐视频获取失败");
    }

    /* renamed from: a */
    public final void m9915a(List<XiongMaoHotWord> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.hg_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.m31649a(list, C1434l.f7445a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.N.a.c.c
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XiongMaoAVSearchFragment.m9921a(XiongMaoAVSearchFragment.this, textView, obj, i);
            }
        });
        XiongMaoAVSearchRecommendAdapter xiongMaoAVSearchRecommendAdapter = this.f31908fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xiongMaoAVSearchRecommendAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: b */
    public static final void m9912b(XiongMaoAVSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            XiongMaoVideo xiongMaoVideo = c instanceof XiongMaoVideo ? (XiongMaoVideo) c : null;
            if (xiongMaoVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiongMaoVideo.getId()), xiongMaoVideo.getTitle(), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()), xiongMaoVideo.getUrl(), Platform.XiongMao.f31562va, String.valueOf(xiongMaoVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final CharSequence m9926a(TextView textView, int i, XiongMaoHotWord xiongMaoHotWord) {
        return xiongMaoHotWord.getContent();
    }

    /* renamed from: a */
    public static final void m9921a(XiongMaoAVSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText(((XiongMaoHotWord) obj).getContent());
            this$0.m9939Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord");
    }

    /* renamed from: a */
    public static final void m9920a(XiongMaoAVSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
        if (xiongMaoVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiongMaoVideo.getId()), xiongMaoVideo.getTitle(), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()), xiongMaoVideo.getUrl(), Platform.XiongMao.f31562va, String.valueOf(xiongMaoVideo.getId())), false, null);
        }
    }

    /* renamed from: a */
    public static final void m9923a(XiongMaoAVSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m9922a(XiongMaoAVSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m9936Ra();
        this$0.m9939Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m9925a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((XiongMaoVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9917a(XiongMaoAVSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this$0.f31909ga;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31810h();
            int i = this$0.f31910ha;
            Intrinsics.m3926b(it, "it");
            this$0.m9927a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9918a(XiongMaoAVSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this$0.f31909ga;
        if (xiongMaoAVVideosAdapter != null) {
            xiongMaoAVVideosAdapter.m31943r().m31810h();
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this$0.f31909ga;
            if (xiongMaoAVVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiongMaoAVVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m9927a(int i, List<XiongMaoVideo> list) {
        if (list.isEmpty()) {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter = this.f31909ga;
            if (xiongMaoAVVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(xiongMaoAVVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        }
        if (i != 1) {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter2 = this.f31909ga;
            if (xiongMaoAVVideosAdapter2 != null) {
                xiongMaoAVVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            XiongMaoAVVideosAdapter xiongMaoAVVideosAdapter3 = this.f31909ga;
            if (xiongMaoAVVideosAdapter3 != null) {
                xiongMaoAVVideosAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m9930Xa();
        }
    }
}
