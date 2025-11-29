package com.hex.wanshiwu.v2.nidongde.xiaozhu.search;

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
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.category.XiaoZhuGroupListAdapter;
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
import p013c.p059c.p060a.p072g.p077c.p137M.p141d.C1404d;
import p013c.p059c.p060a.p072g.p077c.p137M.p141d.C1405e;
import us.ljj.vip01.C5413R;

/* compiled from: XiaoZhuSearchFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchFragment */
/* loaded from: classes2.dex */
public final class XiaoZhuSearchFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31872ea = new Companion(null);

    /* renamed from: ga */
    public XiaoZhuGroupListAdapter f31874ga;

    /* renamed from: ha */
    public int f31875ha;

    /* renamed from: ja */
    public TextView f31877ja;
    @NotNull

    /* renamed from: fa */
    public final XiaoZhuSearchAdapter f31873fa = new XiaoZhuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ia */
    public String f31876ia = "";

    /* compiled from: XiaoZhuSearchFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiaoZhuSearchFragment m9992a() {
            return new XiaoZhuSearchFragment();
        }
    }

    /* renamed from: a */
    public static final CharSequence m10005a(TextView textView, int i, String str) {
        return str;
    }

    /* renamed from: d */
    public static final void m9993d(XiaoZhuSearchFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10019Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10011Va();
        m10010Wa();
        m10012Ua();
        m10017Pa();
    }

    /* renamed from: Na */
    public final void m10019Na() {
        int i;
        XiaoZhuApi a = XiaoZhuApi.f31834a.m10081a();
        if (a != null) {
            this.f31875ha++;
            this.f29027ca.mo5602b(a.m10083a((this.f31875ha - 1) * 10, (i * 10) - 1, "valid", this.f31876ia).m5687b(C1404d.f7414a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.M.d.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuSearchFragment.m9997a(XiaoZhuSearchFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.M.d.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiaoZhuSearchFragment.m9998a(XiaoZhuSearchFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m10018Oa() {
        View R = m38794R();
        String obj = ((EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input))).getText().toString();
        if (obj.length() < 2) {
            ToastUtils.m8718a((CharSequence) "单汉字不能搜索");
            return;
        }
        this.f31875ha = 0;
        this.f31876ia = obj;
        m10019Na();
        m10013Ta();
        m10008Ya();
    }

    /* renamed from: Pa */
    public final void m10017Pa() {
        String[] keywords = RandomKeywords.f29009b;
        Intrinsics.m3926b(keywords, "keywords");
        ArrayList arrayList = new ArrayList(keywords.length);
        for (String str : keywords) {
            arrayList.add(RandomKeywords.m14655a(str));
        }
        m9996a(_Collections.m4184f((Iterable) arrayList));
    }

    /* renamed from: Qa */
    public final View m10016Qa() {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View inflate = w.inflate(R.layout.xj_search_empty_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result)), false);
        if (inflate != null) {
            this.f31877ja = (TextView) inflate;
            return inflate;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* renamed from: Ra */
    public final void m10015Ra() {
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
    public final void m10014Sa() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(4);
    }

    /* renamed from: Ta */
    public final void m10013Ta() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(4);
    }

    /* renamed from: Ua */
    public final void m10012Ua() {
        this.f31874ga = new XiaoZhuGroupListAdapter(this, R.layout.xz_video_item);
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this.f31874ga;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31815c(true);
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this.f31874ga;
            if (xiaoZhuGroupListAdapter2 != null) {
                xiaoZhuGroupListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.M.d.i
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        XiaoZhuSearchFragment.m9993d(XiaoZhuSearchFragment.this);
                    }
                });
                XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter3 = this.f31874ga;
                if (xiaoZhuGroupListAdapter3 != null) {
                    xiaoZhuGroupListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.M.d.b
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            XiaoZhuSearchFragment.m9999a(XiaoZhuSearchFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                    View R = m38794R();
                    ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                    View R2 = m38794R();
                    ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_result))).m37547a(new GridSpacingItemDecoration((int) SizeUtil.m14511a(12.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null));
                    View R3 = m38794R();
                    RecyclerView recyclerView = (RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.lt_rv_search_result));
                    XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter4 = this.f31874ga;
                    if (xiaoZhuGroupListAdapter4 != null) {
                        recyclerView.setAdapter(xiaoZhuGroupListAdapter4);
                        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter5 = this.f31874ga;
                        if (xiaoZhuGroupListAdapter5 != null) {
                            xiaoZhuGroupListAdapter5.m31983b(m10016Qa());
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
    public final void m10011Va() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.cancel_btn))).setVisibility(0);
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.cancel_btn))).setTextColor(m38807G().getColor(R.color.white));
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.cancel_btn))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.M.d.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiaoZhuSearchFragment.m10002a(XiaoZhuSearchFragment.this, view2);
            }
        });
        View R4 = m38794R();
        ((EditText) (R4 == null ? null : R4.findViewById(C5413R.C5417id.search_input))).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: c.c.a.g.c.M.d.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return XiaoZhuSearchFragment.m10001a(XiaoZhuSearchFragment.this, textView, i, keyEvent);
            }
        });
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.search_input);
        }
        ((EditText) view).addTextChangedListener(new TextWatcher() { // from class: com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchFragment$initSearchContainer$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                if (editable != null) {
                    XiaoZhuSearchFragment xiaoZhuSearchFragment = XiaoZhuSearchFragment.this;
                    if (editable.toString().length() == 0) {
                        xiaoZhuSearchFragment.m10014Sa();
                        xiaoZhuSearchFragment.m10007Za();
                        xiaoZhuSearchFragment.m10015Ra();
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
    public final void m10010Wa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.lt_rv_search_tui_jian);
        }
        ((RecyclerView) view).setAdapter(this.f31873fa);
    }

    /* renamed from: Xa */
    public final View m10009Xa() {
        String str = "没有找到与" + this.f31876ia + "相关内容";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f31876ia, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(m38807G().getColor(R.color.xj_category_selected)), a, this.f31876ia.length() + a, 33);
        TextView textView = this.f31877ja;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.f31877ja;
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
    public final void m10008Ya() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_result))).setVisibility(0);
    }

    /* renamed from: Za */
    public final void m10007Za() {
        View R = m38794R();
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian))).setVisibility(0);
    }

    /* renamed from: a */
    public final void m9996a(List<String> list) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View view = w.inflate(R.layout.xj_search_key_word_view, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.lt_rv_search_tui_jian)), false);
        ((TextView) view.findViewById(R.id.hot_word_tips)).setTextColor(m38807G().getColor(R.color.white));
        View findViewById = view.findViewById(R.id.labelsView);
        Intrinsics.m3926b(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
        labelsView.setLabelTextColor(m38807G().getColor(R.color.white));
        labelsView.m31649a(_Collections.m4184f((Iterable) list), C1405e.f7415a);
        labelsView.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.M.d.c
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i) {
                XiaoZhuSearchFragment.m10000a(XiaoZhuSearchFragment.this, textView, obj, i);
            }
        });
        XiaoZhuSearchAdapter xiaoZhuSearchAdapter = this.f31873fa;
        Intrinsics.m3926b(view, "view");
        BaseQuickAdapter.m31977b(xiaoZhuSearchAdapter, view, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m10000a(XiaoZhuSearchFragment this$0, TextView textView, Object obj, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        EditText editText = (EditText) (R == null ? null : R.findViewById(C5413R.C5417id.search_input));
        if (obj != null) {
            editText.setText((String) obj);
            this$0.m10018Oa();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* renamed from: a */
    public static final void m9999a(XiaoZhuSearchFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
        if (xiaoZhuVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), Platform.XIAO_ZHU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XIAO_ZHU_SHI_PIN.f31561ua, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), String.valueOf(xiaoZhuVideo.getId()), Intrinsics.m3930a(AppConst.XiaoZhuConfig.f28948b, (Object) xiaoZhuVideo.getUploadedPath()), ""));
        }
    }

    /* renamed from: a */
    public static final void m10002a(XiaoZhuSearchFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final boolean m10001a(XiaoZhuSearchFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.m3923c(this$0, "this$0");
        if (i != 3) {
            return false;
        }
        this$0.m10015Ra();
        this$0.m10018Oa();
        return true;
    }

    /* renamed from: a */
    public static final List m10004a(XiaoZhuChannelContentResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getVideos();
    }

    /* renamed from: a */
    public static final void m9997a(XiaoZhuSearchFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this$0.f31874ga;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31810h();
            int i = this$0.f31875ha;
            Intrinsics.m3926b(it, "it");
            this$0.m10006a(i, it);
            return;
        }
        Intrinsics.m3918f("searchResultAdapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9998a(XiaoZhuSearchFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this$0.f31874ga;
        if (xiaoZhuGroupListAdapter != null) {
            xiaoZhuGroupListAdapter.m31943r().m31810h();
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this$0.f31874ga;
            if (xiaoZhuGroupListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuGroupListAdapter2.m31943r(), false, 1, null);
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
    public final void m10006a(int i, List<XiaoZhuVideo> list) {
        if (list.isEmpty()) {
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter = this.f31874ga;
            if (xiaoZhuGroupListAdapter != null) {
                BaseLoadMoreModule.m31824a(xiaoZhuGroupListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (i != 1) {
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter2 = this.f31874ga;
            if (xiaoZhuGroupListAdapter2 != null) {
                xiaoZhuGroupListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else if (!list.isEmpty()) {
            XiaoZhuGroupListAdapter xiaoZhuGroupListAdapter3 = this.f31874ga;
            if (xiaoZhuGroupListAdapter3 != null) {
                xiaoZhuGroupListAdapter3.m31976b(list);
            } else {
                Intrinsics.m3918f("searchResultAdapter");
                throw null;
            }
        } else {
            m10009Xa();
        }
    }
}
