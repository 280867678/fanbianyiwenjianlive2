package tencent.p727wl;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1532h0;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p349kf.HQSearchTuiJianAdapter;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p603sl.SMTApi;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p789yl.SMTVideosListAdapter;

/* compiled from: SMTSearchFragment.kt */
/* renamed from: tencent.wl.n */
/* loaded from: classes.dex */
public final class C6244n extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f23812o0 = 0;

    /* renamed from: i0 */
    public final String f23814i0;

    /* renamed from: k0 */
    public SMTVideosListAdapter f23816k0;

    /* renamed from: l0 */
    public int f23817l0;

    /* renamed from: n0 */
    public TextView f23819n0;

    /* renamed from: h0 */
    public Map<Integer, View> f23813h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final HQSearchTuiJianAdapter f23815j0 = new HQSearchTuiJianAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: m0 */
    public String f23818m0 = "";

    public C6244n() {
        String simpleName = C6244n.class.getSimpleName();
        C5964j.m2154d(simpleName, "SMTSearchFragment::class.java.simpleName");
        this.f23814i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m1769e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m1769e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m1769e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m1769e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wl.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6244n nVar = C6244n.this;
                int i = C6244n.f23812o0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((EditText) m1769e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.wl.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C6244n nVar = C6244n.this;
                int i2 = C6244n.f23812o0;
                C5964j.m2153e(nVar, "this$0");
                if (i != 3) {
                    return false;
                }
                nVar.m1766h1();
                nVar.m1767g1();
                return true;
            }
        });
        ((EditText) m1769e1(R.id.search_input)).addTextChangedListener(new SMTSearchFragment(this));
        ((RecyclerView) m1769e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m1769e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m1769e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f23815j0);
        SMTVideosListAdapter mVar = new SMTVideosListAdapter(this, R.layout.smt_video_item);
        this.f23816k0 = mVar;
        mVar.m8741i().m9960i(true);
        SMTVideosListAdapter mVar2 = this.f23816k0;
        if (mVar2 != null) {
            LoadMoreModule i = mVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.wl.g
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C6244n nVar = C6244n.this;
                    int i2 = C6244n.f23812o0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m1768f1();
                }
            };
            i.m9960i(true);
            SMTVideosListAdapter mVar3 = this.f23816k0;
            if (mVar3 != null) {
                mVar3.f8760i = new AbstractC2229c() { // from class: tencent.wl.i
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C6244n nVar = C6244n.this;
                        int i3 = C6244n.f23812o0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
                        if (sMTVideo != null) {
                            VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", EnumC4689a.SMT.serviceName, String.valueOf(sMTVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m1769e1(R.id.lt_rv_search_result)).setLayoutManager(new LinearLayoutManager(m946M0()));
                ((RecyclerView) m1769e1(R.id.lt_rv_search_result)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(4), (int) OkHttpUtils.m3769z(4), 0, 4));
                RecyclerView recyclerView = (RecyclerView) m1769e1(R.id.lt_rv_search_result);
                SMTVideosListAdapter mVar4 = this.f23816k0;
                if (mVar4 != null) {
                    recyclerView.setAdapter(mVar4);
                    SMTVideosListAdapter mVar5 = this.f23816k0;
                    if (mVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m1769e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f23819n0 = (TextView) inflate;
                        mVar5.m8737p(inflate);
                        Objects.requireNonNull(SMTApi.f20345a);
                        if (SMTApi.C5340a.f20347b != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("bundle_id", C1532h0.f7590g);
                            jSONObject.put("new_player", C1532h0.f7589f);
                            jSONObject.put("oauth_type", "android");
                            jSONObject.put("oauth_id", C1532h0.f7587d);
                            jSONObject.put("version", C1532h0.f7586c);
                            jSONObject.put("token", C1532h0.f7588e);
                            jSONObject.put("app_flag", "av");
                            String encode = EncryptUtil.encode(jSONObject.toString());
                            C5964j.m2154d(encode, "data");
                            KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
                            CompositeDisposable aVar = this.f9200e0;
                            SMTApi hVar = SMTApi.C5340a.f20347b;
                            C5964j.m2155c(hVar);
                            aVar.mo1729c(hVar.m3496f(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C6233b.f23801a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wl.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C6244n nVar = C6244n.this;
                                    List list = (List) obj;
                                    int i2 = C6244n.f23812o0;
                                    C5964j.m2153e(nVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    View inflate2 = nVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) nVar.m1769e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(C4211b.m5259l(list), C6243l.f23811a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.wl.k
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            C6244n nVar2 = C6244n.this;
                                            int i4 = C6244n.f23812o0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) nVar2.m1769e1(R.id.search_input)).setText((String) obj2);
                                            nVar2.m1767g1();
                                        }
                                    });
                                    HQSearchTuiJianAdapter mVar6 = nVar.f23815j0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar6, inflate2, 0, 0, 6, null);
                                }
                            }, C6241j.f23809a));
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
        this.f23813h0.clear();
    }

    /* renamed from: e1 */
    public View m1769e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23813h0;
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
    public final void m1768f1() {
        Objects.requireNonNull(SMTApi.f20345a);
        SMTApi hVar = SMTApi.C5340a.f20347b;
        if (hVar != null) {
            int i = this.f23817l0 + 1;
            this.f23817l0 = i;
            String str = this.f23818m0;
            C5964j.m2153e(str, "kw");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle_id", C1532h0.f7590g);
            jSONObject.put("new_player", C1532h0.f7589f);
            jSONObject.put("oauth_type", "android");
            jSONObject.put("oauth_id", C1532h0.f7587d);
            jSONObject.put("version", C1532h0.f7586c);
            jSONObject.put("token", C1532h0.f7588e);
            jSONObject.put("app_flag", "av");
            jSONObject.put("word", str);
            jSONObject.put("page", String.valueOf(i));
            String encode = EncryptUtil.encode(jSONObject.toString());
            C5964j.m2154d(encode, "data");
            KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
            this.f9200e0.mo1729c(hVar.m3500b(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C6232a.f23800a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.wl.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C6244n nVar = C6244n.this;
                    List list = (List) obj;
                    int i2 = C6244n.f23812o0;
                    C5964j.m2153e(nVar, "this$0");
                    SMTVideosListAdapter mVar = nVar.f23816k0;
                    if (mVar != null) {
                        mVar.m8741i().m9963f();
                        int i3 = nVar.f23817l0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            SMTVideosListAdapter mVar2 = nVar.f23816k0;
                            if (mVar2 != null) {
                                LoadMoreModule.m9962g(mVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            SMTVideosListAdapter mVar3 = nVar.f23816k0;
                            if (mVar3 != null) {
                                mVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            SMTVideosListAdapter mVar4 = nVar.f23816k0;
                            if (mVar4 != null) {
                                mVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), nVar.f23818m0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, nVar.f23818m0, 0, false, 6);
                            outline.m3620j0(nVar.f23818m0, h, spannableStringBuilder, new ForegroundColorSpan(nVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = nVar.f23819n0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (nVar.f23819n0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.wl.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C6244n nVar = C6244n.this;
                    int i2 = C6244n.f23812o0;
                    C5964j.m2153e(nVar, "this$0");
                    Log.e(nVar.f23814i0, "search error", (Throwable) obj);
                    SMTVideosListAdapter mVar = nVar.f23816k0;
                    if (mVar != null) {
                        mVar.m8741i().m9963f();
                        SMTVideosListAdapter mVar2 = nVar.f23816k0;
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
    public final void m1767g1() {
        String obj = ((EditText) m1769e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f23817l0 = 0;
        this.f23818m0 = obj;
        m1768f1();
        ((RecyclerView) m1769e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m1769e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m1766h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m1769e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23813h0.clear();
    }
}
