package tencent.p204fp;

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
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p108cp.YTApi;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p235gp.YTVideosAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: YTSearchFragment.kt */
/* renamed from: tencent.fp.p */
/* loaded from: classes.dex */
public final class C2049p extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f9385n0 = 0;

    /* renamed from: j0 */
    public YTVideosAdapter f9388j0;

    /* renamed from: k0 */
    public int f9389k0;

    /* renamed from: m0 */
    public TextView f9391m0;

    /* renamed from: h0 */
    public Map<Integer, View> f9386h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final YTSearchAdapter f9387i0 = new YTSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);

    /* renamed from: l0 */
    public String f9390l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.zyd_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m8539e1(R.id.zyd_search_container).setBackgroundResource(R.color.hg_bg);
        ((ConstraintLayout) m8539e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m8539e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m8539e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m8539e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fp.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2049p pVar = C2049p.this;
                int i = C2049p.f9385n0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m950K0().finish();
            }
        });
        ((EditText) m8539e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.fp.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2049p pVar = C2049p.this;
                int i2 = C2049p.f9385n0;
                C5964j.m2153e(pVar, "this$0");
                if (i != 3) {
                    return false;
                }
                pVar.m8536h1();
                pVar.m8537g1();
                return true;
            }
        });
        ((EditText) m8539e1(R.id.search_input)).addTextChangedListener(new YTSearchFragment(this));
        int i = 3;
        ((RecyclerView) m8539e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m8539e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m8539e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f9387i0);
        this.f9387i0.f8760i = new AbstractC2229c() { // from class: tencent.fp.i
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C2049p pVar = C2049p.this;
                int i3 = C2049p.f9385n0;
                C5964j.m2153e(pVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    YTVideo yTVideo = obj2 instanceof YTVideo ? (YTVideo) obj2 : null;
                    if (yTVideo != null) {
                        VideoDetailsActivityV2.m11432D(pVar.m946M0(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", EnumC4689a.YT.serviceName, String.valueOf(yTVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        YTVideosAdapter fVar = new YTVideosAdapter(this, R.layout.lt_gc_video_item);
        this.f9388j0 = fVar;
        fVar.m8741i().m9960i(true);
        YTVideosAdapter fVar2 = this.f9388j0;
        if (fVar2 != null) {
            LoadMoreModule i2 = fVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.fp.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2049p pVar = C2049p.this;
                    int i3 = C2049p.f9385n0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m8538f1();
                }
            };
            i2.m9960i(true);
            YTVideosAdapter fVar3 = this.f9388j0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.fp.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C2049p pVar = C2049p.this;
                        int i4 = C2049p.f9385n0;
                        C5964j.m2153e(pVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        YTVideo yTVideo = obj instanceof YTVideo ? (YTVideo) obj : null;
                        if (yTVideo != null) {
                            VideoDetailsActivityV2.m11432D(pVar.m946M0(), new Video(String.valueOf(yTVideo.getId()), yTVideo.getTitle(), yTVideo.getImg(), "", EnumC4689a.YT.serviceName, String.valueOf(yTVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m8539e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m8539e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m8539e1(R.id.lt_rv_search_result);
                YTVideosAdapter fVar4 = this.f9388j0;
                if (fVar4 != null) {
                    recyclerView.setAdapter(fVar4);
                    YTVideosAdapter fVar5 = this.f9388j0;
                    if (fVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8539e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f9391m0 = (TextView) inflate;
                        fVar5.m8737p(inflate);
                        Objects.requireNonNull(YTApi.f7026a);
                        YTApi iVar = YTApi.C1430a.f7028b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            aVar.mo1729c(XJUtil.m3457u(iVar, null, null, null, null, null, "hot", null, "1", null, null, 863, null).m3712c(C2041f.f9376a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fp.j
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C2049p pVar = C2049p.this;
                                    List list = (List) obj;
                                    int i3 = C2049p.f9385n0;
                                    C5964j.m2153e(pVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    ArrayList arrayList = new ArrayList();
                                    Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList, list);
                                    while (c0.hasNext()) {
                                        arrayList.add(new CommonIndexSectionModel(false, (YTVideo) c0.next()));
                                    }
                                    pVar.f9387i0.m8735r(arrayList);
                                    String[] strArr = RandomKeywords.f7567b;
                                    C5964j.m2154d(strArr, "keywords");
                                    ArrayList arrayList2 = new ArrayList(strArr.length);
                                    int length = strArr.length;
                                    int i4 = 0;
                                    while (i4 < length) {
                                        String str = strArr[i4];
                                        i4++;
                                        arrayList2.add(RandomKeywords.m9086a(str));
                                    }
                                    List l = C4211b.m5259l(arrayList2);
                                    View inflate2 = pVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) pVar.m8539e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(l, C2036a.f9371a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.fp.g
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i5) {
                                            C2049p pVar2 = C2049p.this;
                                            int i6 = C2049p.f9385n0;
                                            C5964j.m2153e(pVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) pVar2.m8539e1(R.id.search_input)).setText((String) obj2);
                                            pVar2.m8537g1();
                                        }
                                    });
                                    YTSearchAdapter nVar = pVar.f9387i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(nVar, inflate2, 0, 0, 6, null);
                                }
                            }, C2037b.f9372a));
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
        this.f9386h0.clear();
    }

    /* renamed from: e1 */
    public View m8539e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9386h0;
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
    public final void m8538f1() {
        Objects.requireNonNull(YTApi.f7026a);
        YTApi iVar = YTApi.C1430a.f7028b;
        if (iVar != null) {
            int i = this.f9389k0 + 1;
            this.f9389k0 = i;
            this.f9200e0.mo1729c(XJUtil.m3457u(iVar, null, null, this.f9390l0, null, null, null, null, String.valueOf(i), null, null, 891, null).m3712c(C2039d.f9374a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fp.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2049p pVar = C2049p.this;
                    List list = (List) obj;
                    int i2 = C2049p.f9385n0;
                    C5964j.m2153e(pVar, "this$0");
                    YTVideosAdapter fVar = pVar.f9388j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i3 = pVar.f9389k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YTVideosAdapter fVar2 = pVar.f9388j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            YTVideosAdapter fVar3 = pVar.f9388j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            YTVideosAdapter fVar4 = pVar.f9388j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), pVar.f9390l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, pVar.f9390l0, 0, false, 6);
                            outline.m3620j0(pVar.f9390l0, h, spannableStringBuilder, new ForegroundColorSpan(pVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = pVar.f9391m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (pVar.f9391m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.fp.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2049p pVar = C2049p.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C2049p.f9385n0;
                    C5964j.m2153e(pVar, "this$0");
                    YTVideosAdapter fVar = pVar.f9388j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        YTVideosAdapter fVar2 = pVar.f9388j0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
    public final void m8537g1() {
        String obj = ((EditText) m8539e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f9389k0 = 0;
        this.f9390l0 = obj;
        m8538f1();
        ((RecyclerView) m8539e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8539e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m8536h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8539e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9386h0.clear();
    }
}
