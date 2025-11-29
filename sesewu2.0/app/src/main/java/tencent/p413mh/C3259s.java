package tencent.p413mh;

import android.os.Bundle;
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
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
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
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p258hh.LSJApi;
import tencent.p362ks.Schedulers;
import tencent.p475oh.LSJVideosAdapter;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: LSJSearchFragment.kt */
/* renamed from: tencent.mh.s */
/* loaded from: classes.dex */
public final class C3259s extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f13879o0 = 0;

    /* renamed from: i0 */
    public LSJSearchAdapter f13881i0;

    /* renamed from: j0 */
    public LSJVideosAdapter f13882j0;

    /* renamed from: k0 */
    public int f13883k0;

    /* renamed from: m0 */
    public TextView f13885m0;

    /* renamed from: h0 */
    public Map<Integer, View> f13880h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f13884l0 = "";

    /* renamed from: n0 */
    public int f13886n0 = EnumC4689a.LSJ.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f13881i0 = new LSJSearchAdapter(this.f13886n0, this, R.layout.xj_index_item_header, R.layout.lsj_video_item);
        ((ConstraintLayout) m7022e1(R.id.search_container)).setBackgroundResource(R.color.lsg_bg);
        ((RelativeLayout) m7022e1(R.id.xj_search_container)).setBackgroundResource(R.color.lsg_bg);
        ((EditText) m7022e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((Button) m7022e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.mh.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3259s sVar = C3259s.this;
                int i = C3259s.f13879o0;
                C5964j.m2153e(sVar, "this$0");
                sVar.m950K0().finish();
            }
        });
        ((EditText) m7022e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.mh.o
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3259s sVar = C3259s.this;
                int i2 = C3259s.f13879o0;
                C5964j.m2153e(sVar, "this$0");
                if (i != 3) {
                    return false;
                }
                sVar.m7019h1();
                sVar.m7020g1();
                return true;
            }
        });
        ((EditText) m7022e1(R.id.search_input)).addTextChangedListener(new LSJSearchFragment(this));
        ((RecyclerView) m7022e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        ((RecyclerView) m7022e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14));
        RecyclerView recyclerView = (RecyclerView) m7022e1(R.id.lt_rv_search_tui_jian);
        LSJSearchAdapter qVar = this.f13881i0;
        if (qVar != null) {
            recyclerView.setAdapter(qVar);
            LSJSearchAdapter qVar2 = this.f13881i0;
            if (qVar2 != null) {
                qVar2.f8760i = new AbstractC2229c() { // from class: tencent.mh.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        C3259s sVar = C3259s.this;
                        int i2 = C3259s.f13879o0;
                        C5964j.m2153e(sVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                        if (aVar != null && !aVar.f9905a) {
                            Object obj2 = aVar.f9906b;
                            LSJVideo lSJVideo = obj2 instanceof LSJVideo ? (LSJVideo) obj2 : null;
                            if (lSJVideo != null) {
                                VideoDetailsActivityV2.m11432D(sVar.m946M0(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), EnumC4689a.LSJ.serviceName, lSJVideo.getKw()), Boolean.FALSE, null);
                            }
                        }
                    }
                };
                LSJVideosAdapter nVar = new LSJVideosAdapter(this.f13886n0, this, R.layout.lsj_video_item);
                this.f13882j0 = nVar;
                nVar.m8741i().m9960i(true);
                LSJVideosAdapter nVar2 = this.f13882j0;
                if (nVar2 != null) {
                    LoadMoreModule i = nVar2.m8741i();
                    i.f5110a = new OnLoadMoreListener() { // from class: tencent.mh.b
                        @Override // tencent.p244h3.OnLoadMoreListener
                        /* renamed from: a */
                        public final void mo82a() {
                            C3259s sVar = C3259s.this;
                            int i2 = C3259s.f13879o0;
                            C5964j.m2153e(sVar, "this$0");
                            sVar.m7021f1();
                        }
                    };
                    i.m9960i(true);
                    LSJVideosAdapter nVar3 = this.f13882j0;
                    if (nVar3 != null) {
                        nVar3.f8760i = new AbstractC2229c() { // from class: tencent.mh.e
                            @Override // tencent.p244h3.AbstractC2229c
                            /* renamed from: a */
                            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                                C3259s sVar = C3259s.this;
                                int i3 = C3259s.f13879o0;
                                C5964j.m2153e(sVar, "this$0");
                                C5964j.m2153e(bVar, "adapter");
                                C5964j.m2153e(view, "view");
                                Object obj = bVar.f8752a.get(i2);
                                LSJVideo lSJVideo = obj instanceof LSJVideo ? (LSJVideo) obj : null;
                                if (lSJVideo != null) {
                                    VideoDetailsActivityV2.m11432D(sVar.m946M0(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), EnumC4689a.LSJ.serviceName, lSJVideo.getKw()), Boolean.FALSE, null);
                                }
                            }
                        };
                        ((RecyclerView) m7022e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                        ((RecyclerView) m7022e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                        RecyclerView recyclerView2 = (RecyclerView) m7022e1(R.id.lt_rv_search_result);
                        LSJVideosAdapter nVar4 = this.f13882j0;
                        if (nVar4 != null) {
                            recyclerView2.setAdapter(nVar4);
                            LSJVideosAdapter nVar5 = this.f13882j0;
                            if (nVar5 != null) {
                                View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7022e1(R.id.lt_rv_search_result)), false);
                                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                                this.f13885m0 = (TextView) inflate;
                                nVar5.m8737p(inflate);
                                Objects.requireNonNull(LSJApi.f10317a);
                                LSJApi eVar = LSJApi.C2298a.f10319b;
                                if (eVar != null) {
                                    CompositeDisposable aVar = this.f9200e0;
                                    C5964j.m2155c(eVar);
                                    Single<R> c = eVar.m8261c().m3712c(C3258p.f13876a);
                                    AbstractC5237j jVar = Schedulers.f12965b;
                                    aVar.mo1729c(c.m3707h(jVar).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.mh.n
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj) {
                                            final C3259s sVar = C3259s.this;
                                            List list = (List) obj;
                                            int i2 = C3259s.f13879o0;
                                            C5964j.m2153e(sVar, "this$0");
                                            C5964j.m2154d(list, "it");
                                            View inflate2 = sVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) sVar.m7022e1(R.id.lt_rv_search_tui_jian)), false);
                                            View findViewById = inflate2.findViewById(R.id.labelsView);
                                            C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                            LabelsView labelsView = (LabelsView) findViewById;
                                            labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                                            labelsView.setBackgroundResource(R.color.lsg_bg);
                                            labelsView.setLabelTextColor(sVar.m939Q().getColor(R.color.white));
                                            labelsView.m12040h(list, C3255m.f13873a);
                                            labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.mh.j
                                                @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                                /* renamed from: a */
                                                public final void mo514a(TextView textView, Object obj2, int i3) {
                                                    C3259s sVar2 = C3259s.this;
                                                    int i4 = C3259s.f13879o0;
                                                    C5964j.m2153e(sVar2, "this$0");
                                                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord");
                                                    ((EditText) sVar2.m7022e1(R.id.search_input)).setText(((LSJHotWord) obj2).getHotTitle());
                                                    sVar2.m7020g1();
                                                }
                                            });
                                            LSJSearchAdapter qVar3 = sVar.f13881i0;
                                            if (qVar3 != null) {
                                                C5964j.m2154d(inflate2, "view");
                                                BaseQuickAdapter.m8736q(qVar3, inflate2, 0, 0, 6, null);
                                                return;
                                            }
                                            C5964j.m2147k("searchTuiJianAdapter");
                                            throw null;
                                        }
                                    }, C3246d.f13864a));
                                    CompositeDisposable aVar2 = this.f9200e0;
                                    LSJApi eVar2 = LSJApi.C2298a.f10319b;
                                    C5964j.m2155c(eVar2);
                                    aVar2.mo1729c(eVar2.m8252l().m3712c(C3251i.f13869a).m3707h(jVar).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.mh.a
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj) {
                                            C3259s sVar = C3259s.this;
                                            List list = (List) obj;
                                            int i2 = C3259s.f13879o0;
                                            C5964j.m2153e(sVar, "this$0");
                                            C5964j.m2154d(list, "it");
                                            if (!list.isEmpty()) {
                                                ArrayList arrayList = new ArrayList();
                                                Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList, list);
                                                while (c0.hasNext()) {
                                                    arrayList.add(new CommonIndexSectionModel(false, (LSJVideo) c0.next()));
                                                }
                                                LSJSearchAdapter qVar3 = sVar.f13881i0;
                                                if (qVar3 != null) {
                                                    qVar3.m8735r(arrayList);
                                                } else {
                                                    C5964j.m2147k("searchTuiJianAdapter");
                                                    throw null;
                                                }
                                            }
                                        }
                                    }, C3245c.f13863a));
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
            C5964j.m2147k("searchTuiJianAdapter");
            throw null;
        }
        C5964j.m2147k("searchTuiJianAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13880h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f13886n0 = bundle.getInt("key_activity_param_1");
        }
    }

    /* renamed from: e1 */
    public View m7022e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13880h0;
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
    public final void m7021f1() {
        int videoId;
        Objects.requireNonNull(LSJApi.f10317a);
        LSJApi eVar = LSJApi.C2298a.f10319b;
        if (eVar != null) {
            int i = this.f13883k0 + 1;
            this.f13883k0 = i;
            if (i == 1) {
                videoId = 0;
            } else {
                LSJVideosAdapter nVar = this.f13882j0;
                if (nVar != null) {
                    videoId = ((LSJVideo) C4211b.m5267d(nVar.f8752a)).getVideoId();
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }
            this.f9200e0.mo1729c(OkHttpUtils.m3797E(eVar, 0, this.f13884l0, videoId, 0, 9, null).m3712c(C3253k.f13871a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.mh.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3259s sVar = C3259s.this;
                    List list = (List) obj;
                    int i2 = C3259s.f13879o0;
                    C5964j.m2153e(sVar, "this$0");
                    LSJVideosAdapter nVar2 = sVar.f13882j0;
                    if (nVar2 != null) {
                        nVar2.m8741i().m9963f();
                        int i3 = sVar.f13883k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LSJVideosAdapter nVar3 = sVar.f13882j0;
                            if (nVar3 != null) {
                                LoadMoreModule.m9962g(nVar3.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            LSJVideosAdapter nVar4 = sVar.f13882j0;
                            if (nVar4 != null) {
                                nVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            LSJVideosAdapter nVar5 = sVar.f13882j0;
                            if (nVar5 != null) {
                                nVar5.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), sVar.f13884l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, sVar.f13884l0, 0, false, 6);
                            outline.m3620j0(sVar.f13884l0, h, spannableStringBuilder, new ForegroundColorSpan(sVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = sVar.f13885m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (sVar.f13885m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.mh.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3259s sVar = C3259s.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3259s.f13879o0;
                    C5964j.m2153e(sVar, "this$0");
                    LSJVideosAdapter nVar2 = sVar.f13882j0;
                    if (nVar2 != null) {
                        nVar2.m8741i().m9963f();
                        LSJVideosAdapter nVar3 = sVar.f13882j0;
                        if (nVar3 != null) {
                            LoadMoreModule.m9962g(nVar3.m8741i(), false, 1, null);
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
    public final void m7020g1() {
        String obj = ((EditText) m7022e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f13883k0 = 0;
        this.f13884l0 = obj;
        m7021f1();
        ((RecyclerView) m7022e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7022e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7019h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7022e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13880h0.clear();
    }
}
