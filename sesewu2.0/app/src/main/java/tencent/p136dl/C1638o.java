package tencent.p136dl;

import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideo;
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
import tencent.p168el.RiYeVideoAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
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
import tencent.p788yk.RiYeApi;

/* compiled from: RiYeSearchFragment.kt */
/* renamed from: tencent.dl.o */
/* loaded from: classes.dex */
public final class C1638o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f7996n0 = 0;

    /* renamed from: j0 */
    public RiYeVideoAdapter f7999j0;

    /* renamed from: k0 */
    public int f8000k0;

    /* renamed from: m0 */
    public TextView f8002m0;

    /* renamed from: h0 */
    public Map<Integer, View> f7997h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final RiYeSearchRecommendAdapter f7998i0 = new RiYeSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);

    /* renamed from: l0 */
    public String f8001l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m9036e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.dl.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1638o oVar = C1638o.this;
                int i = C1638o.f7996n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((ConstraintLayout) m9036e1(R.id.search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((RelativeLayout) m9036e1(R.id.xj_search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((EditText) m9036e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((EditText) m9036e1(R.id.search_input)).setCompoundDrawableTintList(ColorStateList.valueOf(m939Q().getColor(R.color.qiyou_indication_selected)));
        ((EditText) m9036e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.dl.m
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C1638o oVar = C1638o.this;
                int i2 = C1638o.f7996n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m9033h1();
                oVar.m9034g1();
                return true;
            }
        });
        ((EditText) m9036e1(R.id.search_input)).addTextChangedListener(new RiYeSearchFragment(this));
        int i = 3;
        ((RecyclerView) m9036e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        ((RecyclerView) m9036e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
        ((RecyclerView) m9036e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f7998i0);
        this.f7998i0.f8760i = new AbstractC2229c() { // from class: tencent.dl.a
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C1638o oVar = C1638o.this;
                int i3 = C1638o.f7996n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    RiYeVideo riYeVideo = obj2 instanceof RiYeVideo ? (RiYeVideo) obj2 : null;
                    if (riYeVideo != null) {
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", EnumC4689a.RiYe.serviceName, ""), Boolean.FALSE, null);
                    }
                }
            }
        };
        RiYeVideoAdapter fVar = new RiYeVideoAdapter(this, R.layout.you_shou_video_item);
        this.f7999j0 = fVar;
        fVar.m8741i().m9960i(true);
        RiYeVideoAdapter fVar2 = this.f7999j0;
        if (fVar2 != null) {
            LoadMoreModule i2 = fVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.dl.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1638o oVar = C1638o.this;
                    int i3 = C1638o.f7996n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m9035f1();
                }
            };
            i2.m9960i(true);
            RiYeVideoAdapter fVar3 = this.f7999j0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.dl.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C1638o oVar = C1638o.this;
                        int i4 = C1638o.f7996n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        RiYeVideo riYeVideo = obj instanceof RiYeVideo ? (RiYeVideo) obj : null;
                        if (riYeVideo != null) {
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(riYeVideo.getId()), riYeVideo.getTitle(), riYeVideo.getCover(), "", EnumC4689a.RiYe.serviceName, ""), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m9036e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m9036e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
                RecyclerView recyclerView = (RecyclerView) m9036e1(R.id.lt_rv_search_result);
                RiYeVideoAdapter fVar4 = this.f7999j0;
                if (fVar4 != null) {
                    recyclerView.setAdapter(fVar4);
                    RiYeVideoAdapter fVar5 = this.f7999j0;
                    if (fVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9036e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f8002m0 = (TextView) inflate;
                        fVar5.m8737p(inflate);
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            String str = strArr[i3];
                            i3++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        List l = C4211b.m5259l(arrayList);
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m9036e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
                        labelsView.m12040h(l, C1632h.f7990a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.dl.d
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i4) {
                                C1638o oVar = C1638o.this;
                                int i5 = C1638o.f7996n0;
                                C5964j.m2153e(oVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) oVar.m9036e1(R.id.search_input)).setText((String) obj);
                                oVar.m9034g1();
                            }
                        });
                        RiYeSearchRecommendAdapter pVar = this.f7998i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(pVar, inflate2, 0, 0, 6, null);
                        Objects.requireNonNull(RiYeApi.f26581a);
                        RiYeApi iVar = RiYeApi.C7046a.f26583b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            aVar.mo1729c(iVar.m518h().m3712c(C1626b.f7984a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dl.j
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    C1638o oVar = C1638o.this;
                                    List list = (List) obj;
                                    int i4 = C1638o.f7996n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    if (!list.isEmpty()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList2, list);
                                        while (c0.hasNext()) {
                                            arrayList2.add(new CommonIndexSectionModel(false, (RiYeVideo) c0.next()));
                                        }
                                        oVar.f7998i0.m8735r(arrayList2);
                                    }
                                }
                            }, C1636l.f7994a));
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
        this.f7997h0.clear();
    }

    /* renamed from: e1 */
    public View m9036e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7997h0;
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
    public final void m9035f1() {
        Objects.requireNonNull(RiYeApi.f26581a);
        RiYeApi iVar = RiYeApi.C7046a.f26583b;
        if (iVar != null) {
            int i = this.f8000k0 + 1;
            this.f8000k0 = i;
            this.f9200e0.mo1729c(iVar.m525a(this.f8001l0, i).m3712c(C1635k.f7993a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dl.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1638o oVar = C1638o.this;
                    List list = (List) obj;
                    int i2 = C1638o.f7996n0;
                    C5964j.m2153e(oVar, "this$0");
                    RiYeVideoAdapter fVar = oVar.f7999j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i3 = oVar.f8000k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            RiYeVideoAdapter fVar2 = oVar.f7999j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            RiYeVideoAdapter fVar3 = oVar.f7999j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            RiYeVideoAdapter fVar4 = oVar.f7999j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f8001l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f8001l0, 0, false, 6);
                            outline.m3620j0(oVar.f8001l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f8002m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f8002m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.dl.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1638o oVar = C1638o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1638o.f7996n0;
                    C5964j.m2153e(oVar, "this$0");
                    RiYeVideoAdapter fVar = oVar.f7999j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        RiYeVideoAdapter fVar2 = oVar.f7999j0;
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
    public final void m9034g1() {
        String obj = ((EditText) m9036e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f8000k0 = 0;
        this.f8001l0 = obj;
        m9035f1();
        ((RecyclerView) m9036e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9036e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9033h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9036e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7997h0.clear();
    }
}
