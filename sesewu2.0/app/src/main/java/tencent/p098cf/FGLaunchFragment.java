package tencent.p098cf;

import android.view.View;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p191fc.BaseFragment;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.cf.f */
/* loaded from: classes.dex */
public final class FGLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f6824h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f6825f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final String f6826g0;

    public FGLaunchFragment() {
        String simpleName = FGLaunchFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "FGLaunchFragment::class.java.simpleName");
        this.f6826g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_launch;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:6|(1:8)(1:9)|10|(3:12|(1:14)(1:15)|(13:17|29|(1:31)(1:32)|33|(2:35|(1:37))|53|39|(3:41|(2:43|59)(1:60)|44)|58|45|48|49|50))|18|51|19|(3:21|(2:23|56)(1:57)|24)|55|25|28|29|(0)(0)|33|(0)|53|39|(0)|58|45|48|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        r7.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
        if (r2 != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0120, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0121, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0104 A[Catch: NoSuchAlgorithmException -> 0x0120, TryCatch #1 {NoSuchAlgorithmException -> 0x0120, blocks: (B:39:0x00dc, B:41:0x0104, B:43:0x0112, B:44:0x0115, B:45:0x011b), top: B:53:0x00dc }] */
    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo47a1() {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p098cf.FGLaunchFragment.mo47a1():void");
    }

    /* renamed from: c1 */
    public final void m9374c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6825f0.clear();
    }
}
