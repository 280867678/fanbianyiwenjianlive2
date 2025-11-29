package tencent.p386ll;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1529g;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p533qd.AiQuSearchAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p616t3.RefreshCallback;
import tencent.p635tm.AbsContentDetailWorker;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* compiled from: SGSearchFragment.kt */
/* renamed from: tencent.ll.i */
/* loaded from: classes.dex */
public final class C3159i extends BaseNiDongDeFragment implements RefreshCallback<VideoHome> {

    /* renamed from: p0 */
    public static final /* synthetic */ int f13489p0 = 0;

    /* renamed from: j0 */
    public SGSearchedVideoAdapter f13492j0;

    /* renamed from: k0 */
    public int f13493k0;

    /* renamed from: m0 */
    public TextView f13495m0;

    /* renamed from: n0 */
    public AbsContentDetailWorker f13496n0;

    /* renamed from: h0 */
    public Map<Integer, View> f13490h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f13491i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);

    /* renamed from: l0 */
    public String f13494l0 = "";

    /* renamed from: o0 */
    public int f13497o0 = -1;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.wo_wo_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        int i = this.f13497o0 == EnumC4689a.YaoJing.type ? R.color.yj_toolbar : R.color.wowo_toolbar;
        m7137e1(R.id.search_container).setBackgroundResource(i);
        m7137e1(R.id.dummy_view).setBackgroundResource(i);
        ((TextView) m7137e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m7137e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m7137e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ll.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3159i iVar = C3159i.this;
                int i2 = C3159i.f13489p0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((EditText) m7137e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ll.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                C3159i iVar = C3159i.this;
                int i3 = C3159i.f13489p0;
                C5964j.m2153e(iVar, "this$0");
                if (i2 != 3) {
                    return false;
                }
                iVar.m7135g1();
                iVar.m7136f1();
                return true;
            }
        });
        ((EditText) m7137e1(R.id.search_input)).addTextChangedListener(new C3158h(this));
        ((RecyclerView) m7137e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(4.0f, 0.0f, 4.0f, 0.0f, (RecyclerView) m7137e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m7137e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f13491i0);
        SGSearchedVideoAdapter jVar = new SGSearchedVideoAdapter(this, R.layout.wowo_video_item);
        this.f13492j0 = jVar;
        jVar.m8741i().m9960i(true);
        SGSearchedVideoAdapter jVar2 = this.f13492j0;
        if (jVar2 != null) {
            LoadMoreModule i2 = jVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.ll.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3159i iVar = C3159i.this;
                    int i3 = C3159i.f13489p0;
                    C5964j.m2153e(iVar, "this$0");
                    iVar.f13493k0++;
                    AbsContentDetailWorker aVar = iVar.f13496n0;
                    C5964j.m2155c(aVar);
                    aVar.search(iVar.f13493k0, iVar.f13494l0);
                }
            };
            i2.m9960i(true);
            SGSearchedVideoAdapter jVar3 = this.f13492j0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.ll.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C3159i iVar = C3159i.this;
                        int i4 = C3159i.f13489p0;
                        C5964j.m2153e(iVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        Video bVar2 = obj instanceof Video ? (Video) obj : null;
                        if (bVar2 != null) {
                            VideoDetailsActivityV2.m11432D(iVar.m946M0(), bVar2, Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m7137e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m7137e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(4.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7137e1(R.id.lt_rv_search_result);
                SGSearchedVideoAdapter jVar4 = this.f13492j0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    SGSearchedVideoAdapter jVar5 = this.f13492j0;
                    if (jVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7137e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f13495m0 = (TextView) inflate;
                        jVar5.m8737p(inflate);
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            String str = strArr[i3];
                            i3++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        List l = C4211b.m5259l(arrayList);
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m7137e1(R.id.lt_rv_search_tui_jian)), false);
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setTextColor(textView.getResources().getColor(R.color.black));
                        ColorStateList.valueOf(XJUtil.m3453y(R.color.wowo_toolbar));
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.wowo_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.wowo_label_text_color));
                        labelsView.m12040h(C4211b.m5259l(l), C3157f.f13488a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ll.d
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i4) {
                                C3159i iVar = C3159i.this;
                                int i5 = C3159i.f13489p0;
                                C5964j.m2153e(iVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) iVar.m7137e1(R.id.search_input)).setText((String) obj);
                                iVar.m7136f1();
                            }
                        });
                        AiQuSearchAdapter jVar6 = this.f13491i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar6, inflate2, 0, 0, 6, null);
                        try {
                            String a = C1529g.m9083a();
                            C5964j.m2154d(a, "getSearchEngine()");
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2154d(aVar, "disposables");
                            this.f13496n0 = m7134h1(a, aVar, new SGSearchFragment(), this);
                        } catch (Exception unused) {
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            } else {
                C5964j.m2147k("searchResultAdapter");
                throw null;
            }
        } else {
            C5964j.m2147k("searchResultAdapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13490h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f13497o0 = bundle.getInt("key_activity_param_1");
        }
    }

    /* renamed from: e1 */
    public View m7137e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13490h0;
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
    public final void m7136f1() {
        String obj = ((EditText) m7137e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f13493k0 = 0;
        this.f13494l0 = obj;
        this.f13493k0 = 1;
        AbsContentDetailWorker aVar = this.f13496n0;
        C5964j.m2155c(aVar);
        aVar.search(this.f13493k0, this.f13494l0);
        ((RecyclerView) m7137e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7137e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: g1 */
    public final void m7135g1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7137e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    /* renamed from: h1 */
    public final AbsContentDetailWorker m7134h1(String str, CompositeDisposable aVar, RefreshCallback<VideoDetails> aVar2, RefreshCallback<VideoHome> aVar3) {
        Class<?> cls = Class.forName(EnumC4689a.m4488f(str).contendDetailWorkerName);
        C5964j.m2154d(cls, "forName(workerClassName)");
        Constructor<?> constructor = cls.getConstructor((Class[]) Arrays.copyOf(new Class[]{String.class, CompositeDisposable.class, RefreshCallback.class, RefreshCallback.class}, 4));
        C5964j.m2154d(constructor, "clazz.getConstructor(*paramsType)");
        Object newInstance = constructor.newInstance(Arrays.copyOf(new Object[]{str, aVar, aVar2, aVar3}, 4));
        Objects.requireNonNull(newInstance, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.videoplay.video_detail_worker.AbsContentDetailWorker");
        return (AbsContentDetailWorker) newInstance;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13490h0.clear();
    }

    @Override // tencent.p616t3.RefreshCallback
    /* renamed from: q */
    public void mo3414q(int i, VideoHome dVar) {
        VideoHome dVar2 = dVar;
        if (dVar2.f17662c.isEmpty()) {
            SGSearchedVideoAdapter jVar = this.f13492j0;
            if (jVar != null) {
                jVar.m8741i().m9963f();
                SGSearchedVideoAdapter jVar2 = this.f13492j0;
                if (jVar2 != null) {
                    LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                    AnimatorSetCompat.m2317s0("无更多更数据");
                    return;
                }
                C5964j.m2147k("searchResultAdapter");
                throw null;
            }
            C5964j.m2147k("searchResultAdapter");
            throw null;
        }
        SGSearchedVideoAdapter jVar3 = this.f13492j0;
        if (jVar3 != null) {
            jVar3.m8741i().m9963f();
            int i2 = this.f13493k0;
            List<Video> list = dVar2.f17662c;
            C5964j.m2154d(list, "response.list");
            if (list.isEmpty()) {
                SGSearchedVideoAdapter jVar4 = this.f13492j0;
                if (jVar4 != null) {
                    LoadMoreModule.m9962g(jVar4.m8741i(), false, 1, null);
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }
            if (i2 != 1) {
                SGSearchedVideoAdapter jVar5 = this.f13492j0;
                if (jVar5 != null) {
                    jVar5.m8747b(list);
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            } else if (!list.isEmpty()) {
                SGSearchedVideoAdapter jVar6 = this.f13492j0;
                if (jVar6 != null) {
                    jVar6.m8735r(list);
                } else {
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            } else {
                String M = outline.m3653M(outline.m3646T("没有找到与"), this.f13494l0, "相关内容");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                int h = C0969e.m9844h(M, this.f13494l0, 0, false, 6);
                outline.m3620j0(this.f13494l0, h, spannableStringBuilder, new ForegroundColorSpan(m939Q().getColor(R.color.xj_category_selected)), h, 33);
                TextView textView = this.f13495m0;
                if (textView != null) {
                    textView.setText(spannableStringBuilder);
                    if (this.f13495m0 == null) {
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

    @Override // tencent.p616t3.RefreshCallback
    /* renamed from: r */
    public void mo3413r(int i, String str) {
        SGSearchedVideoAdapter jVar = this.f13492j0;
        if (jVar != null) {
            jVar.m8741i().m9963f();
            SGSearchedVideoAdapter jVar2 = this.f13492j0;
            if (jVar2 != null) {
                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                AnimatorSetCompat.m2317s0("无更多更数据");
                return;
            }
            C5964j.m2147k("searchResultAdapter");
            throw null;
        }
        C5964j.m2147k("searchResultAdapter");
        throw null;
    }
}
