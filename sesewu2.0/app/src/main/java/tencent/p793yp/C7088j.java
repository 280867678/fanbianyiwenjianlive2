package tencent.p793yp;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw6.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p024a4.Color;
import tencent.p143ds.SingleFromCallable;
import tencent.p159ec.InMemoryRepo;
import tencent.p302j.AppCompatDialogFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p676v1.C5708a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p764xr.C6840a;
import tencent.p771y3.AwesomeQrRenderer;
import tencent.p802z3.RenderOption;

/* compiled from: GuanWangDialogFragment.kt */
/* renamed from: tencent.yp.j */
/* loaded from: classes.dex */
public final class C7088j extends AppCompatDialogFragment {

    /* renamed from: A0 */
    public static final /* synthetic */ int f26652A0 = 0;

    /* renamed from: u0 */
    public Map<Integer, View> f26653u0 = new LinkedHashMap();

    /* renamed from: v0 */
    public String f26654v0 = "";

    /* renamed from: w0 */
    public String f26655w0 = "";

    /* renamed from: x0 */
    public String f26656x0 = "";

    /* renamed from: y0 */
    public Bitmap f26657y0;

    /* renamed from: z0 */
    public Bitmap f26658z0;

    @Override // tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        TextView textView = (TextView) m492e1(R.id.guan_wang_url_1);
        textView.setText(C5964j.m2149i("官网:", this.f26654v0));
        textView.setOnClickListener(new View.OnClickListener() { // from class: tencent.yp.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C7088j jVar = C7088j.this;
                int i = C7088j.f26652A0;
                C5964j.m2153e(jVar, "this$0");
                if (jVar.f26654v0.length() > 0) {
                    C5708a.m2935B0(jVar.m950K0(), jVar.f26654v0);
                }
            }
        });
        TextView textView2 = (TextView) m492e1(R.id.guan_wang_url_2);
        textView2.setText(C5964j.m2149i("官网:", this.f26655w0));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.yp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C7088j jVar = C7088j.this;
                int i = C7088j.f26652A0;
                C5964j.m2153e(jVar, "this$0");
                if (jVar.f26655w0.length() > 0) {
                    C5708a.m2935B0(jVar.m950K0(), jVar.f26655w0);
                }
            }
        });
        RenderOption aVar = new RenderOption();
        aVar.m382b(this.f26656x0);
        aVar.f26926b = (int) OkHttpUtils.m3769z(200);
        aVar.f26927c = 0;
        Color aVar2 = new Color(false, 0, 0, 0, 15);
        aVar2.f5335d = -16777216;
        aVar2.f5334c = -1;
        aVar2.f5333b = android.graphics.Color.parseColor("#8e824d");
        aVar.m383a(aVar2);
        GuanWangDialogFragment hVar = new GuanWangDialogFragment(this);
        C7087i iVar = C7087i.f26651a;
        C5964j.m2152f(aVar, "renderOptions");
        new Thread(new AwesomeQrRenderer(aVar, hVar, iVar)).start();
        ((Button) m492e1(R.id.btn_share_with_png)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yp.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final C7088j jVar = C7088j.this;
                int i = C7088j.f26652A0;
                C5964j.m2153e(jVar, "this$0");
                ((Button) jVar.m492e1(R.id.btn_share_with_png)).setEnabled(false);
                if (jVar.f26658z0 == null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) jVar.m492e1(R.id.hei_ke_ji_share_container);
                    C5964j.m2154d(constraintLayout, "hei_ke_ji_share_container");
                    C5964j.m2153e(constraintLayout, "view");
                    Bitmap createBitmap = Bitmap.createBitmap(constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    constraintLayout.draw(new Canvas(createBitmap));
                    C5964j.m2154d(createBitmap, "bitmap");
                    jVar.f26658z0 = createBitmap;
                    final Context M0 = jVar.m946M0();
                    C5964j.m2154d(M0, "requireContext()");
                    final Bitmap bitmap = jVar.f26658z0;
                    C5964j.m2155c(bitmap);
                    new SingleFromCallable(new Callable() { // from class: tencent.yp.g
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            File file;
                            OutputStream outputStream;
                            C7088j jVar2 = C7088j.this;
                            Context context = M0;
                            String str = r3;
                            String str2 = r4;
                            Bitmap bitmap2 = bitmap;
                            int i2 = C7088j.f26652A0;
                            C5964j.m2153e(jVar2, "this$0");
                            C5964j.m2153e(context, "$context");
                            C5964j.m2153e(str, "$fileName");
                            C5964j.m2153e(str2, "$folderName");
                            C5964j.m2153e(bitmap2, "$bitmap");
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
                            }
                            return Unit.f15028a;
                        }
                    }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.yp.c
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C7088j jVar2 = C7088j.this;
                            Unit mVar = (Unit) obj;
                            int i2 = C7088j.f26652A0;
                            C5964j.m2153e(jVar2, "this$0");
                            ((Button) jVar2.m492e1(R.id.btn_share_with_png)).setEnabled(true);
                            AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
                        }
                    }, C6840a.f25597d);
                    return;
                }
                ((Button) jVar.m492e1(R.id.btn_share_with_png)).setEnabled(true);
                AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
            }
        });
        ((Button) m492e1(R.id.btn_share_with_link)).setOnClickListener(new View.OnClickListener() { // from class: tencent.yp.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C7088j jVar = C7088j.this;
                int i = C7088j.f26652A0;
                C5964j.m2153e(jVar, "this$0");
                String str = jVar.f26656x0;
                Object systemService = jVar.m950K0().getSystemService("clipboard");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", str));
                AnimatorSetCompat.m2317s0("链接复制成功");
            }
        });
    }

    @Override // tencent.p302j.AppCompatDialogFragment, tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        Dialog a1 = super.mo493a1(bundle);
        C5964j.m2154d(a1, "super.onCreateDialog(savedInstanceState)");
        Window window = a1.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
        }
        return a1;
    }

    /* renamed from: e1 */
    public View m492e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26653u0;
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

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        try {
            Objects.requireNonNull(SPRepo.m1193e());
            ArrayList arrayList = (ArrayList) GsonUtil.m2231a(SPRepo.f25592c.f6189a.getString("sp_key_guan_wang_domain_list", ""), new ArrayList().getClass());
            Object obj = arrayList.get(0);
            C5964j.m2154d(obj, "guanWangDomains[0]");
            this.f26654v0 = (String) obj;
            Object obj2 = arrayList.get(1);
            C5964j.m2154d(obj2, "guanWangDomains[1]");
            this.f26655w0 = (String) obj2;
            String str = InMemoryRepo.m8890a().f8452d;
            C5964j.m2154d(str, "getInstance().inviteUrl");
            this.f26656x0 = str;
        } catch (Exception unused) {
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C5964j.m2153e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.guan_wang_dialog, viewGroup);
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26653u0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        Dialog dialog = this.f25981p0;
        C5964j.m2155c(dialog);
        Window window = dialog.getWindow();
        C5964j.m2155c(window);
        C5964j.m2154d(window, "dialog!!.window!!");
        Point point = new Point();
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        C5964j.m2154d(defaultDisplay, "window.windowManager.defaultDisplay");
        defaultDisplay.getSize(point);
        window.setLayout((int) (point.x * 0.8d), -2);
        window.setGravity(17);
        this.f25992D = true;
    }
}
