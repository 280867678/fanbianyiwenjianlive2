package com.bilibili.boxing;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Boxing.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    public static final String f3345b = "com.bilibili.boxing.Boxing.selected_media";

    /* renamed from: c  reason: collision with root package name */
    public static final String f3346c = "com.bilibili.boxing.Boxing.album_id";

    /* renamed from: d  reason: collision with root package name */
    static final String f3347d = "com.bilibili.boxing.Boxing.config";
    static final String e = "com.bilibili.boxing.Boxing.result";
    static final String f = "com.bilibili.boxing.Boxing.start_pos";

    /* renamed from: a  reason: collision with root package name */
    private Intent f3348a = new Intent();

    /* compiled from: Boxing.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(Intent intent, @Nullable List<BaseMedia> list);
    }

    private b(BoxingConfig boxingConfig) {
        com.bilibili.boxing.g.b.b().a(boxingConfig);
    }

    @Nullable
    public static ArrayList<BaseMedia> a(Intent intent) {
        if (intent != null) {
            return intent.getParcelableArrayListExtra(e);
        }
        return null;
    }

    public static b b() {
        BoxingConfig a2 = com.bilibili.boxing.g.b.b().a();
        if (a2 == null) {
            a2 = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).v();
            com.bilibili.boxing.g.b.b().a(a2);
        }
        return new b(a2);
    }

    public static b c() {
        return new b(new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).v());
    }

    public static b a(BoxingConfig boxingConfig) {
        return new b(boxingConfig);
    }

    public static b a(BoxingConfig.Mode mode) {
        return new b(new BoxingConfig(mode));
    }

    public Intent a() {
        return this.f3348a;
    }

    public b a(Context context, Class<?> cls) {
        return a(context, cls, (ArrayList<? extends BaseMedia>) null);
    }

    public b a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList) {
        this.f3348a.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f3348a.putExtra(f3345b, arrayList);
        }
        return this;
    }

    public b a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i) {
        a(context, cls, arrayList, i, "");
        return this;
    }

    public b a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i, String str) {
        this.f3348a.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f3348a.putExtra(f3345b, arrayList);
        }
        if (i >= 0) {
            this.f3348a.putExtra(f, i);
        }
        if (str != null) {
            this.f3348a.putExtra(f3346c, str);
        }
        return this;
    }

    public void a(@NonNull Activity activity) {
        activity.startActivity(this.f3348a);
    }

    public void a(@NonNull Activity activity, BoxingConfig.ViewMode viewMode) {
        com.bilibili.boxing.g.b.b().a().a(viewMode);
        activity.startActivity(this.f3348a);
    }

    public void a(@NonNull Activity activity, int i) {
        activity.startActivityForResult(this.f3348a, i);
    }

    public void a(@NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(this.f3348a, i);
    }

    public void a(@NonNull Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        com.bilibili.boxing.g.b.b().a().a(viewMode);
        fragment.startActivityForResult(this.f3348a, i);
    }

    @TargetApi(11)
    public void a(@NonNull android.app.Fragment fragment, int i) {
        fragment.startActivityForResult(this.f3348a, i);
    }

    @TargetApi(11)
    public void a(@NonNull android.app.Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        com.bilibili.boxing.g.b.b().a().a(viewMode);
        fragment.startActivityForResult(this.f3348a, i);
    }

    public void a(@NonNull com.bilibili.boxing.a aVar, a aVar2) {
        aVar.a(new com.bilibili.boxing.h.b(aVar));
        aVar.a(aVar2);
    }
}
