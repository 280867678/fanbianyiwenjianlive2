package tencent.p688vd;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.AppConst;
import tencent.p127dc.C1536j0;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p413mh.LSJSearchAdapter;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p564rd.AVFApi;
import tencent.p583s1.outline;
import tencent.p595sd.AVFVideoAdapter;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p801z2.RequestOptions;

/* compiled from: AVFSearchFragment.kt */
/* renamed from: tencent.vd.o */
/* loaded from: classes.dex */
public final class C5870o extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f22585o0 = 0;

    /* renamed from: i0 */
    public LSJSearchAdapter f22587i0;

    /* renamed from: j0 */
    public AVFVideoAdapter f22588j0;

    /* renamed from: k0 */
    public int f22589k0;

    /* renamed from: m0 */
    public TextView f22591m0;

    /* renamed from: h0 */
    public Map<Integer, View> f22586h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f22590l0 = "";

    /* renamed from: n0 */
    public int f22592n0 = EnumC4689a.AVF.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f22587i0 = new LSJSearchAdapter(this.f22592n0, this, R.layout.xj_index_item_header, R.layout.lsj_video_item);
        ((ConstraintLayout) m2225e1(R.id.search_container)).setBackgroundResource(R.color.avf_bg);
        ((RelativeLayout) m2225e1(R.id.xj_search_container)).setBackgroundResource(R.color.avf_bg);
        ((EditText) m2225e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((Button) m2225e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.vd.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5870o oVar = C5870o.this;
                int i = C5870o.f22585o0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((EditText) m2225e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.vd.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5870o oVar = C5870o.this;
                int i2 = C5870o.f22585o0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m2222h1();
                oVar.m2223g1();
                return true;
            }
        });
        ((EditText) m2225e1(R.id.search_input)).addTextChangedListener(new AVFSearchFragment(this));
        ((RecyclerView) m2225e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        ((RecyclerView) m2225e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(8.0f), false, 0, 0, 14));
        RecyclerView recyclerView = (RecyclerView) m2225e1(R.id.lt_rv_search_tui_jian);
        LSJSearchAdapter qVar = this.f22587i0;
        if (qVar != null) {
            recyclerView.setAdapter(qVar);
            LSJSearchAdapter qVar2 = this.f22587i0;
            if (qVar2 != null) {
                qVar2.f8760i = new AbstractC2229c() { // from class: tencent.vd.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                        C5870o oVar = C5870o.this;
                        int i2 = C5870o.f22585o0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i);
                        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                        if (aVar != null && !aVar.f9905a) {
                            Object obj2 = aVar.f9906b;
                            LSJVideo lSJVideo = obj2 instanceof LSJVideo ? (LSJVideo) obj2 : null;
                            if (lSJVideo != null) {
                                VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), EnumC4689a.LSJ.serviceName, lSJVideo.getKw()), Boolean.FALSE, null);
                            }
                        }
                    }
                };
                RequestOptions fVar = this.f22592n0 == EnumC4689a.AVF.type ? AppConst.f7501a : C1536j0.f7615a;
                C5964j.m2154d(fVar, "if (platform == Platform…ig.TJJ_IMAGE_LOAD_OPTIONS");
                AVFVideoAdapter wVar = new AVFVideoAdapter(this, R.layout.avf_video_item, fVar);
                this.f22588j0 = wVar;
                wVar.m8741i().m9960i(true);
                AVFVideoAdapter wVar2 = this.f22588j0;
                if (wVar2 != null) {
                    LoadMoreModule i = wVar2.m8741i();
                    i.f5110a = new OnLoadMoreListener() { // from class: tencent.vd.j
                        @Override // tencent.p244h3.OnLoadMoreListener
                        /* renamed from: a */
                        public final void mo82a() {
                            C5870o oVar = C5870o.this;
                            int i2 = C5870o.f22585o0;
                            C5964j.m2153e(oVar, "this$0");
                            oVar.m2224f1();
                        }
                    };
                    i.m9960i(true);
                    AVFVideoAdapter wVar3 = this.f22588j0;
                    if (wVar3 != null) {
                        wVar3.f8760i = new AbstractC2229c() { // from class: tencent.vd.g
                            @Override // tencent.p244h3.AbstractC2229c
                            /* renamed from: a */
                            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                                C5870o oVar = C5870o.this;
                                int i3 = C5870o.f22585o0;
                                C5964j.m2153e(oVar, "this$0");
                                C5964j.m2153e(bVar, "adapter");
                                C5964j.m2153e(view, "view");
                                Object obj = bVar.f8752a.get(i2);
                                AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
                                if (aVFVideo != null) {
                                    VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), EnumC4689a.AVF.serviceName, aVFVideo.getKw()), Boolean.FALSE, null);
                                }
                            }
                        };
                        ((RecyclerView) m2225e1(R.id.lt_rv_search_result)).setLayoutManager(new LinearLayoutManager(m946M0()));
                        ((RecyclerView) m2225e1(R.id.lt_rv_search_result)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(6), (int) OkHttpUtils.m3769z(4), (int) OkHttpUtils.m3769z(4)));
                        RecyclerView recyclerView2 = (RecyclerView) m2225e1(R.id.lt_rv_search_result);
                        AVFVideoAdapter wVar4 = this.f22588j0;
                        if (wVar4 != null) {
                            recyclerView2.setAdapter(wVar4);
                            AVFVideoAdapter wVar5 = this.f22588j0;
                            if (wVar5 != null) {
                                View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m2225e1(R.id.lt_rv_search_result)), false);
                                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                                this.f22591m0 = (TextView) inflate;
                                wVar5.m8737p(inflate);
                                Objects.requireNonNull(AVFApi.f19867a);
                                AVFApi aVar = AVFApi.C5149a.f19869b;
                                if (aVar != null) {
                                    CompositeDisposable aVar2 = this.f9200e0;
                                    C5964j.m2155c(aVar);
                                    aVar2.mo1729c(aVar.m3768c().m3712c(C5862f.f22577a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vd.i
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj) {
                                            final C5870o oVar = C5870o.this;
                                            List list = (List) obj;
                                            int i2 = C5870o.f22585o0;
                                            C5964j.m2153e(oVar, "this$0");
                                            C5964j.m2154d(list, "it");
                                            View inflate2 = oVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) oVar.m2225e1(R.id.lt_rv_search_tui_jian)), false);
                                            View findViewById = inflate2.findViewById(R.id.labelsView);
                                            C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                            LabelsView labelsView = (LabelsView) findViewById;
                                            labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                                            labelsView.setBackgroundResource(R.color.avf_bg);
                                            labelsView.setLabelTextColor(oVar.m939Q().getColor(R.color.white));
                                            labelsView.m12040h(list, C5860d.f22575a);
                                            labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.vd.k
                                                @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                                /* renamed from: a */
                                                public final void mo514a(TextView textView, Object obj2, int i3) {
                                                    C5870o oVar2 = C5870o.this;
                                                    int i4 = C5870o.f22585o0;
                                                    C5964j.m2153e(oVar2, "this$0");
                                                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWord");
                                                    ((EditText) oVar2.m2225e1(R.id.search_input)).setText(((LSJHotWord) obj2).getHotTitle());
                                                    oVar2.m2223g1();
                                                }
                                            });
                                            LSJSearchAdapter qVar3 = oVar.f22587i0;
                                            if (qVar3 != null) {
                                                C5964j.m2154d(inflate2, "view");
                                                BaseQuickAdapter.m8736q(qVar3, inflate2, 0, 0, 6, null);
                                                return;
                                            }
                                            C5964j.m2147k("searchTuiJianAdapter");
                                            throw null;
                                        }
                                    }, C5861e.f22576a));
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
        this.f22586h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f22592n0 = bundle.getInt("key_activity_param_1");
        }
    }

    /* renamed from: e1 */
    public View m2225e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22586h0;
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
    public final void m2224f1() {
        int i;
        Objects.requireNonNull(AVFApi.f19867a);
        AVFApi aVar = AVFApi.C5149a.f19869b;
        if (aVar != null) {
            int i2 = this.f22589k0 + 1;
            this.f22589k0 = i2;
            if (i2 == 1) {
                i = 0;
            } else {
                AVFVideoAdapter wVar = this.f22588j0;
                if (wVar != null) {
                    i = ((AVFVideo) C4211b.m5267d(wVar.f8752a)).getVideoId();
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }
            this.f9200e0.mo1729c(aVar.m3759l(30, this.f22590l0, i).m3712c(C5858b.f22573a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.vd.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5870o oVar = C5870o.this;
                    List list = (List) obj;
                    int i3 = C5870o.f22585o0;
                    C5964j.m2153e(oVar, "this$0");
                    AVFVideoAdapter wVar2 = oVar.f22588j0;
                    if (wVar2 != null) {
                        wVar2.m8741i().m9963f();
                        int i4 = oVar.f22589k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            AVFVideoAdapter wVar3 = oVar.f22588j0;
                            if (wVar3 != null) {
                                LoadMoreModule.m9962g(wVar3.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i4 != 1) {
                            AVFVideoAdapter wVar4 = oVar.f22588j0;
                            if (wVar4 != null) {
                                wVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            AVFVideoAdapter wVar5 = oVar.f22588j0;
                            if (wVar5 != null) {
                                wVar5.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f22590l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f22590l0, 0, false, 6);
                            outline.m3620j0(oVar.f22590l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f22591m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f22591m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.vd.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5870o oVar = C5870o.this;
                    Throwable th = (Throwable) obj;
                    int i3 = C5870o.f22585o0;
                    C5964j.m2153e(oVar, "this$0");
                    AVFVideoAdapter wVar2 = oVar.f22588j0;
                    if (wVar2 != null) {
                        wVar2.m8741i().m9963f();
                        AVFVideoAdapter wVar3 = oVar.f22588j0;
                        if (wVar3 != null) {
                            LoadMoreModule.m9962g(wVar3.m8741i(), false, 1, null);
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
    public final void m2223g1() {
        String obj = ((EditText) m2225e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f22589k0 = 0;
        this.f22590l0 = obj;
        m2224f1();
        ((RecyclerView) m2225e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m2225e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m2222h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m2225e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22586h0.clear();
    }
}
