package tencent.p353kj;

import android.os.IBinder;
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
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2Video;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1555t;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p291ij.MTApi;
import tencent.p362ks.Schedulers;
import tencent.p384lj.MTVideosAdapter;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: MTSearchFragment.kt */
/* renamed from: tencent.kj.m */
/* loaded from: classes.dex */
public final class C2939m extends BaseNiDongDeFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f12866p0 = 0;

    /* renamed from: i0 */
    public MTSearchAdapter f12868i0;

    /* renamed from: j0 */
    public MTVideosAdapter f12869j0;

    /* renamed from: k0 */
    public int f12870k0;

    /* renamed from: m0 */
    public TextView f12872m0;

    /* renamed from: n0 */
    public TextView f12873n0;

    /* renamed from: o0 */
    public EditText f12874o0;

    /* renamed from: h0 */
    public Map<Integer, View> f12867h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f12871l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.lt_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        View e1 = m7350e1(R.id.lt_search_container);
        View findViewById = e1.findViewById(R.id.cancel_btn);
        C5964j.m2154d(findViewById, "searchContainer.findViewById(R.id.cancel_btn)");
        this.f12873n0 = (TextView) findViewById;
        View findViewById2 = e1.findViewById(R.id.search_input);
        C5964j.m2154d(findViewById2, "searchContainer.findViewById(R.id.search_input)");
        this.f12874o0 = (EditText) findViewById2;
        TextView textView = this.f12873n0;
        if (textView != null) {
            textView.setVisibility(0);
            TextView textView2 = this.f12873n0;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.kj.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C2939m mVar = C2939m.this;
                        int i = C2939m.f12866p0;
                        C5964j.m2153e(mVar, "this$0");
                        mVar.m950K0().finish();
                    }
                });
                EditText editText = this.f12874o0;
                if (editText != null) {
                    editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.kj.d
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                            C2939m mVar = C2939m.this;
                            int i2 = C2939m.f12866p0;
                            C5964j.m2153e(mVar, "this$0");
                            if (i != 3) {
                                return false;
                            }
                            mVar.m7347h1();
                            mVar.m7348g1();
                            return true;
                        }
                    });
                    EditText editText2 = this.f12874o0;
                    if (editText2 != null) {
                        editText2.addTextChangedListener(new MTSearchFragment(this));
                        this.f12868i0 = new MTSearchAdapter(this, R.layout.xj_index_item_header, R.layout.lt_av_video_item);
                        ((RecyclerView) m7350e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m7350e1(R.id.lt_rv_search_tui_jian));
                        RecyclerView recyclerView = (RecyclerView) m7350e1(R.id.lt_rv_search_tui_jian);
                        MTSearchAdapter kVar = this.f12868i0;
                        if (kVar != null) {
                            recyclerView.setAdapter(kVar);
                            MTSearchAdapter kVar2 = this.f12868i0;
                            if (kVar2 != null) {
                                kVar2.f8760i = new AbstractC2229c() { // from class: tencent.kj.g
                                    @Override // tencent.p244h3.AbstractC2229c
                                    /* renamed from: a */
                                    public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                                        C2939m mVar = C2939m.this;
                                        int i2 = C2939m.f12866p0;
                                        C5964j.m2153e(mVar, "this$0");
                                        C5964j.m2153e(bVar, "adapter");
                                        C5964j.m2153e(view, "view");
                                        Object obj = bVar.f8752a.get(i);
                                        CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                                        if (aVar != null && !aVar.f9905a) {
                                            Object obj2 = aVar.f9906b;
                                            MTVideo mTVideo = obj2 instanceof MTVideo ? (MTVideo) obj2 : null;
                                            if (mTVideo != null) {
                                                VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(String.valueOf(mTVideo.getVid()), mTVideo.getTitle(), mTVideo.getPic(), "", EnumC4689a.MT_AV.serviceName, ""), Boolean.FALSE, null);
                                            }
                                        }
                                    }
                                };
                                MTVideosAdapter kVar3 = new MTVideosAdapter(this, R.layout.lt_av_video_item);
                                this.f12869j0 = kVar3;
                                kVar3.m8741i().m9960i(true);
                                MTVideosAdapter kVar4 = this.f12869j0;
                                if (kVar4 != null) {
                                    LoadMoreModule i = kVar4.m8741i();
                                    i.f5110a = new OnLoadMoreListener() { // from class: tencent.kj.c
                                        @Override // tencent.p244h3.OnLoadMoreListener
                                        /* renamed from: a */
                                        public final void mo82a() {
                                            C2939m mVar = C2939m.this;
                                            int i2 = C2939m.f12866p0;
                                            C5964j.m2153e(mVar, "this$0");
                                            mVar.m7349f1();
                                        }
                                    };
                                    i.m9960i(true);
                                    MTVideosAdapter kVar5 = this.f12869j0;
                                    if (kVar5 != null) {
                                        kVar5.f8760i = new AbstractC2229c() { // from class: tencent.kj.f
                                            @Override // tencent.p244h3.AbstractC2229c
                                            /* renamed from: a */
                                            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                                                C2939m mVar = C2939m.this;
                                                int i3 = C2939m.f12866p0;
                                                C5964j.m2153e(mVar, "this$0");
                                                C5964j.m2153e(bVar, "adapter");
                                                C5964j.m2153e(view, "view");
                                                Object obj = bVar.f8752a.get(i2);
                                                MTV2Video mTV2Video = obj instanceof MTV2Video ? (MTV2Video) obj : null;
                                                if (mTV2Video != null) {
                                                    VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(String.valueOf(mTV2Video.getVoid_id()), mTV2Video.getVod_name(), mTV2Video.getVod_pic(), mTV2Video.getVod_play_url(), EnumC4689a.MT_AV.serviceName, mTV2Video.getKw()), Boolean.FALSE, null);
                                                }
                                            }
                                        };
                                        ((RecyclerView) m7350e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                                        ((RecyclerView) m7350e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), true, (int) OkHttpUtils.m3769z(8), 0, 8));
                                        RecyclerView recyclerView2 = (RecyclerView) m7350e1(R.id.lt_rv_search_result);
                                        MTVideosAdapter kVar6 = this.f12869j0;
                                        if (kVar6 != null) {
                                            recyclerView2.setAdapter(kVar6);
                                            MTVideosAdapter kVar7 = this.f12869j0;
                                            if (kVar7 != null) {
                                                View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7350e1(R.id.lt_rv_search_result)), false);
                                                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                                                this.f12872m0 = (TextView) inflate;
                                                kVar7.m8737p(inflate);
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
                                                View inflate2 = m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) m7350e1(R.id.lt_rv_search_tui_jian)), false);
                                                View findViewById3 = inflate2.findViewById(R.id.labelsView);
                                                C5964j.m2154d(findViewById3, "view.findViewById(R.id.labelsView)");
                                                LabelsView labelsView = (LabelsView) findViewById3;
                                                labelsView.m12040h(C4211b.m5259l(l), C2937i.f12863a);
                                                labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.kj.e
                                                    @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                                    /* renamed from: a */
                                                    public final void mo514a(TextView textView3, Object obj, int i3) {
                                                        C2939m mVar = C2939m.this;
                                                        int i4 = C2939m.f12866p0;
                                                        C5964j.m2153e(mVar, "this$0");
                                                        EditText editText3 = mVar.f12874o0;
                                                        if (editText3 != null) {
                                                            Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                                            editText3.setText((String) obj);
                                                            mVar.m7348g1();
                                                            return;
                                                        }
                                                        C5964j.m2147k("search_input");
                                                        throw null;
                                                    }
                                                });
                                                MTSearchAdapter kVar8 = this.f12868i0;
                                                if (kVar8 != null) {
                                                    C5964j.m2154d(inflate2, "view");
                                                    BaseQuickAdapter.m8736q(kVar8, inflate2, 0, 0, 6, null);
                                                    return;
                                                }
                                                C5964j.m2147k("searchTuiJianAdapter");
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
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                            C5964j.m2147k("searchTuiJianAdapter");
                            throw null;
                        }
                        C5964j.m2147k("searchTuiJianAdapter");
                        throw null;
                    }
                    C5964j.m2147k("search_input");
                    throw null;
                }
                C5964j.m2147k("search_input");
                throw null;
            }
            C5964j.m2147k("cancel_btn");
            throw null;
        }
        C5964j.m2147k("cancel_btn");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f12867h0.clear();
    }

    /* renamed from: e1 */
    public View m7350e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12867h0;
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
    public final void m7349f1() {
        Objects.requireNonNull(MTApi.f10918a);
        MTApi eVar = MTApi.C2458a.f10920b;
        if (eVar != null) {
            this.f12870k0++;
            this.f9200e0.mo1729c(eVar.m8108a(C1555t.f7718a + "/api.php//provide/vod/search/?ac=detail&wd=" + this.f12871l0 + "&pg=" + this.f12870k0).m3712c(C2938j.f12864a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.kj.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2939m mVar = C2939m.this;
                    List list = (List) obj;
                    int i = C2939m.f12866p0;
                    C5964j.m2153e(mVar, "this$0");
                    MTVideosAdapter kVar = mVar.f12869j0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        int i2 = mVar.f12870k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MTVideosAdapter kVar2 = mVar.f12869j0;
                            if (kVar2 != null) {
                                LoadMoreModule.m9962g(kVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            MTVideosAdapter kVar3 = mVar.f12869j0;
                            if (kVar3 != null) {
                                kVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            MTVideosAdapter kVar4 = mVar.f12869j0;
                            if (kVar4 != null) {
                                kVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), mVar.f12871l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, mVar.f12871l0, 0, false, 6);
                            outline.m3620j0(mVar.f12871l0, h, spannableStringBuilder, new ForegroundColorSpan(mVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = mVar.f12872m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (mVar.f12872m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.kj.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2939m mVar = C2939m.this;
                    Throwable th = (Throwable) obj;
                    int i = C2939m.f12866p0;
                    C5964j.m2153e(mVar, "this$0");
                    MTVideosAdapter kVar = mVar.f12869j0;
                    if (kVar != null) {
                        kVar.m8741i().m9963f();
                        MTVideosAdapter kVar2 = mVar.f12869j0;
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
    public final void m7348g1() {
        EditText editText = this.f12874o0;
        if (editText != null) {
            String obj = editText.getText().toString();
            if (obj.length() < 2) {
                AnimatorSetCompat.m2317s0("单汉字不能搜索");
                return;
            }
            this.f12870k0 = 0;
            this.f12871l0 = obj;
            m7349f1();
            ((RecyclerView) m7350e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
            ((RecyclerView) m7350e1(R.id.lt_rv_search_result)).setVisibility(0);
            return;
        }
        C5964j.m2147k("search_input");
        throw null;
    }

    /* renamed from: h1 */
    public final void m7347h1() {
        EditText editText = this.f12874o0;
        IBinder iBinder = null;
        if (editText != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n(editText, "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            View currentFocus = m950K0().getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 2);
            return;
        }
        C5964j.m2147k("search_input");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12867h0.clear();
    }
}
