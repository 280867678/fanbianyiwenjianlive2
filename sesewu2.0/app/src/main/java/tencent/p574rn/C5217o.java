package tencent.p574rn;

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
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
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
import tencent.p388ln.XJApi;
import tencent.p419mn.XJCategoryListAdapter;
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

/* compiled from: XJSearchFragment.kt */
/* renamed from: tencent.rn.o */
/* loaded from: classes.dex */
public final class C5217o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f20018n0 = 0;

    /* renamed from: j0 */
    public XJCategoryListAdapter f20021j0;

    /* renamed from: k0 */
    public int f20022k0;

    /* renamed from: m0 */
    public TextView f20024m0;

    /* renamed from: h0 */
    public Map<Integer, View> f20019h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XJSearchAdapter f20020i0 = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f20023l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m3743e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.rn.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5217o oVar = C5217o.this;
                int i = C5217o.f20018n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((EditText) m3743e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.rn.k
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5217o oVar = C5217o.this;
                int i2 = C5217o.f20018n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m3740h1();
                oVar.m3741g1();
                return true;
            }
        });
        ((EditText) m3743e1(R.id.search_input)).addTextChangedListener(new XJSearchFragment(this));
        int i = 3;
        ((RecyclerView) m3743e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m3743e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m3743e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f20020i0);
        this.f20020i0.f8760i = new AbstractC2229c() { // from class: tencent.rn.j
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C5217o oVar = C5217o.this;
                int i3 = C5217o.f20018n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    XJVideoModel xJVideoModel = obj2 instanceof XJVideoModel ? (XJVideoModel) obj2 : null;
                    if (xJVideoModel != null) {
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", EnumC4689a.XiangJiaoV2.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, null);
                    }
                }
            }
        };
        XJCategoryListAdapter hVar = new XJCategoryListAdapter(this, R.layout.xj_video_item);
        this.f20021j0 = hVar;
        hVar.m8741i().m9960i(true);
        XJCategoryListAdapter hVar2 = this.f20021j0;
        if (hVar2 != null) {
            LoadMoreModule i2 = hVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.rn.i
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5217o oVar = C5217o.this;
                    int i3 = C5217o.f20018n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m3742f1();
                }
            };
            i2.m9960i(true);
            XJCategoryListAdapter hVar3 = this.f20021j0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.rn.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C5217o oVar = C5217o.this;
                        int i4 = C5217o.f20018n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        XJVideoModel xJVideoModel = obj instanceof XJVideoModel ? (XJVideoModel) obj : null;
                        if (xJVideoModel != null) {
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", EnumC4689a.XiangJiaoV2.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m3743e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m3743e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m3743e1(R.id.lt_rv_search_result);
                XJCategoryListAdapter hVar4 = this.f20021j0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    XJCategoryListAdapter hVar5 = this.f20021j0;
                    if (hVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m3743e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f20024m0 = (TextView) inflate;
                        hVar5.m8737p(inflate);
                        Objects.requireNonNull(XJApi.f13512a);
                        XJApi iVar = XJApi.C3171a.f13514b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            aVar.mo1729c(iVar.m7127f().m3723h(C5206b.f20006a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.rn.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C5217o oVar = C5217o.this;
                                    XJTuiJianListModel xJTuiJianListModel = (XJTuiJianListModel) obj;
                                    int i3 = C5217o.f20018n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(xJTuiJianListModel, "it");
                                    List<XJVideoModel> hotrows = xJTuiJianListModel.getHotrows();
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : hotrows) {
                                        if (true ^ XJUtil.m3483C((XJVideoModel) obj2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator b0 = outline.m3636b0(true, "热门推荐", arrayList2, arrayList);
                                        while (b0.hasNext()) {
                                            outline.m3596v0(false, (XJVideoModel) b0.next(), arrayList2);
                                        }
                                        oVar.f20020i0.m8735r(arrayList2);
                                    }
                                    View inflate2 = oVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) oVar.m3743e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(xJTuiJianListModel.getHotwords(), C5205a.f20005a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.rn.g
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj3, int i4) {
                                            C5217o oVar2 = C5217o.this;
                                            int i5 = C5217o.f20018n0;
                                            C5964j.m2153e(oVar2, "this$0");
                                            Objects.requireNonNull(obj3, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel");
                                            ((EditText) oVar2.m3743e1(R.id.search_input)).setText(((XJTuiJianHotWordModel) obj3).getSchwd());
                                            oVar2.m3741g1();
                                        }
                                    });
                                    XJSearchAdapter mVar = oVar.f20020i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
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
        this.f20019h0.clear();
    }

    /* renamed from: e1 */
    public View m3743e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20019h0;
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
    public final void m3742f1() {
        Objects.requireNonNull(XJApi.f13512a);
        XJApi iVar = XJApi.C3171a.f13514b;
        if (iVar != null) {
            int i = this.f20022k0 + 1;
            this.f20022k0 = i;
            this.f9200e0.mo1729c(iVar.m7128e(String.valueOf(i), this.f20023l0).m3723h(C5210f.f20010a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.rn.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5217o oVar = C5217o.this;
                    List list = (List) obj;
                    int i2 = C5217o.f20018n0;
                    C5964j.m2153e(oVar, "this$0");
                    XJCategoryListAdapter hVar = oVar.f20021j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i3 = oVar.f20022k0;
                        C5964j.m2154d(list, "it");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (true ^ XJUtil.m3483C((XJVideoModel) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            XJCategoryListAdapter hVar2 = oVar.f20021j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            XJCategoryListAdapter hVar3 = oVar.f20021j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!arrayList.isEmpty()) {
                            XJCategoryListAdapter hVar4 = oVar.f20021j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f20023l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f20023l0, 0, false, 6);
                            outline.m3620j0(oVar.f20023l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f20024m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f20024m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.rn.l
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5217o oVar = C5217o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C5217o.f20018n0;
                    C5964j.m2153e(oVar, "this$0");
                    XJCategoryListAdapter hVar = oVar.f20021j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        XJCategoryListAdapter hVar2 = oVar.f20021j0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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
    public final void m3741g1() {
        String obj = ((EditText) m3743e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f20022k0 = 0;
        this.f20023l0 = obj;
        m3742f1();
        ((RecyclerView) m3743e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m3743e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m3740h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m3743e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20019h0.clear();
    }
}
