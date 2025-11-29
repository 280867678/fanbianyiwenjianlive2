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

    /* renamed from: d  reason: collision with root package name */
    private static final int f3385d = 4194304;
    public static final int e = 8193;
    private static final String f = "com.bilibili.boxing.utils.CameraPickerHelper.saved_state";

    /* renamed from: a  reason: collision with root package name */
    private String f3386a;

    /* renamed from: b  reason: collision with root package name */
    private File f3387b;

    /* renamed from: c  reason: collision with root package name */
    private c f3388c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        private File o0;
        private String p0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeSerializable(this.o0);
            parcel.writeString(this.p0);
        }

        SavedState(Parcel parcel) {
            this.o0 = (File) parcel.readSerializable();
            this.p0 = parcel.readString();
        }
    }

    /* loaded from: classes.dex */
    class a implements Callable<Boolean> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            try {
                Camera.open().release();
                return true;
            } catch (Exception unused) {
                d.a("camera is not available.");
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f3390a;

        b(int i) {
            this.f3390a = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return Boolean.valueOf(CameraPickerHelper.this.a(this.f3390a));
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(@NonNull CameraPickerHelper cameraPickerHelper);

        void b(@NonNull CameraPickerHelper cameraPickerHelper);
    }

    public CameraPickerHelper(@Nullable Bundle bundle) {
        SavedState savedState;
        if (bundle != null && (savedState = (SavedState) bundle.getParcelable(f)) != null) {
            this.f3387b = savedState.o0;
            this.f3386a = savedState.p0;
        }
    }

    private boolean b(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", e);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        return false;
    }

    private void c() {
        c cVar = this.f3388c;
        if (cVar != null) {
            cVar.a(this);
        }
    }

    private void d() {
        c cVar = this.f3388c;
        if (cVar != null) {
            cVar.b(this);
        }
    }

    public void a(c cVar) {
        this.f3388c = cVar;
    }

    public void a(Bundle bundle) {
        SavedState savedState = new SavedState();
        savedState.o0 = this.f3387b;
        savedState.p0 = this.f3386a;
        bundle.putParcelable(f, savedState);
    }

    public void b() {
        this.f3387b = null;
    }

    public void a(Activity activity, Fragment fragment, String str) {
        if (Build.VERSION.SDK_INT < 23 || !b(activity, fragment, str)) {
            FutureTask<Boolean> a2 = com.bilibili.boxing.utils.a.c().a(new a());
            if (a2 != null) {
                try {
                    if (a2.get().booleanValue()) {
                        a(activity, fragment, str, "android.media.action.IMAGE_CAPTURE", e);
                    }
                } catch (InterruptedException | ExecutionException unused) {
                    c();
                    return;
                }
            }
            c();
        }
    }

    private void a(Activity activity, Fragment fragment, Intent intent, int i) throws ActivityNotFoundException {
        if (fragment == null) {
            activity.startActivityForResult(intent, i);
        } else {
            fragment.startActivityForResult(intent, i);
        }
    }

    private void a(Activity activity, Fragment fragment, String str, String str2, int i) {
        String b2 = com.bilibili.boxing.utils.c.b(str);
        try {
            if (com.bilibili.boxing.utils.c.a(b2)) {
                this.f3387b = new File(b2, System.currentTimeMillis() + ".jpg");
                this.f3386a = this.f3387b.getPath();
                Intent intent = new Intent(str2);
                intent.putExtra("output", a(activity.getApplicationContext(), this.f3387b));
                try {
                    a(activity, fragment, intent, i);
                } catch (ActivityNotFoundException unused) {
                    c();
                }
            }
        } catch (InterruptedException | ExecutionException unused2) {
            d.a("create file" + b2 + " error.");
        }
    }

    private Uri a(@NonNull Context context, @NonNull File file) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.a(context, context.getApplicationContext().getPackageName() + ".file.provider", this.f3387b);
    }

    public String a() {
        return this.f3386a;
    }

    public boolean a(int i, int i2) {
        if (i != 8193) {
            return false;
        }
        if (i2 != -1) {
            c();
            return false;
        }
        FutureTask<Boolean> a2 = com.bilibili.boxing.utils.a.c().a(new b(i2));
        if (a2 != null) {
            try {
                if (a2.get().booleanValue()) {
                    d();
                    return true;
                }
            } catch (InterruptedException | ExecutionException unused) {
                c();
                return true;
            }
        }
        c();
        return true;
    }

    private boolean a(File file) throws IOException {
        Throwable th;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (file == null || !file.exists()) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            int a2 = com.bilibili.boxing.utils.b.a(file.getAbsolutePath());
            if (a2 == 0) {
                return true;
            }
            int i = file.length() >= 4194304 ? 90 : 100;
            Matrix matrix = new Matrix();
            matrix.postRotate(a2);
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
                            d.a("IOException when output stream closing!");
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
                                d.a("IOException when output stream closing!");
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
    public boolean a(int i) throws IOException {
        return i == -1 && a(this.f3387b);
    }
}
