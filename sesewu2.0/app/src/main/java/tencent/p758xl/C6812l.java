package tencent.p758xl;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTLableCategory;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1532h0;
import tencent.p141dq.GridSpacingItemDecoration;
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
import tencent.p583s1.outline;
import tencent.p603sl.SMTApi;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: SMTSelectionVideoFragment.kt */
/* renamed from: tencent.xl.l */
/* loaded from: classes.dex */
public final class C6812l extends BaseNiDongDeFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f25521q0 = 0;

    /* renamed from: i0 */
    public SMTSelectionListAdapter f25523i0;

    /* renamed from: j0 */
    public int f25524j0;

    /* renamed from: k0 */
    public boolean f25525k0;

    /* renamed from: h0 */
    public Map<Integer, View> f25522h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f25526l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f25527m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f25528n0 = "";

    /* renamed from: o0 */
    public String f25529o0 = "";

    /* renamed from: p0 */
    public String f25530p0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_smt_selection_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        SMTSelectionListAdapter hVar = new SMTSelectionListAdapter(this, R.layout.smt_index_video_item);
        this.f25523i0 = hVar;
        hVar.m8741i().m9960i(true);
        SMTSelectionListAdapter hVar2 = this.f25523i0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.xl.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C6812l lVar = C6812l.this;
                    int i2 = C6812l.f25521q0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m1224g1();
                }
            };
            i.m9960i(true);
            SMTSelectionListAdapter hVar3 = this.f25523i0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.xl.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C6812l lVar = C6812l.this;
                        int i3 = C6812l.f25521q0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        SMTVideo sMTVideo = obj instanceof SMTVideo ? (SMTVideo) obj : null;
                        if (sMTVideo != null) {
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", EnumC4689a.SMT.serviceName, String.valueOf(sMTVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m1226e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
                ((RecyclerView) m1226e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, 0, 0, 12));
                RecyclerView recyclerView = (RecyclerView) m1226e1(R.id.rv_content);
                SMTSelectionListAdapter hVar4 = this.f25523i0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    ((SmartRefreshLayout) m1226e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.xl.d
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C6812l lVar = C6812l.this;
                            int i2 = C6812l.f25521q0;
                            C5964j.m2153e(lVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            lVar.m1223h1();
                        }
                    };
                    ((SmartRefreshLayout) m1226e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    m1223h1();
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
        this.f25522h0.clear();
    }

    /* renamed from: e1 */
    public View m1226e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25522h0;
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
    public final int m1225f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.smt_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColorStateList(R.color.smt_category_text_color_selector));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f25526l0;
        int i2 = this.f25527m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.xl.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C6812l.f25521q0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m1224g1() {
        Objects.requireNonNull(SMTApi.f20345a);
        SMTApi hVar = SMTApi.C5340a.f20347b;
        if (hVar != null) {
            final int i = this.f25524j0 + 1;
            String str = this.f25529o0;
            String str2 = this.f25528n0;
            String str3 = this.f25530p0;
            C5964j.m2153e(str, "category");
            C5964j.m2153e(str2, "order");
            C5964j.m2153e(str3, "tags");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle_id", C1532h0.f7590g);
            jSONObject.put("new_player", C1532h0.f7589f);
            jSONObject.put("oauth_type", "android");
            jSONObject.put("oauth_id", C1532h0.f7587d);
            jSONObject.put("version", C1532h0.f7586c);
            jSONObject.put("token", C1532h0.f7588e);
            jSONObject.put("app_flag", "av");
            jSONObject.put("page", String.valueOf(i));
            boolean z = false;
            if (str.length() > 0) {
                jSONObject.put("category", str);
            }
            if (str2.length() > 0) {
                jSONObject.put("order", str2);
            }
            if (str3.length() > 0) {
                z = true;
            }
            if (z) {
                jSONObject.put("tags", str3);
            }
            String encode = EncryptUtil.encode(jSONObject.toString());
            C5964j.m2154d(encode, "data");
            KSRequest kSRequest = new KSRequest(encode, System.currentTimeMillis(), true);
            this.f9200e0.mo1729c(hVar.m3491k(kSRequest.getTimestamp(), kSRequest.getData(), kSRequest.getSign(), "v1").m3712c(C6803a.f25511a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xl.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C6812l lVar = C6812l.this;
                    int i2 = i;
                    SMTFilterAVResponse sMTFilterAVResponse = (SMTFilterAVResponse) obj;
                    int i3 = C6812l.f25521q0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.m1226e1(R.id.swipe_refresh_layout)).m11329q();
                    SMTSelectionListAdapter hVar2 = lVar.f25523i0;
                    if (hVar2 != null) {
                        hVar2.m8741i().m9963f();
                        C5964j.m2154d(sMTFilterAVResponse, "it");
                        if (!lVar.f25525k0) {
                            int i4 = 0;
                            for (Object obj2 : sMTFilterAVResponse.getCategory().get(0).getItems()) {
                                i4++;
                                if (i4 >= 0) {
                                    SMTLableCategory sMTLabel = (SMTLableCategory) obj2;
                                    RadioGroup radioGroup = (RadioGroup) lVar.m1226e1(R.id.rg_leixing);
                                    C5964j.m2154d(radioGroup, "rg_leixing");
                                    int f1 = lVar.m1225f1(radioGroup, sMTLabel.getLabel(), sMTLabel.getValue(), new SMTSelectionVideoFragment(lVar));
                                    if (i4 == 0) {
                                        ((RadioGroup) lVar.m1226e1(R.id.rg_leixing)).check(f1);
                                    }
                                } else {
                                    C4211b.m5260k();
                                    throw null;
                                }
                            }
                            List<SMTLableCategory> items = sMTFilterAVResponse.getCategory().get(1).getItems();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : items) {
                                if (!C0969e.m9850b(((SMTLableCategory) obj3).getLabel(), "91", false, 2)) {
                                    arrayList.add(obj3);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            int i5 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                i5++;
                                if (i5 >= 0) {
                                    SMTLableCategory sMTLabel2 = (SMTLableCategory) next;
                                    RadioGroup radioGroup2 = (RadioGroup) lVar.m1226e1(R.id.rg_diqu);
                                    C5964j.m2154d(radioGroup2, "rg_diqu");
                                    int f12 = lVar.m1225f1(radioGroup2, sMTLabel2.getLabel(), sMTLabel2.getValue(), new C6810j(lVar));
                                    if (i5 == 0) {
                                        ((RadioGroup) lVar.m1226e1(R.id.rg_diqu)).check(f12);
                                    }
                                } else {
                                    C4211b.m5260k();
                                    throw null;
                                }
                            }
                            int i6 = 0;
                            for (Object obj4 : sMTFilterAVResponse.getCategory().get(2).getItems()) {
                                i6++;
                                if (i6 >= 0) {
                                    SMTLableCategory sMTLabel3 = (SMTLableCategory) obj4;
                                    RadioGroup radioGroup3 = (RadioGroup) lVar.m1226e1(R.id.rg_nianfen);
                                    C5964j.m2154d(radioGroup3, "rg_nianfen");
                                    int f13 = lVar.m1225f1(radioGroup3, sMTLabel3.getLabel(), sMTLabel3.getValue(), new C6811k(lVar));
                                    if (i6 == 0) {
                                        ((RadioGroup) lVar.m1226e1(R.id.rg_nianfen)).check(f13);
                                    }
                                } else {
                                    C4211b.m5260k();
                                    throw null;
                                }
                            }
                            lVar.f25525k0 = true;
                        }
                        List<SMTVideo> list = sMTFilterAVResponse.getList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : list) {
                            if (((SMTVideo) obj5).getCanPlay()) {
                                arrayList2.add(obj5);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            SMTSelectionListAdapter hVar3 = lVar.f25523i0;
                            if (hVar3 != null) {
                                LoadMoreModule.m9962g(hVar3.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                SMTSelectionListAdapter hVar4 = lVar.f25523i0;
                                if (hVar4 != null) {
                                    hVar4.m8735r(arrayList2);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            } else {
                                SMTSelectionListAdapter hVar5 = lVar.f25523i0;
                                if (hVar5 != null) {
                                    hVar5.m8747b(arrayList2);
                                } else {
                                    C5964j.m2147k("categoryAdapter");
                                    throw null;
                                }
                            }
                            lVar.f25524j0 = i2;
                        }
                    } else {
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.xl.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C6812l lVar = C6812l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C6812l.f25521q0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.m1226e1(R.id.swipe_refresh_layout)).m11329q();
                    SMTSelectionListAdapter hVar2 = lVar.f25523i0;
                    if (hVar2 != null) {
                        hVar2.m8741i().m9963f();
                        SMTSelectionListAdapter hVar3 = lVar.f25523i0;
                        if (hVar3 != null) {
                            LoadMoreModule.m9962g(hVar3.m8741i(), false, 1, null);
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

    /* renamed from: h1 */
    public final void m1223h1() {
        this.f25524j0 = 0;
        m1224g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25522h0.clear();
    }
}
