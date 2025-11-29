package com.zhihu.matisse.internal.entity;

import android.content.Context;
import android.support.p019v4.app.FragmentActivity;
import android.widget.Toast;
import com.zhihu.matisse.internal.p456ui.widget.IncapableDialog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.zhihu.matisse.internal.entity.b */
/* loaded from: classes5.dex */
public class C17400b {

    /* renamed from: a */
    public static final int f55246a = 0;

    /* renamed from: b */
    public static final int f55247b = 1;

    /* renamed from: c */
    public static final int f55248c = 2;

    /* renamed from: d */
    private int f55249d;

    /* renamed from: e */
    private String f55250e;

    /* renamed from: f */
    private String f55251f;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.zhihu.matisse.internal.entity.b$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC17401a {
    }

    public C17400b(String str) {
        this.f55249d = 0;
        this.f55251f = str;
    }

    public C17400b(String str, String str2) {
        this.f55249d = 0;
        this.f55250e = str;
        this.f55251f = str2;
    }

    public C17400b(int i, String str) {
        this.f55249d = 0;
        this.f55249d = i;
        this.f55251f = str;
    }

    public C17400b(int i, String str, String str2) {
        this.f55249d = 0;
        this.f55249d = i;
        this.f55250e = str;
        this.f55251f = str2;
    }

    /* renamed from: a */
    public static void m18421a(Context context, C17400b bVar) {
        if (bVar != null) {
            int i = bVar.f55249d;
            if (i == 1) {
                IncapableDialog.m18321a(bVar.f55250e, bVar.f55251f).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
            } else if (i != 2) {
                Toast.makeText(context, bVar.f55251f, 0).show();
            }
        }
    }
}
