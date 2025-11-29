package tencent.p192fd;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.api.model.InviteConfig;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p024a4.Color;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p143ds.SingleFromCallable;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p771y3.AwesomeQrRenderer;
import tencent.p802z3.RenderOption;

/* compiled from: InviteFragment.kt */
/* renamed from: tencent.fd.c0 */
/* loaded from: classes.dex */
public final class C1956c0 extends BaseFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f9211n0 = 0;

    /* renamed from: h0 */
    public Bitmap f9214h0;

    /* renamed from: i0 */
    public Bitmap f9215i0;

    /* renamed from: f0 */
    public Map<Integer, View> f9212f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public String f9213g0 = InMemoryRepo.m8890a().f8452d;

    /* renamed from: j0 */
    public String f9216j0 = "";

    /* renamed from: k0 */
    public String f9217k0 = "";

    /* renamed from: l0 */
    public String f9218l0 = "";

    /* renamed from: m0 */
    public String f9219m0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_share_app;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        Single v;
        ((Button) m8576c1(R.id.share_app_btn_copy_share_link)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1956c0 c0Var = C1956c0.this;
                int i = C1956c0.f9211n0;
                C5964j.m2153e(c0Var, "this$0");
                String i2 = C5964j.m2149i(c0Var.f9219m0, c0Var.f9217k0);
                Object systemService = c0Var.m950K0().getSystemService("clipboard");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", i2));
                AnimatorSetCompat.m2317s0("链接复制成功");
            }
        });
        ((Button) m8576c1(R.id.share_app_btn_copy_share_pic)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final C1956c0 c0Var = C1956c0.this;
                int i = C1956c0.f9211n0;
                C5964j.m2153e(c0Var, "this$0");
                ((Button) c0Var.m8576c1(R.id.share_app_btn_copy_share_pic)).setEnabled(false);
                if (c0Var.f9215i0 == null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) c0Var.m8576c1(R.id.share_app_qr_container);
                    C5964j.m2154d(constraintLayout, "share_app_qr_container");
                    C5964j.m2153e(constraintLayout, "view");
                    Bitmap createBitmap = Bitmap.createBitmap(constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    constraintLayout.draw(new Canvas(createBitmap));
                    C5964j.m2154d(createBitmap, "bitmap");
                    c0Var.f9215i0 = createBitmap;
                    final Context M0 = c0Var.m946M0();
                    C5964j.m2154d(M0, "requireContext()");
                    final Bitmap bitmap = c0Var.f9215i0;
                    C5964j.m2155c(bitmap);
                    new SingleFromCallable(new Callable() { // from class: tencent.fd.m
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            File file;
                            OutputStream outputStream;
                            Context context = M0;
                            String str = r2;
                            String str2 = r3;
                            Bitmap bitmap2 = bitmap;
                            int i2 = C1956c0.f9211n0;
                            C5964j.m2153e(context, "$context");
                            C5964j.m2153e(str, "$fileName");
                            C5964j.m2153e(str2, "$folderName");
                            C5964j.m2153e(bitmap2, "$bitmap");
                            C5964j.m2153e(context, UContent.f3484Q);
                            C5964j.m2153e(str, "fileName");
                            C5964j.m2153e(str2, "folderName");
                            C5964j.m2153e(bitmap2, "bitmap");
                            boolean z = true;
                            try {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    ContentResolver contentResolver = context.getContentResolver();
                                    C5964j.m2154d(contentResolver, "context.contentResolver");
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("_display_name", str);
                                    contentValues.put("mime_type", "image/png");
                                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + ((Object) File.separator) + str2);
                                    Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                                    C5964j.m2155c(insert);
                                    outputStream = contentResolver.openOutputStream(insert);
                                    C5964j.m2155c(outputStream);
                                    C5964j.m2154d(outputStream, "resolver.openOutputStream(imageUri!!)!!");
                                    file = null;
                                } else {
                                    String str3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString() + ((Object) File.separator) + str2;
                                    File file2 = new File(str3);
                                    if (!file2.exists()) {
                                        file2.mkdir();
                                    }
                                    file = new File(str3, C5964j.m2149i(str, ".png"));
                                    outputStream = new FileOutputStream(file);
                                }
                                bitmap2.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                                outputStream.flush();
                                outputStream.close();
                                if (file != null) {
                                    MediaScannerConnection.scanFile(context, new String[]{file.toString()}, null, null);
                                    Uri.fromFile(file);
                                }
                            } catch (Exception unused) {
                                z = false;
                            }
                            if (z) {
                                return Unit.f15028a;
                            }
                            throw new RuntimeException("二维码保存失败");
                        }
                    }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fd.f
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C1956c0 c0Var2 = C1956c0.this;
                            Unit mVar = (Unit) obj;
                            int i2 = C1956c0.f9211n0;
                            C5964j.m2153e(c0Var2, "this$0");
                            ((Button) c0Var2.m8576c1(R.id.share_app_btn_copy_share_pic)).setEnabled(true);
                            AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
                        }
                    }, new AbstractC5960c() { // from class: tencent.fd.j
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C1956c0 c0Var2 = C1956c0.this;
                            Throwable th = (Throwable) obj;
                            int i2 = C1956c0.f9211n0;
                            C5964j.m2153e(c0Var2, "this$0");
                            ((Button) c0Var2.m8576c1(R.id.share_app_btn_copy_share_pic)).setEnabled(true);
                            AnimatorSetCompat.m2317s0("二维码保存失败,请稍后重试");
                        }
                    });
                    return;
                }
                ((Button) c0Var.m8576c1(R.id.share_app_btn_copy_share_pic)).setEnabled(true);
                AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
            }
        });
        RenderOption aVar = new RenderOption();
        String str = this.f9213g0;
        C5964j.m2154d(str, "shareUrl");
        aVar.m382b(str);
        aVar.f26926b = (int) OkHttpUtils.m3769z(200);
        aVar.f26927c = (int) OkHttpUtils.m3769z(16);
        Color aVar2 = new Color(false, 0, 0, 0, 15);
        aVar2.f5335d = -16777216;
        aVar2.f5334c = -1;
        aVar2.f5333b = -1;
        aVar.m383a(aVar2);
        InviteFragment a0Var = new InviteFragment(this);
        C1954b0 b0Var = C1954b0.f9209a;
        C5964j.m2152f(aVar, "renderOptions");
        new Thread(new AwesomeQrRenderer(aVar, a0Var, b0Var)).start();
        CompositeDisposable aVar3 = this.f9200e0;
        AppApiService.C1054a aVar4 = AppApiService.f6004a;
        Objects.requireNonNull(aVar4);
        AppApiService dVar = AppApiService.C1054a.f6006b;
        C5964j.m2155c(dVar);
        v = dVar.m9674v((r2 & 1) != 0 ? AppApiRequestBuilder.f6002a.m9701a() : null);
        Single c = v.m3712c(C1962g.f9232a);
        C5964j.m2154d(c, "AppApiService.api!!.fetc…it.data\n                }");
        aVar3.mo1729c(aVar4.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.fd.e
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C1956c0 c0Var = C1956c0.this;
                InviteConfig inviteConfig = (InviteConfig) obj;
                int i = C1956c0.f9211n0;
                C5964j.m2153e(c0Var, "this$0");
                c0Var.f9217k0 = inviteConfig.getInviteCode();
                c0Var.f9219m0 = inviteConfig.getInviteStr1();
                c0Var.f9216j0 = inviteConfig.getInviteStr2();
                c0Var.f9218l0 = inviteConfig.getInviteStr3();
                ((TextView) c0Var.m8576c1(R.id.share_qr_desc)).setText(c0Var.f9216j0);
                ((TextView) c0Var.m8576c1(R.id.share_app_invite_code)).setText(C5964j.m2149i("邀请码: ", c0Var.f9217k0));
                ((TextView) c0Var.m8576c1(R.id.share_app_rule)).setText(c0Var.f9218l0);
            }
        }, new AbstractC5960c() { // from class: tencent.fd.k
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C1956c0 c0Var = C1956c0.this;
                Throwable th = (Throwable) obj;
                int i = C1956c0.f9211n0;
                C5964j.m2153e(c0Var, "this$0");
                AnimatorSetCompat.m2317s0("配置信息获取出错");
                c0Var.m950K0().finish();
            }
        }));
    }

    /* renamed from: c1 */
    public View m8576c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9212f0;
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

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9212f0.clear();
    }
}
