package tencent.p254hd;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.api.model.MsgContent;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.umeng.analytics.pro.UContent;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p050au.DefaultCallback;
import tencent.p050au.EasyImage;
import tencent.p050au.EasyImageException;
import tencent.p050au.MediaFile;
import tencent.p050au.MediaSource;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p079bs.FlowableDefer;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p143ds.SingleFromCallable;
import tencent.p146e.RunnableC1677c;
import tencent.p147e0.ActivityCompat;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p209g.ActivityResultLauncher;
import tencent.p209g.ActivityResultRegistry;
import tencent.p209g.IntentSenderRequest;
import tencent.p240h.ActivityResultContract;
import tencent.p332jt.C2789g0;
import tencent.p332jt.C2805v;
import tencent.p332jt.MediaType;
import tencent.p332jt.MultipartBody;
import tencent.p453nq.RefreshLayout;
import tencent.p454nr.C3557b;
import tencent.p454nr.Compressor;
import tencent.p455ns.Unit;
import tencent.p486os.C4211b;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Flowable;
import tencent.p578rr.Single;
import tencent.p578rr.SingleSource;
import tencent.p583s1.outline;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.FragmentManager;

/* renamed from: tencent.hd.o */
/* loaded from: classes.dex */
public final class LiuYanFragment extends BaseFragment {

    /* renamed from: j0 */
    public static final /* synthetic */ int f10242j0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f10243f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final String f10244g0;

    /* renamed from: h0 */
    public EasyImage f10245h0;

    /* renamed from: i0 */
    public LiuYanAdapter f10246i0;

    /* compiled from: LiuYanFragment.kt */
    /* renamed from: tencent.hd.o$a */
    /* loaded from: classes.dex */
    public static final class C2264a extends DefaultCallback {
        public C2264a() {
        }

        @Override // tencent.p050au.EasyImage.AbstractC0975c
        /* renamed from: b */
        public void mo8280b(MediaFile[] fVarArr, MediaSource gVar) {
            C5964j.m2153e(fVarArr, "imageFiles");
            C5964j.m2153e(gVar, "source");
            String str = LiuYanFragment.this.f10244g0;
            StringBuilder T = outline.m3646T("image path ");
            T.append((Object) fVarArr[0].f5677b.getAbsolutePath());
            T.append(' ');
            Log.d(str, T.toString());
            final LiuYanFragment oVar = LiuYanFragment.this;
            final File file = fVarArr[0].f5677b;
            CompositeDisposable aVar = oVar.f9200e0;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            SingleSource c = new SingleFromCallable(new Callable() { // from class: tencent.hd.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LiuYanFragment oVar2 = LiuYanFragment.this;
                    File file2 = file;
                    int i = LiuYanFragment.f10242j0;
                    C5964j.m2153e(oVar2, "this$0");
                    C5964j.m2153e(file2, "$uploadImg");
                    Compressor aVar3 = new Compressor(new C3557b(oVar2.m946M0()), file2, file2.getName());
                    int i2 = Flowable.f20054a;
                    File file3 = (File) new FlowableDefer(aVar3).m3728b();
                    C2789g0 g0Var = new C2789g0(MediaType.m7568c("multipart/form-data"), file3);
                    String name = file3.getName();
                    StringBuilder sb = new StringBuilder("form-data; name=");
                    MultipartBody.m7564f(sb, "fileName");
                    if (name != null) {
                        sb.append("; filename=");
                        MultipartBody.m7564f(sb, name);
                    }
                    C2805v.C2806a aVar4 = new C2805v.C2806a();
                    String sb2 = sb.toString();
                    C2805v.m7607a("Content-Disposition");
                    aVar4.f12288a.add("Content-Disposition");
                    aVar4.f12288a.add(sb2.trim());
                    MultipartBody.C2810b a = MultipartBody.C2810b.m7562a(new C2805v(aVar4), g0Var);
                    Objects.requireNonNull(AppApiService.f6004a);
                    AppApiService dVar = AppApiService.C1054a.f6006b;
                    C5964j.m2155c(dVar);
                    String i3 = C5964j.m2149i(InMemoryRepo.m8890a().f8453e, "/svc/cli/upload");
                    C5964j.m2154d(a, "body");
                    return dVar.m9684l(i3, a, AccountRepo.m1210d().f25578a).m3713b();
                }
            }).m3712c(C2254d.f10229a);
            C5964j.m2154d(c, "fromCallable {\n         …    it.data\n            }");
            aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.hd.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    LiuYanFragment oVar2 = LiuYanFragment.this;
                    String str2 = (String) obj;
                    int i = LiuYanFragment.f10242j0;
                    C5964j.m2153e(oVar2, "this$0");
                    C5964j.m2154d(str2, "it");
                    if (!(str2.length() == 0)) {
                        oVar2.m8282e1(str2, true);
                    }
                }
            }, C2258h.f10233a));
        }
    }

    public LiuYanFragment() {
        String simpleName = LiuYanFragment.class.getSimpleName();
        C5964j.m2154d(simpleName, "LiuYanFragment::class.java.simpleName");
        this.f10244g0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_kefu;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: a0 */
    public void mo921a0(int i, int i2, Intent intent) {
        MediaSource gVar;
        super.mo921a0(i, i2, intent);
        EasyImage cVar = this.f10245h0;
        if (cVar != null) {
            ActivityC6903p K0 = m950K0();
            C5964j.m2154d(K0, "requireActivity()");
            C2264a aVar = new C2264a();
            Objects.requireNonNull(cVar);
            MediaSource gVar2 = MediaSource.CAMERA_VIDEO;
            MediaSource gVar3 = MediaSource.CAMERA_IMAGE;
            C5964j.m2153e(K0, "activity");
            C5964j.m2153e(aVar, "callbacks");
            if (34961 <= i && 34965 >= i) {
                Bundle a = cVar.f5663c.mo9824a();
                MediaFile fVar = cVar.f5661a;
                if (fVar == null) {
                    fVar = (MediaFile) a.getParcelable("last-camera-file-key");
                }
                cVar.f5661a = fVar;
                switch (i) {
                    case 34961:
                        gVar = MediaSource.DOCUMENTS;
                        break;
                    case 34962:
                        gVar = MediaSource.GALLERY;
                        break;
                    case 34963:
                    default:
                        gVar = MediaSource.CHOOSER;
                        break;
                    case 34964:
                        gVar = gVar3;
                        break;
                    case 34965:
                        gVar = gVar2;
                        break;
                }
                if (i2 != -1) {
                    cVar.m9827e();
                    aVar.mo9825c(gVar);
                } else if (i == 34961 && intent != null) {
                    cVar.m9830b(intent, K0, aVar);
                } else if (i != 34962 || intent == null) {
                    boolean z = true;
                    if (i == 34963) {
                        Log.d("EasyImage", "File returned from chooser");
                        if (intent != null) {
                            C5964j.m2153e(intent, "dataIntent");
                            if (!(intent.getData() == null && intent.getClipData() == null)) {
                                z = false;
                            }
                            if (!z && !(intent.getData() == null && intent.getClipData() == null)) {
                                cVar.m9830b(intent, K0, aVar);
                                cVar.m9827e();
                                return;
                            }
                        }
                        if (cVar.f5661a != null) {
                            cVar.m9828d(K0, aVar);
                        }
                    } else if (i == 34964) {
                        cVar.m9828d(K0, aVar);
                    } else if (i == 34965) {
                        Log.d("EasyImage", "Video returned from camera");
                        MediaFile fVar2 = cVar.f5661a;
                        if (fVar2 != null) {
                            try {
                                String uri = fVar2.f5676a.toString();
                                C5964j.m2154d(uri, "cameraFile.uri.toString()");
                                if (uri.length() == 0) {
                                    Uri uri2 = fVar2.f5676a;
                                    C5964j.m2153e(K0, UContent.f3484Q);
                                    C5964j.m2153e(uri2, "uri");
                                    K0.revokeUriPermission(uri2, 3);
                                }
                                Object[] array = C4211b.m5264g(fVar2).toArray(new MediaFile[0]);
                                if (array != null) {
                                    aVar.mo8280b((MediaFile[]) array, gVar2);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                                aVar.mo9826a(new EasyImageException("Unable to get the picture returned from camera.", th), gVar3);
                            }
                        }
                        cVar.m9831a();
                    }
                } else {
                    cVar.m9830b(intent, K0, aVar);
                }
            }
        } else {
            C5964j.m2147k("easyImg");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m8284c1(R.id.select_img_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.hd.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Fragment fragment;
                LiuYanFragment oVar = LiuYanFragment.this;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                String str = InMemoryRepo.m8890a().f8453e;
                C5964j.m2154d(str, "getInstance().uploadImgDomain");
                if (str.length() == 0) {
                    AnimatorSetCompat.m2317s0("无法上传图片,请联系客服");
                    return;
                }
                EasyImage cVar = oVar.f10245h0;
                Unit mVar = null;
                Bundle bundle = null;
                if (cVar != null) {
                    C5964j.m2153e(oVar, "fragment");
                    cVar.m9831a();
                    EasyImage.C0972a aVar = oVar instanceof Activity ? new EasyImage.C0972a(null, (Activity) oVar, null, 5) : new EasyImage.C0972a(oVar, null, null, 6);
                    Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                    C5964j.m2153e(intent, "intent");
                    Activity activity = aVar.f5665b;
                    if (activity != null) {
                        activity.startActivityForResult(intent, 34962);
                        mVar = Unit.f15028a;
                    } else {
                        tencent.p768y0.Fragment mVar2 = aVar.f5664a;
                        if (mVar2 != null) {
                            if (mVar2.f26026s != null) {
                                FragmentManager L = mVar2.m949L();
                                if (L.f25864w != null) {
                                    L.f25867z.addLast(new FragmentManager.C6863l(mVar2.f26012e, 34962));
                                    ActivityResultLauncher<Intent> cVar2 = L.f25864w;
                                    Objects.requireNonNull(cVar2);
                                    ActivityResultRegistry.C2064a aVar2 = (ActivityResultRegistry.C2064a) cVar2;
                                    ActivityResultRegistry.this.f9472e.add(aVar2.f9476a);
                                    Integer num = ActivityResultRegistry.this.f9470c.get(aVar2.f9476a);
                                    ActivityResultRegistry dVar = ActivityResultRegistry.this;
                                    int intValue = num != null ? num.intValue() : aVar2.f9477b;
                                    ActivityResultContract aVar3 = aVar2.f9478c;
                                    ComponentActivity.C0015b bVar = (ComponentActivity.C0015b) dVar;
                                    ComponentActivity componentActivity = ComponentActivity.this;
                                    ActivityResultContract.C2217a b = aVar3.mo8385b(componentActivity, intent);
                                    if (b != null) {
                                        new Handler(Looper.getMainLooper()).post(new tencent.p146e.ComponentActivity(bVar, intValue, b));
                                    } else {
                                        Intent a = aVar3.mo1023a(componentActivity, intent);
                                        if (a.getExtras() != null && a.getExtras().getClassLoader() == null) {
                                            a.setExtrasClassLoader(componentActivity.getClassLoader());
                                        }
                                        if (a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                                            bundle = a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                                            a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                                        }
                                        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a.getAction())) {
                                            String[] stringArrayExtra = a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                                            if (stringArrayExtra == null) {
                                                stringArrayExtra = new String[0];
                                            }
                                            int i2 = ActivityCompat.f8110b;
                                            for (String str2 : stringArrayExtra) {
                                                if (TextUtils.isEmpty(str2)) {
                                                    throw new IllegalArgumentException(outline.m3653M(outline.m3646T("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                                                }
                                            }
                                            if (componentActivity instanceof ActivityCompat.AbstractC1678a) {
                                                ((ActivityCompat.AbstractC1678a) componentActivity).mo893a(intValue);
                                            }
                                            componentActivity.requestPermissions(stringArrayExtra, intValue);
                                        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a.getAction())) {
                                            IntentSenderRequest fVar = (IntentSenderRequest) a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                                            try {
                                                IntentSender intentSender = fVar.f9481a;
                                                Intent intent2 = fVar.f9482b;
                                                int i3 = fVar.f9483c;
                                                int i4 = fVar.f9484d;
                                                int i5 = ActivityCompat.f8110b;
                                                componentActivity.startIntentSenderForResult(intentSender, intValue, intent2, i3, i4, 0, bundle);
                                            } catch (IntentSender.SendIntentException e) {
                                                new Handler(Looper.getMainLooper()).post(new RunnableC1677c(bVar, intValue, e));
                                            }
                                        } else {
                                            int i6 = ActivityCompat.f8110b;
                                            componentActivity.startActivityForResult(a, intValue, bundle);
                                        }
                                    }
                                    mVar = Unit.f15028a;
                                } else {
                                    Objects.requireNonNull(L.f25858q);
                                    throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
                                }
                            } else {
                                throw new IllegalStateException(outline.m3663C("Fragment ", mVar2, " not attached to Activity"));
                            }
                        }
                    }
                    if (mVar == null && (fragment = aVar.f5666c) != null) {
                        fragment.startActivityForResult(intent, 34962);
                        return;
                    }
                    return;
                }
                C5964j.m2147k("easyImg");
                throw null;
            }
        });
        ((Button) m8284c1(R.id.send_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.hd.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiuYanFragment oVar = LiuYanFragment.this;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                String valueOf = String.valueOf(((AppCompatEditText) oVar.m8284c1(R.id.input_area)).getText());
                if ((valueOf.length() == 0) || valueOf.length() < 10) {
                    AnimatorSetCompat.m2317s0("输入内容需要大于10个字");
                } else {
                    oVar.m8282e1(valueOf, false);
                }
            }
        });
        ((SmartRefreshLayout) m8284c1(R.id.msg_container)).m11341A(new ClassicsHeader(m946M0()));
        ((SmartRefreshLayout) m8284c1(R.id.msg_container)).f3321l0 = new OnRefreshListener() { // from class: tencent.hd.j
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                LiuYanFragment oVar = LiuYanFragment.this;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(fVar, "it");
                oVar.m8283d1(true);
            }
        };
        this.f10246i0 = new LiuYanAdapter(this);
        ((RecyclerView) m8284c1(R.id.msg_list)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m8284c1(R.id.msg_list)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(16), 0, 0, 6));
        RecyclerView recyclerView = (RecyclerView) m8284c1(R.id.msg_list);
        LiuYanAdapter nVar = this.f10246i0;
        if (nVar != null) {
            recyclerView.setAdapter(nVar);
            ((SmartRefreshLayout) m8284c1(R.id.msg_container)).m11331l();
            m8283d1(false);
            return;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    /* renamed from: c1 */
    public View m8284c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10243f0;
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
    public final void m8283d1(final boolean z) {
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        SingleSource c = dVar.m9680p(AppApiRequestBuilder.f6002a.m9701a()).m3712c(C2253c.f10228a);
        C5964j.m2154d(c, "AppApiService.api!!\n    …it.data\n                }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.hd.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                LiuYanFragment oVar = LiuYanFragment.this;
                boolean z2 = z;
                List<MsgContent> list = (List) obj;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2154d(list, "it");
                oVar.m8281f1(list, !z2);
                ((SmartRefreshLayout) oVar.m8284c1(R.id.msg_container)).m11329q();
            }
        }, new AbstractC5960c() { // from class: tencent.hd.l
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                LiuYanFragment oVar = LiuYanFragment.this;
                Throwable th = (Throwable) obj;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                ((SmartRefreshLayout) oVar.m8284c1(R.id.msg_container)).m11329q();
                AnimatorSetCompat.m2317s0("获取留言失败");
            }
        }));
    }

    /* renamed from: e1 */
    public final void m8282e1(String str, final boolean z) {
        CompositeDisposable aVar = this.f9200e0;
        AppApiService.C1054a aVar2 = AppApiService.f6004a;
        Objects.requireNonNull(aVar2);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
        C5964j.m2153e(str, "msgContent");
        JSONObject d = cVar.m9698d();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", str);
        jSONObject.put("kind", z ? 1 : 0);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        d.put("msgs", jSONArray);
        Single<R> c = dVar.m9685k(cVar.m9697e(d)).m3712c(C2256f.f10231a);
        C5964j.m2154d(c, "AppApiService.api!!.leav…    it.data\n            }");
        aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.hd.m
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                LiuYanFragment oVar = LiuYanFragment.this;
                boolean z2 = z;
                List<MsgContent> list = (List) obj;
                int i = LiuYanFragment.f10242j0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2154d(list, "it");
                oVar.m8281f1(list, true);
                if (!z2) {
                    ((AppCompatEditText) oVar.m8284c1(R.id.input_area)).setText("");
                }
            }
        }, C2251a.f10225a));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        Context M0 = m946M0();
        C5964j.m2154d(M0, "requireContext()");
        EasyImage.C0973b bVar = new EasyImage.C0973b(M0);
        this.f10245h0 = new EasyImage(bVar.f5672e, bVar.f5668a, bVar.f5669b, false, bVar.f5670c, false, bVar.f5671d, null);
    }

    /* renamed from: f1 */
    public final void m8281f1(List<MsgContent> list, boolean z) {
        List list2;
        LiuYanAdapter nVar = this.f10246i0;
        if (nVar != null) {
            C5964j.m2153e(list, "<this>");
            if (list.size() <= 1) {
                list2 = C4211b.m5259l(list);
            } else {
                list2 = C4211b.m5257n(list);
                C5964j.m2153e(list2, "<this>");
                Collections.reverse(list2);
            }
            nVar.m8735r(list2);
            if (z) {
                RecyclerView recyclerView = (RecyclerView) m8284c1(R.id.msg_list);
                LiuYanAdapter nVar2 = this.f10246i0;
                if (nVar2 != null) {
                    recyclerView.scrollToPosition(nVar2.getItemCount() - 1);
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10243f0.clear();
    }
}
