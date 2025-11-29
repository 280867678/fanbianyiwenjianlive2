package com.bilibili.boxing.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public class CameraPickerHelper {

    /* renamed from: a */
    public static final int f12064a = 8193;

    /* renamed from: b */
    private static final int f12065b = 4194304;

    /* renamed from: c */
    private static final String f12066c = "com.bilibili.boxing.utils.CameraPickerHelper.saved_state";

    /* renamed from: d */
    private String f12067d;

    /* renamed from: e */
    private File f12068e;

    /* renamed from: f */
    private AbstractC1822a f12069f;

    /* renamed from: com.bilibili.boxing.utils.CameraPickerHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC1822a {
        /* renamed from: a */
        void mo31737a(@NonNull CameraPickerHelper cameraPickerHelper);

        /* renamed from: b */
        void mo31736b(@NonNull CameraPickerHelper cameraPickerHelper);
    }

    public CameraPickerHelper(@Nullable Bundle bundle) {
        SavedState savedState;
        if (bundle != null && (savedState = (SavedState) bundle.getParcelable(f12066c)) != null) {
            this.f12068e = savedState.f12073a;
            this.f12067d = savedState.f12074b;
        }
    }

    /* renamed from: a */
    public void m31752a(AbstractC1822a aVar) {
        this.f12069f = aVar;
    }

    /* renamed from: a */
    public void m31753a(Bundle bundle) {
        SavedState savedState = new SavedState();
        savedState.f12073a = this.f12068e;
        savedState.f12074b = this.f12067d;
        bundle.putParcelable(f12066c, savedState);
    }

    /* renamed from: a */
    public void m31756a(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT < 23 || !m31748b(activity, fragment, str)) {
            FutureTask<Boolean> a = BoxingExecutor.m31735a().m31733a(new Callable<Boolean>() { // from class: com.bilibili.boxing.utils.CameraPickerHelper.1
                /* renamed from: a */
                public Boolean call() throws Exception {
                    try {
                        Camera.open().release();
                        return true;
                    } catch (Exception unused) {
                        BoxingLog.m31721a("camera is not available.");
                        return false;
                    }
                }
            });
            if (a != null) {
                try {
                    if (a.get().booleanValue()) {
                        m31755a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", f12064a);
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    m31746d();
                    return;
                }
            }
            m31746d();
        }
    }

    /* renamed from: b */
    private boolean m31748b(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        try {
            m31755a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", f12064a);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private void m31747c() {
        AbstractC1822a aVar = this.f12069f;
        if (aVar != null) {
            aVar.mo31737a(this);
        }
    }

    /* renamed from: d */
    private void m31746d() {
        AbstractC1822a aVar = this.f12069f;
        if (aVar != null) {
            aVar.mo31736b(this);
        }
    }

    /* renamed from: a */
    private void m31757a(Activity activity, Fragment fragment, Intent intent, int i) throws ActivityNotFoundException {
        if (fragment == null) {
            activity.startActivityForResult(intent, i);
        } else {
            fragment.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    private void m31755a(Activity activity, Fragment fragment, String str, String str2, int i) {
        String b = BoxingFileHelper.m31723b(str);
        try {
            if (BoxingFileHelper.m31724a(b)) {
                this.f12068e = new File(b, System.currentTimeMillis() + ".jpg");
                this.f12067d = this.f12068e.getPath();
                Intent intent = new Intent(str2);
                intent.putExtra("output", m31754a(activity.getApplicationContext(), this.f12068e));
                try {
                    m31757a(activity, fragment, intent, i);
                } catch (ActivityNotFoundException unused) {
                    m31746d();
                }
            }
        } catch (InterruptedException | ExecutionException unused2) {
            BoxingLog.m31721a("create file" + b + " error.");
        }
    }

    /* renamed from: a */
    private Uri m31754a(@NonNull Context context, @NonNull File file) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.m39753a(context, context.getApplicationContext().getPackageName() + ".file.provider", this.f12068e);
    }

    /* renamed from: a */
    public String m31760a() {
        return this.f12067d;
    }

    /* renamed from: a */
    public boolean m31758a(int i, final int i2) {
        if (i != 8193) {
            return false;
        }
        if (i2 != -1) {
            m31746d();
            return false;
        }
        FutureTask<Boolean> a = BoxingExecutor.m31735a().m31733a(new Callable<Boolean>() { // from class: com.bilibili.boxing.utils.CameraPickerHelper.2
            /* renamed from: a */
            public Boolean call() throws Exception {
                return Boolean.valueOf(CameraPickerHelper.this.m31759a(i2));
            }
        });
        if (a != null) {
            try {
                if (a.get().booleanValue()) {
                    m31747c();
                    return true;
                }
            } catch (InterruptedException | ExecutionException unused) {
                m31746d();
                return true;
            }
        }
        m31746d();
        return true;
    }

    /* renamed from: a */
    private boolean m31750a(File file) throws IOException {
        Throwable th;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (file == null || !file.exists()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            int b = BoxingExifHelper.m31728b(file.getAbsolutePath());
            if (b == 0) {
                return true;
            }
            int i = file.length() >= 4194304 ? 90 : 100;
            Matrix matrix = new Matrix();
            matrix.postRotate(b);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            bitmap2 = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            try {
                bitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, false);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream2);
                        fileOutputStream2.flush();
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused) {
                            BoxingLog.m31721a("IOException when output stream closing!");
                        }
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                                BoxingLog.m31721a("IOException when output stream closing!");
                            }
                        }
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                bitmap = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bitmap2 = null;
            bitmap = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m31759a(int i) throws IOException {
        return i == -1 && m31750a(this.f12068e);
    }

    /* renamed from: b */
    public void m31749b() {
        this.f12068e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.bilibili.boxing.utils.CameraPickerHelper.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        private File f12073a;

        /* renamed from: b */
        private String f12074b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeSerializable(this.f12073a);
            parcel.writeString(this.f12074b);
        }

        SavedState(Parcel parcel) {
            this.f12073a = (File) parcel.readSerializable();
            this.f12074b = parcel.readString();
        }
    }
}
