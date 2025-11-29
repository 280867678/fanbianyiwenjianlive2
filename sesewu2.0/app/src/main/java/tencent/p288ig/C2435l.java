package tencent.p288ig;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.dsp.play.KSDSPActivity;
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
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p162ef.FGSearchAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p226gg.KSApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p319jg.KSDSPVideosListAdapter;
import tencent.p362ks.Schedulers;
import tencent.p474og.KSHandler;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: KSDSPSearchFragment.kt */
/* renamed from: tencent.ig.l */
/* loaded from: classes.dex */
public final class C2435l extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f10874n0 = 0;

    /* renamed from: j0 */
    public KSDSPVideosListAdapter f10877j0;

    /* renamed from: k0 */
    public int f10878k0;

    /* renamed from: m0 */
    public TextView f10880m0;

    /* renamed from: h0 */
    public Map<Integer, View> f10875h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f10876i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f10879l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m8114e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        ((TextView) m8114e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m8114e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ig.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2435l lVar = C2435l.this;
                int i = C2435l.f10874n0;
                C5964j.m2153e(lVar, "this$0");
                lVar.m950K0().finish();
            }
        });
        ((EditText) m8114e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ig.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2435l lVar = C2435l.this;
                int i2 = C2435l.f10874n0;
                C5964j.m2153e(lVar, "this$0");
                if (i != 3) {
                    return false;
                }
                lVar.m8111h1();
                lVar.m8112g1();
                return true;
            }
        });
        ((EditText) m8114e1(R.id.search_input)).addTextChangedListener(new KSDSPSearchFragment(this));
        ((RecyclerView) m8114e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m8114e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m8114e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f10876i0);
        KSDSPVideosListAdapter lVar = new KSDSPVideosListAdapter(this, R.layout.ks_dsp_video_list_item);
        this.f10877j0 = lVar;
        lVar.m8741i().m9960i(true);
        KSDSPVideosListAdapter lVar2 = this.f10877j0;
        if (lVar2 != null) {
            LoadMoreModule i = lVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ig.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2435l lVar3 = C2435l.this;
                    int i2 = C2435l.f10874n0;
                    C5964j.m2153e(lVar3, "this$0");
                    lVar3.m8113f1();
                }
            };
            i.m9960i(true);
            KSDSPVideosListAdapter lVar3 = this.f10877j0;
            if (lVar3 != null) {
                lVar3.f8760i = new AbstractC2229c() { // from class: tencent.ig.i
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2435l lVar4 = C2435l.this;
                        int i3 = C2435l.f10874n0;
                        C5964j.m2153e(lVar4, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
                        if (kSVideo != null) {
                            ActivityC6903p K0 = lVar4.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            lVar4.m926W0(KSDSPActivity.m11562C(K0, EnumC4689a.KS_DSP.type, 3, lVar4.f10879l0, kSVideo.getId(), kSVideo.getVideoPage()));
                        }
                    }
                };
                ((RecyclerView) m8114e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m8114e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(2), false, 0, 0, 12));
                RecyclerView recyclerView = (RecyclerView) m8114e1(R.id.lt_rv_search_result);
                KSDSPVideosListAdapter lVar4 = this.f10877j0;
                if (lVar4 != null) {
                    recyclerView.setAdapter(lVar4);
                    KSDSPVideosListAdapter lVar5 = this.f10877j0;
                    if (lVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8114e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f10880m0 = (TextView) inflate;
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m8114e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
                        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        labelsView.m12040h(l, C2428d.f10867a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ig.a
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C2435l lVar6 = C2435l.this;
                                int i4 = C2435l.f10874n0;
                                C5964j.m2153e(lVar6, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) lVar6.m8114e1(R.id.search_input)).setText((String) obj);
                                lVar6.m8112g1();
                            }
                        });
                        FGSearchAdapter lVar6 = this.f10876i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(lVar6, inflate2, 0, 0, 6, null);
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
        this.f10875h0.clear();
    }

    /* renamed from: e1 */
    public View m8114e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10875h0;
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
    public final void m8113f1() {
        Single b;
        Objects.requireNonNull(KSApi.f9886a);
        KSApi iVar = KSApi.C2158a.f9888b;
        if (iVar != null) {
            int i = this.f10878k0 + 1;
            this.f10878k0 = i;
            KSRequest d = KSHandler.m5329d(this.f10879l0, i);
            CompositeDisposable aVar = this.f9200e0;
            b = iVar.m8427b(d.getTimestamp(), d.getData(), d.getSign(), (r12 & 8) != 0 ? "v1" : null);
            aVar.mo1729c(b.m3712c(C2427c.f10866a).m3712c(new AbstractC5961d() { // from class: tencent.ig.j
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    C2435l lVar = C2435l.this;
                    List<KSVideo> list = (List) obj;
                    int i2 = C2435l.f10874n0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2153e(list, "it");
                    for (KSVideo kSVideo : list) {
                        kSVideo.setVideoPage(lVar.f10878k0);
                    }
                    return list;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ig.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2435l lVar = C2435l.this;
                    List list = (List) obj;
                    int i2 = C2435l.f10874n0;
                    C5964j.m2153e(lVar, "this$0");
                    KSDSPVideosListAdapter lVar2 = lVar.f10877j0;
                    if (lVar2 != null) {
                        lVar2.m8741i().m9963f();
                        int i3 = lVar.f10878k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KSDSPVideosListAdapter lVar3 = lVar.f10877j0;
                            if (lVar3 != null) {
                                LoadMoreModule.m9962g(lVar3.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 == 1) {
                            KSDSPVideosListAdapter lVar4 = lVar.f10877j0;
                            if (lVar4 != null) {
                                lVar4.m8735r(list);
                                if (list.isEmpty()) {
                                    String M = outline.m3653M(outline.m3646T("没有找到与"), lVar.f10879l0, "相关内容");
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                                    int h = C0969e.m9844h(M, lVar.f10879l0, 0, false, 6);
                                    outline.m3620j0(lVar.f10879l0, h, spannableStringBuilder, new ForegroundColorSpan(lVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                                    TextView textView = lVar.f10880m0;
                                    if (textView != null) {
                                        textView.setText(spannableStringBuilder);
                                        if (lVar.f10880m0 == null) {
                                            C5964j.m2147k("emptyViewContentUI");
                                            throw null;
                                        }
                                        return;
                                    }
                                    C5964j.m2147k("emptyViewContentUI");
                                    throw null;
                                }
                                return;
                            }
                            C5964j.m2147k("searchResultAdapter");
                            throw null;
                        }
                        KSDSPVideosListAdapter lVar5 = lVar.f10877j0;
                        if (lVar5 != null) {
                            lVar5.m8747b(list);
                        } else {
                            C5964j.m2147k("searchResultAdapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ig.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2435l lVar = C2435l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C2435l.f10874n0;
                    C5964j.m2153e(lVar, "this$0");
                    KSDSPVideosListAdapter lVar2 = lVar.f10877j0;
                    if (lVar2 != null) {
                        lVar2.m8741i().m9963f();
                        KSDSPVideosListAdapter lVar3 = lVar.f10877j0;
                        if (lVar3 != null) {
                            LoadMoreModule.m9962g(lVar3.m8741i(), false, 1, null);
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
    public final void m8112g1() {
        String obj = ((EditText) m8114e1(R.id.search_input)).getText().toString();
        if (obj.length() == 0) {
            AnimatorSetCompat.m2317s0("请输入搜索内容");
            return;
        }
        this.f10878k0 = 0;
        this.f10879l0 = obj;
        m8113f1();
        ((RecyclerView) m8114e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8114e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m8111h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8114e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10875h0.clear();
    }
}
