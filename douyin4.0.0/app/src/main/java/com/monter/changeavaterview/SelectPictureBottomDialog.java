package com.monter.changeavaterview;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.monter.changeavaterview.PhotoUtils;
import java.util.List;

/* renamed from: com.monter.changeavaterview.e */
/* loaded from: classes2.dex */
public class SelectPictureBottomDialog extends BaseBottomDialog {

    /* renamed from: b */
    private static AbstractC5051b f28432b;

    /* renamed from: a */
    private PhotoUtils f28433a;

    /* renamed from: c */
    private int f28434c = 1;

    /* renamed from: d */
    private int f28435d = 1;

    /* renamed from: e */
    private int f28436e = 200;

    /* renamed from: f */
    private int f28437f = 200;

    /* compiled from: SelectPictureBottomDialog.java */
    /* renamed from: com.monter.changeavaterview.e$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5051b {
        /* renamed from: a */
        void mo7562a(Uri uri);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28434c = arguments.getInt("aspectX");
            this.f28435d = arguments.getInt("aspectY");
            this.f28436e = arguments.getInt("outputX");
            this.f28437f = arguments.getInt("outputY");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(C5036R.C5039layout.dialog_select_picture, (ViewGroup) null);
        inflate.findViewById(C5036R.C5038id.btn_take_picture).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PermissionUtils.m30623b(PermissionConstants.f12241i, PermissionConstants.f12234b).m30641a(new PermissionUtils.AbstractC1921b() { // from class: com.monter.changeavaterview.e.1.2
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
                    public void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
                        aVar.mo30608a(true);
                    }
                }).m30642a(new PermissionUtils.AbstractC1920a() { // from class: com.monter.changeavaterview.e.1.1
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
                    public void onGranted(List<String> list) {
                        SelectPictureBottomDialog.this.f28433a.m12487a(SelectPictureBottomDialog.this);
                    }

                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
                    public void onDenied(List<String> list, List<String> list2) {
                        ToastUtils.m30055a("权限被拒绝！");
                    }
                }).m30615e();
            }
        });
        inflate.findViewById(C5036R.C5038id.btn_album).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PermissionUtils.m30623b(PermissionConstants.f12241i).m30641a(new PermissionUtils.AbstractC1921b() { // from class: com.monter.changeavaterview.e.2.2
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
                    public void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
                        aVar.mo30608a(true);
                    }
                }).m30642a(new PermissionUtils.AbstractC1920a() { // from class: com.monter.changeavaterview.e.2.1
                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
                    public void onGranted(List<String> list) {
                        SelectPictureBottomDialog.this.f28433a.m12481b(SelectPictureBottomDialog.this);
                    }

                    @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
                    public void onDenied(List<String> list, List<String> list2) {
                        ToastUtils.m30055a("权限被拒绝！");
                    }
                }).m30615e();
            }
        });
        inflate.findViewById(C5036R.C5038id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.monter.changeavaterview.e.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectPictureBottomDialog.this.dismiss();
            }
        });
        this.f28433a = new PhotoUtils(new PhotoUtils.AbstractC5041a() { // from class: com.monter.changeavaterview.e.4
            @Override // com.monter.changeavaterview.PhotoUtils.AbstractC5041a
            /* renamed from: a */
            public void mo12475a(Uri uri) {
                if (SelectPictureBottomDialog.f28432b != null) {
                    SelectPictureBottomDialog.f28432b.mo7562a(uri);
                }
                SelectPictureBottomDialog.this.dismiss();
            }

            @Override // com.monter.changeavaterview.PhotoUtils.AbstractC5041a
            /* renamed from: a */
            public void mo12476a() {
                SelectPictureBottomDialog.this.dismiss();
            }
        });
        this.f28433a.m12493a(this.f28434c, this.f28435d, this.f28436e, this.f28437f);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        switch (i) {
            case 2:
            case 3:
            case 4:
                this.f28433a.m12486a(this, i, i2, intent);
                return;
            default:
                return;
        }
    }

    /* compiled from: SelectPictureBottomDialog.java */
    /* renamed from: com.monter.changeavaterview.e$a */
    /* loaded from: classes2.dex */
    public static class C5050a {

        /* renamed from: a */
        private int f28446a = 1;

        /* renamed from: b */
        private int f28447b = 1;

        /* renamed from: c */
        private int f28448c = 200;

        /* renamed from: d */
        private int f28449d = 200;

        /* renamed from: a */
        public void m12472a(AbstractC5051b bVar) {
            AbstractC5051b unused = SelectPictureBottomDialog.f28432b = bVar;
        }

        /* renamed from: a */
        public C5050a m12473a(int i, int i2, int i3, int i4) {
            this.f28446a = i;
            this.f28447b = i2;
            this.f28448c = i3;
            this.f28449d = i4;
            return this;
        }

        /* renamed from: a */
        public SelectPictureBottomDialog m12474a() {
            return m12471b();
        }

        /* renamed from: b */
        protected SelectPictureBottomDialog m12471b() {
            SelectPictureBottomDialog eVar = new SelectPictureBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("aspectX", this.f28446a);
            bundle.putInt("aspectY", this.f28447b);
            bundle.putInt("outputX", this.f28448c);
            bundle.putInt("outputY", this.f28449d);
            eVar.setArguments(bundle);
            return eVar;
        }
    }
}
