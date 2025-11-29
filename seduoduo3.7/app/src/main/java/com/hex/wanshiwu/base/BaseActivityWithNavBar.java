package com.hex.wanshiwu.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.util.StatusBarUtils;
import com.hex.wanshiwu.ui.CommonNavBar;
import java.io.File;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class BaseActivityWithNavBar extends BaseActivity {
    public static final int REQUEST_PICTURE_CODE = 103;

    /* renamed from: x */
    public CommonNavBar f28533x;

    /* renamed from: y */
    public LinearLayout f28534y;

    /* renamed from: z */
    public Uri f28535z;

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: b */
    public int mo14975b(int i) {
        if (i == -1) {
            return i;
        }
        this.f28533x = new CommonNavBar(this.f28529t);
        this.f28533x.setPadding(0, StatusBarUtils.m31509a(this), 0, 0);
        View inflate = View.inflate(this, i, null);
        this.f28534y = new LinearLayout(this.f28529t);
        this.f28534y.setOrientation(1);
        this.f28534y.addView(this.f28533x);
        this.f28534y.addView(inflate, new ViewGroup.LayoutParams(-1, -1));
        setAppBackground(this.f28534y);
        setContentView(this.f28534y);
        mo14859k();
        return 0;
    }

    public CommonNavBar getNavBar() {
        return this.f28533x;
    }

    /* renamed from: k */
    public abstract void mo14859k();

    public void reqPermissionCAMERA() {
        boolean z = getPackageManager().checkPermission("android.permission.CAMERA", this.f28529t.getPackageName()) == 0;
        if (Build.VERSION.SDK_INT >= 23 && !z) {
            ActivityCompat.m40347a(this, new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 123);
        }
    }

    public void setAppBackground(View view) {
        view.setBackgroundColor(ContextCompat.m40149a(this.f28529t, (int) R.color.comm_background_color));
    }

    public void takePhoto() {
        reqPermissionCAMERA();
        this.f28535z = Uri.fromFile(new File((Environment.getExternalStorageDirectory() + File.separator + Environment.DIRECTORY_PICTURES + File.separator) + ("IMG_" + ((Object) DateFormat.format("yyyyMMdd_hhmmss", Calendar.getInstance(Locale.CHINA))) + ".jpg")));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", this.f28535z);
        Intent createChooser = Intent.createChooser(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), "请选择图片");
        createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Parcelable[]{intent});
        startActivityForResult(createChooser, 103);
    }
}
