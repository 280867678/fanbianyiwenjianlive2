package com.hex.wanshiwu.v2.main.fragment;

import android.annotation.SuppressLint;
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
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.aiyouni.sdd67.R;
import com.github.sumimakito.awesomeqr.AwesomeQrRenderer;
import com.github.sumimakito.awesomeqr.option.RenderOption;
import com.github.sumimakito.awesomeqr.option.color.Color;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: HeiKeJiAppShareDialogFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.main.fragment.HeiKeJiAppShareDialogFragment */
/* loaded from: classes2.dex */
public final class HeiKeJiAppShareDialogFragment extends AppCompatDialogFragment {
    @NotNull

    /* renamed from: ra */
    public static final Companion f29223ra = new Companion(null);
    @NotNull

    /* renamed from: sa */
    public String f29224sa = "";
    @NotNull

    /* renamed from: ta */
    public String f29225ta = "";
    @Nullable

    /* renamed from: ua */
    public Bitmap f29226ua;
    @Nullable

    /* renamed from: va */
    public Bitmap f29227va;

    /* compiled from: HeiKeJiAppShareDialogFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.main.fragment.HeiKeJiAppShareDialogFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HeiKeJiAppShareDialogFragment m14460a(@NotNull String appName, @NotNull String appUrl) {
            Intrinsics.m3923c(appName, "appName");
            Intrinsics.m3923c(appUrl, "appUrl");
            HeiKeJiAppShareDialogFragment heiKeJiAppShareDialogFragment = new HeiKeJiAppShareDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", appName);
            bundle.putString("key_activity_param_2", appUrl);
            heiKeJiAppShareDialogFragment.m38703m(bundle);
            return heiKeJiAppShareDialogFragment;
        }
    }

    /* renamed from: b */
    public static final void m14466b(HeiKeJiAppShareDialogFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m14465c(this$0.f29225ta);
    }

    /* renamed from: Oa */
    public final void m14476Oa() {
        View hei_ke_ji_share_container = null;
        if (this.f29227va == null) {
            View R = m38794R();
            if (R != null) {
                hei_ke_ji_share_container = R.findViewById(C5413R.C5417id.hei_ke_ji_share_container);
            }
            Intrinsics.m3926b(hei_ke_ji_share_container, "hei_ke_ji_share_container");
            this.f29227va = m14464e(hei_ke_ji_share_container);
            Context Ea = m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            Bitmap bitmap = this.f29227va;
            Intrinsics.m3934a(bitmap);
            m14473a(Ea, bitmap, "hei_ke_ji_app", Intrinsics.m3930a("hei_ke_ji_app", (Object) Long.valueOf(System.currentTimeMillis())));
            return;
        }
        View R2 = m38794R();
        if (R2 != null) {
            hei_ke_ji_share_container = R2.findViewById(C5413R.C5417id.btn_share_with_png);
        }
        ((Button) hei_ke_ji_share_container).setEnabled(true);
        ToastUtil.m8893a("二维码保存成功,请到相册中查看");
    }

    /* renamed from: Pa */
    public final void m14475Pa() {
        RenderOption renderOption = new RenderOption();
        renderOption.m31317a(this.f29225ta);
        renderOption.m31315b((int) SizeUtil.m14510a(200));
        renderOption.m31320a(0);
        Color color = new Color(false, 0, 0, 0, 15, null);
        color.m31298a(android.graphics.Color.parseColor("#4059bb"));
        color.m31296b(-1);
        renderOption.m31319a(color);
        AwesomeQrRenderer.f13184a.m31332a(renderOption, new HeiKeJiAppShareDialogFragment$generateQRCode$1(this), HeiKeJiAppShareDialogFragment$generateQRCode$2.f29228b);
    }

    /* renamed from: Qa */
    public final void m14474Qa() {
        String str = "喜欢" + this.f29224sa + "破解版可分享给好友";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int a = StringsKt__StringsKt.m3694a((CharSequence) str, this.f29224sa, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(android.graphics.Color.parseColor("#fd3b3d")), a, this.f29224sa.length() + a + 3, 33);
        View R = m38794R();
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.share_tip_1))).setText(spannableStringBuilder);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1");
            if (string == null) {
                string = "";
            }
            this.f29224sa = string;
            String string2 = j.getString("key_activity_param_2");
            if (string2 == null) {
                string2 = "";
            }
            this.f29225ta = string2;
        }
    }

    @NonNull
    @NotNull
    /* renamed from: e */
    public final Bitmap m14464e(@NonNull @NotNull View view) {
        Intrinsics.m3923c(view, "view");
        Bitmap bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmap));
        Intrinsics.m3926b(bitmap, "bitmap");
        return bitmap;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    /* renamed from: n */
    public Dialog mo363n(@Nullable Bundle bundle) {
        Dialog n = super.mo363n(bundle);
        Intrinsics.m3926b(n, "super.onCreateDialog(savedInstanceState)");
        Window window = n.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
        }
        return n;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        Dialog Ka = m38833Ka();
        Intrinsics.m3934a(Ka);
        Window window = Ka.getWindow();
        Intrinsics.m3934a(window);
        Intrinsics.m3926b(window, "dialog!!.window!!");
        Point point = new Point();
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        Intrinsics.m3926b(defaultDisplay, "window.windowManager.defaultDisplay");
        defaultDisplay.getSize(point);
        window.setLayout((int) (point.x * 0.8d), -2);
        window.setGravity(17);
        super.mo360oa();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    /* renamed from: a */
    public View mo9145a(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.m3923c(inflater, "inflater");
        return inflater.inflate(R.layout.hei_ke_ji_share_dialog, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.m3923c(view, "view");
        super.mo9235a(view, bundle);
        m14474Qa();
        m14475Pa();
        View R = m38794R();
        View view2 = null;
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.btn_share_with_png))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HeiKeJiAppShareDialogFragment.m14468a(HeiKeJiAppShareDialogFragment.this, view3);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view2 = R2.findViewById(C5413R.C5417id.btn_share_with_link);
        }
        ((Button) view2).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.b.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                HeiKeJiAppShareDialogFragment.m14466b(HeiKeJiAppShareDialogFragment.this, view3);
            }
        });
    }

    /* renamed from: c */
    public final void m14465c(String str) {
        Object systemService = m38814Ca().getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", str));
            ToastUtil.m8893a("链接复制成功");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    /* renamed from: a */
    public static final void m14468a(HeiKeJiAppShareDialogFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.btn_share_with_png))).setEnabled(false);
        this$0.m14476Oa();
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public final void m14473a(final Context context, final Bitmap bitmap, final String str, final String str2) {
        Single.m5658b(new Callable() { // from class: c.c.a.g.b.a.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return HeiKeJiAppShareDialogFragment.m14470a(HeiKeJiAppShareDialogFragment.this, context, str2, str, bitmap);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.b.a.o
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                HeiKeJiAppShareDialogFragment.m14467a(HeiKeJiAppShareDialogFragment.this, (Unit) obj);
            }
        });
    }

    /* renamed from: a */
    public static final Unit m14470a(HeiKeJiAppShareDialogFragment this$0, Context context, String fileName, String folderName, Bitmap bitmap) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(context, "$context");
        Intrinsics.m3923c(fileName, "$fileName");
        Intrinsics.m3923c(folderName, "$folderName");
        Intrinsics.m3923c(bitmap, "$bitmap");
        this$0.m14472a(context, fileName, folderName, bitmap);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m14467a(HeiKeJiAppShareDialogFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.btn_share_with_png))).setEnabled(true);
        ToastUtil.m8893a("二维码保存成功,请到相册中查看");
    }

    /* renamed from: a */
    public final void m14472a(Context context, String str, String str2, Bitmap bitmap) {
        OutputStream outputStream;
        File file;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver contentResolver = context.getContentResolver();
                Intrinsics.m3926b(contentResolver, "context.contentResolver");
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", "image/png");
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + ((Object) File.separator) + str2);
                Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                Intrinsics.m3934a(insert);
                outputStream = contentResolver.openOutputStream(insert);
                Intrinsics.m3934a(outputStream);
                Intrinsics.m3926b(outputStream, "resolver.openOutputStream(imageUri!!)!!");
                file = null;
            } else {
                String str3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString() + ((Object) File.separator) + str2;
                File file2 = new File(str3);
                if (!file2.exists()) {
                    file2.mkdir();
                }
                file = new File(str3, Intrinsics.m3930a(str, (Object) ".png"));
                outputStream = new FileOutputStream(file);
            }
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
            outputStream.flush();
            outputStream.close();
            if (file != null) {
                MediaScannerConnection.scanFile(context, new String[]{file.toString()}, null, null);
                Uri.fromFile(file);
            }
        } catch (Exception unused) {
        }
    }
}
