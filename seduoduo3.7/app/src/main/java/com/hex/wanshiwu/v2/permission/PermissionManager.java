package com.hex.wanshiwu.v2.permission;

import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.fanchen.imovie.dialog.PermissionDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: com.hex.wanshiwu.v2.permission.PermissionManager */
/* loaded from: classes2.dex */
public class PermissionManager {

    /* renamed from: a */
    public WeakReference<AppCompatActivity> f32214a;

    /* renamed from: b */
    public CheckListener f32215b;

    /* renamed from: c */
    public View.OnClickListener f32216c = new View.OnClickListener() { // from class: com.hex.wanshiwu.v2.permission.PermissionManager.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String[] a = PermissionManager.this.m9157a();
            if (a != null && a.length > 0 && Build.VERSION.SDK_INT >= 23) {
                ((AppCompatActivity) PermissionManager.this.f32214a.get()).requestPermissions(a, 1024);
            }
        }
    };

    /* renamed from: com.hex.wanshiwu.v2.permission.PermissionManager$CheckListener */
    /* loaded from: classes2.dex */
    public interface CheckListener {
        /* renamed from: a */
        void mo8937a();

        /* renamed from: b */
        void mo8936b();
    }

    public PermissionManager(AppCompatActivity appCompatActivity, CheckListener checkListener) {
        this.f32214a = new WeakReference<>(appCompatActivity);
        this.f32215b = checkListener;
    }

    /* renamed from: a */
    public void m9156a(int i, String[] strArr, int[] iArr) {
        if (i != 1024 || !m9154a(iArr)) {
            this.f32215b.mo8937a();
        } else {
            this.f32215b.mo8936b();
        }
    }

    /* renamed from: b */
    public void m9153b() {
        if (Build.VERSION.SDK_INT < 23) {
            this.f32215b.mo8936b();
            return;
        }
        String[] a = m9157a();
        if (a == null || a.length == 0) {
            this.f32215b.mo8936b();
        } else {
            new PermissionDialog(this.f32214a.get()).m31581a(this.f32216c).show();
        }
    }

    /* renamed from: a */
    public final boolean m9154a(int[] iArr) {
        if (!(iArr == null || iArr.length == 0)) {
            for (int i : iArr) {
                if (i == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final String[] m9157a() {
        ArrayList arrayList = new ArrayList();
        if (ContextCompat.m40146a(this.f32214a.get(), "android.permission.READ_PHONE_STATE") != 0) {
            arrayList.add("android.permission.READ_PHONE_STATE");
        }
        if (ContextCompat.m40146a(this.f32214a.get(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
