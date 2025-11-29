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
    public static final int f10546a = 8193;

    /* renamed from: b */
    private static final int f10547b = 4194304;

    /* renamed from: c */
    private static final String f10548c = "com.bilibili.boxing.utils.CameraPickerHelper.saved_state";

    /* renamed from: d */
    private String f10549d;

    /* renamed from: e */
    private File f10550e;

    /* renamed from: f */
    private AbstractC1610a f10551f;

    /* renamed from: com.bilibili.boxing.utils.CameraPickerHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC1610a {
        /* renamed from: a */
        void mo27858a(@NonNull CameraPickerHelper cameraPickerHelper);

        /* renamed from: b */
        void mo27857b(@NonNull CameraPickerHelper cameraPickerHelper);
    }

    public CameraPickerHelper(@Nullable Bundle bundle) {
        SavedState savedState;
        if (bundle != null && (savedState = (SavedState) bundle.getParcelable(f10548c)) != null) {
            this.f10550e = savedState.f10555a;
            this.f10549d = savedState.f10556b;
        }
    }

    /* renamed from: a */
    public void m27873a(AbstractC1610a aVar) {
        this.f10551f = aVar;
    }

    /* renamed from: a */
    public void m27874a(Bundle bundle) {
        SavedState savedState = new SavedState();
        savedState.f10555a = this.f10550e;
        savedState.f10556b = this.f10549d;
        bundle.putParcelable(f10548c, savedState);
    }

    /* renamed from: a */
    public void m27877a(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT < 23 || !m27869b(activity, fragment, str)) {
            FutureTask<Boolean> a = BoxingExecutor.m27856a().m27854a(new Callable<Boolean>() { // from class: com.bilibili.boxing.utils.CameraPickerHelper.1
                /* renamed from: a */
                public Boolean call() throws Exception {
                    try {
                        Camera.open().release();
                        return true;
                    } catch (Exception unused) {
                        BoxingLog.m27842a("camera is not available.");
                        return false;
                    }
                }
            });
            if (a != null) {
                try {
                    if (a.get().booleanValue()) {
                        m27876a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", f10546a);
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    m27867d();
                    return;
                }
            }
            m27867d();
        }
    }

    /* renamed from: b */
    private boolean m27869b(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        try {
            m27876a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", f10546a);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private void m27868c() {
        AbstractC1610a aVar = this.f10551f;
        if (aVar != null) {
            aVar.mo27858a(this);
        }
    }

    /* renamed from: d */
    private void m27867d() {
        AbstractC1610a aVar = this.f10551f;
        if (aVar != null) {
            aVar.mo27857b(this);
        }
    }

    /* renamed from: a */
    private void m27878a(Activity activity, Fragment fragment, Intent intent, int i) throws ActivityNotFoundException {
        if (fragment == null) {
            activity.startActivityForResult(intent, i);
        } else {
            fragment.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    private void m27876a(Activity activity, Fragment fragment, String str, String str2, int i) {
        String b = BoxingFileHelper.m27844b(str);
        try {
            if (BoxingFileHelper.m27845a(b)) {
                this.f10550e = new File(b, System.currentTimeMillis() + ".jpg");
                this.f10549d = this.f10550e.getPath();
                Intent intent = new Intent(str2);
                intent.putExtra("output", m27875a(activity.getApplicationContext(), this.f10550e));
                try {
                    m27878a(activity, fragment, intent, i);
                } catch (ActivityNotFoundException unused) {
                    m27867d();
                }
            }
        } catch (InterruptedException | ExecutionException unused2) {
            BoxingLog.m27842a("create file" + b + " error.");
        }
    }

    /* renamed from: a */
    private Uri m27875a(@NonNull Context context, @NonNull File file) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.m35956a(context, context.getApplicationContext().getPackageName() + ".file.provider", this.f10550e);
    }

    /* renamed from: a */
    public String m27881a() {
        return this.f10549d;
    }

    /* renamed from: a */
    public boolean m27879a(int i, final int i2) {
        if (i != 8193) {
            return false;
        }
        if (i2 != -1) {
            m27867d();
            return false;
        }
        FutureTask<Boolean> a = BoxingExecutor.m27856a().m27854a(new Callable<Boolean>() { // from class: com.bilibili.boxing.utils.CameraPickerHelper.2
            /* renamed from: a */
            public Boolean call() throws Exception {
                return Boolean.valueOf(CameraPickerHelper.this.m27880a(i2));
            }
        });
        if (a != null) {
            try {
                if (a.get().booleanValue()) {
                    m27868c();
                    return true;
                }
            } catch (InterruptedException | ExecutionException unused) {
                m27867d();
                return true;
            }
        }
        m27867d();
        return true;
    }

    /* renamed from: a */
    private boolean m27871a(File file) throws IOException {
        Throwable th;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (file == null || !file.exists()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            int b = BoxingExifHelper.m27849b(file.getAbsolutePath());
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
                            BoxingLog.m27842a("IOException when output stream closing!");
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
                                BoxingLog.m27842a("IOException when output stream closing!");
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
    public boolean m27880a(int i) throws IOException {
        return i == -1 && m27871a(this.f10550e);
    }

    /* renamed from: b */
    public void m27870b() {
        this.f10550e = null;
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
        private File f10555a;

        /* renamed from: b */
        private String f10556b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeSerializable(this.f10555a);
            parcel.writeString(this.f10556b);
        }

        SavedState(Parcel parcel) {
            this.f10555a = (File) parcel.readSerializable();
            this.f10556b = parcel.readString();
        }
    }
}
