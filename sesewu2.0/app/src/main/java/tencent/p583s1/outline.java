package tencent.p583s1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.JsonReader;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw.v2.recharge.RechargeActivity;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.umeng.commonsdk.debug.UMLogUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p081bu.Retrofit;
import tencent.p141dq.GridSectionAverageGapItemDecoration;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p332jt.OkHttpClient;
import tencent.p465o7.EnumC3832l0;
import tencent.p468oa.C4098j;
import tencent.p616t3.RefreshCallback;
import tencent.p640tr.CompositeDisposable;
import tencent.p672us.AbstractC5675l;
import tencent.p679v4.Format;
import tencent.p679v4.MediaItem;
import tencent.p681v6.C5817h0;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;
import tencent.p801z2.BaseRequestOptions;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.s1.a */
/* loaded from: classes.dex */
public class outline {
    /* renamed from: A */
    public static String m3665A(String str, long j) {
        return str + j;
    }

    /* renamed from: B */
    public static String m3664B(String str, Uri uri) {
        return str + uri;
    }

    /* renamed from: C */
    public static String m3663C(String str, Fragment mVar, String str2) {
        return str + mVar + str2;
    }

    /* renamed from: D */
    public static String m3662D(String str, String str2) {
        return str + str2;
    }

    /* renamed from: E */
    public static String m3661E(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: F */
    public static String m3660F(String str, StringBuilder sb) {
        sb.append(UMLogUtils.makeUrl(str));
        return sb.toString();
    }

    /* renamed from: G */
    public static String m3659G(String str, Type type) {
        return str + type;
    }

    /* renamed from: H */
    public static String m3658H(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: I */
    public static int m3657I(String str, int i) {
        return String.valueOf(str).length() + i;
    }

    /* renamed from: J */
    public static String m3656J(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: K */
    public static String m3655K(StringBuilder sb, Object obj, char c) {
        sb.append(obj);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: L */
    public static String m3654L(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: M */
    public static String m3653M(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: N */
    public static String m3652N(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: O */
    public static String m3651O(StringBuilder sb, List list, char c) {
        sb.append(list);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: P */
    public static StringBuilder m3650P(char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        return sb;
    }

    /* renamed from: Q */
    public static StringBuilder m3649Q(int i, String str, long j, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    /* renamed from: R */
    public static StringBuilder m3648R(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    /* renamed from: S */
    public static int m3647S(String str, int i, int i2) {
        return (str.hashCode() + i) * i2;
    }

    /* renamed from: T */
    public static StringBuilder m3646T(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    /* renamed from: U */
    public static StringBuilder m3645U(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* renamed from: V */
    public static StringBuilder m3644V(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    /* renamed from: W */
    public static StringBuilder m3643W(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* renamed from: X */
    public static StringBuilder m3642X(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* renamed from: Y */
    public static ArrayList m3641Y(List list, String str) {
        C5964j.m2153e(list, str);
        return new ArrayList();
    }

    /* renamed from: Z */
    public static ArrayList m3640Z(Map map) {
        map.clear();
        return new ArrayList();
    }

    /* renamed from: a */
    public static float m3639a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    /* renamed from: a0 */
    public static Iterator m3638a0(RadioGroup radioGroup, int i, List list, int i2) {
        radioGroup.check(i);
        return list.subList(i2, list.size()).iterator();
    }

    /* renamed from: b */
    public static int m3637b(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    /* renamed from: b0 */
    public static Iterator m3636b0(boolean z, String str, ArrayList arrayList, ArrayList arrayList2) {
        arrayList.add(new CommonIndexSectionModel(z, str));
        return arrayList2.iterator();
    }

    /* renamed from: c */
    public static Intent m3635c(Activity activity, String str, String str2, String str3, Activity activity2, Class cls, String str4, int i) {
        C5964j.m2153e(activity, str);
        C5964j.m2153e(str2, str3);
        Intent intent = new Intent(activity2, cls);
        intent.putExtra(str4, i);
        return intent;
    }

    /* renamed from: c0 */
    public static Iterator m3634c0(boolean z, String str, ArrayList arrayList, List list) {
        arrayList.add(new CommonIndexSectionModel(z, str));
        return list.iterator();
    }

    /* renamed from: d */
    public static Intent m3633d(Fragment mVar, String str) {
        ActivityC6903p K0 = mVar.m950K0();
        C5964j.m2154d(K0, str);
        return RechargeActivity.C0533a.m11362a(K0);
    }

    /* renamed from: d0 */
    public static int m3632d0(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    /* renamed from: e */
    public static Bundle m3631e(String str, int i, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        bundle.putString(str2, str3);
        return bundle;
    }

    /* renamed from: e0 */
    public static BezierPagerIndicator m3630e0(Context context, String str, Context context2) {
        C5964j.m2153e(context, str);
        return new BezierPagerIndicator(context2);
    }

    /* renamed from: f */
    public static Bundle m3629f(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        bundle.putString(str3, str4);
        return bundle;
    }

    /* renamed from: f0 */
    public static OkHttpClient.C2775b m3628f0(OkHttpClient a0Var, OkHttpClient a0Var2) {
        Objects.requireNonNull(a0Var);
        return new OkHttpClient.C2775b(a0Var2);
    }

    /* renamed from: g */
    public static View m3627g(ViewGroup viewGroup, String str, int i, ViewGroup viewGroup2, boolean z, String str2) {
        C5964j.m2153e(viewGroup, str);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
        C5964j.m2154d(inflate, str2);
        return inflate;
    }

    /* renamed from: g0 */
    public static void m3626g0(float f, float f2, float f3, float f4, RecyclerView recyclerView) {
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(f, f2, f3, f4));
    }

    /* renamed from: h */
    public static BaseRequestOptions m3625h() {
        return new RequestOptions().mo431f();
    }

    /* renamed from: h0 */
    public static void m3624h0(int i, String str, int i2, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        Log.w(str2, sb.toString());
    }

    /* renamed from: i */
    public static Format.C5784b m3623i(int i) {
        Format.C5784b bVar = new Format.C5784b();
        bVar.m2578b(i);
        return bVar;
    }

    /* renamed from: i0 */
    public static void m3622i0(int i, HashMap hashMap, String str, int i2, String str2, int i3, String str3, int i4, String str4) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
        hashMap.put(str3, Integer.valueOf(i3));
        hashMap.put(str4, Integer.valueOf(i4));
    }

    /* renamed from: j */
    public static MediaItem m3621j(MediaItem d1Var, List list) {
        MediaItem.C5721c a = d1Var.m2846a();
        a.m2843b(list);
        return a.m2844a();
    }

    /* renamed from: j0 */
    public static void m3620j0(String str, int i, SpannableStringBuilder spannableStringBuilder, ForegroundColorSpan foregroundColorSpan, int i2, int i3) {
        spannableStringBuilder.setSpan(foregroundColorSpan, i2, str.length() + i, i3);
    }

    /* renamed from: k */
    public static C4098j m3619k(Retrofit.C1167b bVar, OkHttpClient a0Var) {
        bVar.m9603c(a0Var);
        return new C4098j();
    }

    /* renamed from: k0 */
    public static void m3618k0(String str, int i, StringBuilder sb) {
        sb.append(str.length() % i);
    }

    /* renamed from: l */
    public static ScaleTransitionPagerTitleView m3617l(Context context, String str, Context context2) {
        C5964j.m2153e(context, str);
        return new ScaleTransitionPagerTitleView(context2);
    }

    /* renamed from: l0 */
    public static void m3616l0(String str, Exception exc, String str2) {
        Log.e(str2, str + exc);
    }

    /* renamed from: m */
    public static int m3615m(int i, int i2, int i3, int i4) {
        return Math.min((i + i2) * i3, i4);
    }

    /* renamed from: m0 */
    public static void m3614m0(String str, String str2, CompositeDisposable aVar, String str3, RefreshCallback aVar2, String str4, RefreshCallback aVar3, String str5) {
        C5964j.m2153e(str, str2);
        C5964j.m2153e(aVar, str3);
        C5964j.m2153e(aVar2, str4);
        C5964j.m2153e(aVar3, str5);
    }

    /* renamed from: n */
    public static Object m3613n(EditText editText, String str, String str2) {
        Object systemService = editText.getContext().getSystemService(str);
        Objects.requireNonNull(systemService, str2);
        return systemService;
    }

    /* renamed from: n0 */
    public static void m3612n0(String str, String str2, String str3, String str4, String str5, String str6) {
        C5964j.m2153e(str, str2);
        C5964j.m2153e(str3, str4);
        C5964j.m2153e(str5, str6);
    }

    /* renamed from: o */
    public static Object m3611o(EnumC3832l0 l0Var, int i, List list, int i2) {
        C5817h0.m2461e1(l0Var.name(), i, list);
        return list.get(i2);
    }

    /* renamed from: o0 */
    public static int m3610o0(List list, int i, ArrayList arrayList, int i2, int i3, int i4, int i5) {
        arrayList.add(list.get(i));
        arrayList.addAll(list.subList(i2, i3));
        return i4 + i5;
    }

    /* renamed from: p */
    public static String m3609p(int i, String str, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: p0 */
    public static void m3608p0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        C5964j.m2153e(str, str2);
        C5964j.m2153e(str3, str4);
        C5964j.m2153e(str5, str6);
        C5964j.m2153e(str7, str8);
    }

    /* renamed from: q */
    public static String m3607q(int i, String str, int i2, String str2, int i3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
        return sb.toString();
    }

    /* renamed from: q0 */
    public static void m3606q0(String str, Throwable th, String str2) {
        Log.e(str2, str + th);
    }

    /* renamed from: r */
    public static String m3605r(int i, String str, long j, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: r0 */
    public static void m3604r0(StringBuilder sb, String str, char c, String str2) {
        sb.append(str);
        sb.append(c);
        sb.append(str2);
    }

    /* renamed from: s */
    public static String m3603s(int i, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: s0 */
    public static void m3602s0(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    /* renamed from: t */
    public static String m3601t(JsonReader jsonReader) {
        String nextName = jsonReader.nextName();
        nextName.hashCode();
        return nextName;
    }

    /* renamed from: t0 */
    public static void m3600t0(List list, int i, ArrayList arrayList) {
        arrayList.addAll(list.subList(i, list.size()));
    }

    /* renamed from: u */
    public static String m3599u(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    /* renamed from: u0 */
    public static void m3598u0(AbstractC5675l lVar, String str, String str2, String str3, String str4) {
        C5964j.m2153e(lVar, str);
        C5964j.m2153e(str2, str3);
        lVar.mo49a(str4);
    }

    /* renamed from: v */
    public static String m3597v(Class cls, StringBuilder sb, String str, String str2) {
        sb.append(cls.getSimpleName());
        sb.append(str);
        sb.append(cls.getSimpleName());
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: v0 */
    public static void m3596v0(boolean z, XJVideoModel xJVideoModel, ArrayList arrayList) {
        arrayList.add(new CommonIndexSectionModel(z, xJVideoModel));
    }

    /* renamed from: w */
    public static String m3595w(String str, int i) {
        return str + i;
    }

    /* renamed from: w0 */
    public static Intent m3594w0(Activity activity, String str, Activity activity2, Class cls) {
        C5964j.m2153e(activity, str);
        return new Intent(activity2, cls);
    }

    /* renamed from: x */
    public static int m3593x(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    /* renamed from: x0 */
    public static Intent m3592x0(Activity activity, String str, Activity activity2, Class cls, String str2, int i) {
        C5964j.m2153e(activity, str);
        Intent intent = new Intent(activity2, cls);
        intent.putExtra(str2, i);
        return intent;
    }

    /* renamed from: y */
    public static String m3591y(String str, int i, String str2) {
        return str + i + str2;
    }

    /* renamed from: z */
    public static String m3590z(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }
}
