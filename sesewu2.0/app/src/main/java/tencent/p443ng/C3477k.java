package tencent.p443ng;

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
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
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
import tencent.p226gg.KSApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p349kf.HQSearchTuiJianAdapter;
import tencent.p362ks.Schedulers;
import tencent.p474og.KSHandler;
import tencent.p486os.C4211b;
import tencent.p505pg.KSVideosListAdapter;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: KSSearchFragment.kt */
/* renamed from: tencent.ng.k */
/* loaded from: classes.dex */
public final class C3477k extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f14862o0 = 0;

    /* renamed from: i0 */
    public final String f14864i0;

    /* renamed from: k0 */
    public KSVideosListAdapter f14866k0;

    /* renamed from: l0 */
    public int f14867l0;

    /* renamed from: n0 */
    public TextView f14869n0;

    /* renamed from: h0 */
    public Map<Integer, View> f14863h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final HQSearchTuiJianAdapter f14865j0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: m0 */
    public String f14868m0 = "";

    public C3477k() {
        String simpleName = C3477k.class.getSimpleName();
        C5964j.m2154d(simpleName, "KSSearchFragment::class.java.simpleName");
        this.f14864i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m6770e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m6770e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m6770e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m6770e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ng.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3477k kVar = C3477k.this;
                int i = C3477k.f14862o0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m6770e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ng.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3477k kVar = C3477k.this;
                int i2 = C3477k.f14862o0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m6767h1();
                kVar.m6768g1();
                return true;
            }
        });
        ((EditText) m6770e1(R.id.search_input)).addTextChangedListener(new KSSearchFragment(this));
        ((RecyclerView) m6770e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m6770e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m6770e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f14865j0);
        KSVideosListAdapter gVar = new KSVideosListAdapter(this, R.layout.ks_video_item);
        this.f14866k0 = gVar;
        gVar.m8741i().m9960i(true);
        KSVideosListAdapter gVar2 = this.f14866k0;
        if (gVar2 != null) {
            LoadMoreModule i = gVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ng.d
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3477k kVar = C3477k.this;
                    int i2 = C3477k.f14862o0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m6769f1();
                }
            };
            i.m9960i(true);
            KSVideosListAdapter gVar3 = this.f14866k0;
            if (gVar3 != null) {
                gVar3.f8760i = new AbstractC2229c() { // from class: tencent.ng.g
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C3477k kVar = C3477k.this;
                        int i3 = C3477k.f14862o0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        KSVideo kSVideo = obj instanceof KSVideo ? (KSVideo) obj : null;
                        if (kSVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(kSVideo.getId()), kSVideo.getTitle(), kSVideo.getThumbImg(), kSVideo.getVideoUrl(), EnumC4689a.KS.serviceName, kSVideo.getKw()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m6770e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m6770e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m6770e1(R.id.lt_rv_search_result);
                KSVideosListAdapter gVar4 = this.f14866k0;
                if (gVar4 != null) {
                    recyclerView.setAdapter(gVar4);
                    KSVideosListAdapter gVar5 = this.f14866k0;
                    if (gVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m6770e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f14869n0 = (TextView) inflate;
                        gVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m6770e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C3472e.f14857a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ng.h
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C3477k kVar = C3477k.this;
                                int i4 = C3477k.f14862o0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m6770e1(R.id.search_input)).setText((String) obj);
                                kVar.m6768g1();
                            }
                        });
                        HQSearchTuiJianAdapter mVar = this.f14865j0;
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
        this.f14863h0.clear();
    }

    /* renamed from: e1 */
    public View m6770e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14863h0;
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
    public final void m6769f1() {
        Single b;
        Objects.requireNonNull(KSApi.f9886a);
        KSApi iVar = KSApi.C2158a.f9888b;
        if (iVar != null) {
            int i = this.f14867l0 + 1;
            this.f14867l0 = i;
            KSRequest d = KSHandler.m5329d(this.f14868m0, i);
            CompositeDisposable aVar = this.f9200e0;
            b = iVar.m8427b(d.getTimestamp(), d.getData(), d.getSign(), (r12 & 8) != 0 ? "v1" : null);
            aVar.mo1729c(b.m3712c(C3468a.f14853a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ng.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3477k kVar = C3477k.this;
                    List list = (List) obj;
                    int i2 = C3477k.f14862o0;
                    C5964j.m2153e(kVar, "this$0");
                    KSVideosListAdapter gVar = kVar.f14866k0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        int i3 = kVar.f14867l0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KSVideosListAdapter gVar2 = kVar.f14866k0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            KSVideosListAdapter gVar3 = kVar.f14866k0;
                            if (gVar3 != null) {
                                gVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            KSVideosListAdapter gVar4 = kVar.f14866k0;
                            if (gVar4 != null) {
                                gVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f14868m0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f14868m0, 0, false, 6);
                            outline.m3620j0(kVar.f14868m0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f14869n0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f14869n0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ng.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3477k kVar = C3477k.this;
                    int i2 = C3477k.f14862o0;
                    C5964j.m2153e(kVar, "this$0");
                    Log.e(kVar.f14864i0, "search error", (Throwable) obj);
                    KSVideosListAdapter gVar = kVar.f14866k0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        KSVideosListAdapter gVar2 = kVar.f14866k0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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
    public final void m6768g1() {
        String obj = ((EditText) m6770e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f14867l0 = 0;
        this.f14868m0 = obj;
        m6769f1();
        ((RecyclerView) m6770e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m6770e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m6767h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m6770e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14863h0.clear();
    }
}
