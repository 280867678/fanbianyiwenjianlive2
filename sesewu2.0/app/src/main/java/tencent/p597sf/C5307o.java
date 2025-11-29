package tencent.p597sf;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p473of.HXApi;
import tencent.p486os.C4211b;
import tencent.p504pf.HXCategoryListAdapter;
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
import tencent.p764xr.C6840a;

/* compiled from: HXSearchFragment.kt */
/* renamed from: tencent.sf.o */
/* loaded from: classes.dex */
public final class C5307o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f20262n0 = 0;

    /* renamed from: j0 */
    public HXCategoryListAdapter f20265j0;

    /* renamed from: k0 */
    public int f20266k0;

    /* renamed from: m0 */
    public TextView f20268m0;

    /* renamed from: h0 */
    public Map<Integer, View> f20263h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final HXSearchAdapter f20264i0 = new HXSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f20267l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m3513e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.sf.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5307o oVar = C5307o.this;
                int i = C5307o.f20262n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((EditText) m3513e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.sf.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5307o oVar = C5307o.this;
                int i2 = C5307o.f20262n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m3510h1();
                oVar.m3511g1();
                return true;
            }
        });
        ((EditText) m3513e1(R.id.search_input)).addTextChangedListener(new HXSearchFragment(this));
        int i = 3;
        ((RecyclerView) m3513e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m3513e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m3513e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f20264i0);
        this.f20264i0.f8760i = new AbstractC2229c() { // from class: tencent.sf.a
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                String str;
                C5307o oVar = C5307o.this;
                int i3 = C5307o.f20262n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    HXVideo hXVideo = obj2 instanceof HXVideo ? (HXVideo) obj2 : null;
                    if (hXVideo != null) {
                        String b = RandomKeywords.m9085b();
                        List<String> video_tag = hXVideo.getVideo_tag();
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", EnumC4689a.Hong_Xing_Shi_Pin.serviceName, (video_tag == null || (str = (String) C4211b.m5269b(video_tag)) == null) ? b : str), Boolean.FALSE, null);
                    }
                }
            }
        };
        HXCategoryListAdapter jVar = new HXCategoryListAdapter(this, R.layout.xj_video_item);
        this.f20265j0 = jVar;
        jVar.m8741i().m9960i(true);
        HXCategoryListAdapter jVar2 = this.f20265j0;
        if (jVar2 != null) {
            LoadMoreModule i2 = jVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.sf.h
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5307o oVar = C5307o.this;
                    int i3 = C5307o.f20262n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m3512f1();
                }
            };
            i2.m9960i(true);
            HXCategoryListAdapter jVar3 = this.f20265j0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.sf.b
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        String str;
                        C5307o oVar = C5307o.this;
                        int i4 = C5307o.f20262n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
                        if (hXVideo != null) {
                            String b = RandomKeywords.m9085b();
                            List<String> video_tag = hXVideo.getVideo_tag();
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", EnumC4689a.Hong_Xing_Shi_Pin.serviceName, (video_tag == null || (str = (String) C4211b.m5269b(video_tag)) == null) ? b : str), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m3513e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m3513e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m3513e1(R.id.lt_rv_search_result);
                HXCategoryListAdapter jVar4 = this.f20265j0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    HXCategoryListAdapter jVar5 = this.f20265j0;
                    if (jVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m3513e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f20268m0 = (TextView) inflate;
                        jVar5.m8737p(inflate);
                        Objects.requireNonNull(HXApi.f16417a);
                        HXApi mVar = HXApi.C4133a.f16419b;
                        if (mVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(mVar);
                            aVar.mo1729c(mVar.m5339c().m3723h(C5304j.f20258a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.sf.i
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C5307o oVar = C5307o.this;
                                    HXSearchTuiJianResponse hXSearchTuiJianResponse = (HXSearchTuiJianResponse) obj;
                                    int i3 = C5307o.f20262n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(hXSearchTuiJianResponse, "it");
                                    List<HXVideo> hot_list = hXSearchTuiJianResponse.getHot_list();
                                    if (!hot_list.isEmpty()) {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList, hot_list);
                                        while (c0.hasNext()) {
                                            arrayList.add(new CommonIndexSectionModel(false, (HXVideo) c0.next()));
                                        }
                                        oVar.f20264i0.m8735r(arrayList);
                                    }
                                    View inflate2 = oVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) oVar.m3513e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(hXSearchTuiJianResponse.getKey_words(), C5305k.f20259a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.sf.g
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i4) {
                                            C5307o oVar2 = C5307o.this;
                                            int i5 = C5307o.f20262n0;
                                            C5964j.m2153e(oVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) oVar2.m3513e1(R.id.search_input)).setText((String) obj2);
                                            oVar2.m3511g1();
                                        }
                                    });
                                    HXSearchAdapter mVar2 = oVar.f20264i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar2, inflate2, 0, 0, 6, null);
                                }
                            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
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
        this.f20263h0.clear();
    }

    /* renamed from: e1 */
    public View m3513e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20263h0;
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
    public final void m3512f1() {
        Objects.requireNonNull(HXApi.f16417a);
        HXApi mVar = HXApi.C4133a.f16419b;
        if (mVar != null) {
            int i = this.f20266k0 + 1;
            this.f20266k0 = i;
            this.f9200e0.mo1729c(mVar.m5334h(new HXSearchRequest(this.f20267l0, String.valueOf(i), null, 4, null)).m3723h(C5300f.f20254a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.sf.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5307o oVar = C5307o.this;
                    List list = (List) obj;
                    int i2 = C5307o.f20262n0;
                    C5964j.m2153e(oVar, "this$0");
                    HXCategoryListAdapter jVar = oVar.f20265j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        int i3 = oVar.f20266k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            HXCategoryListAdapter jVar2 = oVar.f20265j0;
                            if (jVar2 != null) {
                                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            HXCategoryListAdapter jVar3 = oVar.f20265j0;
                            if (jVar3 != null) {
                                jVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            HXCategoryListAdapter jVar4 = oVar.f20265j0;
                            if (jVar4 != null) {
                                jVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f20267l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f20267l0, 0, false, 6);
                            outline.m3620j0(oVar.f20267l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f20268m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f20268m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.sf.l
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5307o oVar = C5307o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C5307o.f20262n0;
                    C5964j.m2153e(oVar, "this$0");
                    HXCategoryListAdapter jVar = oVar.f20265j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        HXCategoryListAdapter jVar2 = oVar.f20265j0;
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
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: g1 */
    public final void m3511g1() {
        String obj = ((EditText) m3513e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f20266k0 = 0;
        this.f20267l0 = obj;
        m3512f1();
        ((RecyclerView) m3513e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m3513e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m3510h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m3513e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20263h0.clear();
    }
}
