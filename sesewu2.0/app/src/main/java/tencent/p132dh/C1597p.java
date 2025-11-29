package tencent.p132dh;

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
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p037ah.LaiLiaoApi;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p162ef.FGSearchAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p196fh.LaiLiaoDSPVideosListAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p300is.OpenHashSet;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p640tr.Disposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: LaiLiaoDSPSearchFragment.kt */
/* renamed from: tencent.dh.p */
/* loaded from: classes.dex */
public final class C1597p extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f7929n0 = 0;

    /* renamed from: j0 */
    public LaiLiaoDSPVideosListAdapter f7932j0;

    /* renamed from: k0 */
    public int f7933k0;

    /* renamed from: m0 */
    public TextView f7935m0;

    /* renamed from: h0 */
    public Map<Integer, View> f7930h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f7931i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f7934l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m9050e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        int i = 0;
        ((TextView) m9050e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m9050e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.dh.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1597p pVar = C1597p.this;
                int i2 = C1597p.f7929n0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m950K0().finish();
            }
        });
        ((EditText) m9050e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.dh.k
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                C1597p pVar = C1597p.this;
                int i3 = C1597p.f7929n0;
                C5964j.m2153e(pVar, "this$0");
                if (i2 != 3) {
                    return false;
                }
                pVar.m9047h1();
                pVar.m9048g1();
                return true;
            }
        });
        ((EditText) m9050e1(R.id.search_input)).addTextChangedListener(new LaiLiaoDSPSearchFragment(this));
        ((RecyclerView) m9050e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m9050e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m9050e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f7931i0);
        LaiLiaoDSPVideosListAdapter kVar = new LaiLiaoDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f7932j0 = kVar;
        kVar.m8741i().m9960i(true);
        LaiLiaoDSPVideosListAdapter kVar2 = this.f7932j0;
        if (kVar2 != null) {
            LoadMoreModule i2 = kVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.dh.a
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1597p pVar = C1597p.this;
                    int i3 = C1597p.f7929n0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m9049f1();
                }
            };
            i2.m9960i(true);
            LaiLiaoDSPVideosListAdapter kVar3 = this.f7932j0;
            if (kVar3 != null) {
                kVar3.f8760i = new AbstractC2229c() { // from class: tencent.dh.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C1597p pVar = C1597p.this;
                        int i4 = C1597p.f7929n0;
                        C5964j.m2153e(pVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        LaiLiaoVideo laiLiaoVideo = obj instanceof LaiLiaoVideo ? (LaiLiaoVideo) obj : null;
                        if (laiLiaoVideo != null) {
                            LaiLiaoDSPActivity.C0495a aVar = LaiLiaoDSPActivity.f2821s;
                            ActivityC6903p K0 = pVar.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            pVar.m926W0(aVar.m11557a(K0, EnumC4689a.LAI_LIAO.type, 3, pVar.f7934l0, laiLiaoVideo.getId(), laiLiaoVideo.getVideoPage()));
                        }
                    }
                };
                ((RecyclerView) m9050e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m9050e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(2), false, 0, 0, 12));
                RecyclerView recyclerView = (RecyclerView) m9050e1(R.id.lt_rv_search_result);
                LaiLiaoDSPVideosListAdapter kVar4 = this.f7932j0;
                if (kVar4 != null) {
                    recyclerView.setAdapter(kVar4);
                    LaiLiaoDSPVideosListAdapter kVar5 = this.f7932j0;
                    if (kVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9050e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f7935m0 = (TextView) inflate;
                        kVar5.m8737p(inflate);
                        Objects.requireNonNull(LaiLiaoApi.f5511a);
                        LaiLiaoApi aVar = LaiLiaoApi.C0896a.f5513b;
                        if (aVar != null) {
                            CompositeDisposable aVar2 = this.f9200e0;
                            Disposable[] bVarArr = {aVar.m9877d("Video.GetClassLists", 20).m3712c(C1586d.f7918a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dh.f
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    C1597p pVar = C1597p.this;
                                    List<String> list = (List) obj;
                                    int i3 = C1597p.f7929n0;
                                    C5964j.m2153e(pVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    pVar.m9046i1(list);
                                }
                            }, C1596n.f7928a)};
                            Objects.requireNonNull(aVar2);
                            if (!aVar2.f20886b) {
                                synchronized (aVar2) {
                                    if (!aVar2.f20886b) {
                                        OpenHashSet<Disposable> eVar = aVar2.f20885a;
                                        if (eVar == null) {
                                            eVar = new OpenHashSet<>(2, 0.75f);
                                            aVar2.f20885a = eVar;
                                        }
                                        for (int i3 = 0; i3 < 1; i3++) {
                                            Disposable bVar = bVarArr[i3];
                                            Objects.requireNonNull(bVar, "A Disposable in the disposables array is null");
                                            eVar.m8068a(bVar);
                                        }
                                    }
                                }
                            }
                            for (int i4 = 0; i4 < 1; i4++) {
                                bVarArr[i4].mo21f();
                            }
                        }
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        while (i < length) {
                            String str = strArr[i];
                            i++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        m9046i1(C4211b.m5259l(arrayList));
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
        this.f7930h0.clear();
    }

    /* renamed from: e1 */
    public View m9050e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7930h0;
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
    public final void m9049f1() {
        Objects.requireNonNull(LaiLiaoApi.f5511a);
        LaiLiaoApi aVar = LaiLiaoApi.C0896a.f5513b;
        if (aVar != null) {
            int i = this.f7933k0 + 1;
            this.f7933k0 = i;
            this.f9200e0.mo1729c(OkHttpUtils.m3798D(aVar, null, null, null, this.f7934l0, i, 7, null).m3712c(C1589g.f7921a).m3712c(new AbstractC5961d() { // from class: tencent.dh.m
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    C1597p pVar = C1597p.this;
                    List<LaiLiaoVideo> list = (List) obj;
                    int i2 = C1597p.f7929n0;
                    C5964j.m2153e(pVar, "this$0");
                    C5964j.m2153e(list, "it");
                    for (LaiLiaoVideo laiLiaoVideo : list) {
                        laiLiaoVideo.setVideoPage(pVar.f7933k0);
                    }
                    return list;
                }
            }).m3712c(C1585c.f7917a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dh.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1597p pVar = C1597p.this;
                    List list = (List) obj;
                    int i2 = C1597p.f7929n0;
                    C5964j.m2153e(pVar, "this$0");
                    LaiLiaoDSPVideosListAdapter kVar = pVar.f7932j0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        int i3 = pVar.f7933k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LaiLiaoDSPVideosListAdapter kVar2 = pVar.f7932j0;
                            if (kVar2 != null) {
                                LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 == 1) {
                            LaiLiaoDSPVideosListAdapter kVar3 = pVar.f7932j0;
                            if (kVar3 != null) {
                                kVar3.m8735r(list);
                                if (list.isEmpty()) {
                                    String M = outline.m3653M(outline.m3646T("没有找到与"), pVar.f7934l0, "相关内容");
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                                    int h = C0969e.m9844h(M, pVar.f7934l0, 0, false, 6);
                                    outline.m3620j0(pVar.f7934l0, h, spannableStringBuilder, new ForegroundColorSpan(pVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                                    TextView textView = pVar.f7935m0;
                                    if (textView != null) {
                                        textView.setText(spannableStringBuilder);
                                        if (pVar.f7935m0 == null) {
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
                        LaiLiaoDSPVideosListAdapter kVar4 = pVar.f7932j0;
                        if (kVar4 != null) {
                            kVar4.m8747b(list);
                        } else {
                            C5964j.m2147k("searchResultAdapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.dh.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1597p pVar = C1597p.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1597p.f7929n0;
                    C5964j.m2153e(pVar, "this$0");
                    LaiLiaoDSPVideosListAdapter kVar = pVar.f7932j0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        LaiLiaoDSPVideosListAdapter kVar2 = pVar.f7932j0;
                        if (kVar2 != null) {
                            LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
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
    public final void m9048g1() {
        String obj = ((EditText) m9050e1(R.id.search_input)).getText().toString();
        if (obj.length() == 0) {
            AnimatorSetCompat.m2317s0("请输入搜索内容");
            return;
        }
        this.f7933k0 = 0;
        this.f7934l0 = obj;
        m9049f1();
        ((RecyclerView) m9050e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9050e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9047h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9050e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    /* renamed from: i1 */
    public final void m9046i1(List<String> list) {
        View inflate = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m9050e1(R.id.lt_rv_search_tui_jian)), false);
        View findViewById = inflate.findViewById(R.id.labelsView);
        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
        LabelsView labelsView = (LabelsView) findViewById;
        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
        labelsView.m12040h(list, C1591i.f7923a);
        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.dh.j
            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
            /* renamed from: a */
            public final void mo514a(TextView textView, Object obj, int i) {
                C1597p pVar = C1597p.this;
                int i2 = C1597p.f7929n0;
                C5964j.m2153e(pVar, "this$0");
                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                ((EditText) pVar.m9050e1(R.id.search_input)).setText((String) obj);
                pVar.m9048g1();
            }
        });
        FGSearchAdapter lVar = this.f7931i0;
        C5964j.m2154d(inflate, "view");
        BaseQuickAdapter.m8736q(lVar, inflate, 0, 0, 6, null);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7930h0.clear();
    }
}
