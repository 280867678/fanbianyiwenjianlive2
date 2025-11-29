package com.monter.changeavaterview;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.Utils;
import java.io.File;

/* renamed from: com.monter.changeavaterview.d */
/* loaded from: classes2.dex */
public class PhotoUtils {

    /* renamed from: a */
    public static final int f26238a = 2;

    /* renamed from: b */
    public static final int f26239b = 3;

    /* renamed from: c */
    public static final int f26240c = 4;

    /* renamed from: d */
    public static final String f26241d = "crop_file.jpg";

    /* renamed from: e */
    private final String f26242e = PhotoUtils.class.getSimpleName();

    /* renamed from: f */
    private AbstractC4652a f26243f;

    /* compiled from: PhotoUtils.java */
    /* renamed from: com.monter.changeavaterview.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4652a {
        /* renamed from: a */
        void mo10065a();

        /* renamed from: a */
        void mo10064a(Uri uri);
    }

    public PhotoUtils(AbstractC4652a aVar) {
        this.f26243f = aVar;
    }

    /* renamed from: a */
    public void m10081a(Activity activity) {
        try {
            m10077a(m10069c(activity));
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", m10069c(activity));
            if (m10079a(activity, intent)) {
                activity.startActivityForResult(intent, 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m10076a(Fragment fragment) {
        try {
            m10077a(m10069c(fragment.getActivity()));
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", m10069c(fragment.getActivity()));
            if (m10079a(fragment.getActivity(), intent)) {
                fragment.startActivityForResult(intent, 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public void m10071b(Activity activity) {
        try {
            m10077a(m10072b());
            Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            if (m10079a(activity, intent)) {
                activity.startActivityForResult(intent, 4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public void m10070b(Fragment fragment) {
        try {
            m10077a(m10072b());
            Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            if (m10079a(fragment.getActivity(), intent)) {
                fragment.startActivityForResult(intent, 4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private Uri m10069c(Activity activity) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(Environment.getExternalStorageDirectory()).buildUpon().appendPath(f26241d).build();
        }
        String str = activity.getApplicationContext().getPackageName() + ".apkdownload";
        return FileProvider.m35956a(Utils.m27424a(), str, new File(Environment.getExternalStorageDirectory().getPath() + File.separator + f26241d));
    }

    /* renamed from: b */
    private Uri m10072b() {
        return Uri.fromFile(Environment.getExternalStorageDirectory()).buildUpon().appendPath(f26241d).build();
    }

    /* renamed from: a */
    protected boolean m10079a(Activity activity, Intent intent) {
        return activity.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    private boolean m10078a(Activity activity, Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        intent.putExtra("outputX", 200);
        intent.putExtra("outputY", 200);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("output", m10072b());
        if (!m10079a(activity, intent)) {
            return false;
        }
        try {
            activity.startActivityForResult(intent, 2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private boolean m10074a(Fragment fragment, Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        intent.putExtra("outputX", 200);
        intent.putExtra("outputY", 200);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("output", m10072b());
        if (!m10079a(fragment.getActivity(), intent)) {
            return false;
        }
        try {
            fragment.startActivityForResult(intent, 2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public void m10080a(Activity activity, int i, int i2, Intent intent) {
        if (this.f26243f == null) {
            Log.e(this.f26242e, "onPhotoResultListener is not null");
            return;
        }
        switch (i) {
            case 2:
                if (i2 == -1 && new File(m10072b().getPath()).exists()) {
                    this.f26243f.mo10064a(m10072b());
                    return;
                }
                return;
            case 3:
                if (new File(m10072b().getPath()).exists() && !m10078a(activity, m10069c(activity))) {
                    this.f26243f.mo10065a();
                    return;
                }
                return;
            case 4:
                if (intent == null || intent.getData() == null || !m10078a(activity, intent.getData())) {
                    this.f26243f.mo10065a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m10075a(Fragment fragment, int i, int i2, Intent intent) {
        if (this.f26243f == null) {
            Log.e(this.f26242e, "onPhotoResultListener is not null");
            return;
        }
        switch (i) {
            case 2:
                if (i2 == -1 && new File(m10072b().getPath()).exists()) {
                    this.f26243f.mo10064a(m10072b());
                    return;
                }
                return;
            case 3:
                if (new File(m10072b().getPath()).exists() && !m10074a(fragment, m10069c(fragment.getActivity()))) {
                    this.f26243f.mo10065a();
                    return;
                }
                return;
            case 4:
                if (intent == null || intent.getData() == null || !m10074a(fragment, intent.getData())) {
                    this.f26243f.mo10065a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public boolean m10077a(Uri uri) {
        if (uri == null) {
            return false;
        }
        File file = new File(uri.getPath());
        if (file.exists()) {
            boolean delete = file.delete();
            if (delete) {
                Log.i(this.f26242e, "Cached crop file cleared.");
            } else {
                Log.e(this.f26242e, "Failed to clear cached crop file.");
            }
            return delete;
        }
        Log.w(this.f26242e, "Trying to clear cached crop file but it does not exist.");
        return false;
    }

    /* renamed from: a */
    public AbstractC4652a m10082a() {
        return this.f26243f;
    }

    /* renamed from: a */
    public void m10073a(AbstractC4652a aVar) {
        this.f26243f = aVar;
    }
}
