package com.monter.changeavaterview;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.monter.changeavaterview.PhotoUtils;
import java.util.List;

/* renamed from: com.monter.changeavaterview.e */
/* loaded from: classes2.dex */
public class SelectPictureBottomDialog extends BaseBottomDialog {

    /* renamed from: b */
    private static AbstractC4662b f26244b;

    /* renamed from: a */
    private PhotoUtils f26245a;

    /* compiled from: SelectPictureBottomDialog.java */
    /* renamed from: com.monter.changeavaterview.e$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4662b {
        /* renamed from: a */
        void mo8595a(Uri uri);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(C4647R.C4650layout.dialog_select_picture, (ViewGroup) null);
        inflate.findViewById(C4647R.C4649id.btn_take_picture).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PermissionUtils.m27554b("android.permission-group.STORAGE", "android.permission-group.CAMERA").m27568a(new PermissionUtils.AbstractC1657b() { // from class: com.monter.changeavaterview.e.1.2
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b
                    public void rationale(PermissionUtils.AbstractC1657b.AbstractC1658a aVar) {
                        aVar.mo27536a(true);
                    }
                }).m27569a(new PermissionUtils.AbstractC1656a() { // from class: com.monter.changeavaterview.e.1.1
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
                    public void onGranted(List<String> list) {
                        SelectPictureBottomDialog.this.f26245a.m10076a(SelectPictureBottomDialog.this);
                    }

                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
                    public void onDenied(List<String> list, List<String> list2) {
                        ToastUtils.m26597a("权限被拒绝！");
                    }
                }).m27544e();
            }
        });
        inflate.findViewById(C4647R.C4649id.btn_album).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PermissionUtils.m27554b("android.permission-group.STORAGE").m27568a(new PermissionUtils.AbstractC1657b() { // from class: com.monter.changeavaterview.e.2.2
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b
                    public void rationale(PermissionUtils.AbstractC1657b.AbstractC1658a aVar) {
                        aVar.mo27536a(true);
                    }
                }).m27569a(new PermissionUtils.AbstractC1656a() { // from class: com.monter.changeavaterview.e.2.1
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
                    public void onGranted(List<String> list) {
                        SelectPictureBottomDialog.this.f26245a.m10070b(SelectPictureBottomDialog.this);
                    }

                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
                    public void onDenied(List<String> list, List<String> list2) {
                        ToastUtils.m26597a("权限被拒绝！");
                    }
                }).m27544e();
            }
        });
        inflate.findViewById(C4647R.C4649id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectPictureBottomDialog.this.dismiss();
            }
        });
        this.f26245a = new PhotoUtils(new PhotoUtils.AbstractC4652a() { // from class: com.monter.changeavaterview.e.4
            @Override // com.monter.changeavaterview.PhotoUtils.AbstractC4652a
            /* renamed from: a */
            public void mo10064a(Uri uri) {
                if (SelectPictureBottomDialog.f26244b != null) {
                    SelectPictureBottomDialog.f26244b.mo8595a(uri);
                }
                SelectPictureBottomDialog.this.dismiss();
            }

            @Override // com.monter.changeavaterview.PhotoUtils.AbstractC4652a
            /* renamed from: a */
            public void mo10065a() {
                SelectPictureBottomDialog.this.dismiss();
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        switch (i) {
            case 2:
            case 3:
            case 4:
                this.f26245a.m10075a(this, i, i2, intent);
                return;
            default:
                return;
        }
    }

    /* compiled from: SelectPictureBottomDialog.java */
    /* renamed from: com.monter.changeavaterview.e$a */
    /* loaded from: classes2.dex */
    public static class C4661a {
        /* renamed from: a */
        public void m10062a(AbstractC4662b bVar) {
            AbstractC4662b unused = SelectPictureBottomDialog.f26244b = bVar;
        }

        /* renamed from: a */
        public SelectPictureBottomDialog m10063a() {
            return m10061b();
        }

        /* renamed from: b */
        protected SelectPictureBottomDialog m10061b() {
            return new SelectPictureBottomDialog();
        }
    }
}
