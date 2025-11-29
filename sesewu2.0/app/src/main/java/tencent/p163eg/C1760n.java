package tencent.p163eg;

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
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1541m;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p195fg.KHUtil;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p349kf.HQSearchTuiJianAdapter;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p690vf.KHApi;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p721wf.KHVideosListAdapter;

/* compiled from: KHSearchFragment.kt */
/* renamed from: tencent.eg.n */
/* loaded from: classes.dex */
public final class C1760n extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f8500n0 = 0;

    /* renamed from: j0 */
    public KHVideosListAdapter f8503j0;

    /* renamed from: k0 */
    public int f8504k0;

    /* renamed from: m0 */
    public TextView f8506m0;

    /* renamed from: h0 */
    public Map<Integer, View> f8501h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final HQSearchTuiJianAdapter f8502i0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f8505l0 = "";

    public C1760n() {
        C5964j.m2154d(C1760n.class.getSimpleName(), "KHSearchFragment::class.java.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m8885e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m8885e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m8885e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m8885e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.eg.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1760n nVar = C1760n.this;
                int i = C1760n.f8500n0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((EditText) m8885e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.eg.l
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C1760n nVar = C1760n.this;
                int i2 = C1760n.f8500n0;
                C5964j.m2153e(nVar, "this$0");
                if (i != 3) {
                    return false;
                }
                nVar.m8882h1();
                nVar.m8883g1();
                return true;
            }
        });
        ((EditText) m8885e1(R.id.search_input)).addTextChangedListener(new KHSearchFragment(this));
        ((RecyclerView) m8885e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m8885e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m8885e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f8502i0);
        KHVideosListAdapter iVar = new KHVideosListAdapter(this, R.layout.kh_video_item);
        this.f8503j0 = iVar;
        iVar.m8741i().m9960i(true);
        KHVideosListAdapter iVar2 = this.f8503j0;
        if (iVar2 != null) {
            LoadMoreModule i = iVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.eg.k
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1760n nVar = C1760n.this;
                    int i2 = C1760n.f8500n0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m8884f1();
                }
            };
            i.m9960i(true);
            KHVideosListAdapter iVar3 = this.f8503j0;
            if (iVar3 != null) {
                iVar3.f8760i = new AbstractC2229c() { // from class: tencent.eg.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C1760n nVar = C1760n.this;
                        int i3 = C1760n.f8500n0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
                        if (kHVideo != null) {
                            EnumC4689a aVar = EnumC4689a.KH;
                            VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", ""));
                        }
                    }
                };
                ((RecyclerView) m8885e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m8885e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m8885e1(R.id.lt_rv_search_result);
                KHVideosListAdapter iVar4 = this.f8503j0;
                if (iVar4 != null) {
                    recyclerView.setAdapter(iVar4);
                    KHVideosListAdapter iVar5 = this.f8503j0;
                    if (iVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8885e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f8506m0 = (TextView) inflate;
                        iVar5.m8737p(inflate);
                        Objects.requireNonNull(KHApi.f22597a);
                        KHApi aVar = KHApi.C5871a.f22599b;
                        if (aVar != null) {
                            String i2 = C5964j.m2149i(C1541m.f7646f, "/rank/hotSearch?pageNo=1&pageSize=15");
                            CompositeDisposable aVar2 = this.f9200e0;
                            Map<String, String> c = KHUtil.m8563c();
                            C5964j.m2154d(c, "generateKHLoginedHeaders()");
                            aVar2.mo1729c(aVar.m2213i(i2, c).m3712c(C1753f.f8493a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.eg.a
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C1760n nVar = C1760n.this;
                                    List list = (List) obj;
                                    int i3 = C1760n.f8500n0;
                                    C5964j.m2153e(nVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    View inflate2 = nVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) nVar.m8885e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(C4211b.m5259l(list), C1750c.f8490a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.eg.j
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i4) {
                                            C1760n nVar2 = C1760n.this;
                                            int i5 = C1760n.f8500n0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) nVar2.m8885e1(R.id.search_input)).setText((String) obj2);
                                            nVar2.m8883g1();
                                        }
                                    });
                                    HQSearchTuiJianAdapter mVar = nVar.f8502i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
                                }
                            }, C1751d.f8491a));
                            return;
                        }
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
        this.f8501h0.clear();
    }

    /* renamed from: e1 */
    public View m8885e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8501h0;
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
    public final void m8884f1() {
        Objects.requireNonNull(KHApi.f22597a);
        KHApi aVar = KHApi.C5871a.f22599b;
        if (aVar != null) {
            this.f8504k0++;
            String i = C5964j.m2149i(C1541m.f7646f, "/search");
            Map<String, String> c = KHUtil.m8563c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("keyWord", this.f8505l0);
            treeMap.put("operationType", "1");
            treeMap.put("pageNo", String.valueOf(this.f8504k0));
            treeMap.put("pageSize", "12");
            treeMap.put("type", "2");
            treeMap.put("channelId", "");
            KHCommonRequest a = KHUtil.m8565a(treeMap);
            C5964j.m2155c(a);
            C5964j.m2154d(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable aVar2 = this.f9200e0;
            C5964j.m2154d(c, "headers");
            aVar2.mo1729c(aVar.m2214h(i, c, a).m3712c(C1755h.f8495a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.eg.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1760n nVar = C1760n.this;
                    List list = (List) obj;
                    int i2 = C1760n.f8500n0;
                    C5964j.m2153e(nVar, "this$0");
                    KHVideosListAdapter iVar = nVar.f8503j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        int i3 = nVar.f8504k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KHVideosListAdapter iVar2 = nVar.f8503j0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            KHVideosListAdapter iVar3 = nVar.f8503j0;
                            if (iVar3 != null) {
                                iVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            KHVideosListAdapter iVar4 = nVar.f8503j0;
                            if (iVar4 != null) {
                                iVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), nVar.f8505l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, nVar.f8505l0, 0, false, 6);
                            outline.m3620j0(nVar.f8505l0, h, spannableStringBuilder, new ForegroundColorSpan(nVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = nVar.f8506m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (nVar.f8506m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.eg.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1760n nVar = C1760n.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1760n.f8500n0;
                    C5964j.m2153e(nVar, "this$0");
                    KHVideosListAdapter iVar = nVar.f8503j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        KHVideosListAdapter iVar2 = nVar.f8503j0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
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
    public final void m8883g1() {
        String obj = ((EditText) m8885e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f8504k0 = 0;
        this.f8505l0 = obj;
        m8884f1();
        ((RecyclerView) m8885e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8885e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m8882h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8885e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8501h0.clear();
    }
}
