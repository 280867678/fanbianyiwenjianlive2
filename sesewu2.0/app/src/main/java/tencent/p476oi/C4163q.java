package tencent.p476oi;

import android.os.Bundle;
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
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw.v2.nidongde.manmanlu.detail.ManManLuDetailActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p259hi.ManManLuComicsAdapter;
import tencent.p362ks.Schedulers;
import tencent.p507pi.ManManLuHandler;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p607sp.ZYDSearchAdapter;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: ManManLuSearchFragment.kt */
/* renamed from: tencent.oi.q */
/* loaded from: classes.dex */
public final class C4163q extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f16465o0 = 0;

    /* renamed from: j0 */
    public ManManLuComicsAdapter f16468j0;

    /* renamed from: k0 */
    public int f16469k0;

    /* renamed from: m0 */
    public int f16471m0;

    /* renamed from: n0 */
    public TextView f16472n0;

    /* renamed from: h0 */
    public Map<Integer, View> f16466h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final ZYDSearchAdapter f16467i0 = new ZYDSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);

    /* renamed from: l0 */
    public String f16470l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.zyd_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m5321e1(R.id.zyd_search_container).setBackgroundResource(R.color.hg_bg);
        ((ConstraintLayout) m5321e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m5321e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m5321e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m5321e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.oi.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4163q qVar = C4163q.this;
                int i = C4163q.f16465o0;
                C5964j.m2153e(qVar, "this$0");
                qVar.m950K0().finish();
            }
        });
        ((EditText) m5321e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.oi.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C4163q qVar = C4163q.this;
                int i2 = C4163q.f16465o0;
                C5964j.m2153e(qVar, "this$0");
                if (i != 3) {
                    return false;
                }
                qVar.m5318h1();
                qVar.m5319g1();
                return true;
            }
        });
        ((EditText) m5321e1(R.id.search_input)).addTextChangedListener(new ManManLuSearchFragment(this));
        int i = 4;
        ((RecyclerView) m5321e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m5321e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m5321e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f16467i0);
        ManManLuComicsAdapter mVar = new ManManLuComicsAdapter(this, R.layout.hg_index_item_header, R.layout.man_man_lu_comic_item);
        this.f16468j0 = mVar;
        mVar.m8741i().m9960i(true);
        ManManLuComicsAdapter mVar2 = this.f16468j0;
        if (mVar2 != null) {
            LoadMoreModule i2 = mVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.oi.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C4163q qVar = C4163q.this;
                    int i3 = C4163q.f16465o0;
                    C5964j.m2153e(qVar, "this$0");
                    qVar.m5320f1();
                }
            };
            i2.m9960i(true);
            ManManLuComicsAdapter mVar3 = this.f16468j0;
            if (mVar3 != null) {
                mVar3.f8760i = new AbstractC2229c() { // from class: tencent.oi.d
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C4163q qVar = C4163q.this;
                        int i4 = C4163q.f16465o0;
                        C5964j.m2153e(qVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        ManManLuComic manManLuComic = null;
                        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                        if (aVar != null && !aVar.f9905a) {
                            Object obj2 = aVar.f9906b;
                            if (obj2 instanceof ManManLuComic) {
                                manManLuComic = (ManManLuComic) obj2;
                            }
                            if (manManLuComic != null) {
                                ActivityC6903p K0 = qVar.m950K0();
                                C5964j.m2154d(K0, "requireActivity()");
                                qVar.m926W0(ManManLuDetailActivity.m11531C(K0, qVar.f16471m0, manManLuComic.getId()));
                            }
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 3;
                }
                ((RecyclerView) m5321e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                outline.m3626g0(4.0f, 4.0f, 4.0f, 8.0f, (RecyclerView) m5321e1(R.id.lt_rv_search_result));
                RecyclerView recyclerView = (RecyclerView) m5321e1(R.id.lt_rv_search_result);
                ManManLuComicsAdapter mVar4 = this.f16468j0;
                if (mVar4 != null) {
                    recyclerView.setAdapter(mVar4);
                    ManManLuComicsAdapter mVar5 = this.f16468j0;
                    if (mVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m5321e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f16472n0 = (TextView) inflate;
                        mVar5.m8737p(inflate);
                        Objects.requireNonNull(ManManLuApi.f9900a);
                        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
                        if (aVar != null) {
                            CompositeDisposable aVar2 = this.f9200e0;
                            C5964j.m2155c(aVar);
                            aVar2.mo1729c(aVar.m8411g().m3712c(C4159l.f16461a).m3712c(C4161n.f16463a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oi.o
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C4163q qVar = C4163q.this;
                                    List list = (List) obj;
                                    int i3 = C4163q.f16465o0;
                                    C5964j.m2153e(qVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    View inflate2 = qVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) qVar.m5321e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(list, C4160m.f16462a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.oi.k
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i4) {
                                            C4163q qVar2 = C4163q.this;
                                            int i5 = C4163q.f16465o0;
                                            C5964j.m2153e(qVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) qVar2.m5321e1(R.id.search_input)).setText((String) obj2);
                                            qVar2.m5319g1();
                                        }
                                    });
                                    ZYDSearchAdapter nVar = qVar.f16467i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(nVar, inflate2, 0, 0, 6, null);
                                }
                            }, C4154g.f16456a));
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
        this.f16466h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f16471m0 = bundle.getInt("key_activity_param_1");
        }
    }

    /* renamed from: e1 */
    public View m5321e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16466h0;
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
    public final void m5320f1() {
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        if (aVar != null) {
            int i = this.f16469k0 + 1;
            this.f16469k0 = i;
            ManManLuHandler aVar2 = ManManLuHandler.f17258a;
            this.f9200e0.mo1729c(aVar.m8415c(ManManLuHandler.m4904a("REQUEST_DATA_ACTION_FROM_SEARCH", this.f16470l0, i)).m3712c(C4149b.f16451a).m3712c(C4152e.f16454a).m3712c(C4157j.f16459a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oi.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4163q qVar = C4163q.this;
                    List list = (List) obj;
                    int i2 = C4163q.f16465o0;
                    C5964j.m2153e(qVar, "this$0");
                    ManManLuComicsAdapter mVar = qVar.f16468j0;
                    if (mVar != null) {
                        mVar.m8741i().m9963f();
                        int i3 = qVar.f16469k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ManManLuComicsAdapter mVar2 = qVar.f16468j0;
                            if (mVar2 != null) {
                                LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            ManManLuComicsAdapter mVar3 = qVar.f16468j0;
                            if (mVar3 != null) {
                                mVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            ManManLuComicsAdapter mVar4 = qVar.f16468j0;
                            if (mVar4 != null) {
                                mVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), qVar.f16470l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, qVar.f16470l0, 0, false, 6);
                            outline.m3620j0(qVar.f16470l0, h, spannableStringBuilder, new ForegroundColorSpan(qVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = qVar.f16472n0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (qVar.f16472n0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.oi.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4163q qVar = C4163q.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C4163q.f16465o0;
                    C5964j.m2153e(qVar, "this$0");
                    ManManLuComicsAdapter mVar = qVar.f16468j0;
                    if (mVar != null) {
                        mVar.m8741i().m9963f();
                        ManManLuComicsAdapter mVar2 = qVar.f16468j0;
                        if (mVar2 != null) {
                            LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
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
    public final void m5319g1() {
        String obj = ((EditText) m5321e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f16469k0 = 0;
        this.f16470l0 = obj;
        m5320f1();
        ((RecyclerView) m5321e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m5321e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m5318h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m5321e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f16466h0.clear();
    }
}
