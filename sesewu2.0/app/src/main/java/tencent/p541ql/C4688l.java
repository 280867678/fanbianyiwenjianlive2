package tencent.p541ql;

import android.content.Context;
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
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.qq.ssw.v2.nidongde.shanque.video.ShanQueVideosActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1534i0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnItemChildClickListener;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p479ol.ShanQueApi;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p533qd.AiQuSearchAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p572rl.ShanQueVideoListAdapter;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueSearchFragment.kt */
/* renamed from: tencent.ql.l */
/* loaded from: classes.dex */
public final class C4688l extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f18275n0 = 0;

    /* renamed from: j0 */
    public ShanQueVideoListAdapter f18278j0;

    /* renamed from: k0 */
    public int f18279k0;

    /* renamed from: m0 */
    public TextView f18281m0;

    /* renamed from: h0 */
    public Map<Integer, View> f18276h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f18277i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f18280l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m4494e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m4494e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m4494e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m4494e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ql.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4688l lVar = C4688l.this;
                int i = C4688l.f18275n0;
                C5964j.m2153e(lVar, "this$0");
                lVar.m950K0().finish();
            }
        });
        ((EditText) m4494e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ql.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C4688l lVar = C4688l.this;
                int i2 = C4688l.f18275n0;
                C5964j.m2153e(lVar, "this$0");
                if (i != 3) {
                    return false;
                }
                lVar.m4491h1();
                lVar.m4492g1();
                return true;
            }
        });
        ((EditText) m4494e1(R.id.search_input)).addTextChangedListener(new ShanQueSearchFragment(this));
        ((RecyclerView) m4494e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m4494e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m4494e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f18277i0);
        ShanQueVideoListAdapter iVar = new ShanQueVideoListAdapter(this, R.layout.shan_que_video_item);
        this.f18278j0 = iVar;
        iVar.m8741i().m9960i(true);
        ShanQueVideoListAdapter iVar2 = this.f18278j0;
        if (iVar2 != null) {
            LoadMoreModule i = iVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ql.a
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C4688l lVar = C4688l.this;
                    int i2 = C4688l.f18275n0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m4493f1();
                }
            };
            i.m9960i(true);
            ShanQueVideoListAdapter iVar3 = this.f18278j0;
            if (iVar3 != null) {
                iVar3.f8760i = new AbstractC2229c() { // from class: tencent.ql.b
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C4688l lVar = C4688l.this;
                        int i3 = C4688l.f18275n0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
                        if (shanQueVideoInfo != null) {
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(shanQueVideoInfo.getPlayUrl(), shanQueVideoInfo.getTitle(), shanQueVideoInfo.getThumb(), shanQueVideoInfo.getPlayUrl(), EnumC4689a.SHAN_QUE.serviceName, shanQueVideoInfo.getUserinfo().getId()), Boolean.FALSE, null);
                        }
                    }
                };
                iVar3.f8761j = new OnItemChildClickListener() { // from class: tencent.ql.f
                    @Override // tencent.p244h3.OnItemChildClickListener
                    /* renamed from: a */
                    public final void mo89a(BaseQuickAdapter bVar, View view, int i2) {
                        C4688l lVar = C4688l.this;
                        int i3 = C4688l.f18275n0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        ShanQueVideoInfo shanQueVideoInfo = obj instanceof ShanQueVideoInfo ? (ShanQueVideoInfo) obj : null;
                        if (shanQueVideoInfo != null) {
                            Context M0 = lVar.m946M0();
                            C5964j.m2154d(M0, "requireContext()");
                            lVar.m926W0(ShanQueVideosActivity.m11460D(M0, "SHAN_QUE_DATE_FROM_USER_INFO", shanQueVideoInfo.getUserinfo().getId(), shanQueVideoInfo.getUserinfo().getUser_nicename()));
                        }
                    }
                };
                ((RecyclerView) m4494e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m4494e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m4494e1(R.id.lt_rv_search_result);
                ShanQueVideoListAdapter iVar4 = this.f18278j0;
                if (iVar4 != null) {
                    recyclerView.setAdapter(iVar4);
                    ShanQueVideoListAdapter iVar5 = this.f18278j0;
                    if (iVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m4494e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f18281m0 = (TextView) inflate;
                        iVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m4494e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C4684g.f18271a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ql.c
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C4688l lVar = C4688l.this;
                                int i4 = C4688l.f18275n0;
                                C5964j.m2153e(lVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) lVar.m4494e1(R.id.search_input)).setText((String) obj);
                                lVar.m4492g1();
                            }
                        });
                        AiQuSearchAdapter jVar = this.f18277i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar, inflate2, 0, 0, 6, null);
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
        this.f18276h0.clear();
    }

    /* renamed from: e1 */
    public View m4494e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18276h0;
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
    public final void m4493f1() {
        Objects.requireNonNull(ShanQueApi.f16501a);
        ShanQueApi eVar = ShanQueApi.C4185a.f16503b;
        if (eVar != null) {
            this.f18279k0++;
            this.f9200e0.mo1729c(eVar.m5305b(C1534i0.f7608a + "/api/public/?service=Home.videoSearch&uid=-1&key=" + this.f18280l0 + "&p=" + this.f18279k0).m3712c(C4687j.f18274a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ql.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4688l lVar = C4688l.this;
                    List list = (List) obj;
                    int i = C4688l.f18275n0;
                    C5964j.m2153e(lVar, "this$0");
                    ShanQueVideoListAdapter iVar = lVar.f18278j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        int i2 = lVar.f18279k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ShanQueVideoListAdapter iVar2 = lVar.f18278j0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            ShanQueVideoListAdapter iVar3 = lVar.f18278j0;
                            if (iVar3 != null) {
                                iVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            ShanQueVideoListAdapter iVar4 = lVar.f18278j0;
                            if (iVar4 != null) {
                                iVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), lVar.f18280l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, lVar.f18280l0, 0, false, 6);
                            outline.m3620j0(lVar.f18280l0, h, spannableStringBuilder, new ForegroundColorSpan(lVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = lVar.f18281m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (lVar.f18281m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ql.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4688l lVar = C4688l.this;
                    Throwable th = (Throwable) obj;
                    int i = C4688l.f18275n0;
                    C5964j.m2153e(lVar, "this$0");
                    ShanQueVideoListAdapter iVar = lVar.f18278j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        ShanQueVideoListAdapter iVar2 = lVar.f18278j0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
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
    public final void m4492g1() {
        String obj = ((EditText) m4494e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f18279k0 = 0;
        this.f18280l0 = obj;
        m4493f1();
        ((RecyclerView) m4494e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m4494e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m4491h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m4494e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f18276h0.clear();
    }
}
