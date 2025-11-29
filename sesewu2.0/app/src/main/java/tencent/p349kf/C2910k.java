package tencent.p349kf;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p256hf.HGApi;
import tencent.p362ks.Schedulers;
import tencent.p411mf.HGRequestType;
import tencent.p411mf.HGUtil;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: HGSearchFragment.kt */
/* renamed from: tencent.kf.k */
/* loaded from: classes.dex */
public final class C2910k extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f12819o0 = 0;

    /* renamed from: i0 */
    public final String f12821i0;

    /* renamed from: k0 */
    public HGSearchVideoAdapter f12823k0;

    /* renamed from: l0 */
    public int f12824l0;

    /* renamed from: n0 */
    public TextView f12826n0;

    /* renamed from: h0 */
    public Map<Integer, View> f12820h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final HQSearchTuiJianAdapter f12822j0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: m0 */
    public String f12825m0 = "";

    public C2910k() {
        String simpleName = C2910k.class.getSimpleName();
        C5964j.m2154d(simpleName, "HGSearchFragment::class.java.simpleName");
        this.f12821i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m7356e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m7356e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m7356e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m7356e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.kf.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2910k kVar = C2910k.this;
                int i = C2910k.f12819o0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m7356e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.kf.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2910k kVar = C2910k.this;
                int i2 = C2910k.f12819o0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m7353h1();
                kVar.m7354g1();
                return true;
            }
        });
        ((EditText) m7356e1(R.id.search_input)).addTextChangedListener(new HGSearchFragment(this));
        ((RecyclerView) m7356e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m7356e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m7356e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f12822j0);
        HGSearchVideoAdapter lVar = new HGSearchVideoAdapter(this, R.layout.hg_index_video_item);
        this.f12823k0 = lVar;
        lVar.m8741i().m9960i(true);
        HGSearchVideoAdapter lVar2 = this.f12823k0;
        if (lVar2 != null) {
            LoadMoreModule i = lVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.kf.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2910k kVar = C2910k.this;
                    int i2 = C2910k.f12819o0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m7355f1();
                }
            };
            i.m9960i(true);
            HGSearchVideoAdapter lVar3 = this.f12823k0;
            if (lVar3 != null) {
                lVar3.f8760i = new AbstractC2229c() { // from class: tencent.kf.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2910k kVar = C2910k.this;
                        int i3 = C2910k.f12819o0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
                        if (hGVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", EnumC4689a.HG_OFFICIAL.serviceName, ""), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m7356e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m7356e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7356e1(R.id.lt_rv_search_result);
                HGSearchVideoAdapter lVar4 = this.f12823k0;
                if (lVar4 != null) {
                    recyclerView.setAdapter(lVar4);
                    HGSearchVideoAdapter lVar5 = this.f12823k0;
                    if (lVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7356e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f12826n0 = (TextView) inflate;
                        lVar5.m8737p(inflate);
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i2 = 0;
                        while (i2 < length) {
                            String str = strArr[i2];
                            i2++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        List l = C4211b.m5259l(arrayList);
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m7356e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C2908h.f12817a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.kf.f
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C2910k kVar = C2910k.this;
                                int i4 = C2910k.f12819o0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m7356e1(R.id.search_input)).setText((String) obj);
                                kVar.m7354g1();
                            }
                        });
                        HQSearchTuiJianAdapter mVar = this.f12822j0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
                        return;
                    }
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
                C5964j.m2147k("searchResultAdapter");
                throw null;
            }
            C5964j.m2147k("searchResultAdapter");
            throw null;
        }
        C5964j.m2147k("searchResultAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12820h0.clear();
    }

    /* renamed from: e1 */
    public View m7356e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12820h0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f1 */
    public final void m7355f1() {
        Objects.requireNonNull(HGApi.f10264a);
        HGApi aVar = HGApi.C2273a.f10266b;
        if (aVar != null) {
            this.f12824l0++;
            TreeMap treeMap = new TreeMap();
            String encode = URLEncoder.encode(this.f12825m0);
            C5964j.m2154d(encode, "encode(kw)");
            treeMap.put("q", encode);
            treeMap.put("pageNo", String.valueOf(this.f12824l0));
            treeMap.put("pageSize", "10");
            HGUtil.m7051a(HGRequestType.HG_GET, "/es/mov/search", treeMap);
            CompositeDisposable aVar2 = this.f9200e0;
            String str = this.f12825m0;
            int i = this.f12824l0;
            C5964j.m2154d(treeMap, "params");
            aVar2.mo1729c(aVar.m8276b(str, i, 10, treeMap).m3712c(C2905e.f12814a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kf.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2910k kVar = C2910k.this;
                    List list = (List) obj;
                    int i2 = C2910k.f12819o0;
                    C5964j.m2153e(kVar, "this$0");
                    HGSearchVideoAdapter lVar = kVar.f12823k0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        int i3 = kVar.f12824l0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            HGSearchVideoAdapter lVar2 = kVar.f12823k0;
                            if (lVar2 != null) {
                                LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            HGSearchVideoAdapter lVar3 = kVar.f12823k0;
                            if (lVar3 != null) {
                                lVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            HGSearchVideoAdapter lVar4 = kVar.f12823k0;
                            if (lVar4 != null) {
                                lVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f12825m0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f12825m0, 0, false, 6);
                            outline.m3620j0(kVar.f12825m0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f12826n0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f12826n0 == null) {
                                    C5964j.m2147k("emptyViewContentUI");
                                    throw null;
                                }
                                return;
                            }
                            C5964j.m2147k("emptyViewContentUI");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.kf.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2910k kVar = C2910k.this;
                    int i2 = C2910k.f12819o0;
                    C5964j.m2153e(kVar, "this$0");
                    Log.e(kVar.f12821i0, "search error", (Throwable) obj);
                    HGSearchVideoAdapter lVar = kVar.f12823k0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        HGSearchVideoAdapter lVar2 = kVar.f12823k0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }));
        }
    }

    /* renamed from: g1 */
    public final void m7354g1() {
        String obj = ((EditText) m7356e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f12824l0 = 0;
        this.f12825m0 = obj;
        m7355f1();
        ((RecyclerView) m7356e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7356e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7353h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7356e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12820h0.clear();
    }
}
