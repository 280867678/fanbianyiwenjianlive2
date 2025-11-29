package tencent.p595sd;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.qq.ssw.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFNavInfo;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTag;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTagResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.AppConst;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p564rd.AVFApi;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p801z2.RequestOptions;

/* compiled from: AVFCategoryListFragment.kt */
/* renamed from: tencent.sd.v */
/* loaded from: classes.dex */
public final class C5294v extends BaseNiDongDeFragment {

    /* renamed from: r0 */
    public static final /* synthetic */ int f20236r0 = 0;

    /* renamed from: i0 */
    public AVFVideoAdapter f20238i0;

    /* renamed from: j0 */
    public int f20239j0;

    /* renamed from: h0 */
    public Map<Integer, View> f20237h0 = new LinkedHashMap();

    /* renamed from: k0 */
    public final int f20240k0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: l0 */
    public final int f20241l0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: m0 */
    public String f20242m0 = "";

    /* renamed from: n0 */
    public String f20243n0 = "";

    /* renamed from: o0 */
    public String f20244o0 = "1";

    /* renamed from: p0 */
    public final List<AVFNavInfo> f20245p0 = new ArrayList();

    /* renamed from: q0 */
    public final List<AVFTag> f20246q0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_three_selection_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((CoordinatorLayout) m3520e1(R.id.root_container)).setBackgroundResource(R.color.avf_bg);
        ((AppBarLayout) m3520e1(R.id.app_bar)).setBackgroundResource(R.color.avf_bg);
        RequestOptions fVar = AppConst.f7501a;
        C5964j.m2154d(fVar, "AVF_IMAGE_LOAD_OPTIONS");
        AVFVideoAdapter wVar = new AVFVideoAdapter(this, R.layout.avf_video_item, fVar);
        this.f20238i0 = wVar;
        wVar.m8741i().m9960i(true);
        AVFVideoAdapter wVar2 = this.f20238i0;
        if (wVar2 != null) {
            LoadMoreModule i = wVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.sd.a
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5294v vVar = C5294v.this;
                    int i2 = C5294v.f20236r0;
                    C5964j.m2153e(vVar, "this$0");
                    vVar.m3515j1();
                }
            };
            i.m9960i(true);
            AVFVideoAdapter wVar3 = this.f20238i0;
            if (wVar3 != null) {
                wVar3.f8760i = new AbstractC2229c() { // from class: tencent.sd.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C5294v vVar = C5294v.this;
                        int i3 = C5294v.f20236r0;
                        C5964j.m2153e(vVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        AVFVideo aVFVideo = obj instanceof AVFVideo ? (AVFVideo) obj : null;
                        if (aVFVideo != null) {
                            VideoDetailsActivityV2.m11432D(vVar.m946M0(), new Video(aVFVideo.getId(), aVFVideo.getTitle(), aVFVideo.getVideoImg(), aVFVideo.getPlayUrl(), EnumC4689a.AVF.serviceName, aVFVideo.getKw()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m3520e1(R.id.rv_content)).setBackgroundResource(R.color.avf_bg);
                ((RecyclerView) m3520e1(R.id.rv_content)).setLayoutManager(new LinearLayoutManager(m946M0()));
                ((RecyclerView) m3520e1(R.id.rv_content)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(6), (int) OkHttpUtils.m3769z(4), (int) OkHttpUtils.m3769z(4)));
                RecyclerView recyclerView = (RecyclerView) m3520e1(R.id.rv_content);
                AVFVideoAdapter wVar4 = this.f20238i0;
                if (wVar4 != null) {
                    recyclerView.setAdapter(wVar4);
                    ((ClassicsHeader) m3520e1(R.id.refreshHeader)).m11345m(R.color.avf_bg);
                    ((ClassicsHeader) m3520e1(R.id.refreshHeader)).m11347k(R.color.white);
                    ((SmartRefreshLayout) m3520e1(R.id.swipe_refresh_layout)).setBackgroundResource(R.color.avf_bg);
                    ((SmartRefreshLayout) m3520e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.sd.b
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar2) {
                            C5294v vVar = C5294v.this;
                            int i2 = C5294v.f20236r0;
                            C5964j.m2153e(vVar, "this$0");
                            C5964j.m2153e(fVar2, "it");
                            vVar.m3518g1();
                        }
                    };
                    ((SmartRefreshLayout) m3520e1(R.id.swipe_refresh_layout)).m11331l();
                    Objects.requireNonNull(AVFApi.f19867a);
                    AVFApi aVar = AVFApi.C5149a.f19869b;
                    if (aVar != null) {
                        this.f9200e0.mo1729c(aVar.m3767d().m3712c(C5284k.f20231a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sd.e
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                final C5294v vVar = C5294v.this;
                                List list = (List) obj;
                                int i2 = C5294v.f20236r0;
                                C5964j.m2153e(vVar, "this$0");
                                vVar.f20245p0.clear();
                                List<AVFNavInfo> list2 = vVar.f20245p0;
                                C5964j.m2154d(list, "it");
                                list2.addAll(list);
                                if (vVar.f20245p0.isEmpty()) {
                                    vVar.m3516i1();
                                    return;
                                }
                                Objects.requireNonNull(AVFApi.f19867a);
                                AVFApi aVar2 = AVFApi.C5149a.f19869b;
                                if (aVar2 != null) {
                                    vVar.f9200e0.mo1729c(aVar2.m3764g(vVar.f20245p0.get(0).getClassifyId()).m3712c(C5283j.f20230a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sd.i
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj2) {
                                            C5294v vVar2 = C5294v.this;
                                            int i3 = C5294v.f20236r0;
                                            C5964j.m2153e(vVar2, "this$0");
                                            vVar2.f20246q0.clear();
                                            vVar2.f20246q0.addAll(((AVFTagResponse) obj2).getData());
                                            vVar2.f20243n0 = String.valueOf(vVar2.f20245p0.get(0).getClassifyId());
                                            RadioGroup radioGroup = (RadioGroup) vVar2.m3520e1(R.id.first_categories);
                                            C5964j.m2154d(radioGroup, "first_categories");
                                            ((RadioGroup) vVar2.m3520e1(R.id.first_categories)).check(vVar2.m3519f1(radioGroup, vVar2.f20245p0.get(0).getClassifyTitle(), String.valueOf(vVar2.f20245p0.get(0).getClassifyId()), new C5288p(vVar2)));
                                            List<AVFNavInfo> list3 = vVar2.f20245p0;
                                            for (AVFNavInfo aVFNavInfo : list3.subList(1, list3.size())) {
                                                RadioGroup radioGroup2 = (RadioGroup) vVar2.m3520e1(R.id.first_categories);
                                                C5964j.m2154d(radioGroup2, "first_categories");
                                                vVar2.m3519f1(radioGroup2, aVFNavInfo.getClassifyTitle(), String.valueOf(aVFNavInfo.getClassifyId()), new C5289q(vVar2));
                                            }
                                            vVar2.f20242m0 = "";
                                            RadioGroup radioGroup3 = (RadioGroup) vVar2.m3520e1(R.id.second_categories);
                                            C5964j.m2154d(radioGroup3, "second_categories");
                                            ((RadioGroup) vVar2.m3520e1(R.id.second_categories)).check(vVar2.m3519f1(radioGroup3, "全部", "", new C5290r(vVar2)));
                                            for (AVFTag aVFTag : vVar2.f20246q0) {
                                                RadioGroup radioGroup4 = (RadioGroup) vVar2.m3520e1(R.id.second_categories);
                                                C5964j.m2154d(radioGroup4, "second_categories");
                                                vVar2.m3519f1(radioGroup4, aVFTag.getTagsTitle(), String.valueOf(aVFTag.getTagsId()), new C5291s(vVar2));
                                            }
                                            vVar2.f20244o0 = "1";
                                            RadioGroup radioGroup5 = (RadioGroup) vVar2.m3520e1(R.id.third_categories);
                                            C5964j.m2154d(radioGroup5, "third_categories");
                                            ((RadioGroup) vVar2.m3520e1(R.id.third_categories)).check(vVar2.m3519f1(radioGroup5, "最新", "1", new C5292t(vVar2)));
                                            RadioGroup radioGroup6 = (RadioGroup) vVar2.m3520e1(R.id.third_categories);
                                            C5964j.m2154d(radioGroup6, "third_categories");
                                            vVar2.m3519f1(radioGroup6, "最热", "2", new C5293u(vVar2));
                                            RadioGroup radioGroup7 = (RadioGroup) vVar2.m3520e1(R.id.third_categories);
                                            C5964j.m2154d(radioGroup7, "third_categories");
                                            vVar2.m3519f1(radioGroup7, "好评", "3", new AVFCategoryListFragment(vVar2));
                                            vVar2.m3518g1();
                                        }
                                    }, new AbstractC5960c() { // from class: tencent.sd.h
                                        @Override // tencent.p702vr.AbstractC5960c
                                        public final void accept(Object obj2) {
                                            C5294v vVar2 = C5294v.this;
                                            Throwable th = (Throwable) obj2;
                                            int i3 = C5294v.f20236r0;
                                            C5964j.m2153e(vVar2, "this$0");
                                            vVar2.m3516i1();
                                        }
                                    }));
                                }
                            }
                        }, new AbstractC5960c() { // from class: tencent.sd.g
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                C5294v vVar = C5294v.this;
                                Throwable th = (Throwable) obj;
                                int i2 = C5294v.f20236r0;
                                C5964j.m2153e(vVar, "this$0");
                                vVar.m3516i1();
                            }
                        }));
                        return;
                    }
                    return;
                }
                C5964j.m2147k("categoryAdapter");
                throw null;
            }
            C5964j.m2147k("categoryAdapter");
            throw null;
        }
        C5964j.m2147k("categoryAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20237h0.clear();
    }

    /* renamed from: e1 */
    public View m3520e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20237h0;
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
    public final int m3519f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.avf_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.avf_bottom_tab_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f20240k0;
        int i2 = this.f20241l0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.sd.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C5294v.f20236r0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m3518g1() {
        this.f20239j0 = 0;
        m3515j1();
    }

    /* renamed from: h1 */
    public final void m3517h1() {
        ((SmartRefreshLayout) m3520e1(R.id.swipe_refresh_layout)).m11329q();
    }

    /* renamed from: i1 */
    public final void m3516i1() {
        m3517h1();
        AnimatorSetCompat.m2317s0("分类获取失败,请稍后重试");
    }

    /* renamed from: j1 */
    public final void m3515j1() {
        int i;
        if (this.f20245p0.isEmpty()) {
            m3516i1();
            return;
        }
        Objects.requireNonNull(AVFApi.f19867a);
        AVFApi aVar = AVFApi.C5149a.f19869b;
        if (aVar != null) {
            final int i2 = this.f20239j0 + 1;
            int parseInt = Integer.parseInt(this.f20243n0);
            if (i2 == 1) {
                i = 0;
            } else {
                AVFVideoAdapter wVar = this.f20238i0;
                if (wVar != null) {
                    i = ((AVFVideo) C4211b.m5267d(wVar.f8752a)).getVideoId();
                } else {
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }
            this.f9200e0.mo1729c(aVar.m3761j(new AVFFetchCategoryVideoRequest(parseInt, i, 0, Integer.parseInt(this.f20244o0), this.f20242m0.length() == 0 ? new ArrayList() : C4211b.m5270a(Integer.valueOf(Integer.parseInt(this.f20242m0))), 4, null)).m3712c(C5287n.f20235a).m3712c(C5279f.f20226a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sd.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5294v vVar = C5294v.this;
                    int i3 = i2;
                    List list = (List) obj;
                    int i4 = C5294v.f20236r0;
                    C5964j.m2153e(vVar, "this$0");
                    vVar.m3517h1();
                    AVFVideoAdapter wVar2 = vVar.f20238i0;
                    if (wVar2 != null) {
                        wVar2.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            AVFVideoAdapter wVar3 = vVar.f20238i0;
                            if (wVar3 != null) {
                                LoadMoreModule.m9962g(wVar3.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            if (i3 == 1) {
                                AVFVideoAdapter wVar4 = vVar.f20238i0;
                                if (wVar4 != null) {
                                    wVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            } else {
                                AVFVideoAdapter wVar5 = vVar.f20238i0;
                                if (wVar5 != null) {
                                    wVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            }
                            vVar.f20239j0 = i3;
                        }
                    } else {
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.sd.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5294v vVar = C5294v.this;
                    Throwable th = (Throwable) obj;
                    int i3 = C5294v.f20236r0;
                    C5964j.m2153e(vVar, "this$0");
                    vVar.m3517h1();
                    AVFVideoAdapter wVar2 = vVar.f20238i0;
                    if (wVar2 != null) {
                        wVar2.m8741i().m9963f();
                        AVFVideoAdapter wVar3 = vVar.f20238i0;
                        if (wVar3 != null) {
                            LoadMoreModule.m9962g(wVar3.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20237h0.clear();
    }
}
