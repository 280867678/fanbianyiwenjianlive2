package com.bilibili.boxing.h;

import android.text.TextUtils;
import com.bilibili.boxing.h.a;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* compiled from: PickerPresenter.java */
/* loaded from: classes.dex */
public class b implements a.AbstractC0127a {

    /* renamed from: a  reason: collision with root package name */
    private a.b f3371a;

    /* renamed from: b  reason: collision with root package name */
    private int f3372b;

    /* renamed from: c  reason: collision with root package name */
    private int f3373c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3374d;
    private String e;
    private C0128b f = new C0128b(this);
    private a g = new a(this);

    /* compiled from: PickerPresenter.java */
    /* loaded from: classes.dex */
    private static class a implements com.bilibili.boxing.g.c.a {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<b> f3375a;

        a(b bVar) {
            this.f3375a = new WeakReference<>(bVar);
        }

        private b a() {
            return this.f3375a.get();
        }

        @Override // com.bilibili.boxing.g.c.a
        public void a(List<AlbumEntity> list) {
            b a2 = a();
            if (a2 != null && a2.f3371a != null) {
                a2.f3371a.b(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PickerPresenter.java */
    /* renamed from: com.bilibili.boxing.h.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0128b implements com.bilibili.boxing.g.c.b<BaseMedia> {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<b> f3376a;

        C0128b(b bVar) {
            this.f3376a = new WeakReference<>(bVar);
        }

        private b a() {
            return this.f3376a.get();
        }

        @Override // com.bilibili.boxing.g.c.b
        public void a(List<BaseMedia> list, int i) {
            b a2 = a();
            if (a2 != null) {
                a.b bVar = a2.f3371a;
                if (bVar != null) {
                    bVar.a(list, i);
                }
                a2.f3372b = i / 1000;
                a2.f3374d = false;
            }
        }

        @Override // com.bilibili.boxing.g.c.b
        public boolean a(String str) {
            return TextUtils.isEmpty(str) || !new File(str).exists();
        }
    }

    public b(a.b bVar) {
        this.f3371a = bVar;
        this.f3371a.a(this);
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public void b() {
        this.f3371a = null;
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public boolean c() {
        return !this.f3374d;
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public void d() {
        com.bilibili.boxing.g.b.b().a(this.f3371a.f(), this.g);
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public void e() {
        this.f3373c++;
        this.f3374d = true;
        a(this.f3373c, this.e);
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public void a(int i, String str) {
        this.e = str;
        if (i == 0) {
            this.f3371a.e();
            this.f3373c = 0;
        }
        com.bilibili.boxing.g.b.b().a(this.f3371a.f(), i, str, this.f);
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public boolean a() {
        return this.f3373c < this.f3372b;
    }

    @Override // com.bilibili.boxing.h.a.AbstractC0127a
    public void a(List<BaseMedia> list, List<BaseMedia> list2) {
        if (!(list == null || list.size() == 0)) {
            HashMap hashMap = new HashMap(list.size());
            for (BaseMedia baseMedia : list) {
                if (baseMedia instanceof ImageMedia) {
                    ImageMedia imageMedia = (ImageMedia) baseMedia;
                    imageMedia.setSelected(false);
                    hashMap.put(imageMedia.getPath(), imageMedia);
                } else {
                    return;
                }
            }
            if (list2 != null && list2.size() >= 0) {
                for (BaseMedia baseMedia2 : list2) {
                    if (hashMap.containsKey(baseMedia2.getPath())) {
                        ((ImageMedia) hashMap.get(baseMedia2.getPath())).setSelected(true);
                    }
                }
            }
        }
    }
}
