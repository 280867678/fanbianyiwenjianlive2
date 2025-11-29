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
import com.blankj.utilcode.util.C1973bg;
import java.io.File;

/* renamed from: com.monter.changeavaterview.d */
/* loaded from: classes2.dex */
public class PhotoUtils {

    /* renamed from: a */
    public static final int f28422a = 2;

    /* renamed from: b */
    public static final int f28423b = 3;

    /* renamed from: c */
    public static final int f28424c = 4;

    /* renamed from: d */
    public static final String f28425d = "crop_file.jpg";

    /* renamed from: f */
    private AbstractC5041a f28427f;

    /* renamed from: e */
    private final String f28426e = PhotoUtils.class.getSimpleName();

    /* renamed from: g */
    private int f28428g = 1;

    /* renamed from: h */
    private int f28429h = 1;

    /* renamed from: i */
    private int f28430i = 200;

    /* renamed from: j */
    private int f28431j = 200;

    /* compiled from: PhotoUtils.java */
    /* renamed from: com.monter.changeavaterview.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5041a {
        /* renamed from: a */
        void mo12476a();

        /* renamed from: a */
        void mo12475a(Uri uri);
    }

    public PhotoUtils(AbstractC5041a aVar) {
        this.f28427f = aVar;
    }

    /* renamed from: a */
    public void m12493a(int i, int i2, int i3, int i4) {
        this.f28428g = i;
        this.f28429h = i2;
        this.f28430i = i3;
        this.f28431j = i4;
    }

    /* renamed from: a */
    public void m12492a(Activity activity) {
        try {
            m12488a(m12480c(activity));
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", m12480c(activity));
            if (m12490a(activity, intent)) {
                activity.startActivityForResult(intent, 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m12487a(Fragment fragment) {
        try {
            m12488a(m12480c(fragment.getActivity()));
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", m12480c(fragment.getActivity()));
            if (m12490a(fragment.getActivity(), intent)) {
                fragment.startActivityForResult(intent, 3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public void m12482b(Activity activity) {
        try {
            m12488a(m12483b());
            Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            if (m12490a(activity, intent)) {
                activity.startActivityForResult(intent, 4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b */
    public void m12481b(Fragment fragment) {
        try {
            m12488a(m12483b());
            Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            if (m12490a(fragment.getActivity(), intent)) {
                fragment.startActivityForResult(intent, 4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private Uri m12480c(Activity activity) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(Environment.getExternalStorageDirectory()).buildUpon().appendPath(f28425d).build();
        }
        String str = activity.getApplicationContext().getPackageName() + ".apkdownload";
        return FileProvider.m39753a(C1973bg.m29992a(), str, new File(Environment.getExternalStorageDirectory().getPath() + File.separator + f28425d));
    }

    /* renamed from: b */
    private Uri m12483b() {
        return Uri.fromFile(Environment.getExternalStorageDirectory()).buildUpon().appendPath(f28425d).build();
    }

    /* renamed from: a */
    protected boolean m12490a(Activity activity, Intent intent) {
        return activity.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    private boolean m12489a(Activity activity, Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.putExtra("aspectX", this.f28428g);
        intent.putExtra("aspectY", this.f28429h);
        intent.putExtra("outputX", this.f28430i);
        intent.putExtra("outputY", this.f28431j);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("output", m12483b());
        if (!m12490a(activity, intent)) {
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
    private boolean m12485a(Fragment fragment, Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.putExtra("aspectX", this.f28428g);
        intent.putExtra("aspectY", this.f28429h);
        intent.putExtra("outputX", this.f28430i);
        intent.putExtra("outputY", this.f28431j);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("output", m12483b());
        if (!m12490a(fragment.getActivity(), intent)) {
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
    public void m12491a(Activity activity, int i, int i2, Intent intent) {
        if (this.f28427f == null) {
            Log.e(this.f28426e, "onPhotoResultListener is not null");
            return;
        }
        switch (i) {
            case 2:
                if (i2 == -1 && new File(m12483b().getPath()).exists()) {
                    this.f28427f.mo12475a(m12483b());
                    return;
                }
                return;
            case 3:
                if (new File(m12483b().getPath()).exists() && !m12489a(activity, m12480c(activity))) {
                    this.f28427f.mo12476a();
                    return;
                }
                return;
            case 4:
                if (intent == null || intent.getData() == null || !m12489a(activity, intent.getData())) {
                    this.f28427f.mo12476a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m12486a(Fragment fragment, int i, int i2, Intent intent) {
        if (this.f28427f == null) {
            Log.e(this.f28426e, "onPhotoResultListener is not null");
            return;
        }
        switch (i) {
            case 2:
                if (i2 == -1 && new File(m12483b().getPath()).exists()) {
                    this.f28427f.mo12475a(m12483b());
                    return;
                }
                return;
            case 3:
                if (new File(m12483b().getPath()).exists() && !m12485a(fragment, m12480c(fragment.getActivity()))) {
                    this.f28427f.mo12476a();
                    return;
                }
                return;
            case 4:
                if (intent == null || intent.getData() == null || !m12485a(fragment, intent.getData())) {
                    this.f28427f.mo12476a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public boolean m12488a(Uri uri) {
        if (uri == null) {
            return false;
        }
        File file = new File(uri.getPath());
        if (file.exists()) {
            boolean delete = file.delete();
            if (delete) {
                Log.i(this.f28426e, "Cached crop file cleared.");
            } else {
                Log.e(this.f28426e, "Failed to clear cached crop file.");
            }
            return delete;
        }
        Log.w(this.f28426e, "Trying to clear cached crop file but it does not exist.");
        return false;
    }

    /* renamed from: a */
    public AbstractC5041a m12494a() {
        return this.f28427f;
    }

    /* renamed from: a */
    public void m12484a(AbstractC5041a aVar) {
        this.f28427f = aVar;
    }
}
