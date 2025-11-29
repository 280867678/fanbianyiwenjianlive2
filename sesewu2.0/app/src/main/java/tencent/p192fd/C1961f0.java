package tencent.p192fd;

import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.qq.ssw.v2.api.model.GiftCard;
import com.qq.ssw.v2.api.model.InviteConfig;
import com.qq.ssw.v2.giftcard.GiftCardActivity;
import com.qq.ssw.v2.invite.InviteUserListActivity;
import com.qq.ssw.v2.invite.p005ui.InviteResultContentView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p049at.C0969e;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p191fc.BaseFragment;
import tencent.p223gd.InviteResultContent;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p614t1.View$OnClickListenerC5389d;
import tencent.p614t1.View$OnClickListenerC5390e;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: InviteResultFragment.kt */
/* renamed from: tencent.fd.f0 */
/* loaded from: classes.dex */
public final class C1961f0 extends BaseFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f9223n0 = 0;

    /* renamed from: h0 */
    public int f9226h0;

    /* renamed from: i0 */
    public int f9227i0;

    /* renamed from: j0 */
    public int f9228j0;

    /* renamed from: m0 */
    public int f9231m0;

    /* renamed from: f0 */
    public Map<Integer, View> f9224f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final List<GiftCard> f9225g0 = new ArrayList();

    /* renamed from: k0 */
    public String f9229k0 = "";

    /* renamed from: l0 */
    public String f9230l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_invite_result;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Single v;
        ((InviteResultContentView) m8575c1(R.id.invite_result_content_left_block)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1961f0 f0Var = C1961f0.this;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                ActivityC6903p K0 = f0Var.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                f0Var.m926W0(new Intent(K0, InviteUserListActivity.class));
            }
        });
        ((TextView) m8575c1(R.id.invite_second_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1961f0 f0Var = C1961f0.this;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                f0Var.m950K0().finish();
            }
        });
        ((TextView) m8575c1(R.id.invite_first_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1961f0 f0Var = C1961f0.this;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                f0Var.m8574d1();
            }
        });
        ((InviteResultContentView) m8575c1(R.id.invite_result_content_right_block)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1961f0 f0Var = C1961f0.this;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                f0Var.m8574d1();
            }
        });
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        v = dVar.m9674v((r2 & 1) != 0 ? AppApiRequestBuilder.f6002a.m9701a() : null);
        Single c = v.m3712c(C1973r.f9249a);
        C5964j.m2154d(c, "AppApiService.api!!.fetc…it.data\n                }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.fd.t
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C1961f0 f0Var = C1961f0.this;
                InviteConfig inviteConfig = (InviteConfig) obj;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                f0Var.f9226h0 = inviteConfig.getCodeSize();
                f0Var.f9227i0 = inviteConfig.getInviteCount();
                f0Var.f9228j0 = inviteConfig.getFeedUser();
                f0Var.f9229k0 = inviteConfig.getInviteStr5();
                f0Var.f9230l0 = inviteConfig.getInviteStr4();
                f0Var.f9231m0 = inviteConfig.isForever();
                f0Var.f9225g0.clear();
                List<GiftCard> codeList = inviteConfig.getCodeList();
                if (codeList != null) {
                    f0Var.f9225g0.addAll(codeList);
                }
                ((InviteResultContentView) f0Var.m8575c1(R.id.invite_result_content_left_block)).setInviteContent(new InviteResultContent(String.valueOf(f0Var.f9227i0), "人", "已邀请好友"));
                ((InviteResultContentView) f0Var.m8575c1(R.id.invite_result_content_right_block)).setInviteContent(new InviteResultContent(String.valueOf(f0Var.f9226h0), "张", "永久会员兑换码"));
                ((Group) f0Var.m8575c1(R.id.dui_huan_container)).setVisibility(f0Var.f9226h0 != 0 && f0Var.f9231m0 == 0 ? 0 : 8);
                String J = outline.m3656J(outline.m3646T("您已获得"), f0Var.f9226h0, "张永久会员兑换码");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(J);
                int h = C0969e.m9844h(J, String.valueOf(f0Var.f9226h0), 0, false, 6);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(XJUtil.m3453y(R.color.self_color_F7CA71)), h, String.valueOf(f0Var.f9226h0).length() + h + 1, 33);
                spannableStringBuilder.setSpan(new RelativeSizeSpan(1.6f), h, String.valueOf(f0Var.f9226h0).length() + h, 33);
                ((TextView) f0Var.m8575c1(R.id.dui_huan_count_desc)).setText(spannableStringBuilder);
                String J2 = outline.m3656J(outline.m3646T("邀请"), f0Var.f9228j0, "位新用户,得永久会员激活码");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J2);
                int h2 = C0969e.m9844h(J2, String.valueOf(f0Var.f9228j0), 0, false, 6);
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(XJUtil.m3453y(R.color.self_color_F7CA71)), h2, String.valueOf(f0Var.f9228j0).length() + h2 + 1, 33);
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.6f), h2, String.valueOf(f0Var.f9227i0).length() + h2, 33);
                ((TextView) f0Var.m8575c1(R.id.invite_tips)).setText(spannableStringBuilder2);
                ((TextView) f0Var.m8575c1(R.id.invite_rules)).setText(f0Var.f9230l0);
            }
        }, new AbstractC5960c() { // from class: tencent.fd.o
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C1961f0 f0Var = C1961f0.this;
                Throwable th = (Throwable) obj;
                int i = C1961f0.f9223n0;
                C5964j.m2153e(f0Var, "this$0");
                AnimatorSetCompat.m2317s0("配置信息获取出错");
                f0Var.m950K0().finish();
            }
        }));
    }

    /* renamed from: c1 */
    public View m8575c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9224f0;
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

    /* renamed from: d1 */
    public final void m8574d1() {
        int i = this.f9226h0;
        if (i == 0) {
            AnimatorSetCompat.m2317s0("您还未获得兑换码,请加油分享");
            return;
        }
        if (i != 0 && this.f9231m0 == 0) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            AwesomeTwoBtnDialog jVar = new AwesomeTwoBtnDialog(K0);
            jVar.m3415i("去充值");
            jVar.m3416h("知道了");
            jVar.m3422d(false);
            InviteResultFragment d0Var = new InviteResultFragment(this);
            TextView textView = jVar.f20449f;
            C5964j.m2155c(textView);
            textView.setOnClickListener(new View$OnClickListenerC5389d(d0Var, jVar));
            C1959e0 e0Var = new C1959e0();
            TextView textView2 = jVar.f20450g;
            C5964j.m2155c(textView2);
            textView2.setOnClickListener(new View$OnClickListenerC5390e(e0Var, jVar));
            jVar.m3420f("温馨提示");
            jVar.m3421e(this.f9229k0);
            jVar.m3419g();
            return;
        }
        ActivityC6903p K02 = m950K0();
        C5964j.m2154d(K02, "requireActivity()");
        List<GiftCard> list = this.f9225g0;
        C5964j.m2153e(K02, "activity");
        C5964j.m2153e(list, "giftCards");
        Intent intent = new Intent(K02, GiftCardActivity.class);
        intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
        m926W0(intent);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9224f0.clear();
    }
}
