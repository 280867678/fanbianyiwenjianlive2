package com.bilibili.boxing;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.p125b.PickerPresenter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing.b */
/* loaded from: classes.dex */
public class Boxing {

    /* renamed from: a */
    public static final String f10405a = "com.bilibili.boxing.Boxing.selected_media";

    /* renamed from: b */
    public static final String f10406b = "com.bilibili.boxing.Boxing.album_id";

    /* renamed from: c */
    static final String f10407c = "com.bilibili.boxing.Boxing.config";

    /* renamed from: d */
    static final String f10408d = "com.bilibili.boxing.Boxing.result";

    /* renamed from: e */
    static final String f10409e = "com.bilibili.boxing.Boxing.start_pos";

    /* renamed from: f */
    private Intent f10410f = new Intent();

    /* compiled from: Boxing.java */
    /* renamed from: com.bilibili.boxing.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1588a {
        /* renamed from: a */
        void mo27793a(Intent intent, @Nullable List<BaseMedia> list);
    }

    private Boxing(BoxingConfig boxingConfig) {
        BoxingManager.m28020a().m28017a(boxingConfig);
    }

    @Nullable
    /* renamed from: a */
    public static ArrayList<BaseMedia> m28060a(Intent intent) {
        if (intent != null) {
            return intent.getParcelableArrayListExtra(f10408d);
        }
        return null;
    }

    /* renamed from: a */
    public static Boxing m28070a() {
        BoxingConfig b = BoxingManager.m28020a().m28016b();
        if (b == null) {
            b = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).m27965t();
            BoxingManager.m28020a().m28017a(b);
        }
        return new Boxing(b);
    }

    /* renamed from: a */
    public static Boxing m28055a(BoxingConfig boxingConfig) {
        return new Boxing(boxingConfig);
    }

    /* renamed from: a */
    public static Boxing m28056a(BoxingConfig.Mode mode) {
        return new Boxing(new BoxingConfig(mode));
    }

    /* renamed from: b */
    public static Boxing m28054b() {
        return new Boxing(new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).m27965t());
    }

    /* renamed from: c */
    public Intent m28053c() {
        return this.f10410f;
    }

    /* renamed from: a */
    public Boxing m28064a(Context context, Class<?> cls) {
        return m28063a(context, cls, (ArrayList<? extends BaseMedia>) null);
    }

    /* renamed from: a */
    public Boxing m28063a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList) {
        this.f10410f.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f10410f.putExtra(f10405a, arrayList);
        }
        return this;
    }

    /* renamed from: a */
    public Boxing m28062a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i) {
        m28061a(context, cls, arrayList, i, "");
        return this;
    }

    /* renamed from: a */
    public Boxing m28061a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i, String str) {
        this.f10410f.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f10410f.putExtra(f10405a, arrayList);
        }
        if (i >= 0) {
            this.f10410f.putExtra(f10409e, i);
        }
        if (str != null) {
            this.f10410f.putExtra(f10406b, str);
        }
        return this;
    }

    /* renamed from: a */
    public void m28069a(@NonNull Activity activity) {
        activity.startActivity(this.f10410f);
    }

    /* renamed from: a */
    public void m28067a(@NonNull Activity activity, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m28020a().m28016b().m27994a(viewMode);
        activity.startActivity(this.f10410f);
    }

    /* renamed from: a */
    public void m28068a(@NonNull Activity activity, int i) {
        activity.startActivityForResult(this.f10410f, i);
    }

    /* renamed from: a */
    public void m28059a(@NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(this.f10410f, i);
    }

    /* renamed from: a */
    public void m28058a(@NonNull Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m28020a().m28016b().m27994a(viewMode);
        fragment.startActivityForResult(this.f10410f, i);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m28066a(@NonNull android.app.Fragment fragment, int i) {
        fragment.startActivityForResult(this.f10410f, i);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m28065a(@NonNull android.app.Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m28020a().m28016b().m27994a(viewMode);
        fragment.startActivityForResult(this.f10410f, i);
    }

    /* renamed from: a */
    public void m28057a(@NonNull AbsBoxingViewFragment aVar, AbstractC1588a aVar2) {
        aVar.mo28052a(new PickerPresenter(aVar));
        aVar.m28081a(aVar2);
    }
}
