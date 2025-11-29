package tencent.p534qe;

import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiService;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.C1531h;
import tencent.p127dc.RandomKeywords;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p472oe.DXJApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p533qd.AiQuSearchAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p565re.DXJVideoAdapter;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: DXJSearchFragment.kt */
/* renamed from: tencent.qe.l */
/* loaded from: classes.dex */
public final class C4613l extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f18140n0 = 0;

    /* renamed from: j0 */
    public DXJVideoAdapter f18143j0;

    /* renamed from: k0 */
    public int f18144k0;

    /* renamed from: m0 */
    public TextView f18146m0;

    /* renamed from: h0 */
    public Map<Integer, View> f18141h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f18142i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);

    /* renamed from: l0 */
    public String f18145l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.wo_wo_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m4544e1(R.id.search_container).setBackgroundResource(R.color.wowo_toolbar);
        ((TextView) m4544e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m4544e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m4544e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.qe.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4613l lVar = C4613l.this;
                int i = C4613l.f18140n0;
                C5964j.m2153e(lVar, "this$0");
                lVar.m950K0().finish();
            }
        });
        ((EditText) m4544e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.qe.f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C4613l lVar = C4613l.this;
                int i2 = C4613l.f18140n0;
                C5964j.m2153e(lVar, "this$0");
                if (i != 3) {
                    return false;
                }
                lVar.m4541h1();
                lVar.m4542g1();
                return true;
            }
        });
        ((EditText) m4544e1(R.id.search_input)).addTextChangedListener(new DXJSearchFragment(this));
        ((RecyclerView) m4544e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m4544e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m4544e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f18142i0);
        DXJVideoAdapter fVar = new DXJVideoAdapter(this, R.layout.wowo_video_item);
        this.f18143j0 = fVar;
        fVar.m8741i().m9960i(true);
        DXJVideoAdapter fVar2 = this.f18143j0;
        if (fVar2 != null) {
            LoadMoreModule i = fVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.qe.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C4613l lVar = C4613l.this;
                    int i2 = C4613l.f18140n0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m4543f1();
                }
            };
            i.m9960i(true);
            DXJVideoAdapter fVar3 = this.f18143j0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.qe.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C4613l lVar = C4613l.this;
                        int i3 = C4613l.f18140n0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        DXJVideo dXJVideo = obj instanceof DXJVideo ? (DXJVideo) obj : null;
                        if (dXJVideo != null) {
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(dXJVideo.getId()), dXJVideo.getTitle(), dXJVideo.getCoverimg(), "", EnumC4689a.DXJ_AV.serviceName, String.valueOf(dXJVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m4544e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                int z = (int) OkHttpUtils.m3769z(4);
                ((RecyclerView) m4544e1(R.id.lt_rv_search_result)).addItemDecoration(new CommonVideoGridSpacingItemDecoration(z, true, z, z));
                RecyclerView recyclerView = (RecyclerView) m4544e1(R.id.lt_rv_search_result);
                DXJVideoAdapter fVar4 = this.f18143j0;
                if (fVar4 != null) {
                    recyclerView.setAdapter(fVar4);
                    DXJVideoAdapter fVar5 = this.f18143j0;
                    if (fVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m4544e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f18146m0 = (TextView) inflate;
                        fVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m4544e1(R.id.lt_rv_search_tui_jian)), false);
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setTextColor(textView.getResources().getColor(R.color.black));
                        ColorStateList.valueOf(XJUtil.m3453y(R.color.wowo_toolbar));
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.wowo_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.wowo_label_text_color));
                        labelsView.m12040h(C4211b.m5259l(l), C4612j.f18139a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.qe.a
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i3) {
                                C4613l lVar = C4613l.this;
                                int i4 = C4613l.f18140n0;
                                C5964j.m2153e(lVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) lVar.m4544e1(R.id.search_input)).setText((String) obj);
                                lVar.m4542g1();
                            }
                        });
                        AiQuSearchAdapter jVar = this.f18142i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar, inflate2, 0, 0, 6, null);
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
        this.f18141h0.clear();
    }

    /* renamed from: e1 */
    public View m4544e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18141h0;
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
    public final void m4543f1() {
        Objects.requireNonNull(DXJApi.f16400a);
        DXJApi iVar = DXJApi.C4119a.f16402b;
        if (iVar != null) {
            int i = this.f18144k0 + 1;
            this.f18144k0 = i;
            CompositeDisposable aVar = this.f9200e0;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            Single c = iVar.m5342e(this.f18145l0, String.valueOf(i), "search", C5964j.m2149i(C1531h.f7581a, "/rar.ashx"), "10", String.valueOf(System.currentTimeMillis())).m3712c(C4610h.f18137a).m3712c(C4611i.f18138a);
            C5964j.m2154d(c, "search(\n                … result\n                }");
            aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.qe.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4613l lVar = C4613l.this;
                    List list = (List) obj;
                    int i2 = C4613l.f18140n0;
                    C5964j.m2153e(lVar, "this$0");
                    DXJVideoAdapter fVar = lVar.f18143j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i3 = lVar.f18144k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            DXJVideoAdapter fVar2 = lVar.f18143j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            DXJVideoAdapter fVar3 = lVar.f18143j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            DXJVideoAdapter fVar4 = lVar.f18143j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), lVar.f18145l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, lVar.f18145l0, 0, false, 6);
                            outline.m3620j0(lVar.f18145l0, h, spannableStringBuilder, new ForegroundColorSpan(lVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = lVar.f18146m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (lVar.f18146m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.qe.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4613l lVar = C4613l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C4613l.f18140n0;
                    C5964j.m2153e(lVar, "this$0");
                    DXJVideoAdapter fVar = lVar.f18143j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        DXJVideoAdapter fVar2 = lVar.f18143j0;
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
    public final void m4542g1() {
        String obj = ((EditText) m4544e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f18144k0 = 0;
        this.f18145l0 = obj;
        m4543f1();
        ((RecyclerView) m4544e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m4544e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m4541h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m4544e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f18141h0.clear();
    }
}
