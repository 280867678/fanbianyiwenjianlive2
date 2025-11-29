package tencent.p449nm;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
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
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1540l0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p327jo.XiaoZhuSearchAdapter;
import tencent.p356km.TomApi;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p511pm.TomVideosAdapter;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: TomSearchFragment.kt */
/* renamed from: tencent.nm.k */
/* loaded from: classes.dex */
public final class C3522k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f14951n0 = 0;

    /* renamed from: j0 */
    public TomVideosAdapter f14954j0;

    /* renamed from: k0 */
    public int f14955k0;

    /* renamed from: m0 */
    public TextView f14957m0;

    /* renamed from: h0 */
    public Map<Integer, View> f14952h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XiaoZhuSearchAdapter f14953i0 = new XiaoZhuSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);

    /* renamed from: l0 */
    public String f14956l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.zyd_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m6721e1(R.id.zyd_search_container).setBackgroundResource(R.color.hg_bg);
        ((ConstraintLayout) m6721e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m6721e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m6721e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m6721e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.nm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3522k kVar = C3522k.this;
                int i = C3522k.f14951n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m6721e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.nm.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3522k kVar = C3522k.this;
                int i2 = C3522k.f14951n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m6718h1();
                kVar.m6719g1();
                return true;
            }
        });
        ((EditText) m6721e1(R.id.search_input)).addTextChangedListener(new TomSearchFragment(this));
        ((RecyclerView) m6721e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m6721e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m6721e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f14953i0);
        TomVideosAdapter jVar = new TomVideosAdapter(this, R.layout.lt_gc_video_item);
        this.f14954j0 = jVar;
        jVar.m8741i().m9960i(true);
        TomVideosAdapter jVar2 = this.f14954j0;
        if (jVar2 != null) {
            LoadMoreModule i = jVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.nm.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3522k kVar = C3522k.this;
                    int i2 = C3522k.f14951n0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m6720f1();
                }
            };
            i.m9960i(true);
            TomVideosAdapter jVar3 = this.f14954j0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.nm.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C3522k kVar = C3522k.this;
                        int i3 = C3522k.f14951n0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        TomVideo tomVideo = obj instanceof TomVideo ? (TomVideo) obj : null;
                        if (tomVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(tomVideo.getId()), tomVideo.getTitle(), tomVideo.getTitlepic(), "", EnumC4689a.TOM.serviceName, ""), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m6721e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m6721e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m6721e1(R.id.lt_rv_search_result);
                TomVideosAdapter jVar4 = this.f14954j0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    TomVideosAdapter jVar5 = this.f14954j0;
                    if (jVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m6721e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f14957m0 = (TextView) inflate;
                        jVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m6721e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C3515c.f14944a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.nm.e
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C3522k kVar = C3522k.this;
                                int i4 = C3522k.f14951n0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m6721e1(R.id.search_input)).setText((String) obj);
                                kVar.m6719g1();
                            }
                        });
                        XiaoZhuSearchAdapter jVar6 = this.f14953i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar6, inflate2, 0, 0, 6, null);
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
        this.f14952h0.clear();
    }

    /* renamed from: e1 */
    public View m6721e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14952h0;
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
    public final void m6720f1() {
        Objects.requireNonNull(TomApi.f12924a);
        TomApi iVar = TomApi.C2972a.f12926b;
        if (iVar != null) {
            int i = this.f14955k0 + 1;
            this.f14955k0 = i;
            CompositeDisposable aVar = this.f9200e0;
            String str = this.f14956l0;
            C5964j.m2153e(str, "kw");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(C4211b.m5265f(new Tuples("deviceId", C1540l0.f7640b), new Tuples("plat", "1")));
            linkedHashMap.put("page", String.valueOf(i));
            linkedHashMap.put("keyword", str);
            aVar.mo1729c(iVar.m7341c(linkedHashMap).m3712c(C3519g.f14948a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nm.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3522k kVar = C3522k.this;
                    List list = (List) obj;
                    int i2 = C3522k.f14951n0;
                    C5964j.m2153e(kVar, "this$0");
                    TomVideosAdapter jVar = kVar.f14954j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        int i3 = kVar.f14955k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            TomVideosAdapter jVar2 = kVar.f14954j0;
                            if (jVar2 != null) {
                                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (i3 != 1) {
                            TomVideosAdapter jVar3 = kVar.f14954j0;
                            if (jVar3 != null) {
                                jVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            TomVideosAdapter jVar4 = kVar.f14954j0;
                            if (jVar4 != null) {
                                jVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f14956l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f14956l0, 0, false, 6);
                            outline.m3620j0(kVar.f14956l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f14957m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f14957m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.nm.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3522k kVar = C3522k.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3522k.f14951n0;
                    C5964j.m2153e(kVar, "this$0");
                    TomVideosAdapter jVar = kVar.f14954j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        TomVideosAdapter jVar2 = kVar.f14954j0;
                        if (jVar2 != null) {
                            LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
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
    public final void m6719g1() {
        String obj = ((EditText) m6721e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f14955k0 = 0;
        this.f14956l0 = obj;
        m6720f1();
        ((RecyclerView) m6721e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m6721e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m6718h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m6721e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14952h0.clear();
    }
}
