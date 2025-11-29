package tencent.p316jd;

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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p024a4.Color;
import tencent.p143ds.SingleFromCallable;
import tencent.p302j.AppCompatDialogFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tencent.p771y3.AwesomeQrRenderer;
import tencent.p802z3.RenderOption;

/* compiled from: HeiKeJiAppShareDialogFragment.kt */
/* renamed from: tencent.jd.w */
/* loaded from: classes.dex */
public final class C2682w extends AppCompatDialogFragment {

    /* renamed from: z0 */
    public static final /* synthetic */ int f11817z0 = 0;

    /* renamed from: u0 */
    public Map<Integer, View> f11818u0 = new LinkedHashMap();

    /* renamed from: v0 */
    public String f11819v0 = "";

    /* renamed from: w0 */
    public String f11820w0 = "";

    /* renamed from: x0 */
    public Bitmap f11821x0;

    /* renamed from: y0 */
    public Bitmap f11822y0;

    @Override // tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        StringBuilder sb = new StringBuilder();
        sb.append("喜欢");
        ((TextView) m7718e1(R.id.share_tip_1)).setText(outline.m3653M(sb, this.f11819v0, "破解版可分享给好友"));
        RenderOption aVar = new RenderOption();
        aVar.m382b(this.f11820w0);
        aVar.f26926b = (int) OkHttpUtils.m3769z(200);
        aVar.f26927c = 0;
        Color aVar2 = new Color(false, 0, 0, 0, 15);
        aVar2.f5335d = -16777216;
        aVar2.f5334c = -1;
        aVar2.f5333b = android.graphics.Color.parseColor("#8e824d");
        aVar.m383a(aVar2);
        HeiKeJiAppShareDialogFragment uVar = new HeiKeJiAppShareDialogFragment(this);
        C2681v vVar = C2681v.f11816a;
        C5964j.m2152f(aVar, "renderOptions");
        new Thread(new AwesomeQrRenderer(aVar, uVar, vVar)).start();
        ((Button) m7718e1(R.id.btn_share_with_png)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                final C2682w wVar = C2682w.this;
                int i = C2682w.f11817z0;
                C5964j.m2153e(wVar, "this$0");
                ((Button) wVar.m7718e1(R.id.btn_share_with_png)).setEnabled(false);
                if (wVar.f11822y0 == null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) wVar.m7718e1(R.id.hei_ke_ji_share_container);
                    C5964j.m2154d(constraintLayout, "hei_ke_ji_share_container");
                    C5964j.m2153e(constraintLayout, "view");
                    Bitmap createBitmap = Bitmap.createBitmap(constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    constraintLayout.draw(new Canvas(createBitmap));
                    C5964j.m2154d(createBitmap, "bitmap");
                    wVar.f11822y0 = createBitmap;
                    final Context M0 = wVar.m946M0();
                    C5964j.m2154d(M0, "requireContext()");
                    final Bitmap bitmap = wVar.f11822y0;
                    C5964j.m2155c(bitmap);
                    final String i2 = C5964j.m2149i(wVar.f11819v0, "破解版分享图片");
                    new SingleFromCallable(new Callable() { // from class: tencent.jd.a
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            File file;
                            OutputStream outputStream;
                            C2682w wVar2 = C2682w.this;
                            Context context = M0;
                            String str = i2;
                            String str2 = r4;
                            Bitmap bitmap2 = bitmap;
                            int i3 = C2682w.f11817z0;
                            C5964j.m2153e(wVar2, "this$0");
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
                    }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.jd.b
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj) {
                            C2682w wVar2 = C2682w.this;
                            Unit mVar = (Unit) obj;
                            int i3 = C2682w.f11817z0;
                            C5964j.m2153e(wVar2, "this$0");
                            ((Button) wVar2.m7718e1(R.id.btn_share_with_png)).setEnabled(true);
                            AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
                        }
                    }, C6840a.f25597d);
                    return;
                }
                ((Button) wVar.m7718e1(R.id.btn_share_with_png)).setEnabled(true);
                AnimatorSetCompat.m2317s0("二维码保存成功,请到相册中查看");
            }
        });
        ((Button) m7718e1(R.id.btn_share_with_link)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C2682w wVar = C2682w.this;
                int i = C2682w.f11817z0;
                C5964j.m2153e(wVar, "this$0");
                String str = wVar.f11820w0;
                Object systemService = wVar.m950K0().getSystemService("clipboard");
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
    public View m7718e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11818u0;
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
        Bundle bundle2 = this.f26013f;
        if (bundle2 != null) {
            String string = bundle2.getString("key_activity_param_1");
            String str = "";
            if (string == null) {
                string = str;
            }
            this.f11819v0 = string;
            String string2 = bundle2.getString("key_activity_param_2");
            if (string2 != null) {
                str = string2;
            }
            this.f11820w0 = str;
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C5964j.m2153e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.hei_ke_ji_share_dialog, viewGroup);
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11818u0.clear();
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
