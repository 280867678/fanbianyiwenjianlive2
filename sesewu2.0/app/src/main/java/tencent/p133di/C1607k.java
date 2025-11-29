package tencent.p133di;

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
import com.qq.ssw.v2.nidongde.madou.api.model.request.MDSearchRequest;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1553s;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p197fi.MDVideosListAdapter;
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
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p785yh.MDApi;

/* compiled from: MDSearchFragment.kt */
/* renamed from: tencent.di.k */
/* loaded from: classes.dex */
public final class C1607k extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f7945o0 = 0;

    /* renamed from: i0 */
    public final String f7947i0;

    /* renamed from: k0 */
    public MDVideosListAdapter f7949k0;

    /* renamed from: l0 */
    public int f7950l0;

    /* renamed from: n0 */
    public TextView f7952n0;

    /* renamed from: h0 */
    public Map<Integer, View> f7946h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final HQSearchTuiJianAdapter f7948j0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: m0 */
    public String f7951m0 = "";

    public C1607k() {
        String simpleName = C1607k.class.getSimpleName();
        C5964j.m2154d(simpleName, "MDSearchFragment::class.java.simpleName");
        this.f7947i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m9045e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m9045e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m9045e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m9045e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.di.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1607k kVar = C1607k.this;
                int i = C1607k.f7945o0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m9045e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.di.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C1607k kVar = C1607k.this;
                int i2 = C1607k.f7945o0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m9042h1();
                kVar.m9043g1();
                return true;
            }
        });
        ((EditText) m9045e1(R.id.search_input)).addTextChangedListener(new MDSearchFragment(this));
        ((RecyclerView) m9045e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m9045e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m9045e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f7948j0);
        MDVideosListAdapter qVar = new MDVideosListAdapter(this, R.layout.hg_index_video_item);
        this.f7949k0 = qVar;
        qVar.m8741i().m9960i(true);
        MDVideosListAdapter qVar2 = this.f7949k0;
        if (qVar2 != null) {
            LoadMoreModule i = qVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.di.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1607k kVar = C1607k.this;
                    int i2 = C1607k.f7945o0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m9044f1();
                }
            };
            i.m9960i(true);
            MDVideosListAdapter qVar3 = this.f7949k0;
            if (qVar3 != null) {
                qVar3.f8760i = new AbstractC2229c() { // from class: tencent.di.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C1607k kVar = C1607k.this;
                        int i3 = C1607k.f7945o0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        MDVideo mDVideo = obj instanceof MDVideo ? (MDVideo) obj : null;
                        if (mDVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), EnumC4689a.MD.serviceName, mDVideo.getKeyword()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m9045e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m9045e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m9045e1(R.id.lt_rv_search_result);
                MDVideosListAdapter qVar4 = this.f7949k0;
                if (qVar4 != null) {
                    recyclerView.setAdapter(qVar4);
                    MDVideosListAdapter qVar5 = this.f7949k0;
                    if (qVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9045e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f7952n0 = (TextView) inflate;
                        qVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m9045e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C1601d.f7939a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.di.a
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C1607k kVar = C1607k.this;
                                int i4 = C1607k.f7945o0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m9045e1(R.id.search_input)).setText((String) obj);
                                kVar.m9043g1();
                            }
                        });
                        HQSearchTuiJianAdapter mVar = this.f7948j0;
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
        this.f7946h0.clear();
    }

    /* renamed from: e1 */
    public View m9045e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7946h0;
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
    public final void m9044f1() {
        Objects.requireNonNull(MDApi.f26534a);
        MDApi eVar = MDApi.C7014a.f26536b;
        if (eVar != null) {
            this.f7950l0++;
            this.f9200e0.mo1729c(eVar.m532d(C5964j.m2149i(C1553s.f7708c, "rank/query"), OkHttpUtils.m3795G(new MDSearchRequest(this.f7951m0, this.f7950l0, 0, 4, null))).m3712c(C1605h.f7943a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.di.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1607k kVar = C1607k.this;
                    List list = (List) obj;
                    int i = C1607k.f7945o0;
                    C5964j.m2153e(kVar, "this$0");
                    MDVideosListAdapter qVar = kVar.f7949k0;
                    if (qVar != null) {
                        qVar.m8741i().m9963f();
                        int i2 = kVar.f7950l0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MDVideosListAdapter qVar2 = kVar.f7949k0;
                            if (qVar2 != null) {
                                LoadMoreModule.m9962g(qVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            MDVideosListAdapter qVar3 = kVar.f7949k0;
                            if (qVar3 != null) {
                                qVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            MDVideosListAdapter qVar4 = kVar.f7949k0;
                            if (qVar4 != null) {
                                qVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f7951m0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f7951m0, 0, false, 6);
                            outline.m3620j0(kVar.f7951m0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f7952n0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f7952n0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.di.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1607k kVar = C1607k.this;
                    int i = C1607k.f7945o0;
                    C5964j.m2153e(kVar, "this$0");
                    Log.e(kVar.f7947i0, "search error", (Throwable) obj);
                    MDVideosListAdapter qVar = kVar.f7949k0;
                    if (qVar != null) {
                        qVar.m8741i().m9963f();
                        MDVideosListAdapter qVar2 = kVar.f7949k0;
                        if (qVar2 != null) {
                            LoadMoreModule.m9962g(qVar2.m8741i(), false, 1, null);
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
    public final void m9043g1() {
        String obj = ((EditText) m9045e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f7950l0 = 0;
        this.f7951m0 = obj;
        m9044f1();
        ((RecyclerView) m9045e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9045e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9042h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9045e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7946h0.clear();
    }
}
