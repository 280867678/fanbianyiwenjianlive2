package tencent.p317je;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p258hh.LSJApi;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.je.s */
/* loaded from: classes.dex */
public final class CLVideoFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f11864p0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f11865k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public CLVideosListAdapter f11866l0;

    /* renamed from: m0 */
    public int f11867m0;

    /* renamed from: n0 */
    public String f11868n0;

    /* renamed from: o0 */
    public String f11869o0;

    /* renamed from: p1 */
    public static final CLVideoFragment m7709p1(String str, String str2) {
        C5964j.m2153e(str, "navInfo");
        C5964j.m2153e(str2, "extraParam");
        CLVideoFragment sVar = new CLVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putString("key_activity_param_2", str2);
        sVar.m936R0(bundle);
        return sVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f11865k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_ACTIVITY_PARAM_1)!!");
        this.f11868n0 = string;
        this.f11869o0 = m948L0().getString("key_activity_param_2");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11865k0;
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.lsg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        String str = this.f11868n0;
        if (str != null) {
            if (!C5964j.m2157a(str, "%E6%8E%A8%E8%8D%90")) {
                String str2 = this.f11868n0;
                if (str2 == null) {
                    C5964j.m2147k("navInfo");
                    throw null;
                } else if (!C5964j.m2157a(str2, "%E7%83%AD%E9%97%A8")) {
                    return new LinearLayoutManager(m946M0());
                }
            }
            return new GridLayoutManager(m946M0(), 2);
        }
        C5964j.m2147k("navInfo");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f11867m0 = 0;
        m7710o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        CLVideosListAdapter vVar = this.f11866l0;
        if (vVar != null) {
            return vVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        String str = this.f11868n0;
        if (str != null) {
            if (!C5964j.m2157a(str, "%E6%8E%A8%E8%8D%90")) {
                String str2 = this.f11868n0;
                if (str2 == null) {
                    C5964j.m2147k("navInfo");
                    throw null;
                } else if (!C5964j.m2157a(str2, "%E7%83%AD%E9%97%A8")) {
                    return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(12), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8));
                }
            }
            return new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(4), true, 0, 0, 12);
        }
        C5964j.m2147k("navInfo");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11865k0.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo52l1() {
        /*
            r5 = this;
            tencent.je.v r0 = new tencent.je.v
            java.lang.String r1 = r5.f11868n0
            java.lang.String r2 = "navInfo"
            r3 = 0
            if (r1 == 0) goto L64
            java.lang.String r4 = "%E6%8E%A8%E8%8D%90"
            boolean r1 = tencent.p703vs.C5964j.m2157a(r1, r4)
            if (r1 != 0) goto L26
            java.lang.String r1 = r5.f11868n0
            if (r1 == 0) goto L22
            java.lang.String r2 = "%E7%83%AD%E9%97%A8"
            boolean r1 = tencent.p703vs.C5964j.m2157a(r1, r2)
            if (r1 == 0) goto L1e
            goto L26
        L1e:
            r1 = 2131558452(0x7f0d0034, float:1.874222E38)
            goto L29
        L22:
            tencent.p703vs.C5964j.m2147k(r2)
            throw r3
        L26:
            r1 = 2131558580(0x7f0d00b4, float:1.874248E38)
        L29:
            r0.<init>(r5, r1)
            r5.f11866l0 = r0
            java.lang.String r1 = "adapter"
            if (r0 == 0) goto L60
            tencent.a.a r0 = r0.m8741i()
            r2 = 1
            r0.m9960i(r2)
            tencent.je.v r0 = r5.f11866l0
            if (r0 == 0) goto L5c
            tencent.a.a r0 = r0.m8741i()
            tencent.je.d r4 = new tencent.je.d
            r4.<init>()
            r0.f5110a = r4
            r0.m9960i(r2)
            tencent.je.v r0 = r5.f11866l0
            if (r0 == 0) goto L58
            tencent.je.e r1 = new tencent.je.e
            r1.<init>()
            r0.f8760i = r1
            return
        L58:
            tencent.p703vs.C5964j.m2147k(r1)
            throw r3
        L5c:
            tencent.p703vs.C5964j.m2147k(r1)
            throw r3
        L60:
            tencent.p703vs.C5964j.m2147k(r1)
            throw r3
        L64:
            tencent.p703vs.C5964j.m2147k(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p317je.CLVideoFragment.mo52l1():void");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m7710o1() {
        int i;
        Single kVar;
        LSJApi.C2298a aVar = LSJApi.f10317a;
        Objects.requireNonNull(aVar);
        if (LSJApi.C2298a.f10319b != null) {
            int i2 = 1;
            final int i3 = this.f11867m0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (i3 == 1) {
                i = 0;
            } else {
                CLVideosListAdapter vVar = this.f11866l0;
                if (vVar != null) {
                    i = ((LSJVideo) C4211b.m5267d(vVar.f8752a)).getVideoId();
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }
            String str = this.f11868n0;
            if (str != null) {
                if (!C5964j.m2157a(str, "%E6%8E%A8%E8%8D%90")) {
                    String str2 = this.f11868n0;
                    if (str2 == null) {
                        C5964j.m2147k("navInfo");
                        throw null;
                    } else if (!C5964j.m2157a(str2, "%E7%83%AD%E9%97%A8")) {
                        String str3 = this.f11868n0;
                        if (str3 != null) {
                            if (C5964j.m2157a(str3, "%E6%94%BE%E6%98%A0%E5%8E%85")) {
                                Objects.requireNonNull(aVar);
                                LSJApi eVar = LSJApi.C2298a.f10319b;
                                C5964j.m2155c(eVar);
                                String str4 = this.f11869o0;
                                C5964j.m2155c(str4);
                                kVar = eVar.m8257g(str4, i, 30).m3712c(C2697g.f11851a);
                                C5964j.m2154d(kVar, "{\n            LSJApi.api…             }\n\n        }");
                            } else {
                                Objects.requireNonNull(aVar);
                                LSJApi eVar2 = LSJApi.C2298a.f10319b;
                                C5964j.m2155c(eVar2);
                                String str5 = this.f11869o0;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                kVar = eVar2.m8254j(30, i3, str5).m3712c(C2691a.f11844a);
                                C5964j.m2154d(kVar, "{\n            LSJApi.api…              }\n        }");
                            }
                            aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.je.f
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    CLVideoFragment sVar = CLVideoFragment.this;
                                    int i4 = i3;
                                    List list = (List) obj;
                                    int i5 = CLVideoFragment.f11864p0;
                                    C5964j.m2153e(sVar, "this$0");
                                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    CLVideosListAdapter vVar2 = sVar.f11866l0;
                                    if (vVar2 != null) {
                                        vVar2.m8741i().m9963f();
                                        C5964j.m2154d(list, "it");
                                        if (list.isEmpty()) {
                                            CLVideosListAdapter vVar3 = sVar.f11866l0;
                                            if (vVar3 != null) {
                                                LoadMoreModule.m9962g(vVar3.m8741i(), false, 1, null);
                                            } else {
                                                C5964j.m2147k("adapter");
                                                throw null;
                                            }
                                        } else {
                                            if (i4 == 1) {
                                                CLVideosListAdapter vVar4 = sVar.f11866l0;
                                                if (vVar4 != null) {
                                                    vVar4.m8735r(list);
                                                } else {
                                                    C5964j.m2147k("adapter");
                                                    throw null;
                                                }
                                            } else {
                                                CLVideosListAdapter vVar5 = sVar.f11866l0;
                                                if (vVar5 != null) {
                                                    vVar5.m8747b(list);
                                                } else {
                                                    C5964j.m2147k("adapter");
                                                    throw null;
                                                }
                                            }
                                            sVar.f11867m0 = i4;
                                        }
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                }
                            }, new AbstractC5960c() { // from class: tencent.je.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    CLVideoFragment sVar = CLVideoFragment.this;
                                    Throwable th = (Throwable) obj;
                                    int i4 = CLVideoFragment.f11864p0;
                                    C5964j.m2153e(sVar, "this$0");
                                    ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                                    CLVideosListAdapter vVar2 = sVar.f11866l0;
                                    if (vVar2 != null) {
                                        vVar2.m8741i().m9963f();
                                        CLVideosListAdapter vVar3 = sVar.f11866l0;
                                        if (vVar3 != null) {
                                            LoadMoreModule.m9962g(vVar3.m8741i(), false, 1, null);
                                            AnimatorSetCompat.m2317s0("无更多更数据");
                                            return;
                                        }
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }));
                            return;
                        }
                        C5964j.m2147k("navInfo");
                        throw null;
                    }
                }
                Objects.requireNonNull(aVar);
                LSJApi eVar3 = LSJApi.C2298a.f10319b;
                C5964j.m2155c(eVar3);
                String str6 = this.f11868n0;
                if (str6 != null) {
                    if (!C5964j.m2157a(str6, "%E6%8E%A8%E8%8D%90")) {
                        i2 = 2;
                    }
                    kVar = eVar3.m8253k(30, i, i2).m3712c(C2692b.f11845a);
                    C5964j.m2154d(kVar, "{\n            LSJApi.api…              }\n        }");
                    aVar2.mo1729c(kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.je.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            CLVideoFragment sVar = CLVideoFragment.this;
                            int i4 = i3;
                            List list = (List) obj;
                            int i5 = CLVideoFragment.f11864p0;
                            C5964j.m2153e(sVar, "this$0");
                            ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                            CLVideosListAdapter vVar2 = sVar.f11866l0;
                            if (vVar2 != null) {
                                vVar2.m8741i().m9963f();
                                C5964j.m2154d(list, "it");
                                if (list.isEmpty()) {
                                    CLVideosListAdapter vVar3 = sVar.f11866l0;
                                    if (vVar3 != null) {
                                        LoadMoreModule.m9962g(vVar3.m8741i(), false, 1, null);
                                    } else {
                                        C5964j.m2147k("adapter");
                                        throw null;
                                    }
                                } else {
                                    if (i4 == 1) {
                                        CLVideosListAdapter vVar4 = sVar.f11866l0;
                                        if (vVar4 != null) {
                                            vVar4.m8735r(list);
                                        } else {
                                            C5964j.m2147k("adapter");
                                            throw null;
                                        }
                                    } else {
                                        CLVideosListAdapter vVar5 = sVar.f11866l0;
                                        if (vVar5 != null) {
                                            vVar5.m8747b(list);
                                        } else {
                                            C5964j.m2147k("adapter");
                                            throw null;
                                        }
                                    }
                                    sVar.f11867m0 = i4;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                    }, new AbstractC5960c() { // from class: tencent.je.c
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            CLVideoFragment sVar = CLVideoFragment.this;
                            Throwable th = (Throwable) obj;
                            int i4 = CLVideoFragment.f11864p0;
                            C5964j.m2153e(sVar, "this$0");
                            ((SmartRefreshLayout) sVar.mo59e1(R.id.refreshLayout)).m11329q();
                            CLVideosListAdapter vVar2 = sVar.f11866l0;
                            if (vVar2 != null) {
                                vVar2.m8741i().m9963f();
                                CLVideosListAdapter vVar3 = sVar.f11866l0;
                                if (vVar3 != null) {
                                    LoadMoreModule.m9962g(vVar3.m8741i(), false, 1, null);
                                    AnimatorSetCompat.m2317s0("无更多更数据");
                                    return;
                                }
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    }));
                    return;
                }
                C5964j.m2147k("navInfo");
                throw null;
            }
            C5964j.m2147k("navInfo");
            throw null;
        }
    }
}
