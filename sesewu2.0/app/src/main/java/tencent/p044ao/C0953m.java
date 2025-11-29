package tencent.p044ao;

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
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuDSPCommonResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
import com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video.XiaoHuangShuDSPActivity;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p107co.XiaoHuangShuDSPVideosListAdapter;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p162ef.FGSearchAdapter;
import tencent.p171eo.XiaoHuangShuRequestHelper;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;
import tencent.p791yn.XiaoHuangShuApi;

/* compiled from: XiaoHuangShuDSPSearchFragment.kt */
/* renamed from: tencent.ao.m */
/* loaded from: classes.dex */
public final class C0953m extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f5611n0 = 0;

    /* renamed from: j0 */
    public XiaoHuangShuDSPVideosListAdapter f5614j0;

    /* renamed from: k0 */
    public int f5615k0;

    /* renamed from: m0 */
    public TextView f5617m0;

    /* renamed from: h0 */
    public Map<Integer, View> f5612h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f5613i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f5616l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m9860e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        ((TextView) m9860e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m9860e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ao.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0953m mVar = C0953m.this;
                int i = C0953m.f5611n0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((EditText) m9860e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ao.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C0953m mVar = C0953m.this;
                int i2 = C0953m.f5611n0;
                C5964j.m2153e(mVar, "this$0");
                if (i != 3) {
                    return false;
                }
                mVar.m9857h1();
                mVar.m9858g1();
                return true;
            }
        });
        ((EditText) m9860e1(R.id.search_input)).addTextChangedListener(new XiaoHuangShuDSPSearchFragment(this));
        ((RecyclerView) m9860e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m9860e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m9860e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f5613i0);
        XiaoHuangShuDSPVideosListAdapter lVar = new XiaoHuangShuDSPVideosListAdapter(this, R.layout.xiong_mao_video_list_item);
        this.f5614j0 = lVar;
        lVar.m8741i().m9960i(true);
        XiaoHuangShuDSPVideosListAdapter lVar2 = this.f5614j0;
        if (lVar2 != null) {
            LoadMoreModule i = lVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ao.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C0953m mVar = C0953m.this;
                    int i2 = C0953m.f5611n0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m9859f1();
                }
            };
            i.m9960i(true);
            XiaoHuangShuDSPVideosListAdapter lVar3 = this.f5614j0;
            if (lVar3 != null) {
                lVar3.f8760i = new AbstractC2229c() { // from class: tencent.ao.d
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C0953m mVar = C0953m.this;
                        int i3 = C0953m.f5611n0;
                        C5964j.m2153e(mVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XiaoHuangShuVideo xiaoHuangShuVideo = obj instanceof XiaoHuangShuVideo ? (XiaoHuangShuVideo) obj : null;
                        if (xiaoHuangShuVideo != null) {
                            XiaoHuangShuDSPActivity.C0527a aVar = XiaoHuangShuDSPActivity.f3044s;
                            ActivityC6903p K0 = mVar.m950K0();
                            C5964j.m2154d(K0, "requireActivity()");
                            mVar.m926W0(aVar.m11407a(K0, EnumC4689a.XiaoHuangShu.type, 3, mVar.f5616l0, xiaoHuangShuVideo.getNote_id(), xiaoHuangShuVideo.getVideoPage()));
                        }
                    }
                };
                ((RecyclerView) m9860e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m9860e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(2), false, 0, 0, 12));
                RecyclerView recyclerView = (RecyclerView) m9860e1(R.id.lt_rv_search_result);
                XiaoHuangShuDSPVideosListAdapter lVar4 = this.f5614j0;
                if (lVar4 != null) {
                    recyclerView.setAdapter(lVar4);
                    XiaoHuangShuDSPVideosListAdapter lVar5 = this.f5614j0;
                    if (lVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9860e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f5617m0 = (TextView) inflate;
                        lVar5.m8737p(inflate);
                        Objects.requireNonNull(XiaoHuangShuApi.f26622a);
                        XiaoHuangShuApi aVar = XiaoHuangShuApi.C7068a.f26624b;
                        if (aVar != null) {
                            CompositeDisposable aVar2 = this.f9200e0;
                            C5964j.m2155c(aVar);
                            XiaoHuangShuRequestHelper bVar = XiaoHuangShuRequestHelper.f8562a;
                            aVar2.mo1729c(aVar.m502g(XiaoHuangShuRequestHelper.m8870a()).m3712c(C0952k.f5610a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ao.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C0953m mVar = C0953m.this;
                                    List list = (List) obj;
                                    int i2 = C0953m.f5611n0;
                                    C5964j.m2153e(mVar, "this$0");
                                    C5964j.m2154d(list, "words");
                                    View inflate2 = mVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) mVar.m9860e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
                                    labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
                                    labelsView.setLabelTextColor(mVar.m939Q().getColor(R.color.white));
                                    labelsView.m12040h(list, C0942a.f5600a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ao.h
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            C0953m mVar2 = C0953m.this;
                                            int i4 = C0953m.f5611n0;
                                            C5964j.m2153e(mVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord");
                                            ((EditText) mVar2.m9860e1(R.id.search_input)).setText(((YaBoHotWord) obj2).getTitle());
                                            mVar2.m9858g1();
                                        }
                                    });
                                    FGSearchAdapter lVar6 = mVar.f5613i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(lVar6, inflate2, 0, 0, 6, null);
                                }
                            }, C6840a.f25597d));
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
        this.f5612h0.clear();
    }

    /* renamed from: e1 */
    public View m9860e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5612h0;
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
    public final void m9859f1() {
        Objects.requireNonNull(XiaoHuangShuApi.f26622a);
        XiaoHuangShuApi aVar = XiaoHuangShuApi.C7068a.f26624b;
        if (aVar != null) {
            int i = this.f5615k0 + 1;
            this.f5615k0 = i;
            CompositeDisposable aVar2 = this.f9200e0;
            XiaoHuangShuRequestHelper bVar = XiaoHuangShuRequestHelper.f8562a;
            aVar2.mo1729c(aVar.m507b(XiaoHuangShuRequestHelper.m8866e(this.f5616l0, i)).m3712c(new AbstractC5961d() { // from class: tencent.ao.j
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    C0953m mVar = C0953m.this;
                    XiaoHuangShuResponse xiaoHuangShuResponse = (XiaoHuangShuResponse) obj;
                    int i2 = C0953m.f5611n0;
                    C5964j.m2153e(mVar, "this$0");
                    C5964j.m2153e(xiaoHuangShuResponse, "it");
                    for (XiaoHuangShuVideo xiaoHuangShuVideo : ((XiaoHuangShuDSPCommonResponse) xiaoHuangShuResponse.getData()).getList()) {
                        xiaoHuangShuVideo.setVideoPage(mVar.f5615k0);
                    }
                    return ((XiaoHuangShuDSPCommonResponse) xiaoHuangShuResponse.getData()).getList();
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ao.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0953m mVar = C0953m.this;
                    List list = (List) obj;
                    int i2 = C0953m.f5611n0;
                    C5964j.m2153e(mVar, "this$0");
                    XiaoHuangShuDSPVideosListAdapter lVar = mVar.f5614j0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        int i3 = mVar.f5615k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiaoHuangShuDSPVideosListAdapter lVar2 = mVar.f5614j0;
                            if (lVar2 != null) {
                                LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 == 1) {
                            XiaoHuangShuDSPVideosListAdapter lVar3 = mVar.f5614j0;
                            if (lVar3 != null) {
                                lVar3.m8735r(list);
                                if (list.isEmpty()) {
                                    String M = outline.m3653M(outline.m3646T("没有找到与"), mVar.f5616l0, "相关内容");
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                                    int h = C0969e.m9844h(M, mVar.f5616l0, 0, false, 6);
                                    outline.m3620j0(mVar.f5616l0, h, spannableStringBuilder, new ForegroundColorSpan(mVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                                    TextView textView = mVar.f5617m0;
                                    if (textView != null) {
                                        textView.setText(spannableStringBuilder);
                                        if (mVar.f5617m0 == null) {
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
                        XiaoHuangShuDSPVideosListAdapter lVar4 = mVar.f5614j0;
                        if (lVar4 != null) {
                            lVar4.m8747b(list);
                        } else {
                            C5964j.m2147k("searchResultAdapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.ao.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0953m mVar = C0953m.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C0953m.f5611n0;
                    C5964j.m2153e(mVar, "this$0");
                    XiaoHuangShuDSPVideosListAdapter lVar = mVar.f5614j0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        XiaoHuangShuDSPVideosListAdapter lVar2 = mVar.f5614j0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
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
    public final void m9858g1() {
        String obj = ((EditText) m9860e1(R.id.search_input)).getText().toString();
        if (obj.length() == 0) {
            AnimatorSetCompat.m2317s0("请输入搜索内容");
            return;
        }
        this.f5615k0 = 0;
        this.f5616l0 = obj;
        m9859f1();
        ((RecyclerView) m9860e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9860e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9857h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9860e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5612h0.clear();
    }
}
