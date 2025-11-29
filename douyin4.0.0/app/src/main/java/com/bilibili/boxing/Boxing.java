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
import com.bilibili.boxing.p132b.PickerPresenter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing.b */
/* loaded from: classes.dex */
public class Boxing {

    /* renamed from: a */
    public static final String f11935a = "com.bilibili.boxing.Boxing.selected_media";

    /* renamed from: b */
    public static final String f11936b = "com.bilibili.boxing.Boxing.album_id";

    /* renamed from: c */
    static final String f11937c = "com.bilibili.boxing.Boxing.config";

    /* renamed from: d */
    static final String f11938d = "com.bilibili.boxing.Boxing.result";

    /* renamed from: e */
    static final String f11939e = "com.bilibili.boxing.Boxing.start_pos";

    /* renamed from: f */
    private Intent f11940f = new Intent();

    /* compiled from: Boxing.java */
    /* renamed from: com.bilibili.boxing.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1800a {
        /* renamed from: a */
        void mo31672a(Intent intent, @Nullable List<BaseMedia> list);
    }

    private Boxing(BoxingConfig boxingConfig) {
        BoxingManager.m31870a().m31867a(boxingConfig);
    }

    @Nullable
    /* renamed from: a */
    public static ArrayList<BaseMedia> m31910a(Intent intent) {
        if (intent != null) {
            return intent.getParcelableArrayListExtra(f11938d);
        }
        return null;
    }

    /* renamed from: a */
    public static Boxing m31920a() {
        BoxingConfig b = BoxingManager.m31870a().m31866b();
        if (b == null) {
            b = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).m31811v();
            BoxingManager.m31870a().m31867a(b);
        }
        return new Boxing(b);
    }

    /* renamed from: a */
    public static Boxing m31905a(BoxingConfig boxingConfig) {
        return new Boxing(boxingConfig);
    }

    /* renamed from: a */
    public static Boxing m31906a(BoxingConfig.Mode mode) {
        return new Boxing(new BoxingConfig(mode));
    }

    /* renamed from: b */
    public static Boxing m31904b() {
        return new Boxing(new BoxingConfig(BoxingConfig.Mode.MULTI_IMG).m31811v());
    }

    /* renamed from: c */
    public Intent m31903c() {
        return this.f11940f;
    }

    /* renamed from: a */
    public Boxing m31914a(Context context, Class<?> cls) {
        return m31913a(context, cls, (ArrayList<? extends BaseMedia>) null);
    }

    /* renamed from: a */
    public Boxing m31913a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList) {
        this.f11940f.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f11940f.putExtra(f11935a, arrayList);
        }
        return this;
    }

    /* renamed from: a */
    public Boxing m31912a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i) {
        m31911a(context, cls, arrayList, i, "");
        return this;
    }

    /* renamed from: a */
    public Boxing m31911a(Context context, Class<?> cls, ArrayList<? extends BaseMedia> arrayList, int i, String str) {
        this.f11940f.setClass(context, cls);
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f11940f.putExtra(f11935a, arrayList);
        }
        if (i >= 0) {
            this.f11940f.putExtra(f11939e, i);
        }
        if (str != null) {
            this.f11940f.putExtra(f11936b, str);
        }
        return this;
    }

    /* renamed from: a */
    public void m31919a(@NonNull Activity activity) {
        activity.startActivity(this.f11940f);
    }

    /* renamed from: a */
    public void m31917a(@NonNull Activity activity, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m31870a().m31866b().m31843a(viewMode);
        activity.startActivity(this.f11940f);
    }

    /* renamed from: a */
    public void m31918a(@NonNull Activity activity, int i) {
        activity.startActivityForResult(this.f11940f, i);
    }

    /* renamed from: a */
    public void m31909a(@NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(this.f11940f, i);
    }

    /* renamed from: a */
    public void m31908a(@NonNull Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m31870a().m31866b().m31843a(viewMode);
        fragment.startActivityForResult(this.f11940f, i);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m31916a(@NonNull android.app.Fragment fragment, int i) {
        fragment.startActivityForResult(this.f11940f, i);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m31915a(@NonNull android.app.Fragment fragment, int i, BoxingConfig.ViewMode viewMode) {
        BoxingManager.m31870a().m31866b().m31843a(viewMode);
        fragment.startActivityForResult(this.f11940f, i);
    }

    /* renamed from: a */
    public void m31907a(@NonNull AbsBoxingViewFragment aVar, AbstractC1800a aVar2) {
        aVar.mo31902a(new PickerPresenter(aVar));
        aVar.m31931a(aVar2);
    }
}
