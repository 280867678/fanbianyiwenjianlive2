package com.hex.wanshiwu.v2.share;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.aiyouni.sdd67.R;
import com.github.sumimakito.awesomeqr.AwesomeQrRenderer;
import com.github.sumimakito.awesomeqr.option.RenderOption;
import com.github.sumimakito.awesomeqr.option.logo.Logo;
import com.github.ybq.android.spinkit.SpinKitView;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.lody.virtual.remote.InstalledAppInfo;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: ShareFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.share.ShareFragment */
/* loaded from: classes2.dex */
public final class ShareFragment extends BaseFragment {
    @NotNull

    /* renamed from: da */
    public static final Companion f32272da = new Companion(null);
    @Nullable

    /* renamed from: ea */
    public Bitmap f32273ea;
    @Nullable

    /* renamed from: fa */
    public Bitmap f32274fa;
    @NotNull

    /* renamed from: ga */
    public final String f32275ga;

    /* compiled from: ShareFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.share.ShareFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ShareFragment m8950a() {
            return new ShareFragment();
        }
    }

    public ShareFragment() {
        String simpleName = ShareFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "ShareFragment::class.java.simpleName");
        this.f32275ga = simpleName;
    }

    /* renamed from: b */
    public static final void m8956b(ShareFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        String str = RouterUtil.f28739c.InviteUrl;
        Intrinsics.m3926b(str, "mReportData.InviteUrl");
        this$0.m8954c(str);
    }

    /* renamed from: c */
    public static final void m8955c(ShareFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((Button) (R == null ? null : R.findViewById(C5413R.C5417id.saveQRCode))).setEnabled(false);
        this$0.m8966La();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_share;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText("分享");
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.e.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShareFragment.m8958a(ShareFragment.this, view2);
            }
        });
        if (RouterUtil.f28739c == null) {
            ToastUtil.m8893a("获取二维码失败,请稍后");
            m38814Ca().finish();
            return;
        }
        m8965Ma();
        m8964Na();
        View R3 = m38794R();
        ((Button) (R3 == null ? null : R3.findViewById(C5413R.C5417id.saveLink))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.e.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShareFragment.m8956b(ShareFragment.this, view2);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.saveQRCode);
        }
        ((Button) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.e.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShareFragment.m8955c(ShareFragment.this, view2);
            }
        });
    }

    /* renamed from: La */
    public final void m8966La() {
        View R = m38794R();
        View view = null;
        ((SpinKitView) (R == null ? null : R.findViewById(C5413R.C5417id.loading_view))).setVisibility(0);
        if (this.f32274fa == null) {
            LayoutInflater w = m38688w();
            View R2 = m38794R();
            if (R2 != null) {
                view = R2.findViewById(C5413R.C5417id.root);
            }
            View view2 = w.inflate(R.layout.qr_share, (ViewGroup) view, false);
            ((ImageView) view2.findViewById(R.id.uiQRCode)).setImageBitmap(this.f32273ea);
            Intrinsics.m3926b(view2, "view");
            this.f32274fa = m8953e(view2);
            Context Ea = m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            Bitmap bitmap = this.f32274fa;
            Intrinsics.m3934a(bitmap);
            String SHARE_PREFIX = SpecificConfig.f28517j;
            Intrinsics.m3926b(SHARE_PREFIX, "SHARE_PREFIX");
            m8963a(Ea, bitmap, SHARE_PREFIX, Intrinsics.m3930a(SpecificConfig.f28517j, (Object) Long.valueOf(System.currentTimeMillis())));
            return;
        }
        View R3 = m38794R();
        ((SpinKitView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.loading_view))).setVisibility(8);
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.saveQRCode);
        }
        ((Button) view).setEnabled(true);
        ToastUtil.m8893a("二维码保存成功,请到相册中查看");
    }

    /* renamed from: Ma */
    public final void m8965Ma() {
        if (!RouterUtil.m14681d()) {
        }
    }

    /* renamed from: Na */
    public final void m8964Na() {
        Logo logo = new Logo(null, 0.0f, 0, 0, null, 31, null);
        logo.m31291a(BitmapFactory.decodeResource(m38807G(), R.drawable.ic_launcher));
        logo.m31292a(0.3f);
        logo.m31290a(new RectF(0.0f, 0.0f, 200.0f, 200.0f));
        RenderOption renderOption = new RenderOption();
        String str = RouterUtil.f28739c.InviteUrl;
        Intrinsics.m3926b(str, "mReportData.InviteUrl");
        renderOption.m31317a(str);
        renderOption.m31315b((int) SizeUtil.m14510a(200));
        renderOption.m31320a(0);
        renderOption.m31318a(logo);
        AwesomeQrRenderer.f13184a.m31332a(renderOption, new ShareFragment$generateQRCode$1(this), ShareFragment$generateQRCode$2.f32276b);
    }

    @NonNull
    @NotNull
    /* renamed from: e */
    public final Bitmap m8953e(@NonNull @NotNull View view) {
        Intrinsics.m3923c(view, "view");
        view.measure(View.MeasureSpec.makeMeasureSpec((int) SizeUtil.m14510a((int) MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec((int) SizeUtil.m14510a(480), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Drawable background = view.getBackground();
        Intrinsics.m3926b(background, "view.background");
        background.draw(canvas);
        view.draw(canvas);
        Intrinsics.m3926b(bitmap, "bitmap");
        return bitmap;
    }

    /* renamed from: a */
    public static final void m8958a(ShareFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: c */
    public final void m8954c(String str) {
        Object systemService = m38814Ca().getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", str));
            ToastUtil.m8893a("连接复制成功");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public final void m8963a(final Context context, final Bitmap bitmap, final String str, final String str2) {
        Single.m5658b(new Callable() { // from class: c.c.a.g.e.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ShareFragment.m8960a(ShareFragment.this, context, str2, str, bitmap);
            }
        }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5667a(new Consumer() { // from class: c.c.a.g.e.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ShareFragment.m8957a(ShareFragment.this, (Unit) obj);
            }
        });
    }

    /* renamed from: a */
    public static final Unit m8960a(ShareFragment this$0, Context context, String fileName, String folderName, Bitmap bitmap) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(context, "$context");
        Intrinsics.m3923c(fileName, "$fileName");
        Intrinsics.m3923c(folderName, "$folderName");
        Intrinsics.m3923c(bitmap, "$bitmap");
        this$0.m8962a(context, fileName, folderName, bitmap);
        return Unit.f40224a;
    }

    /* renamed from: a */
    public static final void m8957a(ShareFragment this$0, Unit unit) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        View view = null;
        ((SpinKitView) (R == null ? null : R.findViewById(C5413R.C5417id.loading_view))).setVisibility(8);
        View R2 = this$0.m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.saveQRCode);
        }
        ((Button) view).setEnabled(true);
        ToastUtil.m8893a("二维码保存成功,请到相册中查看");
    }

    /* renamed from: a */
    public final void m8962a(Context context, String str, String str2, Bitmap bitmap) {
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
