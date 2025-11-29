package tencent.p695vk;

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
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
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
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p349kf.HQSearchTuiJianAdapter;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p478ok.ReGouApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p757xk.ReGouVideoListAdapter;

/* compiled from: ReGouSearchFragment.kt */
/* renamed from: tencent.vk.k */
/* loaded from: classes.dex */
public final class C5916k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f22677n0 = 0;

    /* renamed from: j0 */
    public ReGouVideoListAdapter f22680j0;

    /* renamed from: k0 */
    public int f22681k0;

    /* renamed from: m0 */
    public TextView f22683m0;

    /* renamed from: h0 */
    public Map<Integer, View> f22678h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final HQSearchTuiJianAdapter f22679i0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f22682l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m2187e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m2187e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m2187e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m2187e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.vk.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5916k kVar = C5916k.this;
                int i = C5916k.f22677n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m2187e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.vk.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5916k kVar = C5916k.this;
                int i2 = C5916k.f22677n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m2184h1();
                kVar.m2185g1();
                return true;
            }
        });
        ((EditText) m2187e1(R.id.search_input)).addTextChangedListener(new ReGouSearchFragment(this));
        ((RecyclerView) m2187e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m2187e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m2187e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f22679i0);
        ReGouVideoListAdapter hVar = new ReGouVideoListAdapter(this, R.layout.re_gou_index_video_item);
        this.f22680j0 = hVar;
        hVar.m8741i().m9960i(true);
        ReGouVideoListAdapter hVar2 = this.f22680j0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.vk.a
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5916k kVar = C5916k.this;
                    int i2 = C5916k.f22677n0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m2186f1();
                }
            };
            i.m9960i(true);
            ReGouVideoListAdapter hVar3 = this.f22680j0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.vk.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C5916k kVar = C5916k.this;
                        int i3 = C5916k.f22677n0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        ReGouDSPVideo reGouDSPVideo = obj instanceof ReGouDSPVideo ? (ReGouDSPVideo) obj : null;
                        if (reGouDSPVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(reGouDSPVideo.getCode(), reGouDSPVideo.getName(), reGouDSPVideo.getPoster(), reGouDSPVideo.getPlayUrl(), EnumC4689a.ReGouGuoNei.serviceName, reGouDSPVideo.getKw()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m2187e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3));
                ((RecyclerView) m2187e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, 0, 0, 12));
                RecyclerView recyclerView = (RecyclerView) m2187e1(R.id.lt_rv_search_result);
                ReGouVideoListAdapter hVar4 = this.f22680j0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    ReGouVideoListAdapter hVar5 = this.f22680j0;
                    if (hVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m2187e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f22683m0 = (TextView) inflate;
                        hVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m2187e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C5914h.f22675a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.vk.g
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C5916k kVar = C5916k.this;
                                int i4 = C5916k.f22677n0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m2187e1(R.id.search_input)).setText((String) obj);
                                kVar.m2185g1();
                            }
                        });
                        HQSearchTuiJianAdapter mVar = this.f22679i0;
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
        this.f22678h0.clear();
    }

    /* renamed from: e1 */
    public View m2187e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22678h0;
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
    public final void m2186f1() {
        Objects.requireNonNull(ReGouApi.f16492a);
        ReGouApi nVar = ReGouApi.C4179a.f16494b;
        if (nVar != null) {
            int i = this.f22681k0 + 1;
            this.f22681k0 = i;
            this.f9200e0.mo1729c(LSJUtil.m6760F(nVar, 0, this.f22682l0, i, 0, 9, null).m3712c(C5909c.f22670a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vk.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5916k kVar = C5916k.this;
                    List list = (List) obj;
                    int i2 = C5916k.f22677n0;
                    C5964j.m2153e(kVar, "this$0");
                    ReGouVideoListAdapter hVar = kVar.f22680j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i3 = kVar.f22681k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ReGouVideoListAdapter hVar2 = kVar.f22680j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            ReGouVideoListAdapter hVar3 = kVar.f22680j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            ReGouVideoListAdapter hVar4 = kVar.f22680j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f22682l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f22682l0, 0, false, 6);
                            outline.m3620j0(kVar.f22682l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f22683m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f22683m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.vk.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5916k kVar = C5916k.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C5916k.f22677n0;
                    C5964j.m2153e(kVar, "this$0");
                    ReGouVideoListAdapter hVar = kVar.f22680j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        ReGouVideoListAdapter hVar2 = kVar.f22680j0;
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
            }));
        }
    }

    /* renamed from: g1 */
    public final void m2185g1() {
        String obj = ((EditText) m2187e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f22681k0 = 0;
        this.f22682l0 = obj;
        m2186f1();
        ((RecyclerView) m2187e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m2187e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m2184h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m2187e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22678h0.clear();
    }
}
